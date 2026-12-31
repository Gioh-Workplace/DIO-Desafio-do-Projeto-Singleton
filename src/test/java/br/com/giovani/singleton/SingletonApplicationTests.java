package br.com.giovani.singleton;

import br.com.giovani.singleton.domain.ClassicSingleton;
import br.com.giovani.singleton.domain.EnumSingleton;
import br.com.giovani.singleton.service.AppInfoService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SingletonApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private AppInfoService appInfoService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void classicSingletonReturnsSameInstance() {
        ClassicSingleton first = ClassicSingleton.getInstance();
        ClassicSingleton second = ClassicSingleton.getInstance();

        assertSame(first, second);
        assertEquals(first.getInstanceId(), second.getInstanceId());
    }

    @Test
    void classicSingletonIsThreadSafe() throws InterruptedException {
        int threads = 16;
        Set<ClassicSingleton> instances = ConcurrentHashMap.newKeySet();
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch doneLatch = new CountDownLatch(threads);

        try (ExecutorService executor = Executors.newFixedThreadPool(threads)) {
            for (int i = 0; i < threads; i++) {
                executor.submit(() -> {
                    try {
                        startLatch.await();
                        instances.add(ClassicSingleton.getInstance());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        doneLatch.countDown();
                    }
                });
            }

            startLatch.countDown();
            doneLatch.await();
        }

        assertEquals(1, instances.size());
    }

    @Test
    void enumSingletonReturnsSameInstance() {
        EnumSingleton first = EnumSingleton.INSTANCE;
        EnumSingleton second = EnumSingleton.INSTANCE;

        assertSame(first, second);
        assertEquals(first.getInstanceId(), second.getInstanceId());
    }

    @Test
    void springBeanUsesSingletonScopeByDefault() {
        AppInfoService fromContext = applicationContext.getBean(AppInfoService.class);

        assertSame(appInfoService, fromContext);
        assertEquals(appInfoService.getBeanInstanceId(), fromContext.getBeanInstanceId());
    }

    @Test
    void restEndpointReturnsConsistentInstanceIdsAcrossRequests() throws Exception {
        String firstBody = mockMvc.perform(get("/api/singleton"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationName").value("singleton-demo"))
                .andExpect(jsonPath("$.environment").value("development"))
                .andExpect(jsonPath("$.version").value("1.0.0"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String secondBody = mockMvc.perform(get("/api/singleton"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode firstJson = objectMapper.readTree(firstBody);
        JsonNode secondJson = objectMapper.readTree(secondBody);

        assertEquals(firstJson.get("classicSingletonId"), secondJson.get("classicSingletonId"));
        assertEquals(firstJson.get("enumSingletonId"), secondJson.get("enumSingletonId"));
        assertEquals(firstJson.get("springBeanId"), secondJson.get("springBeanId"));
    }
}

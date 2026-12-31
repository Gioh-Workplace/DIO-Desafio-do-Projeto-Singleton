package br.com.giovani.singleton.service;

import br.com.giovani.singleton.domain.ClassicSingleton;
import br.com.giovani.singleton.domain.EnumSingleton;
import br.com.giovani.singleton.dto.SingletonStatusResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AppInfoService {

    private final String applicationName;
    private final String environment;
    private final String version;
    private final String beanInstanceId;

    public AppInfoService(
            @Value("${spring.application.name}") String applicationName,
            @Value("${app.environment}") String environment,
            @Value("${app.version}") String version) {
        this.applicationName = applicationName;
        this.environment = environment;
        this.version = version;
        this.beanInstanceId = Integer.toHexString(System.identityHashCode(this));
    }

    public SingletonStatusResponse getSingletonStatus() {
        return new SingletonStatusResponse(
                applicationName,
                environment,
                version,
                ClassicSingleton.getInstance().getInstanceId(),
                EnumSingleton.INSTANCE.getInstanceId(),
                beanInstanceId
        );
    }

    public String getBeanInstanceId() {
        return beanInstanceId;
    }
}

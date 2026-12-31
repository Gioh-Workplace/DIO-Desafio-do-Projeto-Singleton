package br.com.giovani.singleton.controller;

import br.com.giovani.singleton.dto.SingletonStatusResponse;
import br.com.giovani.singleton.service.AppInfoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/singleton")
public class SingletonController {

    private final AppInfoService appInfoService;

    public SingletonController(AppInfoService appInfoService) {
        this.appInfoService = appInfoService;
    }

    @GetMapping
    public ResponseEntity<SingletonStatusResponse> getStatus() {
        return ResponseEntity.ok(appInfoService.getSingletonStatus());
    }
}

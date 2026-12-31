package br.com.giovani.singleton.dto;

public record SingletonStatusResponse(
        String applicationName,
        String environment,
        String version,
        String classicSingletonId,
        String enumSingletonId,
        String springBeanId
) {
}

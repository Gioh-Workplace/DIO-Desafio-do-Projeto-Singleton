package br.com.giovani.singleton.domain;

public enum EnumSingleton {
    INSTANCE;

    private final String instanceId;

    EnumSingleton() {
        this.instanceId = Integer.toHexString(System.identityHashCode(this));
    }

    public String getInstanceId() {
        return instanceId;
    }
}

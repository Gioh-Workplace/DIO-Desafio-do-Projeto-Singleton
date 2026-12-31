package br.com.giovani.singleton.domain;

public final class ClassicSingleton {

    private final String instanceId;

    private ClassicSingleton() {
        this.instanceId = Integer.toHexString(System.identityHashCode(this));
    }

    private static final class Holder {
        private static final ClassicSingleton INSTANCE = new ClassicSingleton();
    }

    public static ClassicSingleton getInstance() {
        return Holder.INSTANCE;
    }

    public String getInstanceId() {
        return instanceId;
    }
}

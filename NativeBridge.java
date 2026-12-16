package com.dkzyt.external;

public final class NativeBridge {
    static {
        System.loadLibrary("dkzyt_native");
    }
    private NativeBridge() {}
    public static native String status();
    public static native int versionCode();
}

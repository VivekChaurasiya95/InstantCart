package com.newrelic.agent.android.util;

/* JADX INFO: loaded from: classes.dex */
public class KmpChecker {
    private static boolean checkForClass(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean hasKmpLibraries() {
        return (checkForClass("kotlin.native.concurrent.SharedImmutable") || checkForClass("kotlin.native.concurrent.FreezingException") || checkForClass("kotlin.native.concurrent.AtomicReference")) || (checkForClass("kotlinx.atomicfu.AtomicInt") || checkForClass("kotlinx.atomicfu.AtomicRef")) || (checkForClass("kotlin.js.JsName") || checkForClass("kotlin.js.JsExport")) || checkForClass("kotlin.native.concurrent.Worker");
    }

    public static boolean isKmpUsed() {
        if (isKotlinPresent()) {
            return hasKmpLibraries();
        }
        return false;
    }

    private static boolean isKotlinPresent() {
        return true;
    }
}

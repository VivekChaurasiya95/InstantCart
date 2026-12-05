package com.airbnb.lottie.utils;

import com.airbnb.lottie.AsyncUpdates;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f14540a = new c();

    public static void a() {
        f14540a.getClass();
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
    }

    public static void b(String str) {
        f14540a.getClass();
        HashSet hashSet = c.f14539a;
        if (hashSet.contains(str)) {
            return;
        }
        LogInstrumentation.w("LOTTIE", str, null);
        hashSet.add(str);
    }

    public static void c(String str, Throwable th) {
        f14540a.getClass();
        HashSet hashSet = c.f14539a;
        if (hashSet.contains(str)) {
            return;
        }
        LogInstrumentation.w("LOTTIE", str, th);
        hashSet.add(str);
    }
}

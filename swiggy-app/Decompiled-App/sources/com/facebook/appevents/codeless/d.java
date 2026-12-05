package com.facebook.appevents.codeless;

import android.hardware.SensorManager;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SensorManager f15976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static k f15977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f15978e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f15981h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f15975a = new d();
    public static final l b = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f15979f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f15980g = new AtomicBoolean(false);

    public static final String a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
            return null;
        }
        try {
            if (f15978e == null) {
                f15978e = UUID.randomUUID().toString();
            }
            String str = f15978e;
            str.getClass();
            return str;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, d.class);
            return null;
        }
    }
}

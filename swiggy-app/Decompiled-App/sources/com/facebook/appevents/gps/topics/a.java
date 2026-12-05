package com.facebook.appevents.gps.topics;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f16052a;
    public static final AtomicBoolean b;

    static {
        a.class.toString().getClass();
        f16052a = LazyKt.lazy(GpsTopicsManager$executor$2.b);
        b = new AtomicBoolean(false);
    }

    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            return;
        }
        try {
            b.set(true);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, a.class);
        }
    }
}

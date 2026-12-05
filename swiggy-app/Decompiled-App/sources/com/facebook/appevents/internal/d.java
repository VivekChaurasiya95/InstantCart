package com.facebook.appevents.internal;

import android.app.Application;
import androidx.compose.ui.node.w1;
import com.facebook.internal.FeatureManager$Feature;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16144a;
    public static final ScheduledExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f16145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile ScheduledFuture f16146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f16147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f16148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile w1 f16149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f16150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f16151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f16152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f16153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static WeakReference f16154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f16155m;

    static {
        String canonicalName = d.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f16144a = canonicalName;
        b = Executors.newSingleThreadScheduledExecutor();
        f16145c = Executors.newSingleThreadScheduledExecutor();
        f16147e = new Object();
        f16148f = new AtomicInteger(0);
        f16150h = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture scheduledFuture;
        synchronized (f16147e) {
            try {
                if (f16146d != null && (scheduledFuture = f16146d) != null) {
                    scheduledFuture.cancel(false);
                }
                f16146d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final UUID b() {
        w1 w1Var;
        if (f16149g == null || (w1Var = f16149g) == null) {
            return null;
        }
        return (UUID) w1Var.f7906e;
    }

    public static final void c(Application application, String str) {
        application.getClass();
        if (f16150h.compareAndSet(false, true)) {
            com.facebook.internal.l.a(new com.facebook.appevents.h(5), FeatureManager$Feature.CodelessEvents);
            f16151i = str;
            application.registerActivityLifecycleCallbacks(new c(0));
        }
    }
}

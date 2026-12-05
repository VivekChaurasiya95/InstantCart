package androidx.camera.core;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements androidx.camera.core.internal.l {
    public static final androidx.camera.core.impl.c b = new androidx.camera.core.impl.c("camerax.core.appConfig.cameraFactoryProvider", androidx.camera.camera2.a.class, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1933c = new androidx.camera.core.impl.c("camerax.core.appConfig.deviceSurfaceManagerProvider", androidx.camera.camera2.b.class, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1934d = new androidx.camera.core.impl.c("camerax.core.appConfig.useCaseConfigFactoryProvider", androidx.camera.camera2.c.class, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1935e = new androidx.camera.core.impl.c("camerax.core.appConfig.cameraExecutor", Executor.class, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1936f = new androidx.camera.core.impl.c("camerax.core.appConfig.schedulerHandler", Handler.class, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1937g = new androidx.camera.core.impl.c("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1938h = new androidx.camera.core.impl.c("camerax.core.appConfig.availableCamerasLimiter", q.class, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1939i = new androidx.camera.core.impl.c("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1940j = new androidx.camera.core.impl.c("camerax.core.appConfig.cameraProviderInitRetryPolicy", i1.class, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1941k = new androidx.camera.core.impl.c("camerax.core.appConfig.quirksSettings", androidx.camera.core.impl.d1.class, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.a1 f1942a;

    public u(androidx.camera.core.impl.a1 a1Var) {
        this.f1942a = a1Var;
    }

    public final q b() {
        Object objE;
        try {
            objE = this.f1942a.e(f1938h);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (q) objE;
    }

    public final androidx.camera.camera2.a j() {
        Object objE;
        try {
            objE = this.f1942a.e(b);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (androidx.camera.camera2.a) objE;
    }

    @Override // androidx.camera.core.impl.g1
    public final androidx.camera.core.impl.e0 k() {
        return this.f1942a;
    }

    public final long m() {
        Object objE = -1L;
        try {
            objE = this.f1942a.e(f1939i);
        } catch (IllegalArgumentException unused) {
        }
        return ((Long) objE).longValue();
    }

    public final androidx.camera.camera2.b p() {
        Object objE;
        try {
            objE = this.f1942a.e(f1933c);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (androidx.camera.camera2.b) objE;
    }

    public final androidx.camera.camera2.c r() {
        Object objE;
        try {
            objE = this.f1942a.e(f1934d);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (androidx.camera.camera2.c) objE;
    }
}

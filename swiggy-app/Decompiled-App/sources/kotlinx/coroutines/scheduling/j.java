package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.t;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f88230a;
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f88231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f88232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f88233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f88234f;

    static {
        String property;
        int i2 = t.f88135a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f88230a = property;
        b = kotlinx.coroutines.internal.b.c(100000L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i3 = t.f88135a;
        if (i3 < 2) {
            i3 = 2;
        }
        f88231c = kotlinx.coroutines.internal.b.d(i3, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f88232d = kotlinx.coroutines.internal.b.d(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f88233e = TimeUnit.SECONDS.toNanos(kotlinx.coroutines.internal.b.c(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f88234f = g.f88227a;
    }
}

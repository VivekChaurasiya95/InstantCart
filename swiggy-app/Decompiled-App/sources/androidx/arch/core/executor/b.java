package androidx.arch.core.executor;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.facebook.appevents.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile b f866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f867f = new a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f868d = new d();

    public static b K0() {
        if (f866e != null) {
            return f866e;
        }
        synchronized (b.class) {
            try {
                if (f866e == null) {
                    f866e = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f866e;
    }

    public final boolean L0() {
        return this.f868d.L0();
    }

    public final void M0(Runnable runnable) {
        d dVar = this.f868d;
        if (dVar.f872f == null) {
            synchronized (dVar.f870d) {
                try {
                    if (dVar.f872f == null) {
                        dVar.f872f = d.K0(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        dVar.f872f.post(runnable);
    }
}

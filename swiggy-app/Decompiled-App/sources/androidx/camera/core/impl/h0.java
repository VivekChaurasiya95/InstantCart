package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f1459k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f1460l = in.swiggy.android.instamart_widgets.di.b.N("DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f1461m = new AtomicInteger(0);
    public static final AtomicInteger n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1462a = new Object();
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1463c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.concurrent.futures.j f1464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.j f1466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f1468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Class f1470j;

    public h0(Size size, int i2) {
        final int i3 = 0;
        this.f1468h = size;
        this.f1469i = i2;
        androidx.concurrent.futures.m mVarP = in.swiggy.android.network.interceptors.v.p(new androidx.concurrent.futures.k(this) { // from class: androidx.camera.core.impl.g0
            public final /* synthetic */ h0 b;

            {
                this.b = this;
            }

            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                int i4 = i3;
                h0 h0Var = this.b;
                switch (i4) {
                    case 0:
                        synchronized (h0Var.f1462a) {
                            h0Var.f1464d = jVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + h0Var + ")";
                    default:
                        synchronized (h0Var.f1462a) {
                            h0Var.f1466f = jVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + h0Var + ")";
                }
            }
        });
        this.f1465e = mVarP;
        final int i4 = 1;
        this.f1467g = in.swiggy.android.network.interceptors.v.p(new androidx.concurrent.futures.k(this) { // from class: androidx.camera.core.impl.g0
            public final /* synthetic */ h0 b;

            {
                this.b = this;
            }

            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                int i5 = i4;
                h0 h0Var = this.b;
                switch (i5) {
                    case 0:
                        synchronized (h0Var.f1462a) {
                            h0Var.f1464d = jVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + h0Var + ")";
                    default:
                        synchronized (h0Var.f1462a) {
                            h0Var.f1466f = jVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + h0Var + ")";
                }
            }
        });
        if (in.swiggy.android.instamart_widgets.di.b.N("DeferrableSurface")) {
            e(n.incrementAndGet(), f1461m.get(), "Surface created");
            mVarP.addListener(new androidx.appcompat.app.q(13, this, Log.getStackTraceString(new Exception())), in.swiggy.android.dodineoutwidgets.di.a.m());
        }
    }

    public void a() {
        androidx.concurrent.futures.j jVar;
        synchronized (this.f1462a) {
            try {
                if (this.f1463c) {
                    jVar = null;
                } else {
                    this.f1463c = true;
                    this.f1466f.b(null);
                    if (this.b == 0) {
                        jVar = this.f1464d;
                        this.f1464d = null;
                    } else {
                        jVar = null;
                    }
                    if (in.swiggy.android.instamart_widgets.di.b.N("DeferrableSurface")) {
                        in.swiggy.android.instamart_widgets.di.b.s("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVar != null) {
            jVar.b(null);
        }
    }

    public final void b() {
        androidx.concurrent.futures.j jVar;
        synchronized (this.f1462a) {
            try {
                int i2 = this.b;
                if (i2 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i3 = i2 - 1;
                this.b = i3;
                if (i3 == 0 && this.f1463c) {
                    jVar = this.f1464d;
                    this.f1464d = null;
                } else {
                    jVar = null;
                }
                if (in.swiggy.android.instamart_widgets.di.b.N("DeferrableSurface")) {
                    in.swiggy.android.instamart_widgets.di.b.s("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.f1463c + " " + this);
                    if (this.b == 0) {
                        e(n.get(), f1461m.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVar != null) {
            jVar.b(null);
        }
    }

    public final com.google.common.util.concurrent.j c() {
        synchronized (this.f1462a) {
            try {
                if (this.f1463c) {
                    return new androidx.camera.core.impl.utils.futures.m(new DeferrableSurface$SurfaceClosedException("DeferrableSurface already closed.", this), 1);
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f1462a) {
            try {
                int i2 = this.b;
                if (i2 == 0 && this.f1463c) {
                    throw new DeferrableSurface$SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.b = i2 + 1;
                if (in.swiggy.android.instamart_widgets.di.b.N("DeferrableSurface")) {
                    if (this.b == 1) {
                        e(n.get(), f1461m.incrementAndGet(), "New surface in use");
                    }
                    in.swiggy.android.instamart_widgets.di.b.s("DeferrableSurface", "use count+1, useCount=" + this.b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i2, int i3, String str) {
        if (!f1460l && in.swiggy.android.instamart_widgets.di.b.N("DeferrableSurface")) {
            in.swiggy.android.instamart_widgets.di.b.s("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        in.swiggy.android.instamart_widgets.di.b.s("DeferrableSurface", str + "[total_surfaces=" + i2 + ", used_surfaces=" + i3 + "](" + this + "}");
    }

    public abstract com.google.common.util.concurrent.j f();
}

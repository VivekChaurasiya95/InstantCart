package androidx.camera.core;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceUnavailableException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1860a = new Object();
    public final Size b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f1861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.v f1862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o1 f1869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f1870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q1 f1871m;
    public Executor n;

    static {
        Range range = androidx.camera.core.impl.g.f1451f;
    }

    public r1(Size size, androidx.camera.core.impl.v vVar, boolean z, w wVar, androidx.camera.core.processing.g gVar) {
        this.b = size;
        this.f1862d = vVar;
        this.f1863e = z;
        this.f1861c = wVar;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            atomicReference.set(jVar);
            jVar.f8880a = str.concat("-cancellation");
        } catch (Exception e2) {
            mVar.a(e2);
        }
        androidx.concurrent.futures.j jVar2 = (androidx.concurrent.futures.j) atomicReference.get();
        jVar2.getClass();
        this.f1868j = jVar2;
        AtomicReference atomicReference2 = new AtomicReference(null);
        androidx.concurrent.futures.j jVar3 = new androidx.concurrent.futures.j();
        jVar3.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar3);
        jVar3.b = mVar2;
        jVar3.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            atomicReference2.set(jVar3);
            jVar3.f8880a = str.concat("-status");
        } catch (Exception e3) {
            mVar2.a(e3);
        }
        this.f1866h = mVar2;
        int i2 = 0;
        mVar2.addListener(new androidx.camera.core.impl.utils.futures.j(i2, mVar2, new n1(i2, jVar2, mVar)), in.swiggy.android.dodineoutwidgets.di.a.m());
        androidx.concurrent.futures.j jVar4 = (androidx.concurrent.futures.j) atomicReference2.get();
        jVar4.getClass();
        AtomicReference atomicReference3 = new AtomicReference(null);
        androidx.concurrent.futures.j jVar5 = new androidx.concurrent.futures.j();
        jVar5.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar3 = new androidx.concurrent.futures.m(jVar5);
        jVar5.b = mVar3;
        jVar5.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            atomicReference3.set(jVar5);
            jVar5.f8880a = str.concat("-Surface");
        } catch (Exception e4) {
            mVar3.a(e4);
        }
        this.f1864f = mVar3;
        androidx.concurrent.futures.j jVar6 = (androidx.concurrent.futures.j) atomicReference3.get();
        jVar6.getClass();
        this.f1865g = jVar6;
        o1 o1Var = new o1(this, size);
        this.f1869k = o1Var;
        com.google.common.util.concurrent.j jVarD = androidx.camera.core.impl.utils.futures.k.d(o1Var.f1465e);
        mVar3.addListener(new androidx.camera.core.impl.utils.futures.j(i2, mVar3, new p1(jVarD, jVar4, str)), in.swiggy.android.dodineoutwidgets.di.a.m());
        jVarD.addListener(new l1(this, 0), in.swiggy.android.dodineoutwidgets.di.a.m());
        androidx.camera.core.impl.utils.executor.a aVarM = in.swiggy.android.dodineoutwidgets.di.a.m();
        AtomicReference atomicReference4 = new AtomicReference(null);
        androidx.concurrent.futures.m mVarP = in.swiggy.android.network.interceptors.v.p(new androidx.camera.camera2.interop.d(2, this, atomicReference4));
        mVarP.addListener(new androidx.camera.core.impl.utils.futures.j(i2, mVarP, new com.google.android.gms.auth.api.signin.internal.h(gVar, 9)), aVarM);
        androidx.concurrent.futures.j jVar7 = (androidx.concurrent.futures.j) atomicReference4.get();
        jVar7.getClass();
        this.f1867i = jVar7;
    }

    public final void a(final Surface surface, Executor executor, final androidx.core.util.a aVar) {
        final int i2 = 1;
        final int i3 = 0;
        if (!this.f1865g.b(surface)) {
            androidx.concurrent.futures.m mVar = this.f1864f;
            if (!mVar.b.isCancelled()) {
                in.swiggy.android.feature.logout.a.o(mVar.b.isDone(), null);
                try {
                    mVar.get();
                    executor.execute(new Runnable() { // from class: androidx.camera.core.m1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            Surface surface2 = surface;
                            androidx.core.util.a aVar2 = aVar;
                            switch (i4) {
                                case 0:
                                    aVar2.accept(new j(3, surface2));
                                    break;
                                default:
                                    aVar2.accept(new j(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.m1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i2;
                            Surface surface2 = surface;
                            androidx.core.util.a aVar2 = aVar;
                            switch (i4) {
                                case 0:
                                    aVar2.accept(new j(3, surface2));
                                    break;
                                default:
                                    aVar2.accept(new j(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        n1 n1Var = new n1(i2, aVar, surface);
        androidx.concurrent.futures.m mVar2 = this.f1866h;
        mVar2.addListener(new androidx.camera.core.impl.utils.futures.j(i3, mVar2, n1Var), executor);
    }

    public final void b(Executor executor, q1 q1Var) {
        k kVar;
        synchronized (this.f1860a) {
            this.f1871m = q1Var;
            this.n = executor;
            kVar = this.f1870l;
        }
        if (kVar != null) {
            executor.execute(new k1(q1Var, kVar, 1));
        }
    }

    public final void c() {
        this.f1865g.d(new DeferrableSurface$SurfaceUnavailableException("Surface request will not complete."));
    }
}

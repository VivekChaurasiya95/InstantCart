package androidx.appcompat.app;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import androidx.camera.camera2.internal.u1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.b1;
import androidx.camera.core.e1;
import androidx.camera.core.f1;
import androidx.camera.core.g1;
import androidx.camera.core.r1;
import androidx.fragment.app.strictmode.Violation;
import androidx.lifecycle.MutableLiveData;
import com.google.mlkit.genai.common.GenAiException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f292a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f293c;

    public /* synthetic */ q(Runnable runnable, androidx.room.b0 b0Var) {
        this.f292a = 28;
        this.f293c = runnable;
        this.b = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        int i2 = 1;
        switch (this.f292a) {
            case 0:
                r rVar = (r) this.b;
                try {
                    ((Runnable) this.f293c).run();
                    return;
                } finally {
                    rVar.a();
                }
            case 1:
                ((androidx.camera.core.impl.q0) this.f293c).d((u1) this.b);
                return;
            case 2:
                defpackage.b bVar = (defpackage.b) this.b;
                defpackage.b bVar2 = (defpackage.b) this.f293c;
                androidx.camera.core.g0 g0Var = androidx.camera.core.i0.u;
                bVar.c();
                if (bVar2 != null) {
                    bVar2.c();
                    return;
                }
                return;
            case 3:
                ((androidx.camera.core.impl.q0) this.f293c).d((b1) this.b);
                return;
            case 4:
                f1 f1Var = (f1) this.b;
                r1 r1Var = (r1) this.f293c;
                e1 e1Var = g1.v;
                f1Var.c(r1Var);
                return;
            case 5:
                androidx.camera.core.imagecapture.o oVar = (androidx.camera.core.imagecapture.o) this.b;
                androidx.camera.core.x0 x0Var = (androidx.camera.core.x0) this.f293c;
                androidx.camera.core.imagecapture.p pVar = oVar.f1388g;
                in.swiggy.android.nux.fragments.b.v();
                if (pVar.f1398g) {
                    x0Var.close();
                    return;
                }
                in.swiggy.android.feature.logout.a.o(pVar.f1394c.b.isDone(), "onImageCaptured() must be called before onFinalResult()");
                pVar.a();
                androidx.camera.core.imagecapture.f fVar = pVar.f1393a;
                fVar.b.execute(new androidx.camera.camera2.internal.i(fVar, x0Var));
                return;
            case 6:
                androidx.camera.core.imagecapture.o oVar2 = (androidx.camera.core.imagecapture.o) this.b;
                androidx.camera.core.r0 r0Var = (androidx.camera.core.r0) this.f293c;
                androidx.camera.core.imagecapture.p pVar2 = oVar2.f1388g;
                in.swiggy.android.nux.fragments.b.v();
                if (pVar2.f1398g) {
                    return;
                }
                in.swiggy.android.feature.logout.a.o(pVar2.f1394c.b.isDone(), "onImageCaptured() must be called before onFinalResult()");
                pVar2.a();
                androidx.camera.core.imagecapture.f fVar2 = pVar2.f1393a;
                fVar2.b.execute(new q(12, fVar2, r0Var));
                return;
            case 7:
                androidx.camera.core.imagecapture.o oVar3 = (androidx.camera.core.imagecapture.o) this.b;
                Bitmap bitmap = (Bitmap) this.f293c;
                androidx.camera.core.imagecapture.p pVar3 = oVar3.f1388g;
                in.swiggy.android.nux.fragments.b.v();
                if (pVar3.f1398g) {
                    return;
                }
                androidx.camera.core.imagecapture.f fVar3 = pVar3.f1393a;
                fVar3.b.execute(new q(11, fVar3, bitmap));
                return;
            case 8:
                androidx.camera.core.imagecapture.o oVar4 = (androidx.camera.core.imagecapture.o) this.b;
                ImageCaptureException imageCaptureException = (ImageCaptureException) this.f293c;
                androidx.camera.core.imagecapture.p pVar4 = oVar4.f1388g;
                in.swiggy.android.nux.fragments.b.v();
                if (pVar4.f1398g) {
                    return;
                }
                in.swiggy.android.feature.logout.a.o(pVar4.f1394c.b.isDone(), "onImageCaptured() must be called before onFinalResult()");
                pVar4.a();
                in.swiggy.android.nux.fragments.b.v();
                androidx.camera.core.imagecapture.f fVar4 = pVar4.f1393a;
                fVar4.b.execute(new q(10, fVar4, imageCaptureException));
                return;
            case 9:
                ((androidx.camera.core.imagecapture.r) this.b).f1405e.remove((androidx.camera.core.imagecapture.p) this.f293c);
                return;
            case 10:
                androidx.camera.core.imagecapture.f fVar5 = (androidx.camera.core.imagecapture.f) this.b;
                ImageCaptureException imageCaptureException2 = (ImageCaptureException) this.f293c;
                androidx.camera.core.q0 q0Var = fVar5.f1353c;
                if (q0Var != null) {
                    q0Var.onError(imageCaptureException2);
                    return;
                } else {
                    defpackage.e.f("One and only one callback is allowed.");
                    return;
                }
            case 11:
                androidx.camera.core.imagecapture.f fVar6 = (androidx.camera.core.imagecapture.f) this.b;
                Bitmap bitmap2 = (Bitmap) this.f293c;
                androidx.camera.core.q0 q0Var2 = fVar6.f1353c;
                if (q0Var2 != null) {
                    q0Var2.onPostviewBitmapAvailable(bitmap2);
                    return;
                }
                return;
            case 12:
                androidx.camera.core.imagecapture.f fVar7 = (androidx.camera.core.imagecapture.f) this.b;
                androidx.camera.core.r0 r0Var2 = (androidx.camera.core.r0) this.f293c;
                androidx.camera.core.q0 q0Var3 = fVar7.f1353c;
                Objects.requireNonNull(q0Var3);
                Objects.requireNonNull(r0Var2);
                q0Var3.onImageSaved(r0Var2);
                return;
            case 13:
                androidx.camera.core.impl.h0 h0Var = (androidx.camera.core.impl.h0) this.b;
                String str = (String) this.f293c;
                try {
                    h0Var.f1465e.get();
                    h0Var.e(androidx.camera.core.impl.h0.n.decrementAndGet(), androidx.camera.core.impl.h0.f1461m.get(), "Surface terminated");
                    return;
                } catch (Exception e2) {
                    in.swiggy.android.instamart_widgets.di.b.u("DeferrableSurface", "Unexpected surface termination for " + h0Var + "\nStack Trace:\n" + str);
                    synchronized (h0Var.f1462a) {
                        try {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", h0Var, Boolean.valueOf(h0Var.f1463c), Integer.valueOf(h0Var.b)), e2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            case 14:
                ((MutableLiveData) ((com.airbnb.lottie.network.f) this.b).b).removeObserver((androidx.camera.core.impl.t0) this.f293c);
                return;
            case 15:
                androidx.camera.core.impl.t0 t0Var = (androidx.camera.core.impl.t0) this.b;
                androidx.camera.core.impl.u0 u0Var = (androidx.camera.core.impl.u0) this.f293c;
                if (t0Var.f1536a.get()) {
                    u0Var.getClass();
                    t0Var.b.a(u0Var.f1539a);
                    return;
                }
                return;
            case 16:
                androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.b;
                androidx.concurrent.futures.m mVar = (androidx.concurrent.futures.m) this.f293c;
                jVar.b(null);
                mVar.cancel(true);
                return;
            case 17:
                androidx.camera.core.processing.d dVar = (androidx.camera.core.processing.d) this.b;
                androidx.camera.core.processing.n nVar = (androidx.camera.core.processing.n) this.f293c;
                Surface surfaceD = nVar.d(dVar.f1769c, new androidx.camera.core.internal.d(i2, dVar, nVar));
                dVar.f1768a.g(surfaceD);
                dVar.f1774h.put(nVar, surfaceD);
                return;
            case 18:
                ((androidx.camera.core.processing.d) this.b).f1777k.add((androidx.camera.core.processing.a) this.f293c);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                final androidx.camera.core.processing.d dVar2 = (androidx.camera.core.processing.d) this.b;
                final r1 r1Var2 = (r1) this.f293c;
                dVar2.f1775i++;
                androidx.camera.core.processing.f fVar8 = dVar2.f1768a;
                androidx.camera.core.processing.util.h.d(fVar8.f1779a, true);
                androidx.camera.core.processing.util.h.c(fVar8.f1780c);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(fVar8.f1790m);
                Size size = r1Var2.b;
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                androidx.camera.core.impl.utils.executor.d dVar3 = dVar2.f1769c;
                r1Var2.b(dVar3, new androidx.camera.camera2.interop.d(4, dVar2, r1Var2));
                r1Var2.a(surface, dVar3, new androidx.core.util.a() { // from class: androidx.camera.core.processing.c
                    @Override // androidx.core.util.a
                    public final void accept(Object obj) {
                        d dVar4 = dVar2;
                        r1 r1Var3 = r1Var2;
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        Surface surface2 = surface;
                        synchronized (r1Var3.f1860a) {
                            r1Var3.f1871m = null;
                            r1Var3.n = null;
                        }
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        dVar4.f1775i--;
                        dVar4.c();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(dVar2, dVar2.f1770d);
                return;
            case 20:
                ((androidx.core.util.a) ((AtomicReference) this.f293c).get()).accept(new androidx.camera.core.i((androidx.camera.core.processing.n) this.b));
                return;
            case 21:
                final androidx.camera.core.processing.concurrent.e eVar = (androidx.camera.core.processing.concurrent.e) this.b;
                r1 r1Var3 = (r1) this.f293c;
                eVar.f1756e++;
                androidx.camera.core.processing.concurrent.c cVar = eVar.f1753a;
                boolean z = r1Var3.f1863e;
                Size size2 = r1Var3.b;
                androidx.camera.core.processing.util.h.d(cVar.f1779a, true);
                androidx.camera.core.processing.util.h.c(cVar.f1780c);
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(z ? cVar.n : cVar.o);
                surfaceTexture2.setDefaultBufferSize(size2.getWidth(), size2.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                r1Var3.a(surface2, eVar.f1754c, new androidx.core.util.a() { // from class: androidx.camera.core.processing.concurrent.d
                    @Override // androidx.core.util.a
                    public final void accept(Object obj) {
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface2.release();
                        e eVar2 = eVar;
                        eVar2.f1756e--;
                        eVar2.c();
                    }
                });
                if (z) {
                    eVar.f1760i = surfaceTexture2;
                    return;
                } else {
                    eVar.f1761j = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(eVar, eVar.f1755d);
                    return;
                }
            case 22:
                androidx.camera.core.processing.concurrent.e eVar2 = (androidx.camera.core.processing.concurrent.e) this.b;
                androidx.camera.core.processing.n nVar2 = (androidx.camera.core.processing.n) this.f293c;
                Surface surfaceD2 = nVar2.d(eVar2.f1754c, new androidx.camera.core.internal.d(2, eVar2, nVar2));
                eVar2.f1753a.g(surfaceD2);
                eVar2.f1759h.put(nVar2, surfaceD2);
                return;
            case 23:
                ((androidx.camera.view.h) ((in.swiggy.android.mvvm.home.e1) this.b).f57568a).f2003l.c((r1) this.f293c);
                return;
            case 24:
                androidx.camera.view.t tVar = (androidx.camera.view.t) this.b;
                r1 r1Var4 = (r1) this.f293c;
                r1 r1Var5 = tVar.f2031h;
                if (r1Var5 != null && r1Var5 == r1Var4) {
                    tVar.f2031h = null;
                    tVar.f2030g = null;
                }
                androidx.camera.core.impl.i0 i0Var = tVar.f2035l;
                if (i0Var != null) {
                    i0Var.d();
                    tVar.f2035l = null;
                    return;
                }
                return;
            case 25:
                androidx.compose.ui.contentcapture.b.b((androidx.compose.ui.contentcapture.d) this.b, (LongSparseArray) this.f293c);
                return;
            case 26:
                androidx.constraintlayout.motion.widget.f0 f0Var = (androidx.constraintlayout.motion.widget.f0) this.b;
                View[] viewArr = (View[]) this.f293c;
                if (f0Var.p != -1) {
                    for (View view : viewArr) {
                        view.setTag(f0Var.p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (f0Var.q != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(f0Var.q, null);
                    }
                    return;
                }
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str2 = (String) this.b;
                Violation violation = (Violation) this.f293c;
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in ".concat(str2), violation);
                throw violation;
            case 28:
                Runnable runnable = (Runnable) this.f293c;
                androidx.room.b0 b0Var = (androidx.room.b0) this.b;
                try {
                    runnable.run();
                    return;
                } finally {
                    b0Var.a();
                }
            default:
                androidx.work.impl.e eVar3 = (androidx.work.impl.e) this.b;
                androidx.work.impl.model.k kVar = (androidx.work.impl.model.k) this.f293c;
                synchronized (eVar3.f12587k) {
                    try {
                        Iterator it = eVar3.f12586j.iterator();
                        while (it.hasNext()) {
                            ((androidx.work.impl.a) it.next()).c(kVar, false);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ q(int i2, Object obj, Object obj2) {
        this.f292a = i2;
        this.b = obj;
        this.f293c = obj2;
    }
}

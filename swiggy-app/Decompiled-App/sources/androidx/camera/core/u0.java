package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends t1 {
    public static final p0 z = new p0();
    public final int o;
    public final AtomicReference p;
    public final int q;
    public final int r;
    public Rational s;
    public final androidx.camera.core.internal.i t;
    public androidx.camera.core.impl.k1 u;
    public androidx.camera.core.imagecapture.k v;
    public androidx.camera.core.imagecapture.r w;
    public androidx.camera.core.impl.l1 x;
    public final f.b y;

    public u0(androidx.camera.core.impl.n0 n0Var) {
        super(n0Var);
        this.p = new AtomicReference(null);
        this.r = -1;
        this.s = null;
        this.y = new f.b(this);
        androidx.camera.core.impl.n0 n0Var2 = (androidx.camera.core.impl.n0) this.f1925f;
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.n0.b;
        if (n0Var2.c(cVar)) {
            this.o = ((Integer) n0Var2.e(cVar)).intValue();
        } else {
            this.o = 1;
        }
        this.q = ((Integer) n0Var2.i(androidx.camera.core.impl.n0.f1507i, 0)).intValue();
        this.t = new androidx.camera.core.internal.i((s0) n0Var2.i(androidx.camera.core.impl.n0.f1509k, null));
    }

    public static boolean G(int i2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i2))) {
                return true;
            }
        }
        return false;
    }

    public final void D(boolean z2) {
        androidx.camera.core.imagecapture.r rVar;
        Log.d("ImageCapture", "clearPipeline");
        in.swiggy.android.nux.fragments.b.v();
        androidx.camera.core.impl.l1 l1Var = this.x;
        if (l1Var != null) {
            l1Var.b();
            this.x = null;
        }
        androidx.camera.core.imagecapture.k kVar = this.v;
        if (kVar != null) {
            kVar.l();
            this.v = null;
        }
        if (z2 || (rVar = this.w) == null) {
            return;
        }
        rVar.a();
        this.w = null;
    }

    public final androidx.camera.core.impl.k1 E(String str, androidx.camera.core.impl.n0 n0Var, androidx.camera.core.impl.g gVar) {
        in.swiggy.android.nux.fragments.b.v();
        Log.d("ImageCapture", "createPipeline(cameraId: " + str + ", streamSpec: " + gVar + ")");
        Size size = gVar.f1452a;
        androidx.camera.core.impl.v vVarC = c();
        Objects.requireNonNull(vVarC);
        int i2 = 1;
        boolean zN = vVarC.n() ^ true;
        if (this.v != null) {
            in.swiggy.android.feature.logout.a.o(zN, null);
            this.v.l();
        }
        if (((Boolean) this.f1925f.i(androidx.camera.core.impl.n0.f1510l, Boolean.FALSE)).booleanValue()) {
            c().f().q();
        }
        this.v = new androidx.camera.core.imagecapture.k(n0Var, size, zN);
        if (this.w == null) {
            this.w = new androidx.camera.core.imagecapture.r(this.y);
        }
        androidx.camera.core.imagecapture.r rVar = this.w;
        androidx.camera.core.imagecapture.k kVar = this.v;
        rVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        rVar.f1403c = kVar;
        kVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        androidx.camera.core.imagecapture.k kVar2 = (androidx.camera.core.imagecapture.k) kVar.f1367e;
        kVar2.getClass();
        in.swiggy.android.nux.fragments.b.v();
        in.swiggy.android.feature.logout.a.o(((defpackage.b) kVar2.f1366d) != null, "The ImageReader is not initialized.");
        defpackage.b bVar = (defpackage.b) kVar2.f1366d;
        synchronized (bVar.f12927c) {
            bVar.f12930f = rVar;
        }
        androidx.camera.core.imagecapture.k kVar3 = this.v;
        androidx.camera.core.impl.k1 k1VarD = androidx.camera.core.impl.k1.d((androidx.camera.core.impl.n0) kVar3.f1365c, gVar.f1452a);
        androidx.camera.core.imagecapture.a aVar = (androidx.camera.core.imagecapture.a) kVar3.b;
        o1 o1Var = aVar.b;
        Objects.requireNonNull(o1Var);
        w wVar = w.f1945d;
        androidx.camera.core.imagecapture.k kVarA = androidx.camera.core.impl.e.a(o1Var);
        kVarA.f1368f = wVar;
        k1VarD.f1484a.add(kVarA.i());
        o1 o1Var2 = aVar.f1339c;
        if (o1Var2 != null) {
            k1VarD.f1490h = androidx.camera.core.impl.e.a(o1Var2).i();
        }
        if (this.o == 2 && !gVar.f1455e) {
            d().g(k1VarD);
        }
        androidx.camera.core.impl.e0 e0Var = gVar.f1454d;
        if (e0Var != null) {
            k1VarD.b.c(e0Var);
        }
        androidx.camera.core.impl.l1 l1Var = this.x;
        if (l1Var != null) {
            l1Var.b();
        }
        androidx.camera.core.impl.l1 l1Var2 = new androidx.camera.core.impl.l1(new c0(this, i2));
        this.x = l1Var2;
        k1VarD.f1488f = l1Var2;
        return k1VarD;
    }

    public final int F() {
        int iIntValue;
        synchronized (this.p) {
            iIntValue = this.r;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((androidx.camera.core.impl.n0) this.f1925f).i(androidx.camera.core.impl.n0.f1501c, 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final void H(p1 p1Var, Executor executor, q0 q0Var) {
        int iIntValue;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.camera.camera2.internal.compat.c(this, p1Var, executor, q0Var, 3));
            return;
        }
        in.swiggy.android.nux.fragments.b.v();
        if (F() == 3 && this.t.f1674a == null) {
            com.google.gson.internal.c.t("ScreenFlash not set for FLASH_MODE_SCREEN");
            return;
        }
        Log.d("ImageCapture", "takePictureInternal");
        androidx.camera.core.impl.v vVarC = c();
        if (vVarC == null) {
            q0Var.onError(new ImageCaptureException("Not bound to a valid Camera [" + this + "]", null));
            return;
        }
        androidx.camera.core.imagecapture.r rVar = this.w;
        Objects.requireNonNull(rVar);
        Rect rect = this.f1928i;
        Size sizeB = b();
        Objects.requireNonNull(sizeB);
        if (rect == null) {
            Rational rational = this.s;
            if (rational == null || rational.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || rational.isNaN()) {
                rect = new Rect(0, 0, sizeB.getWidth(), sizeB.getHeight());
            } else {
                androidx.camera.core.impl.v vVarC2 = c();
                Objects.requireNonNull(vVarC2);
                int iH = h(vVarC2, false);
                Rational rational2 = new Rational(this.s.getDenominator(), this.s.getNumerator());
                if (!androidx.camera.core.impl.utils.q.c(iH)) {
                    rational2 = this.s;
                }
                rect = androidx.camera.core.internal.utils.a.a(rational2, sizeB);
                Objects.requireNonNull(rect);
            }
        }
        Rect rect2 = rect;
        Matrix matrix = this.f1929j;
        int iH2 = h(vVarC, false);
        androidx.camera.core.impl.n0 n0Var = (androidx.camera.core.impl.n0) this.f1925f;
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.n0.f1508j;
        if (n0Var.c(cVar)) {
            iIntValue = ((Integer) n0Var.e(cVar)).intValue();
        } else {
            int i2 = this.o;
            if (i2 == 0) {
                iIntValue = 100;
            } else {
                if (i2 != 1 && i2 != 2) {
                    defpackage.e.f(androidx.camera.camera2.internal.l.j(i2, "CaptureMode ", " is invalid"));
                    return;
                }
                iIntValue = 95;
            }
        }
        int i3 = iIntValue;
        List listUnmodifiableList = Collections.unmodifiableList(this.u.f1487e);
        in.swiggy.android.feature.logout.a.j(!false, "onDiskCallback and outputFileOptions should be both null or both non-null.");
        androidx.camera.core.imagecapture.f fVar = new androidx.camera.core.imagecapture.f(executor, q0Var, p1Var, rect2, matrix, iH2, i3, this.o, listUnmodifiableList);
        in.swiggy.android.nux.fragments.b.v();
        rVar.f1402a.offer(fVar);
        rVar.b();
    }

    public final void I() {
        synchronized (this.p) {
            try {
                if (this.p.get() != null) {
                    return;
                }
                d().c(F());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.t1
    public final w1 f(boolean z2, y1 y1Var) {
        z.getClass();
        androidx.camera.core.impl.n0 n0Var = p0.f1732a;
        androidx.camera.core.impl.e0 e0VarA = y1Var.a(n0Var.x(), this.o);
        if (z2) {
            e0VarA = androidx.camera.core.impl.e0.y(e0VarA, n0Var);
        }
        if (e0VarA == null) {
            return null;
        }
        return new androidx.camera.core.impl.n0(androidx.camera.core.impl.a1.b(((t) k(e0VarA)).b));
    }

    @Override // androidx.camera.core.t1
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.v1 k(androidx.camera.core.impl.e0 e0Var) {
        return new t(androidx.camera.core.impl.v0.m(e0Var), 1);
    }

    @Override // androidx.camera.core.t1
    public final void r() {
        in.swiggy.android.feature.logout.a.n(c(), "Attached camera cannot be null");
        if (F() == 3) {
            androidx.camera.core.impl.v vVarC = c();
            if ((vVarC != null ? vVarC.h().c() : -1) == 0) {
                return;
            }
            com.google.gson.internal.c.t("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // androidx.camera.core.t1
    public final void s() {
        in.swiggy.android.instamart_widgets.di.b.s("ImageCapture", "onCameraControlReady");
        I();
        d().k(this.t);
    }

    @Override // androidx.camera.core.t1
    public final w1 t(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.v1 v1Var) {
        Object objE;
        Object objE2;
        Object objE3;
        if (uVar.d().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            androidx.camera.core.impl.v0 v0VarA = v1Var.a();
            androidx.camera.core.impl.c cVar = androidx.camera.core.impl.n0.f1506h;
            Object objE4 = Boolean.TRUE;
            v0VarA.getClass();
            try {
                objE4 = v0VarA.e(cVar);
            } catch (IllegalArgumentException unused) {
            }
            if (bool.equals(objE4)) {
                in.swiggy.android.instamart_widgets.di.b.h0("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                String strF0 = in.swiggy.android.instamart_widgets.di.b.f0("ImageCapture");
                if (in.swiggy.android.instamart_widgets.di.b.O(4, strF0)) {
                    Log.i(strF0, "Requesting software JPEG due to device quirk.");
                }
                v1Var.a().r(androidx.camera.core.impl.n0.f1506h, Boolean.TRUE);
            }
        }
        androidx.camera.core.impl.v0 v0VarA2 = v1Var.a();
        Boolean bool2 = Boolean.TRUE;
        androidx.camera.core.impl.c cVar2 = androidx.camera.core.impl.n0.f1506h;
        Object objE5 = Boolean.FALSE;
        v0VarA2.getClass();
        try {
            objE5 = v0VarA2.e(cVar2);
        } catch (IllegalArgumentException unused2) {
        }
        boolean zEquals = bool2.equals(objE5);
        Object objE6 = null;
        boolean z2 = false;
        if (zEquals) {
            if (c() != null) {
                c().f().q();
            }
            try {
                objE3 = v0VarA2.e(androidx.camera.core.impl.n0.f1503e);
            } catch (IllegalArgumentException unused3) {
                objE3 = null;
            }
            Integer num = (Integer) objE3;
            if (num == null || num.intValue() == 256) {
                z2 = true;
            } else {
                in.swiggy.android.instamart_widgets.di.b.h0("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z2) {
                in.swiggy.android.instamart_widgets.di.b.h0("ImageCapture", "Unable to support software JPEG. Disabling.");
                v0VarA2.r(androidx.camera.core.impl.n0.f1506h, Boolean.FALSE);
            }
        }
        androidx.camera.core.impl.v0 v0VarA3 = v1Var.a();
        androidx.camera.core.impl.c cVar3 = androidx.camera.core.impl.n0.f1503e;
        v0VarA3.getClass();
        try {
            objE = v0VarA3.e(cVar3);
        } catch (IllegalArgumentException unused4) {
            objE = null;
        }
        Integer num2 = (Integer) objE;
        if (num2 != null) {
            if (c() != null) {
                c().f().q();
            }
            v1Var.a().r(androidx.camera.core.impl.o0.i0, Integer.valueOf(z2 ? 35 : num2.intValue()));
        } else {
            androidx.camera.core.impl.v0 v0VarA4 = v1Var.a();
            androidx.camera.core.impl.c cVar4 = androidx.camera.core.impl.n0.f1504f;
            v0VarA4.getClass();
            try {
                objE2 = v0VarA4.e(cVar4);
            } catch (IllegalArgumentException unused5) {
                objE2 = null;
            }
            if (Objects.equals(objE2, 1)) {
                v1Var.a().r(androidx.camera.core.impl.o0.i0, 4101);
                v1Var.a().r(androidx.camera.core.impl.o0.j0, w.f1944c);
            } else if (z2) {
                v1Var.a().r(androidx.camera.core.impl.o0.i0, 35);
            } else {
                androidx.camera.core.impl.v0 v0VarA5 = v1Var.a();
                androidx.camera.core.impl.c cVar5 = androidx.camera.core.impl.p0.s0;
                v0VarA5.getClass();
                try {
                    objE6 = v0VarA5.e(cVar5);
                } catch (IllegalArgumentException unused6) {
                }
                List list = (List) objE6;
                if (list == null || G(256, list)) {
                    v1Var.a().r(androidx.camera.core.impl.o0.i0, 256);
                } else if (G(35, list)) {
                    v1Var.a().r(androidx.camera.core.impl.o0.i0, 35);
                }
            }
        }
        return v1Var.b();
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // androidx.camera.core.t1
    public final void v() {
        androidx.camera.core.internal.i iVar = this.t;
        iVar.c();
        iVar.b();
        androidx.camera.core.imagecapture.r rVar = this.w;
        if (rVar != null) {
            rVar.a();
        }
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.g w(androidx.camera.core.impl.e0 e0Var) {
        this.u.a(e0Var);
        Object[] objArr = {this.u.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        androidx.camera.core.imagecapture.k kVarA = this.f1926g.a();
        kVarA.b = e0Var;
        return kVarA.j();
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.g x(androidx.camera.core.impl.g gVar, androidx.camera.core.impl.g gVar2) {
        androidx.camera.core.impl.k1 k1VarE = E(e(), (androidx.camera.core.impl.n0) this.f1925f, gVar);
        this.u = k1VarE;
        Object[] objArr = {k1VarE.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        n();
        return gVar;
    }

    @Override // androidx.camera.core.t1
    public final void y() {
        androidx.camera.core.internal.i iVar = this.t;
        iVar.c();
        iVar.b();
        androidx.camera.core.imagecapture.r rVar = this.w;
        if (rVar != null) {
            rVar.a();
        }
        D(false);
        d().k(null);
    }
}

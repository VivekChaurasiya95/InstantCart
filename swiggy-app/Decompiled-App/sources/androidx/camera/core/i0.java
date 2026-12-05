package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends t1 {
    public static final g0 u = new g0();
    public final k0 o;
    public final Object p;
    public d0 q;
    public androidx.camera.core.impl.k1 r;
    public o1 s;
    public androidx.camera.core.impl.l1 t;

    public i0(androidx.camera.core.impl.m0 m0Var) {
        super(m0Var);
        this.p = new Object();
        if (((Integer) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.b, 0)).intValue() == 1) {
            this.o = new l0();
        } else {
            this.o = new o0((Executor) m0Var.i(androidx.camera.core.internal.m.L0, in.swiggy.android.dodineoutwidgets.di.a.s()));
        }
        this.o.f1708d = E();
        this.o.f1709e = ((Boolean) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.f1499g, Boolean.FALSE)).booleanValue();
    }

    @Override // androidx.camera.core.t1
    public final void A(Rect rect) {
        this.f1928i = rect;
        k0 k0Var = this.o;
        synchronized (k0Var.r) {
            k0Var.f1714j = rect;
            k0Var.f1715k = new Rect(k0Var.f1714j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0091  */
    public final androidx.camera.core.impl.k1 D(androidx.camera.core.impl.m0 m0Var, androidx.camera.core.impl.g gVar) {
        boolean z;
        in.swiggy.android.nux.fragments.b.v();
        Size size = gVar.f1452a;
        Executor executor = (Executor) m0Var.i(androidx.camera.core.internal.m.L0, in.swiggy.android.dodineoutwidgets.di.a.s());
        executor.getClass();
        int i2 = 0;
        int iIntValue = ((Integer) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.b, 0)).intValue() == 1 ? ((Integer) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.f1495c, 6)).intValue() : 4;
        if (m0Var.i(androidx.camera.core.impl.m0.f1496d, null) != null) {
            defpackage.e.c();
            return null;
        }
        defpackage.b bVar = new defpackage.b(androidx.transition.h.x(size.getWidth(), size.getHeight(), this.f1925f.l(), iIntValue));
        if (c() != null) {
            androidx.camera.core.impl.v vVarC = c();
            if (!((Boolean) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.f1499g, Boolean.FALSE)).booleanValue() || h(vVarC, false) % 180 == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        defpackage.b bVar2 = ((this.f1925f.l() == 35 && E() == 2) || (this.f1925f.l() == 35 && ((c() != null && h(c(), false) != 0) || Boolean.TRUE.equals((Boolean) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.f1498f, null))))) ? new defpackage.b(androidx.transition.h.x(z ? size.getHeight() : size.getWidth(), z ? size.getWidth() : size.getHeight(), E() == 2 ? 1 : 35, bVar.l())) : null;
        if (bVar2 != null) {
            k0 k0Var = this.o;
            synchronized (k0Var.r) {
                k0Var.f1712h = bVar2;
            }
        }
        androidx.camera.core.impl.v vVarC2 = c();
        if (vVarC2 != null) {
            this.o.b = h(vVarC2, false);
        }
        bVar.m(this.o, executor);
        androidx.camera.core.impl.k1 k1VarD = androidx.camera.core.impl.k1.d(m0Var, gVar.f1452a);
        androidx.camera.core.impl.e0 e0Var = gVar.f1454d;
        if (e0Var != null) {
            k1VarD.b.c(e0Var);
        }
        o1 o1Var = this.s;
        if (o1Var != null) {
            o1Var.a();
        }
        o1 o1Var2 = new o1(bVar.getSurface(), size, this.f1925f.l());
        this.s = o1Var2;
        androidx.camera.core.impl.utils.futures.k.d(o1Var2.f1465e).addListener(new androidx.appcompat.app.q(2, bVar, bVar2), in.swiggy.android.dodineoutwidgets.di.a.C());
        Range range = gVar.f1453c;
        androidx.camera.camera2.internal.d1 d1Var = k1VarD.b;
        d1Var.getClass();
        ((androidx.camera.core.impl.v0) d1Var.f1050e).r(androidx.camera.core.impl.c0.f1429k, range);
        k1VarD.b(this.s, gVar.b, -1);
        androidx.camera.core.impl.l1 l1Var = this.t;
        if (l1Var != null) {
            l1Var.b();
        }
        androidx.camera.core.impl.l1 l1Var2 = new androidx.camera.core.impl.l1(new c0(this, i2));
        this.t = l1Var2;
        k1VarD.f1488f = l1Var2;
        return k1VarD;
    }

    public final int E() {
        return ((Integer) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.f1497e, 1)).intValue();
    }

    public final void F(Executor executor, d0 d0Var) {
        synchronized (this.p) {
            try {
                k0 k0Var = this.o;
                b0 b0Var = new b0(d0Var, 0);
                synchronized (k0Var.r) {
                    k0Var.f1706a = b0Var;
                    k0Var.f1711g = executor;
                }
                if (this.q == null) {
                    n();
                }
                this.q = d0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.t1
    public final w1 f(boolean z, y1 y1Var) {
        u.getClass();
        androidx.camera.core.impl.m0 m0Var = g0.f1326a;
        androidx.camera.core.impl.e0 e0VarA = y1Var.a(m0Var.x(), 1);
        if (z) {
            e0VarA = androidx.camera.core.impl.e0.y(e0VarA, m0Var);
        }
        if (e0VarA == null) {
            return null;
        }
        return new androidx.camera.core.impl.m0(androidx.camera.core.impl.a1.b(((f0) k(e0VarA)).b));
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.v1 k(androidx.camera.core.impl.e0 e0Var) {
        return new f0(androidx.camera.core.impl.v0.m(e0Var), 0);
    }

    @Override // androidx.camera.core.t1
    public final void r() {
        this.o.s = true;
    }

    @Override // androidx.camera.core.t1
    public final w1 t(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.v1 v1Var) {
        Size defaultTargetResolution;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarH;
        Boolean bool = (Boolean) ((androidx.camera.core.impl.m0) this.f1925f).i(androidx.camera.core.impl.m0.f1498f, null);
        boolean zA = uVar.d().a(OnePixelShiftQuirk.class);
        k0 k0Var = this.o;
        if (bool != null) {
            zA = bool.booleanValue();
        }
        k0Var.f1710f = zA;
        synchronized (this.p) {
            try {
                d0 d0Var = this.q;
                defaultTargetResolution = d0Var != null ? d0Var.getDefaultTargetResolution() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (defaultTargetResolution == null) {
            return v1Var.b();
        }
        androidx.camera.core.impl.v0 v0VarA = v1Var.a();
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.p0.l0;
        Object objE = 0;
        v0VarA.getClass();
        try {
            objE = v0VarA.e(cVar);
        } catch (IllegalArgumentException unused) {
        }
        if (uVar.i(((Integer) objE).intValue()) % 180 == 90) {
            defaultTargetResolution = new Size(defaultTargetResolution.getHeight(), defaultTargetResolution.getWidth());
        }
        w1 w1VarB = v1Var.b();
        androidx.camera.core.impl.c cVar2 = androidx.camera.core.impl.p0.o0;
        if (!w1VarB.c(cVar2)) {
            v1Var.a().r(cVar2, defaultTargetResolution);
        }
        w1 w1VarB2 = v1Var.b();
        androidx.camera.core.impl.c cVar3 = androidx.camera.core.impl.p0.t0;
        if (w1VarB2.c(cVar3)) {
            androidx.camera.core.resolutionselector.b bVar = (androidx.camera.core.resolutionselector.b) this.f1924e.i(cVar3, null);
            if (bVar == null) {
                aVarH = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(3);
                aVarH.b = androidx.camera.core.resolutionselector.a.f1872a;
                aVarH.f73383c = null;
                aVarH.f73384d = null;
            } else {
                aVarH = in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.H(bVar);
            }
            if (bVar == null || bVar.b == null) {
                aVarH.f73383c = new androidx.camera.core.resolutionselector.c(defaultTargetResolution, 1);
            }
            if (bVar == null) {
                aVarH.f73384d = new b0(defaultTargetResolution, 1);
            }
            v1Var.a().r(cVar3, new androidx.camera.core.resolutionselector.b((androidx.camera.core.resolutionselector.a) aVarH.b, (androidx.camera.core.resolutionselector.c) aVarH.f73383c, (b0) aVarH.f73384d));
        }
        return v1Var.b();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(g());
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.g w(androidx.camera.core.impl.e0 e0Var) {
        this.r.a(e0Var);
        Object[] objArr = {this.r.c()};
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
        androidx.camera.core.impl.m0 m0Var = (androidx.camera.core.impl.m0) this.f1925f;
        e();
        androidx.camera.core.impl.k1 k1VarD = D(m0Var, gVar);
        this.r = k1VarD;
        Object[] objArr = {k1VarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        return gVar;
    }

    @Override // androidx.camera.core.t1
    public final void y() {
        in.swiggy.android.nux.fragments.b.v();
        androidx.camera.core.impl.l1 l1Var = this.t;
        if (l1Var != null) {
            l1Var.b();
            this.t = null;
        }
        o1 o1Var = this.s;
        if (o1Var != null) {
            o1Var.a();
            this.s = null;
        }
        k0 k0Var = this.o;
        k0Var.s = false;
        k0Var.c();
    }

    @Override // androidx.camera.core.t1
    public final void z(Matrix matrix) {
        super.z(matrix);
        k0 k0Var = this.o;
        synchronized (k0Var.r) {
            k0Var.f1716l = matrix;
            k0Var.f1717m = new Matrix(k0Var.f1716l);
        }
    }
}

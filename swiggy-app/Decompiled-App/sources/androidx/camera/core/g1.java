package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 extends t1 {
    public static final e1 v = new e1();
    public static final androidx.camera.core.impl.utils.executor.d w = in.swiggy.android.dodineoutwidgets.di.a.C();
    public f1 o;
    public Executor p;
    public androidx.camera.core.impl.k1 q;
    public o1 r;
    public androidx.camera.core.processing.m s;
    public r1 t;
    public androidx.camera.core.impl.l1 u;

    @Override // androidx.camera.core.t1
    public final void A(Rect rect) {
        this.f1928i = rect;
        androidx.camera.core.impl.v vVarC = c();
        androidx.camera.core.processing.m mVar = this.s;
        if (vVarC == null || mVar == null) {
            return;
        }
        in.swiggy.android.nux.fragments.b.d0(new androidx.camera.core.processing.j(mVar, h(vVarC, l(vVarC)), ((Integer) ((androidx.camera.core.impl.p0) this.f1925f).i(androidx.camera.core.impl.p0.m0, -1)).intValue(), 0));
    }

    public final void D() {
        androidx.camera.core.impl.l1 l1Var = this.u;
        if (l1Var != null) {
            l1Var.b();
            this.u = null;
        }
        o1 o1Var = this.r;
        if (o1Var != null) {
            o1Var.a();
            this.r = null;
        }
        androidx.camera.core.processing.m mVar = this.s;
        if (mVar != null) {
            mVar.b();
            this.s = null;
        }
        this.t = null;
    }

    public final void E(f1 f1Var) {
        in.swiggy.android.nux.fragments.b.v();
        if (f1Var == null) {
            this.o = null;
            o();
            return;
        }
        this.o = f1Var;
        this.p = w;
        if (b() != null) {
            F((androidx.camera.core.impl.b1) this.f1925f, this.f1926g);
            p();
        }
        n();
    }

    public final void F(androidx.camera.core.impl.b1 b1Var, androidx.camera.core.impl.g gVar) {
        in.swiggy.android.nux.fragments.b.v();
        androidx.camera.core.impl.v vVarC = c();
        Objects.requireNonNull(vVarC);
        D();
        in.swiggy.android.feature.logout.a.o(this.s == null, null);
        Matrix matrix = this.f1929j;
        boolean zN = vVarC.n();
        Size size = gVar.f1452a;
        Rect rect = this.f1928i;
        if (rect == null) {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        int iH = h(vVarC, l(vVarC));
        androidx.camera.core.impl.p0 p0Var = (androidx.camera.core.impl.p0) this.f1925f;
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.p0.m0;
        androidx.camera.core.processing.m mVar = new androidx.camera.core.processing.m(1, 34, gVar, matrix, zN, rect, iH, ((Integer) p0Var.i(cVar, -1)).intValue(), vVarC.n() && l(vVarC));
        this.s = mVar;
        androidx.activity.o oVar = new androidx.activity.o(this, 5);
        in.swiggy.android.nux.fragments.b.v();
        mVar.a();
        mVar.f1812m.add(oVar);
        r1 r1VarC = this.s.c(vVarC, true);
        this.t = r1VarC;
        this.r = r1VarC.f1869k;
        if (this.o != null) {
            androidx.camera.core.impl.v vVarC2 = c();
            androidx.camera.core.processing.m mVar2 = this.s;
            if (vVarC2 != null && mVar2 != null) {
                in.swiggy.android.nux.fragments.b.d0(new androidx.camera.core.processing.j(mVar2, h(vVarC2, l(vVarC2)), ((Integer) ((androidx.camera.core.impl.p0) this.f1925f).i(cVar, -1)).intValue(), 0));
            }
            f1 f1Var = this.o;
            f1Var.getClass();
            r1 r1Var = this.t;
            r1Var.getClass();
            this.p.execute(new androidx.appcompat.app.q(4, f1Var, r1Var));
        }
        androidx.camera.core.impl.k1 k1VarD = androidx.camera.core.impl.k1.d(b1Var, gVar.f1452a);
        androidx.camera.camera2.internal.d1 d1Var = k1VarD.b;
        Range range = gVar.f1453c;
        d1Var.getClass();
        ((androidx.camera.core.impl.v0) d1Var.f1050e).r(androidx.camera.core.impl.c0.f1429k, range);
        int iS = b1Var.s();
        if (iS != 0) {
            d1Var.getClass();
            if (iS != 0) {
                ((androidx.camera.core.impl.v0) d1Var.f1050e).r(w1.G0, Integer.valueOf(iS));
            }
        }
        androidx.camera.core.impl.e0 e0Var = gVar.f1454d;
        if (e0Var != null) {
            d1Var.c(e0Var);
        }
        if (this.o != null) {
            k1VarD.b(this.r, gVar.b, ((Integer) ((androidx.camera.core.impl.p0) this.f1925f).i(androidx.camera.core.impl.p0.n0, -1)).intValue());
        }
        androidx.camera.core.impl.l1 l1Var = this.u;
        if (l1Var != null) {
            l1Var.b();
        }
        androidx.camera.core.impl.l1 l1Var2 = new androidx.camera.core.impl.l1(new c0(this, 2));
        this.u = l1Var2;
        k1VarD.f1488f = l1Var2;
        this.q = k1VarD;
        Object[] objArr = {k1VarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
    }

    @Override // androidx.camera.core.t1
    public final w1 f(boolean z, y1 y1Var) {
        v.getClass();
        androidx.camera.core.impl.b1 b1Var = e1.f1319a;
        androidx.camera.core.impl.e0 e0VarA = y1Var.a(b1Var.x(), 1);
        if (z) {
            e0VarA = androidx.camera.core.impl.e0.y(e0VarA, b1Var);
        }
        if (e0VarA == null) {
            return null;
        }
        return new androidx.camera.core.impl.b1(androidx.camera.core.impl.a1.b(((f0) k(e0VarA)).b));
    }

    @Override // androidx.camera.core.t1
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.v1 k(androidx.camera.core.impl.e0 e0Var) {
        return new f0(androidx.camera.core.impl.v0.m(e0Var), 1);
    }

    @Override // androidx.camera.core.t1
    public final w1 t(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.v1 v1Var) {
        v1Var.a().r(androidx.camera.core.impl.o0.i0, 34);
        return v1Var.b();
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.g w(androidx.camera.core.impl.e0 e0Var) {
        this.q.a(e0Var);
        Object[] objArr = {this.q.c()};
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
        F((androidx.camera.core.impl.b1) this.f1925f, gVar);
        return gVar;
    }

    @Override // androidx.camera.core.t1
    public final void y() {
        D();
    }
}

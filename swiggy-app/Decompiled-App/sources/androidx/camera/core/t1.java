package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w1 f1923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1 f1924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w1 f1925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.camera.core.impl.g f1926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w1 f1927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f1928i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.camera.core.impl.v f1930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.camera.core.impl.v f1931l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f1921a = new HashSet();
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UseCase$State f1922c = UseCase$State.INACTIVE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Matrix f1929j = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.camera.core.impl.o1 f1932m = androidx.camera.core.impl.o1.a();
    public androidx.camera.core.impl.o1 n = androidx.camera.core.impl.o1.a();

    public t1(w1 w1Var) {
        this.f1924e = w1Var;
        this.f1925f = w1Var;
    }

    public void A(Rect rect) {
        this.f1928i = rect;
    }

    public final void B(androidx.camera.core.impl.v vVar) {
        y();
        synchronized (this.b) {
            try {
                androidx.camera.core.impl.v vVar2 = this.f1930k;
                if (vVar == vVar2) {
                    this.f1921a.remove(vVar2);
                    this.f1930k = null;
                }
                androidx.camera.core.impl.v vVar3 = this.f1931l;
                if (vVar == vVar3) {
                    this.f1921a.remove(vVar3);
                    this.f1931l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1926g = null;
        this.f1928i = null;
        this.f1925f = this.f1924e;
        this.f1923d = null;
        this.f1927h = null;
    }

    public final void C(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.f1932m = (androidx.camera.core.impl.o1) list.get(0);
        if (list.size() > 1) {
            this.n = (androidx.camera.core.impl.o1) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (androidx.camera.core.impl.h0 h0Var : ((androidx.camera.core.impl.o1) it.next()).b()) {
                if (h0Var.f1470j == null) {
                    h0Var.f1470j = getClass();
                }
            }
        }
    }

    public final void a(androidx.camera.core.impl.v vVar, androidx.camera.core.impl.v vVar2, w1 w1Var, w1 w1Var2) {
        synchronized (this.b) {
            this.f1930k = vVar;
            this.f1931l = vVar2;
            this.f1921a.add(vVar);
            if (vVar2 != null) {
                this.f1921a.add(vVar2);
            }
        }
        this.f1923d = w1Var;
        this.f1927h = w1Var2;
        this.f1925f = m(vVar.h(), this.f1923d, this.f1927h);
        r();
    }

    public final Size b() {
        androidx.camera.core.impl.g gVar = this.f1926g;
        if (gVar != null) {
            return gVar.f1452a;
        }
        return null;
    }

    public final androidx.camera.core.impl.v c() {
        androidx.camera.core.impl.v vVar;
        synchronized (this.b) {
            vVar = this.f1930k;
        }
        return vVar;
    }

    public final androidx.camera.core.impl.t d() {
        synchronized (this.b) {
            try {
                androidx.camera.core.impl.v vVar = this.f1930k;
                if (vVar == null) {
                    return androidx.camera.core.impl.t.f1535a;
                }
                return vVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        androidx.camera.core.impl.v vVarC = c();
        in.swiggy.android.feature.logout.a.n(vVarC, "No camera attached to use case: " + this);
        return vVarC.h().b();
    }

    public abstract w1 f(boolean z, y1 y1Var);

    public final String g() {
        String str = (String) this.f1925f.i(androidx.camera.core.internal.l.J0, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int h(androidx.camera.core.impl.v vVar, boolean z) {
        int i2 = vVar.h().i(((androidx.camera.core.impl.p0) this.f1925f).o());
        return (vVar.n() || !z) ? i2 : androidx.camera.core.impl.utils.q.g(-i2);
    }

    public final androidx.camera.core.impl.v i() {
        androidx.camera.core.impl.v vVar;
        synchronized (this.b) {
            vVar = this.f1931l;
        }
        return vVar;
    }

    public Set j() {
        return Collections.EMPTY_SET;
    }

    public abstract androidx.camera.core.impl.v1 k(androidx.camera.core.impl.e0 e0Var);

    public final boolean l(androidx.camera.core.impl.v vVar) {
        int iIntValue = ((Integer) ((androidx.camera.core.impl.p0) this.f1925f).i(androidx.camera.core.impl.p0.n0, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return vVar.h().c() == 0;
        }
        kotlinx.io.a.d(androidx.camera.camera2.internal.l.i(iIntValue, "Unknown mirrorMode: "));
        return false;
    }

    public final w1 m(androidx.camera.core.impl.u uVar, w1 w1Var, w1 w1Var2) {
        androidx.camera.core.impl.v0 v0VarJ;
        if (w1Var2 != null) {
            v0VarJ = androidx.camera.core.impl.v0.m(w1Var2);
            v0VarJ.f1421a.remove(androidx.camera.core.internal.l.J0);
        } else {
            v0VarJ = androidx.camera.core.impl.v0.j();
        }
        TreeMap treeMap = v0VarJ.f1421a;
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.p0.k0;
        w1 w1Var3 = this.f1924e;
        if (w1Var3.c(cVar) || w1Var3.c(androidx.camera.core.impl.p0.o0)) {
            androidx.camera.core.impl.c cVar2 = androidx.camera.core.impl.p0.t0;
            if (treeMap.containsKey(cVar2)) {
                treeMap.remove(cVar2);
            }
        }
        androidx.camera.core.impl.c cVar3 = androidx.camera.core.impl.p0.t0;
        if (w1Var3.c(cVar3)) {
            androidx.camera.core.impl.c cVar4 = androidx.camera.core.impl.p0.r0;
            if (treeMap.containsKey(cVar4) && ((androidx.camera.core.resolutionselector.b) w1Var3.e(cVar3)).b != null) {
                treeMap.remove(cVar4);
            }
        }
        Iterator it = w1Var3.a().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.e0.w(v0VarJ, v0VarJ, w1Var3, (androidx.camera.core.impl.c) it.next());
        }
        if (w1Var != null) {
            for (androidx.camera.core.impl.c cVar5 : w1Var.a()) {
                if (!cVar5.f1425a.equals(androidx.camera.core.internal.l.J0.f1425a)) {
                    androidx.camera.core.impl.e0.w(v0VarJ, v0VarJ, w1Var, cVar5);
                }
            }
        }
        if (treeMap.containsKey(androidx.camera.core.impl.p0.o0)) {
            androidx.camera.core.impl.c cVar6 = androidx.camera.core.impl.p0.k0;
            if (treeMap.containsKey(cVar6)) {
                treeMap.remove(cVar6);
            }
        }
        androidx.camera.core.impl.c cVar7 = androidx.camera.core.impl.p0.t0;
        if (treeMap.containsKey(cVar7)) {
            ((androidx.camera.core.resolutionselector.b) v0VarJ.e(cVar7)).getClass();
        }
        return t(uVar, k(v0VarJ));
    }

    public final void n() {
        this.f1922c = UseCase$State.ACTIVE;
        q();
    }

    public final void o() {
        this.f1922c = UseCase$State.INACTIVE;
        q();
    }

    public final void p() {
        Iterator it = this.f1921a.iterator();
        while (it.hasNext()) {
            ((s1) it.next()).j(this);
        }
    }

    public final void q() {
        int iOrdinal = this.f1922c.ordinal();
        HashSet hashSet = this.f1921a;
        if (iOrdinal == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((s1) it.next()).c(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((s1) it2.next()).p(this);
            }
        }
    }

    public void r() {
    }

    public void s() {
    }

    public abstract w1 t(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.v1 v1Var);

    public void u() {
    }

    public void v() {
    }

    public abstract androidx.camera.core.impl.g w(androidx.camera.core.impl.e0 e0Var);

    public abstract androidx.camera.core.impl.g x(androidx.camera.core.impl.g gVar, androidx.camera.core.impl.g gVar2);

    public abstract void y();

    public void z(Matrix matrix) {
        this.f1929j = new Matrix(matrix);
    }
}

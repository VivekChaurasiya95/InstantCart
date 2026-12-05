package androidx.compose.foundation.text;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5016a = androidx.compose.runtime.t.p(null);
    public androidx.compose.ui.text.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SnapshotStateList f5017c;

    public p2(androidx.compose.ui.text.h hVar) {
        androidx.compose.foundation.lazy.grid.o oVar = new androidx.compose.foundation.lazy.grid.o(17);
        hVar.getClass();
        androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d(hVar);
        ArrayList arrayList = dVar.f8394c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) oVar.invoke(((androidx.compose.ui.text.c) arrayList.get(i2)).a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) list.get(i3);
                Object obj = fVar.f8400a;
                arrayList3.add(new androidx.compose.ui.text.c(fVar.f8402d, fVar.b, fVar.f8401c, obj));
            }
            kotlin.collections.f0.u(arrayList3, arrayList2);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.b = dVar.j();
        this.f5017c = new SnapshotStateList();
    }

    public static androidx.compose.ui.text.f c(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.x0 x0Var) {
        androidx.compose.ui.text.x xVar = x0Var.b;
        int iC = xVar.c(xVar.f8697f - 1, false);
        if (fVar.b < iC) {
            return androidx.compose.ui.text.f.a(fVar, null, Math.min(fVar.f8401c, iC), 11);
        }
        return null;
    }

    public final void a(androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1154651354);
        char c2 = 2;
        int i4 = (i0Var.i(this) ? 4 : 2) | i2;
        boolean z2 = false;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.platform.p0 p0Var = (androidx.compose.ui.platform.p0) i0Var.k(androidx.compose.ui.platform.i1.s);
            androidx.compose.ui.text.h hVar = this.b;
            List listA = hVar.a(hVar.b.length());
            int size = listA.size();
            int i5 = 0;
            while (i5 < size) {
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) listA.get(i5);
                int i6 = fVar.b;
                Object obj = fVar.f8400a;
                if (i6 != fVar.f8401c) {
                    i0Var.j0(725478935);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(androidx.compose.ui.n.b, new androidx.activity.compose.i(19, this, fVar));
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new androidx.compose.foundation.lazy.grid.o(18);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarH, z2, (Function1) objU2);
                    int i7 = 8;
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.t.d(qVarB.then(new r2(new androidx.camera.camera2.interop.d(i7, this, fVar))), lVar);
                    androidx.compose.ui.input.pointer.n.f7551a.getClass();
                    androidx.compose.ui.q qVarD0 = com.google.android.play.core.appupdate.b.D0(qVarD, androidx.compose.ui.input.pointer.p.f7553c);
                    boolean zI = i0Var.i(this) | i0Var.g(fVar) | i0Var.i(p0Var);
                    Object objU3 = i0Var.U();
                    if (zI || objU3 == w0Var) {
                        objU3 = new androidx.activity.compose.g(i7, this, fVar, p0Var);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.l(qVarD0, lVar, (Function0) objU3), i0Var, 0);
                    androidx.compose.ui.text.v vVar = (androidx.compose.ui.text.v) obj;
                    androidx.compose.ui.text.y0 y0VarB = vVar.b();
                    if (y0VarB == null || (y0VarB.f8706a == null && y0VarB.b == null && y0VarB.f8707c == null && y0VarB.f8708d == null)) {
                        z = false;
                        i0Var.j0(728331710);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(726303039);
                        Object objU4 = i0Var.U();
                        if (objU4 == w0Var) {
                            objU4 = new k1(lVar);
                            i0Var.t0(objU4);
                        }
                        k1 k1Var = (k1) objU4;
                        Unit unit = Unit.f87273a;
                        Object objU5 = i0Var.U();
                        if (objU5 == w0Var) {
                            objU5 = new TextLinkScope$LinksComposables$1$3$1(k1Var, null);
                            i0Var.t0(objU5);
                        }
                        androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU5);
                        androidx.compose.runtime.g1 g1Var = k1Var.b;
                        androidx.compose.runtime.g1 g1Var2 = k1Var.b;
                        Boolean boolValueOf = Boolean.valueOf((((androidx.compose.runtime.s2) g1Var).i() & 2) != 0);
                        Boolean boolValueOf2 = Boolean.valueOf((((androidx.compose.runtime.s2) g1Var2).i() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((((androidx.compose.runtime.s2) g1Var2).i() & 4) != 0);
                        androidx.compose.ui.text.y0 y0VarB2 = vVar.b();
                        androidx.compose.ui.text.s0 s0Var = y0VarB2 != null ? y0VarB2.f8706a : null;
                        androidx.compose.ui.text.y0 y0VarB3 = vVar.b();
                        androidx.compose.ui.text.s0 s0Var2 = y0VarB3 != null ? y0VarB3.b : null;
                        androidx.compose.ui.text.y0 y0VarB4 = vVar.b();
                        androidx.compose.ui.text.s0 s0Var3 = y0VarB4 != null ? y0VarB4.f8707c : null;
                        androidx.compose.ui.text.y0 y0VarB5 = vVar.b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, s0Var, s0Var2, s0Var3, y0VarB5 != null ? y0VarB5.f8708d : null};
                        boolean zI2 = i0Var.i(this) | i0Var.g(fVar);
                        Object objU6 = i0Var.U();
                        if (zI2 || objU6 == w0Var) {
                            objU6 = new androidx.activity.compose.i(this, fVar, k1Var);
                            i0Var.t0(objU6);
                        }
                        b(objArr, (Function1) objU6, i0Var, (i4 << 6) & 896);
                        z = false;
                        i0Var.s(false);
                    }
                    i0Var.s(z);
                } else {
                    z = z2;
                    i0Var.j0(728345598);
                    i0Var.s(z);
                }
                i5++;
                z2 = z;
                c2 = c2;
            }
            i3 = 4;
        } else {
            i3 = 4;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.g0(this, i2, i3);
        }
    }

    public final void b(Object[] objArr, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2083052099);
        int i3 = (i2 & 48) == 0 ? (i0Var.i(function1) ? 32 : 16) | i2 : i2;
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(this) ? 256 : 128;
        }
        i0Var.g0(-358306546, Integer.valueOf(objArr.length));
        int i4 = i3 | (i0Var.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i4 |= i0Var.i(obj) ? 4 : 0;
        }
        i0Var.s(false);
        if ((i4 & 14) == 0) {
            i4 |= 2;
        }
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            com.airbnb.lottie.animation.content.c cVar = new com.airbnb.lottie.animation.content.c(2);
            ArrayList arrayList = cVar.b;
            cVar.b(function1);
            cVar.d(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zI = i0Var.i(this) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new p(this, function1, i5);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.f(array, (Function1) objU, i0Var);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(this, objArr, function1, i2, 5);
        }
    }
}

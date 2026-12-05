package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.n1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.core.x1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends o {
    @Override // androidx.compose.animation.graphics.vector.o
    public final y2 a(q1 q1Var, String str, int i2, androidx.compose.runtime.m mVar, int i3) {
        Object objH;
        i0 i0Var = (i0) mVar;
        i0Var.j0(-2133734837);
        n nVar = new n(this, i2);
        int i4 = (i3 & 14) | ((i3 << 3) & 896);
        h1 h1Var = q1Var.f2632d;
        v1 v1Var = q1Var.f2630a;
        boolean zBooleanValue = ((Boolean) ((w2) h1Var).getValue()).booleanValue();
        i0Var.j0(1880460593);
        ArrayList arrayList = this.f2771a;
        long j2 = zBooleanValue ? ((androidx.compose.ui.graphics.a0) ((k) CollectionsKt.c0(((s) ((y) CollectionsKt.c0(arrayList)).f2792e).b)).b).f7017a : ((androidx.compose.ui.graphics.a0) ((k) CollectionsKt.U(((s) ((y) CollectionsKt.U(arrayList)).f2792e).b)).b).f7017a;
        i0Var.s(false);
        androidx.compose.ui.graphics.colorspace.b bVarG = androidx.compose.ui.graphics.a0.g(j2);
        boolean zG = i0Var.g(bVarG);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG || objU == w0Var) {
            int i5 = androidx.compose.ui.graphics.a0.f7016l;
            objU = (x1) androidx.compose.animation.u.a().invoke(bVarG);
            i0Var.t0(objU);
        }
        x1 x1Var = (x1) objU;
        int i6 = ((i4 << 3) & 7168) | (i4 & 14);
        if (q1Var.g()) {
            i0Var.j0(1666827533);
            i0Var.s(false);
            objH = v1Var.h();
        } else {
            i0Var.j0(1666573488);
            boolean z = (((i6 & 14) ^ 6) > 4 && i0Var.g(q1Var)) || (i6 & 6) == 4;
            objH = i0Var.U();
            if (z || objH == w0Var) {
                androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                Function1 function1E = fVarD != null ? fVarD.e() : null;
                androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                try {
                    Object objH2 = v1Var.h();
                    androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                    i0Var.t0(objH2);
                    objH = objH2;
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                    throw th;
                }
            }
            i0Var.s(false);
        }
        boolean zBooleanValue2 = ((Boolean) objH).booleanValue();
        i0Var.j0(1880460593);
        long j3 = zBooleanValue2 ? ((androidx.compose.ui.graphics.a0) ((k) CollectionsKt.c0(((s) ((y) CollectionsKt.c0(arrayList)).f2792e).b)).b).f7017a : ((androidx.compose.ui.graphics.a0) ((k) CollectionsKt.U(((s) ((y) CollectionsKt.U(arrayList)).f2792e).b)).b).f7017a;
        i0Var.s(false);
        androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(j3);
        int i7 = i6 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && i0Var.g(q1Var)) || (i6 & 6) == 4;
        Object objU2 = i0Var.U();
        if (z2 || objU2 == w0Var) {
            objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1Var, 2));
            i0Var.t0(objU2);
        }
        boolean zBooleanValue3 = ((Boolean) ((y2) objU2).getValue()).booleanValue();
        i0Var.j0(1880460593);
        long j4 = zBooleanValue3 ? ((androidx.compose.ui.graphics.a0) ((k) CollectionsKt.c0(((s) ((y) CollectionsKt.c0(arrayList)).f2792e).b)).b).f7017a : ((androidx.compose.ui.graphics.a0) ((k) CollectionsKt.U(((s) ((y) CollectionsKt.U(arrayList)).f2792e).b)).b).f7017a;
        i0Var.s(false);
        androidx.compose.ui.graphics.a0 a0Var2 = new androidx.compose.ui.graphics.a0(j4);
        boolean z3 = (i8 > 4 && i0Var.g(q1Var)) || (i6 & 6) == 4;
        Object objU3 = i0Var.U();
        if (z3 || objU3 == w0Var) {
            objU3 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1Var, 3));
            i0Var.t0(objU3);
        }
        n1 n1VarG = u1.g(q1Var, a0Var, a0Var2, (b0) nVar.invoke(((y2) objU3).getValue(), i0Var, 0), x1Var, i0Var, i7 | ((i6 << 6) & 458752));
        i0Var.s(false);
        return n1VarG;
    }
}

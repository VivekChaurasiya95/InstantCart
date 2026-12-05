package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.n1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.core.x1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends o {
    @Override // androidx.compose.animation.graphics.vector.o
    public final y2 a(q1 q1Var, String str, int i2, androidx.compose.runtime.m mVar, int i3) {
        Object objH;
        i0 i0Var = (i0) mVar;
        i0Var.j0(2006928772);
        n nVar = new n(this, i2);
        int i4 = (i3 & 14) | ((i3 << 3) & 896);
        x1 x1Var = androidx.compose.animation.core.c.f2488i;
        int i5 = ((i4 << 3) & 7168) | (i4 & 14);
        boolean zG = q1Var.g();
        v1 v1Var = q1Var.f2630a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        boolean z = true;
        if (zG) {
            i0Var.j0(1666827533);
            i0Var.s(false);
            objH = v1Var.h();
        } else {
            i0Var.j0(1666573488);
            boolean z2 = (((i5 & 14) ^ 6) > 4 && i0Var.g(q1Var)) || (i5 & 6) == 4;
            objH = i0Var.U();
            if (z2 || objH == w0Var) {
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
        boolean zBooleanValue = ((Boolean) objH).booleanValue();
        i0Var.j0(-1743438372);
        ArrayList arrayList = this.f2771a;
        float fFloatValue = zBooleanValue ? ((Number) ((k) CollectionsKt.c0(((t) ((y) CollectionsKt.c0(arrayList)).f2792e).b)).b).floatValue() : ((Number) ((k) CollectionsKt.U(((t) ((y) CollectionsKt.U(arrayList)).f2792e).b)).b).floatValue();
        i0Var.s(false);
        Float fValueOf = Float.valueOf(fFloatValue);
        int i6 = i5 & 14;
        int i7 = i6 ^ 6;
        boolean z3 = (i7 > 4 && i0Var.g(q1Var)) || (i5 & 6) == 4;
        Object objU = i0Var.U();
        if (z3 || objU == w0Var) {
            objU = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1Var, 4));
            i0Var.t0(objU);
        }
        boolean zBooleanValue2 = ((Boolean) ((y2) objU).getValue()).booleanValue();
        i0Var.j0(-1743438372);
        float fFloatValue2 = zBooleanValue2 ? ((Number) ((k) CollectionsKt.c0(((t) ((y) CollectionsKt.c0(arrayList)).f2792e).b)).b).floatValue() : ((Number) ((k) CollectionsKt.U(((t) ((y) CollectionsKt.U(arrayList)).f2792e).b)).b).floatValue();
        i0Var.s(false);
        Float fValueOf2 = Float.valueOf(fFloatValue2);
        if ((i7 <= 4 || !i0Var.g(q1Var)) && (i5 & 6) != 4) {
            z = false;
        }
        Object objU2 = i0Var.U();
        if (z || objU2 == w0Var) {
            objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1Var, 5));
            i0Var.t0(objU2);
        }
        n1 n1VarG = u1.g(q1Var, fValueOf, fValueOf2, (b0) nVar.invoke(((y2) objU2).getValue(), i0Var, 0), x1Var, i0Var, i6 | ((i5 << 6) & 458752));
        i0Var.s(false);
        return n1VarG;
    }
}

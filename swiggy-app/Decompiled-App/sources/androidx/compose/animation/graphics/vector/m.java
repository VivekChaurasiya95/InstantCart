package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.l1;
import androidx.compose.animation.core.n1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.core.x1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends o {
    @Override // androidx.compose.animation.graphics.vector.o
    public final y2 a(q1 q1Var, String str, int i2, androidx.compose.runtime.m mVar, int i3) {
        Object objH;
        i0 i0Var = (i0) mVar;
        i0Var.j0(119461169);
        int i4 = (i3 & 14) | ((i3 << 3) & 896);
        x1 x1Var = androidx.compose.animation.core.c.f2488i;
        int i5 = ((i4 << 3) & 7168) | (i4 & 14);
        boolean zG = q1Var.g();
        v1 v1Var = q1Var.f2630a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG) {
            i0Var.j0(1666827533);
            i0Var.s(false);
            objH = v1Var.h();
        } else {
            i0Var.j0(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && i0Var.g(q1Var)) || (i5 & 6) == 4;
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
        boolean zBooleanValue = ((Boolean) objH).booleanValue();
        i0Var.j0(-1210845840);
        float f2 = zBooleanValue ? i2 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        i0Var.s(false);
        Float fValueOf = Float.valueOf(f2);
        int i6 = i5 & 14;
        int i7 = i6 ^ 6;
        boolean z2 = (i7 > 4 && i0Var.g(q1Var)) || (i5 & 6) == 4;
        Object objU = i0Var.U();
        if (z2 || objU == w0Var) {
            objU = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1Var, 6));
            i0Var.t0(objU);
        }
        boolean zBooleanValue2 = ((Boolean) ((y2) objU).getValue()).booleanValue();
        i0Var.j0(-1210845840);
        float f3 = zBooleanValue2 ? i2 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        i0Var.s(false);
        Float fValueOf2 = Float.valueOf(f3);
        boolean z3 = (i7 > 4 && i0Var.g(q1Var)) || (i5 & 6) == 4;
        Object objU2 = i0Var.U();
        if (z3 || objU2 == w0Var) {
            objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1Var, 7));
            i0Var.t0(objU2);
        }
        l1 l1Var = (l1) ((y2) objU2).getValue();
        i0Var.j0(2115989621);
        b0 b0VarI = androidx.compose.animation.core.c.i(i2, 0, androidx.compose.animation.core.a0.f2464d, 2);
        if (!((Boolean) l1Var.a()).booleanValue()) {
            b0VarI = new w(b0VarI, i2);
        }
        i0Var.s(false);
        n1 n1VarG = u1.g(q1Var, fValueOf, fValueOf2, b0VarI, x1Var, i0Var, (458752 & (i5 << 6)) | i6);
        boolean zI = i0Var.i(this) | i0Var.g(n1VarG);
        Object objU3 = i0Var.U();
        if (zI || objU3 == w0Var) {
            objU3 = new androidx.activity.compose.g(1, this, n1VarG);
            i0Var.t0(objU3);
        }
        androidx.compose.runtime.a0 a0VarH = androidx.compose.runtime.t.h((Function0) objU3);
        i0Var.s(false);
        return a0VarH;
    }
}

package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f4682a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(androidx.compose.foundation.text.selection.l lVar, androidx.compose.ui.q qVar, long j2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1776202187);
        int i4 = (i0Var.g(lVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | 128;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                i3 = i4 & (-897);
                j2 = 9205357640488583168L;
            } else {
                i0Var.c0();
                i3 = i4 & (-897);
            }
            i0Var.t();
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.o1(lVar, 11);
                i0Var.t0(objU);
            }
            k.a.g(lVar, androidx.compose.ui.b.b, androidx.compose.runtime.internal.g.d(-1653527038, new a(j2, androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU)), i0Var), i0Var, i5 | 432);
        } else {
            i0Var.c0();
        }
        long j3 = j2;
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(lVar, qVar, j3, i2);
        }
    }

    public static final void b(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(694251107);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        }
        int i6 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.ui.draw.h.b(androidx.compose.foundation.layout.n2.p(qVar, f4682a, 25.0f), new c(((androidx.compose.foundation.text.selection.c1) i0Var.k(androidx.compose.foundation.text.selection.d1.f5144a)).f5135a, i6)));
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.p(i2, i3, 1, qVar);
        }
    }
}

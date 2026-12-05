package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i2 f3570a = new i2(k.f3586a, androidx.compose.ui.b.f6887j);

    public static final i2 a(g gVar, androidx.compose.ui.f fVar, androidx.compose.runtime.m mVar, int i2) {
        if (Intrinsics.e(gVar, k.f3586a) && Intrinsics.e(fVar, androidx.compose.ui.b.f6887j)) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(-1073830487);
            i0Var.s(false);
            return f3570a;
        }
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.j0(-1073779616);
        boolean z = true;
        boolean z2 = (((i2 & 14) ^ 6) > 4 && i0Var2.g(gVar)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !i0Var2.g(fVar)) && (i2 & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objU = i0Var2.U();
        if (z3 || objU == androidx.compose.runtime.l.f6605a) {
            objU = new i2(gVar, fVar);
            i0Var2.t0(objU);
        }
        i2 i2Var = (i2) objU;
        i0Var2.s(false);
        return i2Var;
    }
}

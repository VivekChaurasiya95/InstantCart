package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f3705a = new a0(k.f3587c, androidx.compose.ui.b.f6890m);

    public static final a0 a(j jVar, androidx.compose.ui.e eVar, androidx.compose.runtime.m mVar, int i2) {
        if (jVar.equals(k.f3587c) && eVar.equals(androidx.compose.ui.b.f6890m)) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(-1446604504);
            i0Var.s(false);
            return f3705a;
        }
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.j0(-1446550657);
        boolean z = true;
        boolean z2 = (((i2 & 14) ^ 6) > 4 && i0Var2.g(jVar)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !i0Var2.g(eVar)) && (i2 & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objU = i0Var2.U();
        if (z3 || objU == androidx.compose.runtime.l.f6605a) {
            objU = new a0(jVar, eVar);
            i0Var2.t0(objU);
        }
        a0 a0Var = (a0) objU;
        i0Var2.s(false);
        return a0Var;
    }
}

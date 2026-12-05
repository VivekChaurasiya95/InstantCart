package androidx.compose.foundation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.x f5319a = new androidx.compose.runtime.x(new androidx.activity.m0(9));

    public static final e a(androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(282942128);
        f fVar = (f) i0Var.k(f5319a);
        if (fVar == null) {
            i0Var.s(false);
            return null;
        }
        boolean zG = i0Var.g(fVar);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            e eVar = new e(fVar.f3032a, fVar.b, fVar.f3033c, fVar.f3034d);
            i0Var.t0(eVar);
            objU = eVar;
        }
        e eVar2 = (e) objU;
        i0Var.s(false);
        return eVar2;
    }
}

package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f3361a;

    public i1(j1 j1Var) {
        this.f3361a = j1Var;
    }

    public final long a(int i2, long j2) {
        j1 j1Var = this.f3361a;
        j1Var.f3382j = i2;
        androidx.compose.foundation.e eVar = j1Var.b;
        return (eVar == null || !(j1Var.f3374a.d() || j1Var.f3374a.b())) ? j1Var.c(j1Var.f3383k, j2, i2) : eVar.c(j2, j1Var.f3382j, j1Var.f3385m);
    }
}

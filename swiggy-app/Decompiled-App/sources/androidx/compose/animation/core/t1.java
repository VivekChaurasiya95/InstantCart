package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2672a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ t1(q1 q1Var, int i2) {
        this.f2672a = i2;
        this.b = q1Var;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f2672a;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                q1Var.i();
                q1Var.f2630a.s();
                break;
            default:
                q1Var.i();
                q1Var.f2630a.s();
                break;
        }
    }
}

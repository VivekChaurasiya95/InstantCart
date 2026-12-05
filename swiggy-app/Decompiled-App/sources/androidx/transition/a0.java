package androidx.transition;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12076a = 1;
    public v b;

    public a0(v vVar) {
        this.b = vVar;
    }

    @Override // androidx.transition.w, androidx.transition.t
    public void e(v vVar) {
        switch (this.f12076a) {
            case 1:
                b0 b0Var = (b0) this.b;
                if (!b0Var.F) {
                    b0Var.H();
                    b0Var.F = true;
                }
                break;
        }
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        switch (this.f12076a) {
            case 0:
                this.b.A();
                vVar.x(this);
                break;
            default:
                b0 b0Var = (b0) this.b;
                int i2 = b0Var.E - 1;
                b0Var.E = i2;
                if (i2 == 0) {
                    b0Var.F = false;
                    b0Var.m();
                }
                vVar.x(this);
                break;
        }
    }

    public /* synthetic */ a0() {
    }
}

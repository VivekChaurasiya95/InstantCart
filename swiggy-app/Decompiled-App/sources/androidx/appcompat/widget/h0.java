package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends u1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n0 f706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p0 f707k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(p0 p0Var, p0 p0Var2, n0 n0Var) {
        super(p0Var2);
        this.f707k = p0Var;
        this.f706j = n0Var;
    }

    @Override // androidx.appcompat.widget.u1
    public final androidx.appcompat.view.menu.d0 b() {
        return this.f706j;
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean c() {
        p0 p0Var = this.f707k;
        if (p0Var.getInternalPopup().a()) {
            return true;
        }
        p0Var.f774f.j(p0Var.getTextDirection(), p0Var.getTextAlignment());
        return true;
    }
}

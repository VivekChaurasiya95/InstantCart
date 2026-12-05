package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f10753a;
    public final /* synthetic */ DialogFragment b;

    public o(DialogFragment dialogFragment, g0 g0Var) {
        this.b = dialogFragment;
        this.f10753a = g0Var;
    }

    @Override // androidx.fragment.app.g0
    public final View b(int i2) {
        g0 g0Var = this.f10753a;
        return g0Var.c() ? g0Var.b(i2) : this.b.onFindViewById(i2);
    }

    @Override // androidx.fragment.app.g0
    public final boolean c() {
        return this.f10753a.c() || this.b.onHasView();
    }
}

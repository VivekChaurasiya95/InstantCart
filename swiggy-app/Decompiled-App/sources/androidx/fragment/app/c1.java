package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f10685a;
    public final l1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0 f10686c;

    public c1(Lifecycle lifecycle, l1 l1Var, u0 u0Var) {
        this.f10685a = lifecycle;
        this.b = l1Var;
        this.f10686c = u0Var;
    }

    public final boolean a(Lifecycle.State state) {
        return this.f10685a.getState().isAtLeast(state);
    }

    public final void b() {
        this.f10685a.removeObserver(this.f10686c);
    }

    @Override // androidx.fragment.app.l1
    public final void c(Bundle bundle, String str) {
        this.b.c(bundle, str);
    }
}

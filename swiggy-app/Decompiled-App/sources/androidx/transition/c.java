package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12077a = false;
    public final ViewGroup b;

    public c(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // androidx.transition.w, androidx.transition.t
    public final void a() {
        com.google.android.play.core.splitinstall.o.Q(this.b, false);
    }

    @Override // androidx.transition.w, androidx.transition.t
    public final void d() {
        com.google.android.play.core.splitinstall.o.Q(this.b, true);
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        if (!this.f12077a) {
            com.google.android.play.core.splitinstall.o.Q(this.b, false);
        }
        vVar.x(this);
    }

    @Override // androidx.transition.w, androidx.transition.t
    public final void g(v vVar) {
        com.google.android.play.core.splitinstall.o.Q(this.b, false);
        this.f12077a = true;
    }
}

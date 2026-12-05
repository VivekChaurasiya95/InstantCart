package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f10792a;

    public t(Fragment fragment) {
        this.f10792a = fragment;
    }

    @Override // androidx.fragment.app.g0
    public final View b(int i2) {
        Fragment fragment = this.f10792a;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i2);
        }
        defpackage.e.f(androidx.compose.ui.unit.a.l(fragment, "Fragment ", " does not have a view"));
        return null;
    }

    @Override // androidx.fragment.app.g0
    public final boolean c() {
        return this.f10792a.mView != null;
    }
}

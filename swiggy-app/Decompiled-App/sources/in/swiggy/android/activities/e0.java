package in.swiggy.android.activities;

import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements in.swiggy.android.commonsui.view.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f29839a;

    public e0(HomeActivity homeActivity) {
        this.f29839a = homeActivity;
    }

    @Override // in.swiggy.android.commonsui.view.q
    public final void r1() {
        LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.j) this.f29839a.t1().get()).c();
        if (lifecycleOwnerC instanceof in.swiggy.android.commonsui.view.q) {
            ((in.swiggy.android.commonsui.view.q) lifecycleOwnerC).r1();
        }
    }
}

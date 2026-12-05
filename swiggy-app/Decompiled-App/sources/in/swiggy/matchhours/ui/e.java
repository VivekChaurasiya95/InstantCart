package in.swiggy.matchhours.ui;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MatchHourFloatyView f85301a;

    public e(MatchHourFloatyView matchHourFloatyView) {
        this.f85301a = matchHourFloatyView;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onPause(lifecycleOwner);
        this.f85301a.f85157j = true;
    }
}

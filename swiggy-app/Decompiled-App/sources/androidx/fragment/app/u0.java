package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10795a;
    public final /* synthetic */ l1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f10796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f10797d;

    public u0(FragmentManager fragmentManager, String str, l1 l1Var, Lifecycle lifecycle) {
        this.f10797d = fragmentManager;
        this.f10795a = str;
        this.b = l1Var;
        this.f10796c = lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Bundle bundle;
        Lifecycle.Event event2 = Lifecycle.Event.ON_START;
        FragmentManager fragmentManager = this.f10797d;
        String str = this.f10795a;
        if (event == event2 && (bundle = (Bundle) fragmentManager.mResults.get(str)) != null) {
            this.b.c(bundle, str);
            fragmentManager.clearFragmentResult(str);
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f10796c.removeObserver(this);
            fragmentManager.mResultListeners.remove(str);
        }
    }
}

package in.swiggy.dls.im.componentkit.croutons.cart;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstamartCartCroutonV2 f83598a;

    public y(InstamartCartCroutonV2 instamartCartCroutonV2) {
        this.f83598a = instamartCartCroutonV2;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onPause(lifecycleOwner);
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.f83598a;
        instamartCartCroutonV2.I = false;
        u1 u1Var = instamartCartCroutonV2.D;
        if (u1Var != null) {
            u1Var.e(null);
        }
        instamartCartCroutonV2.D = kotlinx.coroutines.n.w(instamartCartCroutonV2.z, null, null, new InstamartCartCroutonV2$lifecycleObs$1$onPause$1(instamartCartCroutonV2, null), 3);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onResume(lifecycleOwner);
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.f83598a;
        instamartCartCroutonV2.I = true;
        u1 u1Var = instamartCartCroutonV2.D;
        if (u1Var != null) {
            u1Var.e(null);
        }
        instamartCartCroutonV2.D = null;
        InstamartCartCroutonV2.r(instamartCartCroutonV2);
    }
}

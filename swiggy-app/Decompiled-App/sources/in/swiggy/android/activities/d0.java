package in.swiggy.android.activities;

import android.view.ViewStub;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObservableBoolean f29836a;
    public final /* synthetic */ HomeActivity b;

    public d0(ObservableBoolean observableBoolean, HomeActivity homeActivity) {
        this.f29836a = observableBoolean;
        this.b = homeActivity;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        ViewStub viewStub;
        boolean z = this.f29836a.b;
        HomeActivity homeActivity = this.b;
        androidx.compose.runtime.internal.b bVar = homeActivity.w1().Q;
        bVar.getClass();
        if (z && !bVar.m() && (viewStub = (ViewStub) bVar.f6552a) != null) {
            viewStub.inflate();
        }
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get())).v();
        if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j) {
            in.swiggy.android.discovery.services.y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV)).B1();
            lifecycleOwnerV = yVarB1 != null ? yVarB1.c() : null;
        }
        in.swiggy.android.discovery.interfaces.d dVar = lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) lifecycleOwnerV : null;
        if (dVar != null) {
            FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) dVar;
            if (z) {
                in.swiggy.android.food.pathways.e eVar = foodDiscoveryFragment.Z1;
                if (eVar != null) {
                    eVar.d();
                }
                foodDiscoveryFragment.Z1 = null;
            }
            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).e6(z);
        }
        if (z) {
            homeActivity.A = true;
        } else if (homeActivity.A) {
            homeActivity.A = false;
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(homeActivity), null, null, new HomeActivity$initInflateListeners$16$1$1(homeActivity, null), 3);
        }
    }
}

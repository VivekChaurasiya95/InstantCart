package in.swiggy.android.discovery.fragment;

import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements in.swiggy.android.utils.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41924a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ l(BaseFragment baseFragment, int i2) {
        this.f41924a = i2;
        this.b = baseFragment;
    }

    @Override // in.swiggy.android.utils.g
    public final void a() {
        int i2 = this.f41924a;
        BaseFragment baseFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) baseFragment).u1();
                kVar.Y1 = true;
                kVar.M4().m();
                break;
            case 1:
                c0 c0Var = (c0) ((HomeDiscoveryFragment) baseFragment).u1();
                c0Var.o3 = true;
                c0Var.f4().d4();
                c0Var.s4().m();
                break;
            default:
                in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) baseFragment).u1();
                yVar.f4 = true;
                yVar.z4().d4();
                yVar.T4().m();
                break;
        }
    }

    @Override // in.swiggy.android.utils.g
    public final void b() {
        int i2 = this.f41924a;
        BaseFragment baseFragment = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) baseFragment).u1()).M4().o();
                break;
            case 1:
                ((c0) ((HomeDiscoveryFragment) baseFragment).u1()).s4().o();
                break;
            default:
                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) baseFragment).u1()).T4().o();
                break;
        }
    }
}

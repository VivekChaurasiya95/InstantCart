package in.swiggy.android.food.fragment;

import in.swiggy.android.commonapp_kit.feature.header.h;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.food.utils.k;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50826a;
    public final /* synthetic */ FoodDiscoveryFragment b;

    public /* synthetic */ c(FoodDiscoveryFragment foodDiscoveryFragment, int i2) {
        this.f50826a = i2;
        this.b = foodDiscoveryFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50826a;
        FoodDiscoveryFragment foodDiscoveryFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = FoodDiscoveryFragment.m2;
                Object obj = ((y) foodDiscoveryFragment.u1()).J.b;
                if (obj instanceof h) {
                    return (h) obj;
                }
                return null;
            case 1:
                int i4 = FoodDiscoveryFragment.m2;
                return new k((y) foodDiscoveryFragment.u1());
            default:
                int i5 = FoodDiscoveryFragment.m2;
                return Boolean.valueOf(((y) foodDiscoveryFragment.u1()).u5().o.b);
        }
    }
}

package in.swiggy.android.food.fragment;

import in.swiggy.android.food.pageviewmodels.y;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50825a;
    public final /* synthetic */ FoodDiscoveryFragment b;

    public /* synthetic */ b(FoodDiscoveryFragment foodDiscoveryFragment, int i2) {
        this.f50825a = i2;
        this.b = foodDiscoveryFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f50825a;
        FoodDiscoveryFragment foodDiscoveryFragment = this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                Set set = (Set) obj2;
                int i3 = FoodDiscoveryFragment.m2;
                set.getClass();
                ((y) foodDiscoveryFragment.u1()).x3 = zBooleanValue;
                ((y) foodDiscoveryFragment.u1()).z3.f(zBooleanValue);
                ((y) foodDiscoveryFragment.u1()).z3.b();
                y yVar = (y) foodDiscoveryFragment.u1();
                yVar.getClass();
                yVar.A3 = set;
                break;
            default:
                long jLongValue = ((Long) obj2).longValue();
                int i4 = FoodDiscoveryFragment.m2;
                y yVar2 = (y) foodDiscoveryFragment.u1();
                String str = yVar2.Z;
                if (str != null) {
                    in.swiggy.android.blpathways.analytics.a aVar = yVar2.Y;
                    int i5 = yVar2.c0;
                    aVar.getClass();
                    Map mapG = p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar.b), new Pair("auto_dismissal", String.valueOf(zBooleanValue)), new Pair("time_to_dismiss", String.valueOf(jLongValue)));
                    in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f30520a;
                    if (aVar2 != null) {
                        aVar2.d(aVar2.s("food-page", "pathways_onboarding_click", "personalisation_pmm_tab_landing_dismissal", i5, str, mapG));
                    }
                    yVar2.Z = null;
                }
                break;
        }
        return Unit.f87273a;
    }
}

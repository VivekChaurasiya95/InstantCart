package in.swiggy.android.discovery.fragment;

import android.view.LayoutInflater;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41909a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ b(BaseFragment baseFragment, int i2) {
        this.f41909a = i2;
        this.b = baseFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.discovery.interfaces.h hVar;
        int i2 = this.f41909a;
        BaseFragment baseFragment = this.b;
        switch (i2) {
            case 0:
                int[] iArr = (int[]) obj;
                InitialSplashPage initialSplashPage = (InitialSplashPage) obj2;
                int i3 = DiscoveryFragment.v2;
                iArr.getClass();
                initialSplashPage.getClass();
                LayoutInflater.Factory activity = ((DiscoveryFragment) baseFragment).getActivity();
                hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
                if (hVar != null) {
                    ((HomeActivity) hVar).G1(iArr, initialSplashPage);
                }
                break;
            case 1:
                DiscoveryFragment discoveryFragment = (DiscoveryFragment) baseFragment;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Set set = (Set) obj2;
                int i4 = DiscoveryFragment.v2;
                set.getClass();
                ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t4().n2 = zBooleanValue;
                ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t4().p2.f(zBooleanValue);
                ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t4().p2.b();
                o0 o0VarT4 = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t4();
                o0VarT4.getClass();
                o0VarT4.m2 = set;
                break;
            case 2:
                int[] iArr2 = (int[]) obj;
                InitialSplashPage initialSplashPage2 = (InitialSplashPage) obj2;
                int i5 = DiscoveryFragment.v2;
                iArr2.getClass();
                initialSplashPage2.getClass();
                LayoutInflater.Factory activity2 = ((DiscoveryFragment) baseFragment).getActivity();
                hVar = activity2 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity2 : null;
                if (hVar != null) {
                    ((HomeActivity) hVar).G1(iArr2, initialSplashPage2);
                }
                break;
            default:
                HomeDiscoveryFragment homeDiscoveryFragment = (HomeDiscoveryFragment) baseFragment;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Set set2 = (Set) obj2;
                int i6 = HomeDiscoveryFragment.W1;
                set2.getClass();
                ((c0) homeDiscoveryFragment.u1()).D2 = zBooleanValue2;
                ((c0) homeDiscoveryFragment.u1()).F2.f(zBooleanValue2);
                ((c0) homeDiscoveryFragment.u1()).F2.b();
                c0 c0Var = (c0) homeDiscoveryFragment.u1();
                c0Var.getClass();
                c0Var.G2 = set2;
                break;
        }
        return Unit.f87273a;
    }
}

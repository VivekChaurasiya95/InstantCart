package in.swiggy.android.foodcart.viewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dish.dishviewmodels.v;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.services.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51260a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f51260a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iN;
        int i2 = this.f51260a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                iN = bVar.f4().n(g.dimen_50dp);
                break;
            case 1:
                iN = bVar.f4().n(g.dimen_50dp);
                break;
            case 2:
                k kVarF4 = bVar.f4();
                in.swiggy.android.commons.utils.a aVar = bVar.c0;
                if (aVar == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((d) aVar).a();
                appTypeA.getClass();
                return kVarF4.f(in.swiggy.android.foodcart.utils.a.f51259a[appTypeA.ordinal()] == 1 ? in.swiggy.android.foodcart_kit.b.toing_button_background_rounded_curved_radius : in.swiggy.android.foodcart_kit.b.light_orange_button_background_rounded_curved_radius);
            case 3:
                k kVarF5 = bVar.f4();
                in.swiggy.android.commons.utils.a aVar2 = bVar.c0;
                if (aVar2 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA2 = ((d) aVar2).a();
                appTypeA2.getClass();
                iN = kVarF5.a(in.swiggy.android.foodcart.utils.a.f51259a[appTypeA2.ordinal()] == 1 ? in.swiggy.android.dls.g.darkSpringGreen : f.dark_peach);
                break;
                break;
            case 4:
                in.swiggy.android.commons.utils.a aVar3 = bVar.c0;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA3 = ((d) aVar3).a();
                appTypeA3.getClass();
                return in.swiggy.android.foodcart.utils.a.f51259a[appTypeA3.ordinal()] == 1 ? TextColor.COLOR_PRIMARY : TextColor.COLOR_SWIGGY_ONE;
            case 5:
                d0 d0Var = new d0((v) bVar.p1.getF87262a());
                dagger.b bVar2 = bVar.c1;
                if (bVar2 != null) {
                    bVar2.injectMembers(d0Var);
                    return d0Var;
                }
                Intrinsics.l("dishViewModelV4DependenciesMemberInjector");
                throw null;
            case 6:
                v vVar = new v(bVar.E);
                dagger.b bVar3 = bVar.e1;
                if (bVar3 != null) {
                    bVar3.injectMembers(vVar);
                    return vVar;
                }
                Intrinsics.l("dishViewModelDependenciesMemberInjector");
                throw null;
            default:
                in.swiggy.android.foodcart.activityservices.impl.b bVar4 = bVar.F;
                if (bVar4 != null) {
                    IFeatureFlags iFeatureFlags = bVar.D;
                    iFeatureFlags.getClass();
                    bVar4.f51126g.a(((m) bVar4.f12629a).getF30397e(), iFeatureFlags);
                }
                return Unit.f87273a;
        }
        return Integer.valueOf(iN);
    }
}

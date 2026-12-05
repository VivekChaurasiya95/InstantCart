package in.swiggy.android.imOverlay.viewmodels;

import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.imOverlay.multivariant.viewmodel.m;
import in.swiggy.android.imOverlay.multivariant.viewmodel.o;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.viewmodelfactoryutils.error.j;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52712a;
    public final /* synthetic */ MiniMxnFragmentViewModel b;

    public /* synthetic */ b(MiniMxnFragmentViewModel miniMxnFragmentViewModel, int i2) {
        this.f52712a = i2;
        this.b = miniMxnFragmentViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object mVar;
        int i2 = this.f52712a;
        MiniMxnFragmentViewModel miniMxnFragmentViewModel = this.b;
        switch (i2) {
            case 0:
                MiniMxnFragmentViewModel miniMxnFragmentViewModel2 = this.b;
                in.swiggy.android.imOverlay.multivariant.viewmodel.e eVar = new in.swiggy.android.imOverlay.multivariant.viewmodel.e(new b(miniMxnFragmentViewModel2, 9), (HashMap) miniMxnFragmentViewModel2.L.getF87262a(), miniMxnFragmentViewModel2.U3(), miniMxnFragmentViewModel2.U3().f(), new MiniMxnFragmentViewModel$miniMxnCroutonViewModel$2$2(0, miniMxnFragmentViewModel2, MiniMxnFragmentViewModel.class, "dismissHalfCard", "dismissHalfCard()V", 0));
                dagger.a aVar = miniMxnFragmentViewModel2.n;
                if (aVar == null) {
                    Intrinsics.l("miniMxNCroutonViewModelMembersInjector");
                    throw null;
                }
                ((dagger.b) aVar.get()).injectMembers(eVar);
                eVar.init();
                return eVar;
            case 1:
                MiniMxnFragmentViewModel miniMxnFragmentViewModel3 = this.b;
                Lazy lazy = miniMxnFragmentViewModel3.M;
                Lazy lazy2 = miniMxnFragmentViewModel3.L;
                Lazy lazy3 = miniMxnFragmentViewModel3.K;
                if (miniMxnFragmentViewModel3.U3().f()) {
                    in.swiggy.android.imOverlay.multivariant.util.a aVarU3 = miniMxnFragmentViewModel3.U3();
                    ArrayList arrayList = (ArrayList) lazy3.getF87262a();
                    HashMap map = (HashMap) lazy2.getF87262a();
                    d0 viewModelScope = ViewModelKt.getViewModelScope(miniMxnFragmentViewModel3);
                    dagger.a aVar2 = miniMxnFragmentViewModel3.f52687j;
                    if (aVar2 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    Object obj = aVar2.get();
                    obj.getClass();
                    mVar = new o(aVarU3, arrayList, map, viewModelScope, (in.swiggy.android.analytics.newrelic.b) obj, miniMxnFragmentViewModel3.T3(), miniMxnFragmentViewModel3.t, miniMxnFragmentViewModel3.u, (j) lazy.getF87262a(), new MiniMxnFragmentViewModel$miniMxNPageUseCase$2$1(0, miniMxnFragmentViewModel3, MiniMxnFragmentViewModel.class, "dismissHalfCard", "dismissHalfCard()V", 0));
                    dagger.a aVar3 = miniMxnFragmentViewModel3.q;
                    if (aVar3 == null) {
                        Intrinsics.l("multivariantMiniMxNUseV2CaseMembersInjector");
                        throw null;
                    }
                    ((dagger.b) aVar3.get()).injectMembers(mVar);
                } else {
                    if (!miniMxnFragmentViewModel3.U3().b().equals("variants")) {
                        in.swiggy.android.imOverlay.d dVar = new in.swiggy.android.imOverlay.d(miniMxnFragmentViewModel3.U3(), ViewModelKt.getViewModelScope(miniMxnFragmentViewModel3), new MiniMxnFragmentViewModel$miniMxNPageUseCase$2$4(0, miniMxnFragmentViewModel3, MiniMxnFragmentViewModel.class, "dismissHalfCard", "dismissHalfCard()V", 0));
                        dagger.a aVar4 = miniMxnFragmentViewModel3.p;
                        if (aVar4 != null) {
                            ((dagger.b) aVar4.get()).injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("miniMxNUseCaseMembersInjector");
                        throw null;
                    }
                    in.swiggy.android.imOverlay.multivariant.util.a aVarU4 = miniMxnFragmentViewModel3.U3();
                    ArrayList arrayList2 = (ArrayList) lazy3.getF87262a();
                    HashMap map2 = (HashMap) lazy2.getF87262a();
                    d0 viewModelScope2 = ViewModelKt.getViewModelScope(miniMxnFragmentViewModel3);
                    dagger.a aVar5 = miniMxnFragmentViewModel3.f52687j;
                    if (aVar5 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    Object obj2 = aVar5.get();
                    obj2.getClass();
                    mVar = new m(aVarU4, arrayList2, map2, viewModelScope2, (in.swiggy.android.analytics.newrelic.b) obj2, miniMxnFragmentViewModel3.T3(), (j) lazy.getF87262a());
                    dagger.a aVar6 = miniMxnFragmentViewModel3.o;
                    if (aVar6 == null) {
                        Intrinsics.l("multivariantMiniMxNUseCaseMembersInjector");
                        throw null;
                    }
                    ((dagger.b) aVar6.get()).injectMembers(mVar);
                }
                return mVar;
            case 2:
                return i.r(((y) miniMxnFragmentViewModel.R3().get()).A());
            case 3:
                dagger.a aVar7 = miniMxnFragmentViewModel.f52684g;
                if (aVar7 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                Object obj3 = aVar7.get();
                obj3.getClass();
                return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj3, 0, false, null, false, 31);
            case 4:
                return Boolean.valueOf(miniMxnFragmentViewModel.U3().b().equals("variants"));
            case 5:
                return miniMxnFragmentViewModel.U3().b().equals("steal_deal") ? TextStyleV2.HEADER2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD;
            case 6:
                return miniMxnFragmentViewModel.U3().b().equals("steal_deal") ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            case 7:
                Bundle bundle = miniMxnFragmentViewModel.f57508a;
                dagger.a aVar8 = miniMxnFragmentViewModel.f52690m;
                if (aVar8 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                Object obj4 = aVar8.get();
                obj4.getClass();
                return new in.swiggy.android.imOverlay.multivariant.util.a(bundle, (IFeatureFlags) obj4);
            case 8:
                dagger.a aVar9 = miniMxnFragmentViewModel.f52685h;
                if (aVar9 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj5 = aVar9.get();
                obj5.getClass();
                return in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) obj5, false, null, null, false, false, 511);
            case 9:
                return (ArrayList) miniMxnFragmentViewModel.K.getF87262a();
            case 10:
                miniMxnFragmentViewModel.S3().b();
                return Unit.f87273a;
            case 11:
                dagger.a aVar10 = miniMxnFragmentViewModel.f52688k;
                if (aVar10 == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj6 = aVar10.get();
                obj6.getClass();
                ((p) obj6).q(miniMxnFragmentViewModel.U3().d(), false);
                io.reactivex.disposables.a aVar11 = miniMxnFragmentViewModel.s;
                if (aVar11 != null) {
                    aVar11.dispose();
                }
                io.reactivex.disposables.a aVar12 = new io.reactivex.disposables.a();
                miniMxnFragmentViewModel.s = aVar12;
                dagger.a aVar13 = miniMxnFragmentViewModel.f52689l;
                if (aVar13 != null) {
                    aVar12.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar13.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a()).k(new a(0, new c(miniMxnFragmentViewModel, 1))));
                    return Unit.f87273a;
                }
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            case 12:
                dagger.a aVar14 = miniMxnFragmentViewModel.f52682e;
                if (aVar14 != null) {
                    return ((h1) aVar14.get()).a().o;
                }
                Intrinsics.l("instamartWrapperUseCase");
                throw null;
            case 13:
                Bundle bundle2 = miniMxnFragmentViewModel.f57508a;
                Object obj7 = bundle2 != null ? bundle2.get("parentData") : null;
                if (obj7 instanceof ArrayList) {
                    return (ArrayList) obj7;
                }
                return null;
            case 14:
                Bundle bundle3 = miniMxnFragmentViewModel.f57508a;
                Object obj8 = bundle3 != null ? bundle3.get("parentWidgetData") : null;
                if (obj8 instanceof HashMap) {
                    return (HashMap) obj8;
                }
                return null;
            case 15:
                j jVar = new j(in.swiggy.android.commonsui.ui.h.ic_error_icon, "", null, new b(miniMxnFragmentViewModel, 10), new b(miniMxnFragmentViewModel, 11));
                dagger.a aVar15 = miniMxnFragmentViewModel.r;
                if (aVar15 != null) {
                    ((dagger.b) aVar15.get()).injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("imErrorViewModelFactoryMembersInjector");
                throw null;
            case 16:
                return i.r(((y) miniMxnFragmentViewModel.R3().get()).t());
            case 17:
                return i.r(((y) miniMxnFragmentViewModel.R3().get()).O());
            default:
                dagger.a aVar16 = miniMxnFragmentViewModel.f52686i;
                if (aVar16 != null) {
                    return ((j0) aVar16.get()).b();
                }
                Intrinsics.l("searchViewProvider");
                throw null;
        }
    }
}

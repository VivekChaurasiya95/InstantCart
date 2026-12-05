package in.swiggy.android.feature.search;

import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.instamart_tooltip_kit.e1;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50458a;
    public final /* synthetic */ v b;

    public /* synthetic */ n(v vVar, int i2) {
        this.f50458a = i2;
        this.b = vVar;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String string;
        Object[] objArr;
        int i2 = this.f50458a;
        int i3 = 2;
        String str2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        Integer numValueOf = null;
        boolean z = true;
        z = true;
        boolean z2 = true;
        boolean z3 = false;
        int iQ4 = 0;
        v vVar = this.b;
        switch (i2) {
            case 0:
                v vVar2 = this.b;
                if (((Boolean) vVar2.I3.getF87262a()).booleanValue()) {
                    str = "DO-srp";
                } else if (((Boolean) vVar2.J3.getF87262a()).booleanValue()) {
                    str = "DO-Event-srp";
                } else if (vVar2.s5()) {
                    str = "store-menu-search-instamart";
                } else {
                    str = ((Boolean) vVar2.M3.getF87262a()).booleanValue() ? "gifting-explore" : "explore";
                }
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(vVar2);
                dagger.a aVar = vVar2.p2;
                if (aVar == null) {
                    Intrinsics.l("matchHourStatePollingUsecase");
                    throw null;
                }
                dagger.a aVar2 = vVar2.q2;
                if (aVar2 == null) {
                    Intrinsics.l("matchStateManagerFactory");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                in.swiggy.matchhours.state.c cVar = (in.swiggy.matchhours.state.c) obj;
                dagger.a aVar3 = vVar2.s2;
                if (aVar3 == null) {
                    Intrinsics.l("matchStateEventHandler");
                    throw null;
                }
                Object obj2 = vVar2.G4().get();
                obj2.getClass();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
                Object obj3 = vVar2.w4().get();
                obj3.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj3;
                SearchFragmentViewModel$matchHourViewModel$2$1 searchFragmentViewModel$matchHourViewModel$2$1 = new SearchFragmentViewModel$matchHourViewModel$2$1(1, vVar2, v.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0);
                Object obj4 = vVar2.H.get();
                obj4.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) obj4;
                Object obj5 = vVar2.I.get();
                obj5.getClass();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) obj5;
                dagger.a aVar4 = vVar2.r2;
                if (aVar4 == null) {
                    Intrinsics.l("globalEventFloatyTracker");
                    throw null;
                }
                Object obj6 = aVar4.get();
                obj6.getClass();
                in.swiggy.matchhours.utils.c cVar3 = (in.swiggy.matchhours.utils.c) obj6;
                Object obj7 = vVar2.K.get();
                obj7.getClass();
                return new in.swiggy.matchhours.viewmodel.b(viewModelScope, str, aVar, cVar, aVar3, iFeatureFlags, cVar2, kVar2, kVar, searchFragmentViewModel$matchHourViewModel$2$1, new o(vVar2, z ? 1 : 0), cVar3, (in.swiggy.android.cappingsdk.b) obj7, new in.swiggy.android.feature.rating.sampling.ui.c(vVar2, 5), new o(vVar2, i3));
            case 1:
                in.swiggy.android.feature.menuv2.viewmodel.c cVar4 = new in.swiggy.android.feature.menuv2.viewmodel.c(6);
                q qVar = new q(vVar, z3 ? 1 : 0);
                SearchFragmentViewModel$itemDecorationV2$2$3 searchFragmentViewModel$itemDecorationV2$2$3 = new SearchFragmentViewModel$itemDecorationV2$2$3(vVar.P2, ObservableArrayList.class, "size", "size()I", 0);
                if (vVar.o5()) {
                    numValueOf = Integer.valueOf(vVar.q4(in.swiggy.android.dls.f.canvasPrimary));
                } else if (((Boolean) vVar.I3.getF87262a()).booleanValue() || ((Boolean) vVar.J3.getF87262a()).booleanValue()) {
                    numValueOf = Integer.valueOf(vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary));
                }
                return new in.swiggy.android.feature.search.decorations.a(cVar4, qVar, searchFragmentViewModel$itemDecorationV2$2$3, numValueOf);
            case 2:
                Bundle bundle = vVar.f57508a;
                return Boolean.valueOf(bundle != null ? bundle.getBoolean("is_pre_search_xp_enabled") : false);
            case 3:
                dagger.a aVar5 = vVar.k2;
                if (aVar5 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar5.get()));
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 4:
                Bundle bundle2 = vVar.f57508a;
                return (bundle2 == null || (string = bundle2.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID)) == null) ? "" : string;
            case 5:
                in.swiggy.android.searchutils.a aVar6 = SearchEntryPoint.Companion;
                String str3 = vVar.t3;
                aVar6.getClass();
                SearchEntryPoint searchEntryPointA = in.swiggy.android.searchutils.a.a(str3);
                searchEntryPointA.setPreSearchRemoval(((Boolean) vVar.D3.getF87262a()).booleanValue());
                return searchEntryPointA;
            case 6:
                SearchEntryPoint searchEntryPointE4 = vVar.E4();
                searchEntryPointE4.getClass();
                int i4 = in.swiggy.android.searchutils.b.b[searchEntryPointE4.ordinal()];
                if (i4 == 1) {
                    return BusinessLine.Dineout;
                }
                if (i4 == 2) {
                    return BusinessLine.Events;
                }
                if (i4 != 3) {
                    return i4 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
                }
                return BusinessLine.Instamart;
            case 7:
                return in.swiggy.android.menu.header.s.w(vVar.k5()) ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
            case 8:
                return Boolean.valueOf(vVar.E4() == SearchEntryPoint.DINEOUT);
            case 9:
                return Boolean.valueOf(vVar.E4() == SearchEntryPoint.EVENTS);
            case 10:
                return Boolean.valueOf(vVar.E4() == SearchEntryPoint.INSTAMART);
            case 11:
                String value = ((IFeatureFlags) vVar.G4().get()).getValue("xp_gd_mobile_app_enabled");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
            case 12:
                return new ColorDrawable(vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary));
            case 13:
                return Boolean.valueOf(vVar.E4() == SearchEntryPoint.GIFTING);
            case 14:
                return kotlinx.coroutines.flow.i.r(((in.swiggy.android.imCart.y) vVar.E.get()).A());
            case 15:
                dagger.a aVar7 = vVar.Z1;
                if (aVar7 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Object obj8 = aVar7.get();
                obj8.getClass();
                Object obj9 = vVar.G4().get();
                obj9.getClass();
                return new e1((SharedPreferences) obj8, (IFeatureFlags) obj9);
            case 16:
                return kotlinx.coroutines.flow.i.r(((in.swiggy.android.imCart.y) vVar.E.get()).O());
            case 17:
                return kotlinx.coroutines.flow.i.r(((in.swiggy.android.imCart.y) vVar.E.get()).t());
            case 18:
                Object obj10 = vVar.G4().get();
                obj10.getClass();
                String value2 = ((IFeatureFlags) obj10).getValue("im_pdp_ard_changes");
                if (value2 != null) {
                    str2 = value2;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str2, false));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                dagger.a aVar8 = vVar.j2;
                if (aVar8 != null) {
                    return (HashMap) ((j0) aVar8.get()).f50436e.getF87262a();
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 20:
                dagger.a aVar9 = vVar.T1;
                if (aVar9 == null) {
                    Intrinsics.l("dynamicBottomBarHelper");
                    throw null;
                }
                if (((in.swiggy.android.apputils.bottombar.d) aVar9.get()).g()) {
                    objArr = true;
                } else {
                    dagger.a aVar10 = vVar.T1;
                    if (aVar10 == null) {
                        Intrinsics.l("dynamicBottomBarHelper");
                        throw null;
                    }
                    if (((in.swiggy.android.apputils.bottombar.d) aVar10.get()).f()) {
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                }
                boolean zE = Intrinsics.e(((IFeatureFlags) vVar.G4().get()).getValue("search_variant"), "equitable_search");
                Object obj11 = vVar.G4().get();
                obj11.getClass();
                return Boolean.valueOf(objArr == true && zE && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.p((IFeatureFlags) obj11).f63879g && (vVar.E4() == SearchEntryPoint.FOOD) == true && vVar.E4().getIsPreSearchRemoval() && vVar.E4().getIsPreSearchRemoval());
            case 21:
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) vVar.I.get();
                vVar.D.getClass();
                return Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case 22:
                in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) vVar.I.get();
                vVar.D.getClass();
                return new ObservableInt(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            case 23:
                Object obj12 = vVar.G4().get();
                obj12.getClass();
                if (!com.facebook.appevents.j.O(((IFeatureFlags) obj12).getValue("android_enable_pre_search_transition_fix"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                    return new ObservableField(new ColorDrawable(vVar.o5() ? vVar.q4(in.swiggy.android.dls.f.canvasPrimary) : vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary)));
                }
                boolean isPreSearchRemoval = vVar.E4().getIsPreSearchRemoval();
                BusinessLine businessLine = (BusinessLine) vVar.G3.getF87262a();
                boolean zO5 = vVar.o5();
                businessLine.getClass();
                if (!isPreSearchRemoval || businessLine == BusinessLine.Instamart || zO5) {
                    iQ4 = vVar.o5() ? vVar.q4(in.swiggy.android.dls.f.canvasPrimary) : vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary);
                }
                return new ObservableField(new ColorDrawable(iQ4));
            case 24:
                return new ObservableInt(vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary));
            case 25:
                return vVar.w3;
            case 26:
                return new ObservableBoolean(vVar.p5());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String strL = vVar.d5().l();
                if (strL != null && strL.length() != 0) {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 28:
                return new ObservableBoolean(!vVar.p5());
            default:
                String value3 = ((IFeatureFlags) vVar.G4().get()).getValue("im_auto_suggest_v2_enabled");
                return Boolean.valueOf(value3 != null && Boolean.parseBoolean(value3) && vVar.E4() == SearchEntryPoint.INSTAMART);
        }
    }
}

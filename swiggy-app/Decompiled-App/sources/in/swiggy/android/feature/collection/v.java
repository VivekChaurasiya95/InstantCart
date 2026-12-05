package in.swiggy.android.feature.collection;

import android.content.SharedPreferences;
import android.util.DisplayMetrics;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.usecases.u1;
import in.swiggy.android.instamart_tooltip_kit.e1;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48249a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ v(k0 k0Var, int i2) {
        this.f48249a = i2;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f48249a;
        int i3 = 10;
        char c2 = 1;
        k0 k0Var = this.b;
        switch (i2) {
            case 0:
                k0 k0Var2 = this.b;
                SharedPreferences sharedPreferencesV6 = k0Var2.V6();
                IFeatureFlags iFeatureFlagsM4 = k0Var2.m4();
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(k0Var2);
                CollectionFragmentViewModel$aipPartialCartDelegate$1$1 collectionFragmentViewModel$aipPartialCartDelegate$1$1 = new CollectionFragmentViewModel$aipPartialCartDelegate$1$1(0, k0Var2, k0.class, "isMealAipCollection", "isMealAipCollection()Z", 0);
                CollectionFragmentViewModel$aipPartialCartDelegate$1$2 collectionFragmentViewModel$aipPartialCartDelegate$1$2 = new CollectionFragmentViewModel$aipPartialCartDelegate$1$2(0, k0Var2, k0.class, "isSavingsAnimationForeground", "isSavingsAnimationForeground()Z", 0);
                ICartServiceProvider iCartServiceProvider = k0Var2.w5;
                if (iCartServiceProvider != null) {
                    return new in.swiggy.android.partialcart.m(sharedPreferencesV6, iFeatureFlagsM4, viewModelScope, collectionFragmentViewModel$aipPartialCartDelegate$1$1, collectionFragmentViewModel$aipPartialCartDelegate$1$2, iCartServiceProvider, k0Var2.M4(), k0Var2.N6(), new CollectionFragmentViewModel$aipPartialCartDelegate$1$3(0, k0Var2, k0.class, "resolvedCartScope", "resolvedCartScope()Ljava/lang/String;", 0), k0Var2.x1, new c0(k0Var2, 11));
                }
                Intrinsics.l("scopedCartServiceProvider");
                throw null;
            case 1:
                return new u1(new CollectionFragmentViewModel$primaryFilterUsecase$2$1(4, this.b, k0.class, "onPrimaryFiltersChanged", "onPrimaryFiltersChanged(Ljava/util/HashMap;Lin/swiggy/android/tejas/feature/home/model/primaryfilter/FacetProperties;Lin/swiggy/android/tejas/feature/home/model/primaryfilter/PrimaryFilterItem;Lin/swiggy/android/tejas/feature/restaurant/model/PrimaryFilterMetaDetails;)V", 0));
            case 2:
                return Integer.valueOf((int) (((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) k0Var.V3()).u().f12685c).density * 16.0f));
            case 3:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str = k0Var.D4;
                String str2 = k0Var.t3;
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str2);
            case 4:
                return com.airbnb.lottie.compose.a.i("true", k0Var.m4().getValue("android_enable_collection_empty_state"), false);
            case 5:
                if (!k0Var.e7().f()) {
                    return new in.swiggy.android.feature.collection.titleBar.controller.h();
                }
                v vVar = new v(k0Var, i3);
                in.swiggy.android.feature.landing.viewmodel.q qVar = k0Var.Z4;
                in.swiggy.android.mvvm.services.k kVar = k0Var.r5;
                if (kVar != null) {
                    return new in.swiggy.android.feature.collection.titleBar.controller.b(vVar, qVar, kVar, k0Var.V3());
                }
                Intrinsics.l("resourcesServices");
                throw null;
            case 6:
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) k0Var.V3()).u().z();
                if (numZ != null) {
                    k0Var.f3.f(numZ.intValue());
                }
                return Unit.f87273a;
            case 7:
                ArrayList arrayList = new ArrayList();
                arrayList.add(kotlin.collections.p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_USE_MIN_HEIGHT_FOR_MASTHEAD, String.valueOf(k0Var.v6)), new Pair("min_height_for_masthead", String.valueOf((Integer) k0Var.p7.getF87262a()))));
                return arrayList;
            case 8:
                return new t0(new in.swiggy.android.commonapp.navigator.d(27), k0Var.V3(), k0Var.I(), k0Var.Y1, k0Var.b4(), k0Var.N4());
            case 9:
                c0 c0Var = new c0(k0Var, 9);
                c0 c0Var2 = new c0(k0Var, i3);
                r1 r1Var = new r1(k0Var.b4(), false);
                v vVar2 = new v(k0Var, 14);
                in.swiggy.android.apputils.c0 c0Var3 = k0Var.u5;
                if (c0Var3 != null) {
                    return new in.swiggy.android.pageconfigs.d(c0Var, c0Var2, r1Var, vVar2, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, null, c0Var3.c(), 8130);
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            case 10:
                k0Var.o6(in.swiggy.android.feature.collection.navigation.q.f48117a);
                in.swiggy.android.analytics.interfaces.a aVarB4 = k0Var.b4();
                String str3 = k0Var.Y1;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str4 = k0Var.t3;
                String str5 = k0Var.D4;
                aVar2.getClass();
                k0Var.b4().d(aVarB4.v(9999, str3, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str5, str4)));
                return Unit.f87273a;
            case 11:
                k0Var.Z7("collection-ftue-dismiss", false);
                k0Var.a6();
                return Unit.f87273a;
            case 12:
                k0Var.Z7("collection-ftue-cta-click", false);
                k0Var.a6();
                return Unit.f87273a;
            case 13:
                return new e1(k0Var.V6(), k0Var.m4());
            case 14:
                return k0Var.Y1;
            case 15:
                return Integer.valueOf(k0Var.B6(k0Var.e6));
            case 16:
                String str6 = k0Var.Y1;
                return str6 == null ? "collection" : str6;
            case 17:
                return new in.swiggy.android.discovery.usecases.w0(ViewModelKt.getViewModelScope(k0Var), k0Var.m4(), k0Var.g4(), k0Var.V6(), new b0(k0Var, c2 == true ? 1 : 0), new c0(k0Var, 13), new v(k0Var, 18));
            case 18:
                return Boolean.valueOf((k0Var.v7() || k0Var.g5) ? false : true);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.facebook.appevents.internal.e.P(k0Var.f2, "collection_facet_tool_tip_shown", Boolean.TRUE);
                return Unit.f87273a;
            case 20:
                c0 c0Var4 = new c0(k0Var, 6);
                c0 c0Var5 = new c0(k0Var, 7);
                in.swiggy.android.clusterwidget.masthead.i iVarD5 = k0Var.d5();
                String str7 = k0Var.t3;
                if (str7 == null) {
                    str7 = "";
                }
                return new in.swiggy.android.discovery.pageviewmodels.i0(c0Var4, c0Var5, iVarD5, str7, k0Var.f4(), k0Var.V3(), new c0(k0Var, 8), k0Var.m4());
            case 21:
                MediatorLiveData mediatorLiveData = k0Var.c4;
                SharedPreferences sharedPreferencesV7 = k0Var.V6();
                in.swiggy.android.mvvm.services.k kVarF4 = k0Var.f4();
                in.swiggy.android.commons.utils.contextservice.c cVarV3 = k0Var.V3();
                in.swiggy.android.apputils.relevance.a aVar3 = k0Var.j5;
                if (aVar3 == null) {
                    Intrinsics.l("imagePreloader");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVarB5 = k0Var.b4();
                String str8 = k0Var.Y1;
                BusinessLine businessLine = BusinessLine.Food;
                in.swiggy.android.clusterwidget.masthead.i iVarD6 = k0Var.d5();
                in.swiggy.android.cappingsdk.b bVar = k0Var.K2;
                if (bVar != null) {
                    return new in.swiggy.android.clusterwidget.themedrop.c(mediatorLiveData, sharedPreferencesV7, kVarF4, cVarV3, aVar3, aVarB5, str8, businessLine, iVarD6, bVar, (in.swiggy.android.mndutils.theming.f) null, (in.swiggy.android.discovery.pageskeleton.datamanager.b) null, 7168);
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 22:
                if (!k0Var.v6) {
                    return null;
                }
                int i4 = k0Var.f3.b;
                in.swiggy.android.mvvm.services.k kVar2 = k0Var.r5;
                if (kVar2 == null) {
                    Intrinsics.l("resourcesServices");
                    throw null;
                }
                int iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                return Integer.valueOf(iN + i4 + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
            default:
                return Boolean.valueOf(in.swiggy.android.network.interceptors.v.t(k0Var.V6(), "vertical_offset_kill_switch", "true"));
        }
    }
}

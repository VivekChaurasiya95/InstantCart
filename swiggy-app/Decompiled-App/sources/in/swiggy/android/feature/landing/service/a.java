package in.swiggy.android.feature.landing.service;

import android.content.SharedPreferences;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.clusterwidget.masthead.k;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.databinding.i0;
import in.swiggy.android.feature.progressivebanner.ProgressiveBannerEntryPointFactory$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1;
import in.swiggy.android.feature.progressivebanner.ProgressiveBannerEntryPointFactory$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.vegmode.l;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SplashGenericFragment;
import in.swiggy.android.mxn.bindingadapters.e0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49297a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f49297a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objB;
        Object failure;
        int i2 = this.f49297a;
        boolean z = true;
        boolean zBooleanValue = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (i0) ((c) obj).f49301a.t1();
            case 1:
                return new k(((g) obj).f49313e);
            case 2:
                ICartService iCartService = (ICartService) obj;
                try {
                    kotlin.k kVar = Result.b;
                    iCartService.wipe();
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    new Result.Failure(th);
                }
                return Unit.f87273a;
            case 3:
                String value = ((in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a) obj).f49579c.getValue("disable_menu_optimisations_v2");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(j.O(value, true));
            case 4:
                ((in.swiggy.android.differentialapps.b) obj).getClass();
                return BusinessLine.Food;
            case 5:
                in.swiggy.android.feature.offers.newsortfilter.viewmodel.d dVar = (in.swiggy.android.feature.offers.newsortfilter.viewmodel.d) obj;
                dVar.f49639c.invoke(dVar);
                return Unit.f87273a;
            case 6:
                return (in.swiggy.android.print.databinding.c) ((in.swiggy.android.feature.print.f) obj).f49722a.t1();
            case 7:
                try {
                    String string = ((in.swiggy.android.feature.progressivebanner.d) obj).f49880e.getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                    if (string != null && !StringsKt.T(string)) {
                        try {
                            kotlin.k kVar3 = Result.b;
                            if (new JSONObject(string).length() <= 0) {
                                z = false;
                            }
                            failure = Boolean.valueOf(z);
                        } catch (Throwable th2) {
                            kotlin.k kVar4 = Result.b;
                            failure = new Result.Failure(th2);
                        }
                        if (Result.a(failure) != null) {
                            failure = Boolean.FALSE;
                        }
                        zBooleanValue = ((Boolean) failure).booleanValue();
                        break;
                    }
                    if (zBooleanValue) {
                        in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                        cVarT.getClass();
                        objB = cVarT.b(string, new ProgressiveBannerEntryPointFactory$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                    } else {
                        in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                        cVarT2.getClass();
                        objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new ProgressiveBannerEntryPointFactory$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                    }
                    return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                } catch (Exception e2) {
                    w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                    return null;
                }
            case 8:
                ((in.swiggy.android.feature.rating.sampling.usecase.a) obj).a();
                return Unit.f87273a;
            case 9:
                in.swiggy.android.feature.search.modular.a aVar = (in.swiggy.android.feature.search.modular.a) obj;
                aVar.f50456f = true;
                ComponentActivity componentActivity = aVar.b;
                if (componentActivity != null) {
                    componentActivity.onBackPressed();
                    return Unit.f87273a;
                }
                Intrinsics.l("activity");
                throw null;
            case 10:
                in.swiggy.android.feature.search.presearchquery.f fVar = (in.swiggy.android.feature.search.presearchquery.f) obj;
                ArrayList arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, fVar.t, "{{", "}}");
                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    fVar.b4((h) it.next(), eVar);
                }
                return eVar;
            case 11:
                in.swiggy.android.mvvm.services.k kVar5 = ((in.swiggy.android.feature.search.presearchquery.j) obj).f50476g;
                return new e0(kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            case 12:
                FragmentActivity activity = ((in.swiggy.android.feature.search.srp.improductdescription.b) obj).D.f50503c.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            case 13:
                ((in.swiggy.android.feature.vegmode.k) obj).f50592e.invoke();
                return Unit.f87273a;
            case 14:
                ((l) obj).f50601h.invoke();
                return Unit.f87273a;
            case 15:
                return VegPopupSelectionFragment.u1((VegPopupSelectionFragment) obj);
            case 16:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                in.swiggy.android.commonapp.navigator.e eVar2 = VoiceSearchHalfCardFragment.m2;
                FragmentActivity fragmentActivityRequireActivity = voiceSearchHalfCardFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                com.airbnb.lottie.network.f fVar2 = new com.airbnb.lottie.network.f(fragmentActivityRequireActivity, voiceSearchHalfCardFragment.f2);
                ((Function1) fVar2.f14457c).invoke(new in.swiggy.android.dls.span.d(12, voiceSearchHalfCardFragment, fVar2));
                in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = (in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1();
                String strL1 = voiceSearchHalfCardFragment.L1();
                boolean zM1 = voiceSearchHalfCardFragment.M1();
                cVar.getClass();
                cVar.S3().d(cVar.S3().s(strL1, "click-half-card-voice-search-mic", "-", 9999, in.swiggy.android.searchutils.c.k(cVar.B, null), cVar.R3(null, zM1)));
                return Unit.f87273a;
            case 17:
                WebviewActivity webviewActivity = (WebviewActivity) obj;
                return new in.swiggy.android.feature.web.service.e(webviewActivity, webviewActivity, webviewActivity.G, webviewActivity.H, webviewActivity, webviewActivity.E, webviewActivity.C);
            case 18:
                in.swiggy.android.feature.web.viewmodel.c cVar2 = (in.swiggy.android.feature.web.viewmodel.c) obj;
                cVar2.A0.f(false);
                cVar2.A4();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c) obj).f50811h.getClass();
                return Float.valueOf(1.0f);
            case 20:
                ((in.swiggy.android.food.pathways.e) obj).c(false);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.foodcart.partialcart.e eVar3 = (in.swiggy.android.foodcart.partialcart.e) obj;
                IFoodCartMetadataService iFoodCartMetadataService = eVar3.f51193f;
                in.swiggy.android.partialcart.w wVar = eVar3.q;
                iFoodCartMetadataService.retainCartSource(wVar.f61715a, wVar.b);
                SharedPreferences sharedPreferences = eVar3.f51189a;
                in.swiggy.android.repositories.interfaces.b bVar = eVar3.b;
                IFeatureFlags iFeatureFlags = eVar3.f51190c;
                String value2 = iFeatureFlags.getValue("android_aip_cart_web_url");
                if (value2 == null) {
                    value2 = "https://payments.swiggy.com/static-html/quick-checkout-main-app-cart/?state=QUICK_CHECKOUT";
                }
                in.swiggy.android.partialcart.w wVar2 = eVar3.q;
                String str = wVar2.b;
                FlowContext flowContext = wVar2.f61717d;
                in.swiggy.android.repositories.cart.interfaces.c cVar3 = eVar3.f51191d;
                in.swiggy.android.repositories.cart.interfaces.f fVar3 = eVar3.f51192e;
                String str2 = wVar2.f61715a;
                String value3 = eVar3.f51190c.getValue("android_aip_cart_web_url");
                in.swiggy.android.foodcart.a aVarB = in.swiggy.android.foodcart.e.b(str2, iFoodCartMetadataService, value3 != null ? value3 : "https://payments.swiggy.com/static-html/quick-checkout-main-app-cart/?state=QUICK_CHECKOUT");
                Integer numValueOf = Integer.valueOf(eVar3.q.f61718e);
                Integer numValueOf2 = Integer.valueOf(eVar3.q.f61719f);
                String str3 = eVar3.q.f61715a;
                return in.swiggy.android.foodcart.h.a(sharedPreferences, bVar, iFeatureFlags, value2, str, flowContext, cVar3, fVar3, aVarB, numValueOf, numValueOf2, !StringsKt.T(str3) ? str3 : null, eVar3.q.f61716c, 2208);
            case 22:
                CartLynxFragment cartLynxFragmentO = ((in.swiggy.android.foodcart.partialcart.j) obj).o();
                if (cartLynxFragmentO != null) {
                    return cartLynxFragmentO.F2;
                }
                return null;
            case 23:
                return ((in.swiggy.android.foodcartcommons.services.b) obj).n;
            case 24:
                int i3 = AddressFragment.C0;
                ((AddressFragment) obj).l1();
                return Unit.f87273a;
            case 25:
                int i4 = AddressFragment.C0;
                ((in.swiggy.android.mvvm.viewmodels.account.c) obj).v.run();
                return Unit.f87273a;
            case 26:
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = (DirectionsToReachBottomDialogFragment) obj;
                in.swiggy.android.commonapp.navigator.d dVar2 = DirectionsToReachBottomDialogFragment.j2;
                FragmentActivity fragmentActivityRequireActivity2 = directionsToReachBottomDialogFragment.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                in.swiggy.android.analytics.newrelic.b bVar2 = directionsToReachBottomDialogFragment.g2;
                if (bVar2 != null) {
                    return new in.swiggy.android.controllerservices.impl.b(fragmentActivityRequireActivity2, bVar2);
                }
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                SplashGenericFragment splashGenericFragment = (SplashGenericFragment) obj;
                int i5 = SplashGenericFragment.c1;
                HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(splashGenericFragment);
                in.swiggy.android.splashcommon.b bVar3 = splashGenericFragment.C0;
                if (bVar3 != null) {
                    return new in.swiggy.android.splashcommon.service.a(splashGenericFragment, homeActivityQ, bVar3);
                }
                Intrinsics.l("splashRevampUseCase");
                throw null;
            case 28:
                ((in.swiggy.android.fragments.actionButton.c) obj).f51368i.setValue(Boolean.TRUE);
                return Unit.f87273a;
            default:
                in.swiggy.android.fragments.outletTiming.b bVar4 = (in.swiggy.android.fragments.outletTiming.b) obj;
                kotlin.reflect.k[] kVarArr = in.swiggy.android.fragments.outletTiming.b.f51435g;
                Function0 function0 = ((OutletTimingData) bVar4.f51436d.getValue(bVar4, in.swiggy.android.fragments.outletTiming.b.f51435g[0])).f81605d;
                if (function0 != null) {
                    function0.invoke();
                }
                bVar4.f51437e.setValue(Boolean.TRUE);
                return Unit.f87273a;
        }
    }
}

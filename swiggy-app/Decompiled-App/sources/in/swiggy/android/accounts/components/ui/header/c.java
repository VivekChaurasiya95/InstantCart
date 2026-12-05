package in.swiggy.android.accounts.components.ui.header;

import android.content.SharedPreferences;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.GsonBuilder;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.apputils.configurablerating.ConfigurableRatingUtil$ratingConfig_delegate$lambda$0$$inlined$fromJson$1;
import in.swiggy.android.apputils.configurablerating.ConfigurableRatingUtil$ratingConfig_delegate$lambda$0$$inlined$fromJson$2;
import in.swiggy.android.apputils.configurablerating.ConfigurableRatingUtil$ratingConfig_delegate$lambda$0$$inlined$fromJson$3;
import in.swiggy.android.apputils.services.worker.AbstractWorker;
import in.swiggy.android.cappingsdk.data.CappingSDKDatabase_Impl;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.commonapp.search.compose.result.filters.SearchFilterSuggestionsSearchEngine$synonyms_delegate$lambda$0$$inlined$toClass$1;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.commonsui.view.otp.LinePinField;
import in.swiggy.android.commonsui.view.otp.OTP_FIELD_TYPE;
import in.swiggy.android.commonsui.view.video.ExoPlayerHandler;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.feature.search.e0;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.basecrouton.models.u0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29439a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f29439a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        Object failure2;
        int i2 = this.f29439a;
        Object objB = null;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.accounts.components.data.header.h) obj).f29333j.invoke();
                return Unit.f87273a;
            case 1:
                in.swiggy.android.accounts.inappupdate.a aVar = (in.swiggy.android.accounts.inappupdate.a) obj;
                com.google.android.material.internal.l lVarA = aVar.A.a();
                ((in.swiggy.android.dependencyconfig.d) aVar.B).f41467a.getClass();
                String strValueOf = String.valueOf(1895);
                strValueOf.getClass();
                ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(strValueOf, 9));
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.mvvm.services.m) ((in.swiggy.android.accounts.viewmodel.a) obj).D.f12629a).getActivity().onBackPressed();
                return Unit.f87273a;
            case 3:
                return AddressFormConfig.address_delegate$lambda$0((AddressFormConfig) obj);
            case 4:
                return Long.valueOf(com.facebook.appevents.j.U(240L, ((in.swiggy.android.apputils.l) obj).f30342a.getString("bites_listing_cache_expiry_default_time_in_seconds", "240")));
            case 5:
                String value = ((in.swiggy.android.apputils.configurablerating.b) obj).f30311a.getValue("android_configurable_rating");
                if (value == null || value.length() == 0) {
                    in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                    cVarT.getClass();
                    return (Map) cVarT.b("{ \"4.0\":\"GREEN_2\", \"3.0\":\"GREEN\", \"0.0\":\"ORANGE\" }", new ConfigurableRatingUtil$ratingConfig_delegate$lambda$0$$inlined$fromJson$1().getType());
                }
                try {
                    in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                    cVarT2.getClass();
                    return (Map) cVarT2.b(value, new ConfigurableRatingUtil$ratingConfig_delegate$lambda$0$$inlined$fromJson$2().getType());
                } catch (Exception unused) {
                    in.swiggy.android.commons.utils.gson.c cVarT3 = kotlin.jvm.internal.m.t();
                    cVarT3.getClass();
                    return (Map) cVarT3.b("{ \"4.0\":\"GREEN_2\", \"3.0\":\"GREEN\", \"0.0\":\"ORANGE\" }", new ConfigurableRatingUtil$ratingConfig_delegate$lambda$0$$inlined$fromJson$3().getType());
                }
            case 6:
                AbstractWorker abstractWorker = (AbstractWorker) obj;
                return new in.swiggy.android.networkutils.c(abstractWorker, abstractWorker.f30398f);
            case 7:
                return in.swiggy.android.blpathways.tutorial.g.c((in.swiggy.android.blpathways.tutorial.g) obj);
            case 8:
                return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.blpathways.viewmodel.c) obj).f30746g).b.d());
            case 9:
                String str = ((in.swiggy.android.cappingsdk.config.a) obj).f30842c;
                try {
                    kotlin.k kVar = Result.b;
                    kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                    rVar.getClass();
                    failure = (in.swiggy.android.cappingsdk.data.models.d) rVar.b(str, in.swiggy.android.cappingsdk.data.models.d.Companion.serializer());
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                return (in.swiggy.android.cappingsdk.data.models.d) (failure instanceof Result.Failure ? null : failure);
            case 10:
                return new in.swiggy.android.cappingsdk.data.dao.d((CappingSDKDatabase_Impl) obj);
            case 11:
                return new GsonBuilder().registerTypeAdapter(in.swiggy.android.cappingsdk.periodic.data.models.c.class, new in.swiggy.android.cappingsdk.periodic.data.models.b(((in.swiggy.android.cappingsdk.periodic.data.repo.a) obj).b)).create();
            case 12:
                int i4 = ClusterWidget.C;
                return Float.valueOf(((ClusterWidget) obj).getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_28dp));
            case 13:
                dagger.a aVar2 = ((in.swiggy.android.clusterwidget.factory.a) obj).f31185j;
                if (aVar2 != null) {
                    return Boolean.valueOf(com.facebook.appevents.j.O(((SharedPreferences) aVar2.get()).getString("android_enable_masthead_drop", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 14:
                return com.airbnb.lottie.compose.a.h(((in.swiggy.android.commonapp.search.compose.result.p) obj).f31668c, "wp_item_decrement_menu_redirection_bug_fix", false);
            case 15:
                return new in.swiggy.android.searchresults.shimmer.d(((in.swiggy.android.compose.search.result.loading.f) obj).f36915a);
            case 16:
                in.swiggy.android.mvvm.services.k kVar3 = ((in.swiggy.android.commonapp.search.compose.result.filters.b) obj).b;
                in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
                return new in.swiggy.android.commonapp.search.compose.result.filters.h(kVar3);
            case 17:
                String strC = ((in.swiggy.android.commonapp.search.compose.result.filters.h) obj).f31529a.c(in.swiggy.android.smart_filters.d.filter_synonyms);
                if (strC != null) {
                    try {
                        in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                        cVarU.getClass();
                        objB = cVarU.b(strC, new SearchFilterSuggestionsSearchEngine$synonyms_delegate$lambda$0$$inlined$toClass$1().getType());
                    } catch (Throwable th2) {
                        w.l("Extension", th2);
                    }
                    List list = (List) objB;
                    if (list != null) {
                        return list;
                    }
                    break;
                }
                return EmptyList.f87280a;
            case 18:
                ((in.swiggy.android.commonapp.search.compose.result.overlays.f) obj).a(false);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                SubscriptionHelper.cancel((LambdaSubscriber) obj);
                return Unit.f87273a;
            case 20:
                return Intrinsics.e(((in.swiggy.android.commonapp.search.compose.result.veg.b) obj).f31704d, c1.f36085a) ? "explore" : "presearch";
            case 21:
                ((in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a) obj).U2().f(false);
                return Unit.f87273a;
            case 22:
                ((e0) obj).g3.f(false);
                return Unit.f87273a;
            case 23:
                SwipeSliderView swipeSliderView = (SwipeSliderView) obj;
                swipeSliderView.f32373l = true;
                in.swiggy.android.commonsui.swipeslider.b bVar = swipeSliderView.y;
                if (bVar != null) {
                    bVar.b(swipeSliderView.d());
                }
                in.swiggy.android.commonsui.swipeslider.a aVar3 = swipeSliderView.b;
                if (aVar3 != null) {
                    aVar3.k();
                }
                if (swipeSliderView.r) {
                    swipeSliderView.postDelayed(new in.swiggy.android.commonsui.swipeslider.e(swipeSliderView, i3), 50L);
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.commonsui.ui.binding.e eVar2 = (in.swiggy.android.commonsui.ui.binding.e) obj;
                try {
                    kotlin.k kVar4 = Result.b;
                    View view = eVar2.f32414a.getView();
                    Object tag = view != null ? view.getTag(in.swiggy.android.commonsui.ui.j.tag_data_binding) : null;
                    failure2 = tag instanceof in.swiggy.android.commonsui.ui.binding.f ? (in.swiggy.android.commonsui.ui.binding.f) tag : null;
                    break;
                } catch (Throwable th3) {
                    kotlin.k kVar5 = Result.b;
                    failure2 = new Result.Failure(th3);
                }
                return (in.swiggy.android.commonsui.ui.binding.f) (failure2 instanceof Result.Failure ? null : failure2);
            case 25:
                in.swiggy.android.commonsui.ui.view.fullscreenvideo.b bVar2 = (in.swiggy.android.commonsui.ui.view.fullscreenvideo.b) obj;
                ExoPlayerHandler exoPlayerHandler = (ExoPlayerHandler) bVar2.R3().getValue();
                if (exoPlayerHandler != null) {
                    exoPlayerHandler.onDismiss();
                }
                in.swiggy.android.commonsui.ui.arch.navigation.a aVar4 = bVar2.f32492d;
                in.swiggy.android.commonsui.ui.arch.b bVar3 = new in.swiggy.android.commonsui.ui.arch.b(2);
                aVar4.getClass();
                MutableLiveData mutableLiveData = aVar4.b;
                in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(bVar3);
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(lVar);
                    }
                } else if (mutableLiveData != null) {
                    mutableLiveData.postValue(lVar);
                }
                return Unit.f87273a;
            case 26:
                return Long.valueOf(((in.swiggy.android.commonsui.utils.w) obj).b.h());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                LinePinField linePinField = (LinePinField) obj;
                if (linePinField.I == OTP_FIELD_TYPE.ROUNDED_RECTANGLE.getValue()) {
                    return new in.swiggy.android.commonsui.view.otp.drawoptions.c(linePinField.getSingleFieldWidth(), linePinField.getHeight(), linePinField.F, linePinField.getYPadding());
                }
                return new in.swiggy.android.commonsui.view.otp.drawoptions.a(linePinField.F, linePinField.getYPadding(), linePinField.G, linePinField.getSingleFieldWidth(), linePinField.getHeight());
            case 28:
                ((in.swiggy.dls.componentkit.basecrouton.models.h) obj).f80031g.invoke();
                return Unit.f87273a;
            default:
                Function0 function0 = ((u0) obj).b;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
        }
    }
}

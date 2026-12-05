package in.swiggy.android.widget.rxcards.viewmodels;

import android.content.SharedPreferences;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77992a;
    public final /* synthetic */ p b;

    public /* synthetic */ m(p pVar, int i2) {
        this.f77992a = i2;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer position;
        String discountTag;
        int i2 = this.f77992a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                p pVar2 = this.b;
                in.swiggy.android.mvvm.services.k kVar = pVar2.o;
                boolean z = pVar2.f2.b;
                int iIntValue = 0;
                in.swiggy.android.widget.restaurant.commons.services.i iVar = pVar2.f78008m;
                Map<String, String> extraData = null;
                in.swiggy.android.analytics.interfaces.a aVar = pVar2.t;
                RestaurantEntity restaurantEntity = pVar2.f77997a;
                AnalyticsData analyticsDataL = pVar2.l();
                String screenName = analyticsDataL != null ? analyticsDataL.getScreenName() : null;
                AnalyticsData analyticsDataL2 = pVar2.l();
                if (analyticsDataL2 != null && (position = analyticsDataL2.getPosition()) != null) {
                    iIntValue = position.intValue();
                }
                int i3 = iIntValue;
                SharedPreferences sharedPreferences = pVar2.q;
                RestaurantItemViewModelV2$explicitSignalRestoHelper$2$1 restaurantItemViewModelV2$explicitSignalRestoHelper$2$1 = new RestaurantItemViewModelV2$explicitSignalRestoHelper$2$1(0, pVar2, p.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0);
                in.swiggy.android.repositories.interfaces.a aVar2 = pVar2.p;
                in.swiggy.android.listingkit.interfaces.k kVar2 = pVar2.s;
                AnalyticsData analyticsDataL3 = pVar2.l();
                if (analyticsDataL3 != null) {
                    extraData = analyticsDataL3.getExtraData();
                }
                return new in.swiggy.android.widget.rxcards.explicitsignals.helper.c(kVar, z, iVar, aVar, restaurantEntity, screenName, i3, sharedPreferences, restaurantItemViewModelV2$explicitSignalRestoHelper$2$1, aVar2, kVar2, extraData, new l(pVar2, 2));
            case 1:
                String strValueOf = String.valueOf(System.currentTimeMillis());
                d0 d0VarA = in.swiggy.android.commons.utils.f.a();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new RestaurantItemViewModelV2$updateLastLottieShownTs$1(pVar, strValueOf, null), 2);
                return Unit.f87273a;
            case 2:
                return ((in.swiggy.android.dependencyconfig.d) pVar.N).a();
            case 3:
                return h0.N(pVar.f78003h.swiggyOneInfo, pVar.o, true);
            case 4:
                in.swiggy.dls.componentkit.restaurantlist.datamodels.l lVar = (in.swiggy.dls.componentkit.restaurantlist.datamodels.l) pVar.v2.getF87262a();
                return lVar == null ? h0.G(h0.H(pVar.f78003h)) : lVar;
            case 5:
                in.swiggy.dls.componentkit.restaurantlist.datamodels.l lVar2 = (in.swiggy.dls.componentkit.restaurantlist.datamodels.l) pVar.w2.getF87262a();
                return lVar2 == null ? h0.G(h0.H(pVar.f78003h)) : lVar2;
            case 6:
                return Integer.valueOf(pVar.o.a(in.swiggy.android.widget.rxcards.b.shadow_ambient_2));
            case 7:
                return new in.swiggy.android.dls.a(String.valueOf(pVar.P.b), String.valueOf(pVar.Q.b));
            case 8:
                return Integer.valueOf(pVar.o.a(in.swiggy.android.widget.rxcards.b.shadow_spot_2));
            case 9:
                IFeatureFlags iFeatureFlags = pVar.B;
                iFeatureFlags.getClass();
                return String.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_async_viewstub"), false));
            case 10:
                Restaurant restaurant = pVar.f78003h;
                String strI = restaurant.i();
                strI.getClass();
                if (strI.length() > 0) {
                    SpannableString spannableString = new SpannableString(w.m(restaurant.i(), "   ", restaurant.c()));
                    spannableString.setSpan(new ForegroundColorSpan(pVar.o.a(in.swiggy.android.commonsui.ui.f.coffee100)), 0, restaurant.i().length(), 18);
                    spannableString.setSpan(new RelativeSizeSpan(1.0f), 0, restaurant.i().length(), 18);
                    spannableString.setSpan(new androidx.compose.ui.text.android.style.l(pVar.r.a(Font.SemiBold), 2), 0, restaurant.i().length(), 18);
                    return spannableString;
                }
                String strC = restaurant.c();
                strC.getClass();
                if (strC.length() > 0) {
                    return new SpannableString(restaurant.c());
                }
                return null;
            case 11:
                return pVar.o.f(pVar.getPlaceHolderImageRes());
            case 12:
                Restaurant restaurant2 = pVar.f78003h;
                String strX0 = pVar.p2;
                IFeatureFlags iFeatureFlags2 = pVar.B;
                OfferType offerTypeM = h0.M(restaurant2, true, g0.d(iFeatureFlags2));
                boolean z2 = o.b[offerTypeM.ordinal()] == 1;
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant2);
                String header = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                if ((header == null || StringsKt.T(header)) && !z2) {
                    return null;
                }
                String strL = h0.L(restaurant2, true, true, g0.d(iFeatureFlags2));
                Boolean boolValueOf = Boolean.valueOf(pVar.o2);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant2);
                HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                if ((headerType == null ? -1 : o.f77995c[headerType.ordinal()]) == 1) {
                    discountTag = strX0;
                } else {
                    AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant2);
                    discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                }
                in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant2);
                HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                if ((headerType2 == null ? -1 : o.f77995c[headerType2.ordinal()]) == 1) {
                    strX0 = pVar.X0();
                }
                String str = strX0;
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant2);
                HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                String strX1 = (headerType3 != null ? o.f77995c[headerType3.ordinal()] : -1) != 1 ? pVar.X0() : null;
                OfferType offerType = OfferType.CRAZY_DEAL;
                return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str, strX1, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
            case 13:
                return h0.N(pVar.f78003h.swiggyOneInfo, pVar.o, false);
            case 14:
                return String.valueOf(pVar.P.b);
            case 15:
                return new in.swiggy.android.dls.a(pVar.f78003h.showMoreOutlets.getTitle(), pVar.o.getString(in.swiggy.android.rx.favorite.usecase.d.action_select_content_description));
            default:
                JSONObject jSONObject = new JSONObject();
                Restaurant restaurant3 = pVar.f78003h;
                String str2 = restaurant3.mId;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("Store_id", str2);
                RestaurantSla restaurantSla = restaurant3.sla;
                jSONObject.put("lm_distance", String.valueOf(restaurantSla != null ? restaurantSla.lastMileTravel : null));
                pVar.t.a(pVar.t.q(pVar.f77998c, "offer-bundle-benefit-badge", null, null, JSONObjectInstrumentation.toString(jSONObject)));
                return Unit.f87273a;
        }
    }
}

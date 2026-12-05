package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import androidx.compose.foundation.pager.h0;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.t;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78016a;
    public final /* synthetic */ i b;

    public /* synthetic */ g(i iVar, int i2) {
        this.f78016a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strF;
        int i2 = this.f78016a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                ((t) iVar.V.getF87262a()).b();
                return Unit.f87273a;
            case 1:
                Lazy lazy = iVar.V;
                Integer num = (Integer) iVar.K.b;
                if (num != null && num.intValue() == 0) {
                    ((t) lazy.getF87262a()).a();
                } else {
                    ((t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 2:
                ListingMenuItem listingMenuItem = iVar.f78019a;
                Restaurant restaurant = iVar.b;
                String str = iVar.f78026i;
                String str2 = restaurant.adTrackingID;
                String str3 = (str2 == null || StringsKt.T(str2) || !restaurant.isPromoted) ? "click-item-collection-item" : "click-item-collection-item-ad";
                String strF2 = iVar.f(str, String.valueOf(iVar.f78025h), String.valueOf(iVar.f78028k));
                String str4 = restaurant.adTrackingID;
                if (str4 != null && !StringsKt.T(str4) && restaurant.isPromoted) {
                    String str5 = restaurant.adTrackingID;
                    str5.getClass();
                    strF2.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject(strF2);
                        jSONObject.put("adTrackingId", str5);
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        strF2 = string;
                    } catch (JSONException e2) {
                        w.l("SearchUtils", e2);
                    }
                }
                BoltMenuItemEntity boltMenuItemEntity = new BoltMenuItemEntity(listingMenuItem, new AnalyticsData("affordable-meals", defpackage.w.m(restaurant.mId, "~", listingMenuItem.getMenuItem().mId), strF2, null, str3, StringsKt.toIntOrNull(str), null, null, 200, null), iVar.f78027j);
                String str6 = boltMenuItemEntity.getData().getMenuItem().mId;
                str6.getClass();
                boltMenuItemEntity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str6, boltMenuItemEntity.getData().getMenuItem().menuScrollConfig, restaurant.redirectionCta, iVar.i(), new RestaurantEntity(iVar.b, null, null, null, null, null, false, null, null, 510, null), new LinkedHashMap()));
                return boltMenuItemEntity;
            case 3:
                return new t(iVar, 6);
            case 4:
                return Integer.valueOf(iVar.u.n(in.swiggy.android.widgetitem.dishfirst.kit.d.small_dish_item_card_height_without_rx));
            default:
                Restaurant restaurant2 = iVar.b;
                int i3 = iVar.f78028k;
                int i4 = iVar.f78025h;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarD = iVar.d();
                ListingMenuItem listingMenuItem2 = iVar.f78019a;
                int iC0 = aVarD.c0(listingMenuItem2.getMenuItem());
                boolean zK = iVar.k();
                String str7 = iVar.f78026i;
                if (zK) {
                    strF = iVar.f(str7, String.valueOf(i4), String.valueOf(i3));
                    String str8 = restaurant2.adTrackingID;
                    str8.getClass();
                    strF.getClass();
                    try {
                        JSONObject jSONObject2 = new JSONObject(strF);
                        jSONObject2.put("adTrackingId", str8);
                        String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                        string2.getClass();
                        strF = string2;
                    } catch (JSONException e3) {
                        w.l("SearchUtils", e3);
                    }
                } else {
                    strF = iVar.f(str7, String.valueOf(i4), String.valueOf(i3));
                }
                AnalyticsData analyticsData = new AnalyticsData("affordable-meals", defpackage.w.m(restaurant2.mId, "~", listingMenuItem2.getMenuItem().mId), strF, null, "click-item", StringsKt.toIntOrNull(str7), null, null, 200, null);
                in.swiggy.android.dishkit.interfaces.a aVar = iVar.f78023f;
                if (aVar != null) {
                    aVar.F(listingMenuItem2, null, analyticsData, (224 & 64) != 0 ? null : null, iVar.b, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new h0(iVar, iC0, 23), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
        }
    }
}

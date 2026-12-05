package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import android.content.SharedPreferences;
import android.view.View;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78014a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f78014a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.listingkit.handlers.a aVar;
        int i2 = this.f78014a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                View view = (View) obj;
                view.getClass();
                SharedPreferences sharedPreferences = eVar.B;
                IFeatureFlags iFeatureFlags = eVar.A;
                in.swiggy.android.mvvm.services.k kVar = eVar.u;
                in.swiggy.android.commonsui.utils.dls.j jVar = eVar.x;
                ListingMenuItem listingMenuItem = eVar.f78019a;
                AnalyticsData analyticsData = eVar.f78020c;
                if (analyticsData == null) {
                    analyticsData = new AnalyticsData("food-page", null, null, null, null, null, null, null, 254, null);
                }
                PriceComparisonComms priceComparisonComms = listingMenuItem.getMenuItem().priceComparisonComms;
                Map<String, String> extraData = analyticsData.getExtraData();
                LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, priceComparisonComms);
                AnalyticsData analyticsData2 = new AnalyticsData(analyticsData.getScreenName(), w.m(eVar.b.mId, "~", listingMenuItem.getMenuItem().mId), "", "impression-lpg-tooltip", null, analyticsData.getPosition(), analyticsData.getAttributionContext(), linkedHashMap, 16, null);
                RequestContextMetadata requestContextMetadata = eVar.c1;
                in.swiggy.android.mxn.toing.a.f60071a.h(view, sharedPreferences, iFeatureFlags, kVar, jVar, analyticsData2, requestContextMetadata != null ? requestContextMetadata.getRequestId() : null);
                break;
            default:
                eVar.h();
                Integer num = (Integer) eVar.K.b;
                boolean z = (num != null ? num.intValue() : 0) > 0;
                MenuItemV2Entity menuItemV2Entity = eVar.A1;
                if (menuItemV2Entity != null && z && eVar.W && (aVar = eVar.f78029l) != null) {
                    eVar.n();
                    aVar.Q0(menuItemV2Entity);
                    eVar.W = false;
                }
                break;
        }
        return Unit.f87273a;
    }
}

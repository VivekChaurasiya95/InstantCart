package in.swiggy.android.widget_item_ticket_info.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.g;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f79424a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f79425c;

    public b(dagger.b bVar, String str, e eVar) {
        bVar.getClass();
        str.getClass();
        this.f79424a = bVar;
        this.b = str;
        this.f79425c = eVar;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        String screenName;
        DinersoneRestaurantEntity dinersoneRestaurantEntity = (DinersoneRestaurantEntity) listingCardEntity;
        dinersoneRestaurantEntity.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData = dinersoneRestaurantEntity.getAnalyticsData();
        in.swiggy.android.widget_item_ticket_info.e eVar = null;
        if (analyticsData == null) {
            e eVar2 = this.f79425c;
            analyticsData = eVar2 != null ? (AnalyticsData) eVar2.a(i2, dinersoneRestaurantEntity) : null;
        }
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        }
        RestaurantDisplayType displayType = dinersoneRestaurantEntity.getData().getDisplayType();
        if ((displayType == null ? -1 : a.f79423a[displayType.ordinal()]) == 1) {
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = this.b;
            }
            eVar = new in.swiggy.android.widget_item_ticket_info.e(dinersoneRestaurantEntity, screenName, i2);
            this.f79424a.injectMembers(eVar);
        }
        return eVar;
    }
}

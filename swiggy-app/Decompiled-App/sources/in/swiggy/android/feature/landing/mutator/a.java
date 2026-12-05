package in.swiggy.android.feature.landing.mutator;

import in.swiggy.android.feature.listing.mutator.b;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49265a;

    public a(String str) {
        str.getClass();
        this.f49265a = str;
    }

    @Override // in.swiggy.android.feature.listing.mutator.b
    public final ListingCardEntity a(ListingCardEntity listingCardEntity) {
        RIGEntity rIGEntity = listingCardEntity instanceof RIGEntity ? (RIGEntity) listingCardEntity : null;
        if (rIGEntity == null) {
            return listingCardEntity;
        }
        List menuItems = rIGEntity.getData().getMenuItems();
        menuItems.getClass();
        List list = menuItems;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingMenuItem listingMenuItemCopy$default = (ListingMenuItem) obj;
            if (listingMenuItemCopy$default.getItemAnalyticsData() == null) {
                listingMenuItemCopy$default = ListingMenuItem.copy$default(listingMenuItemCopy$default, null, null, new AnalyticsData(this.f49265a, listingMenuItemCopy$default.getMenuItem().mId, null, null, null, Integer.valueOf(i3), null, null, 220, null), null, null, 27, null);
            }
            arrayList.add(listingMenuItemCopy$default);
            i2 = i3;
        }
        AnalyticsData restaurantAnalyticsData = rIGEntity.getData().getRestaurantAnalyticsData();
        if (restaurantAnalyticsData == null) {
            restaurantAnalyticsData = new AnalyticsData(this.f49265a, null, null, null, null, null, null, null, 254, null);
        }
        return new RIGEntity(RIGItem.a(rIGEntity.getData(), arrayList, restaurantAnalyticsData));
    }

    @Override // in.swiggy.android.feature.listing.mutator.b
    public final f b() {
        return q.a(RIGEntity.class);
    }
}

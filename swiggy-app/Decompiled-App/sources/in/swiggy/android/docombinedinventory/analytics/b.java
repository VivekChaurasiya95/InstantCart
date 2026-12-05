package in.swiggy.android.docombinedinventory.analytics;

import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateAndGuestEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketDetailEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45695a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45698e;

    public b(String str, String str2, String str3, String str4, Map map) {
        str.getClass();
        map.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f45695a = str;
        this.b = map;
        this.f45696c = str2;
        this.f45697d = str3;
        this.f45698e = str4;
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        this.b = p0.l(this.b, new Pair("eid", this.f45698e));
        if (listingCardEntity instanceof GridEntity) {
            return new AnalyticsData(this.f45695a, "lottie-banner", in.swiggy.android.tejas.commons.utils.a.a().c(p0.g(new Pair("restaurantid", this.f45696c), new Pair("Source", this.f45697d))), "buy-deal", "buy-deal", Integer.valueOf(i2), null, null, 192, null);
        }
        if (listingCardEntity instanceof TicketDetailEntity) {
            return new AnalyticsData(this.f45695a, "guest-counter", null, "buy-deal", "buy-deal", Integer.valueOf(i2), null, this.b, 68, null);
        }
        if (listingCardEntity instanceof CombinedInventoryEntity) {
            return new AnalyticsData(this.f45695a, "tod-slot", null, "slot-selection", "slot-selection", Integer.valueOf(i2), null, this.b, 68, null);
        }
        if (listingCardEntity instanceof DateAndGuestEntity) {
            return new AnalyticsData(this.f45695a, null, null, "slot-selection", "slot-selection", Integer.valueOf(i2), null, this.b, 70, null);
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a)) {
            return null;
        }
        return new AnalyticsData(this.f45695a, "proceed-click", null, "buy-deal", "buy-deal", Integer.valueOf(i2), null, this.b, 68, null);
    }
}

package in.swiggy.android.dishkit.interfaces;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    default void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
    }

    Function1 L2();
}

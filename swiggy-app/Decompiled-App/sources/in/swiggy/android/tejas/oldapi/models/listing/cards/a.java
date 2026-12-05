package in.swiggy.android.tejas.oldapi.models.listing.cards;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.RestaurantCard;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    @SerializedName("cards")
    private List<RestaurantCard> mCardList;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String mDescription;

    @SerializedName("id")
    private String mId;
    public List<Restaurant> mRestaurantList;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String mTitle;

    public final String toString() {
        return m.t().c(this);
    }
}

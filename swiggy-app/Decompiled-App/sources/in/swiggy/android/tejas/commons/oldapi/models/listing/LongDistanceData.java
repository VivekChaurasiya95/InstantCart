package in.swiggy.android.tejas.commons.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class LongDistanceData implements Serializable {
    public static final String CTA_TYPE_COLLECTION = "collection";
    public static final String CTA_TYPE_RESTAURANT = "restaurant";
    public static final String CTA_TYPE_STATIC = "static";
    public static final String ITEM_LINK_NOTIFICATION = "Notification";
    public static final String ITEM_LINK_ORDERS = "Orders";
    public static final String ITEM_LINK_REFERRAL = "Referral";

    @SerializedName("cta")
    public a longDistanceCTA;

    @SerializedName("subTitle")
    String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    String title;

    public static class a {

        @SerializedName("link")
        String link;

        @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
        String text;

        @SerializedName("type")
        String type;
    }
}

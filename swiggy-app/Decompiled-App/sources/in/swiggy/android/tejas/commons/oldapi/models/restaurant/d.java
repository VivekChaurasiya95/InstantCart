package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    public String mImagePath;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String mMessage;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mTitle;

    public final String toString() {
        return m.t().c(this);
    }
}

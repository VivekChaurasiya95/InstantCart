package in.swiggy.android.tejas.oldapi.models.help;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String description;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String title;

    @SerializedName("type")
    public String type;
}

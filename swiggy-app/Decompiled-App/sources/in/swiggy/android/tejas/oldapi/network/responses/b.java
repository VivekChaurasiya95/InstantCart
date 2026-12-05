package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    @SerializedName("heading")
    public String heading;

    @SerializedName("backgroundImage")
    public String mBackgroundImage;

    @SerializedName("displayName")
    public String mCollectionName;

    @SerializedName("count")
    public int mCount;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String mDescription;

    @SerializedName("iconImageId")
    public String mIconImageId;

    @SerializedName("id")
    public String mId;

    @SerializedName("imageId")
    public String mImageId;

    @SerializedName(HexAttribute.HEX_ATTR_THREAD_PRI)
    public int mPriority;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mTitle;

    @SerializedName("subText")
    public String subText;
}

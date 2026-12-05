package in.swiggy.android.tejas.oldapi.models.collections;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.superV2.collection.d;
import in.swiggy.android.tejas.superV2.collection.g;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    @SerializedName("cta")
    public b collectionCTA;

    @SerializedName("count")
    public int count;

    @SerializedName("facetViews")
    public d facetViews;

    @SerializedName("collectionId")
    public String id;

    @SerializedName("imageId")
    public String imagePath;

    @SerializedName("creativeId")
    public String mCreativeId;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String mDescription;

    @SerializedName("appMastHead")
    public String mExpandedHeaderImage;

    @SerializedName("fontColor")
    public String mFontColor;

    @SerializedName("bgColor")
    public String mMastheadBgColor;

    @SerializedName("creative_id")
    public String mSuperCreativeId;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mTitle;

    @SerializedName("displayName")
    public String name;

    @SerializedName("plan")
    public g plan;

    @SerializedName("super_state")
    public String superState;

    @SerializedName("super_type")
    public String superType;

    @SerializedName("user_status")
    public String userStatus;

    public final String toString() {
        return m.t().c(this);
    }
}

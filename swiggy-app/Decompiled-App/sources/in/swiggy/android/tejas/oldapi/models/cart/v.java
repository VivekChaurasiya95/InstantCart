package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;

/* JADX INFO: loaded from: classes7.dex */
public class v {

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    public String mCloudinaryId;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String mDescription;

    @SerializedName("name")
    public String mName;

    public final String toString() {
        StringBuilder sb = new StringBuilder("FreeGift{mName='");
        sb.append(this.mName);
        sb.append("', mDescription='");
        sb.append(this.mDescription);
        sb.append("', mCloudinaryId='");
        return androidx.camera.camera2.internal.l.v(sb, this.mCloudinaryId, "'}");
    }
}

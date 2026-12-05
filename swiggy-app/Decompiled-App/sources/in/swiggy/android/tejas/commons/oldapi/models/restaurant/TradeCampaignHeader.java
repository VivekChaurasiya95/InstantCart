package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class TradeCampaignHeader implements Serializable {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String mDescription;

    @SerializedName("discountType")
    public String mDiscountType;

    @SerializedName("header")
    public String mHeader;

    @SerializedName("minCartAmount")
    public double minCartAmount;

    public final String toString() {
        StringBuilder sb = new StringBuilder("TradeCampaignHeader{mHeader='");
        sb.append(this.mHeader);
        sb.append("', mDescription='");
        sb.append(this.mDescription);
        sb.append("', minCartAmount=");
        sb.append(this.minCartAmount);
        sb.append("', mDiscountType='");
        return androidx.camera.camera2.internal.l.t(sb, this.mDiscountType, '}');
    }
}

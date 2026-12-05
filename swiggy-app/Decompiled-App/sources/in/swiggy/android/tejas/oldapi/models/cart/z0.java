package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class z0 {

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mGroupId;

    @SerializedName("name")
    public String mName;

    @SerializedName("price")
    public double mPrice;

    @SerializedName("variation_id")
    public String mVariationId;

    public final String toString() {
        return "ReviewedVariant{mName='" + this.mName + "', mGroupId='" + this.mGroupId + "', mVariationId='" + this.mVariationId + "', mPrice=" + this.mPrice + '}';
    }
}

package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class u0 {

    @SerializedName("choice_id")
    public String mChoiceId;

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mGroupId;

    @SerializedName("name")
    public String mName;

    @SerializedName("price")
    public double mPrice;

    public final String toString() {
        return "ReviewedAddon{mName='" + this.mName + "', mGroupId='" + this.mGroupId + "', mChoiceId='" + this.mChoiceId + "', mPrice=" + this.mPrice + '}';
    }
}

package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    @SerializedName("choice_id")
    public String mChoiceId;

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mGroupId;

    @SerializedName("name")
    public String name;

    @SerializedName("price")
    public double price;

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddonChoice{mGroupId='");
        sb.append(this.mGroupId);
        sb.append("', mChoiceId='");
        sb.append(this.mChoiceId);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', price='");
        return com.airbnb.lottie.compose.a.p(sb, this.price, "'}");
    }
}

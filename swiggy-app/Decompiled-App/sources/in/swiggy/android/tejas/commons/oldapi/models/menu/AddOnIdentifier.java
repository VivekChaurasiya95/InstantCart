package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class AddOnIdentifier implements Serializable {

    @SerializedName("addon_id")
    public String mAddOnId;

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mGroupId;

    @SerializedName("price")
    public double mPrice;

    public final String a() {
        return this.mGroupId + "&" + this.mAddOnId;
    }

    public final boolean equals(Object obj) {
        return a().equals(((AddOnIdentifier) obj).a());
    }
}

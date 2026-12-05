package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class GroupVariation implements Serializable {

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mGroupId;

    @SerializedName("isSelected")
    public boolean mIsSelected;

    @SerializedName("name")
    public String mName;

    @SerializedName("variation_id")
    public String mVariationId;

    public final String toString() {
        StringBuilder sb = new StringBuilder("GroupVariation{mId='");
        sb.append(this.mGroupId);
        sb.append("', mVariationId='");
        sb.append(this.mVariationId);
        sb.append("', mIsSelected='");
        return w.q(sb, this.mIsSelected, "'}");
    }
}

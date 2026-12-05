package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class VariantGroup implements Serializable {

    @SerializedName("default_variation")
    public String mDefaultVariationId;

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    public String mId;

    @SerializedName("name")
    public String mName;

    @SerializedName("variations")
    public List<Variation> mVariations = new ArrayList(1);

    public final Variation a(String str) {
        List<Variation> list;
        if (!com.bumptech.glide.d.a0(str) && (list = this.mVariations) != null && list.size() != 0) {
            for (Variation variation : this.mVariations) {
                if (str.equals(variation.mId)) {
                    return variation;
                }
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VariantGroup{mId='");
        sb.append(this.mId);
        sb.append("', mName='");
        sb.append(this.mName);
        sb.append("', mDefaultVariationId='");
        sb.append(this.mDefaultVariationId);
        sb.append("', mVariations=");
        return androidx.activity.a.p(sb, this.mVariations, '}');
    }
}

package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Variants implements Serializable {

    @SerializedName("exclude_list")
    public List<List<GroupVariation>> mExclusions = new ArrayList(1);

    @SerializedName("variant_groups")
    public List<VariantGroup> mVariantGroups = new ArrayList(1);

    @SerializedName(LoggingConstants.VERSION_KEY)
    public String mVersion;

    public final String toString() {
        StringBuilder sb = new StringBuilder("Variants{mVersion='");
        sb.append(this.mVersion);
        sb.append("', mExclusions=");
        sb.append(this.mExclusions);
        sb.append(", mVariantGroups=");
        return androidx.activity.a.p(sb, this.mVariantGroups, '}');
    }
}

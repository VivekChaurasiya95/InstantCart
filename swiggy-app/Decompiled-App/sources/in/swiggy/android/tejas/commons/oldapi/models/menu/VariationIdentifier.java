package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class VariationIdentifier implements Serializable {

    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    private String groupId;

    @SerializedName("variation_id")
    private String variationId;

    public final String a() {
        return this.groupId;
    }

    public final String b() {
        return this.groupId + "&" + this.variationId;
    }

    public final String c() {
        return this.variationId;
    }

    public final void d(String str) {
        this.groupId = str;
    }

    public final void e(String str) {
        this.variationId = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VariationIdentifier{groupId='");
        sb.append(this.groupId);
        sb.append("', variationId='");
        return l.v(sb, this.variationId, "'}");
    }
}

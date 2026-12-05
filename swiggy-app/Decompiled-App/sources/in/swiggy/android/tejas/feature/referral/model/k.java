package in.swiggy.android.tejas.feature.referral.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.referral.model.HighlightedDescription;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/k;", "", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/HighlightedDescription;", "descriptions", "Ljava/util/List;", "getDescriptions", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/referral/model/h;", "referCtaSuccess", "Lin/swiggy/android/tejas/feature/referral/model/h;", "getReferCtaSuccess", "()Lin/swiggy/android/tejas/feature/referral/model/h;", EntityTileTextContainer.TITLE, "getTitle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("descriptions")
    private final List<List<HighlightedDescription>> descriptions;

    @SerializedName("refer_cta_success")
    private final h referCtaSuccess;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final List<HighlightedDescription> title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.descriptions, kVar.descriptions) && Intrinsics.e(this.referCtaSuccess, kVar.referCtaSuccess) && Intrinsics.e(this.title, kVar.title);
    }

    public final int hashCode() {
        List<List<HighlightedDescription>> list = this.descriptions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        h hVar = this.referCtaSuccess;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        List<HighlightedDescription> list2 = this.title;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        List<List<HighlightedDescription>> list = this.descriptions;
        h hVar = this.referCtaSuccess;
        List<HighlightedDescription> list2 = this.title;
        StringBuilder sb = new StringBuilder("ReferralDefaultBanner(descriptions=");
        sb.append(list);
        sb.append(", referCtaSuccess=");
        sb.append(hVar);
        sb.append(", title=");
        return a1.m(sb, list2, ")");
    }
}

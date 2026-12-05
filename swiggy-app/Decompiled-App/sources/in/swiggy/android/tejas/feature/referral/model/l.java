package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.referral.model.Cta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/l;", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "cta", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "getCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", "subtitle", "getSubtitle", EntityTileTextContainer.TITLE, "getTitle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("cta")
    private final Cta cta;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.cta, lVar.cta) && Intrinsics.e(this.imageId, lVar.imageId) && Intrinsics.e(this.subtitle, lVar.subtitle) && Intrinsics.e(this.title, lVar.title);
    }

    public final int hashCode() {
        Cta cta = this.cta;
        int iHashCode = (cta == null ? 0 : cta.hashCode()) * 31;
        String str = this.imageId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        Cta cta = this.cta;
        String str = this.imageId;
        String str2 = this.subtitle;
        String str3 = this.title;
        StringBuilder sb = new StringBuilder("ReferralError(cta=");
        sb.append(cta);
        sb.append(", imageId=");
        sb.append(str);
        sb.append(", subtitle=");
        return androidx.camera.camera2.internal.l.w(sb, str2, ", title=", str3, ")");
    }
}

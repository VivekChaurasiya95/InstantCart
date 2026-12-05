package in.swiggy.android.searchresults.aisearchloader;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/searchresults/aisearchloader/e;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "imageId", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "cornerRadius", "searchresults"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("image_id")
    private final String imageId = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("corner_radius")
    private final Integer cornerRadius = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.imageId, eVar.imageId) && Intrinsics.e(this.cornerRadius, eVar.cornerRadius);
    }

    public final int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.cornerRadius;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ImageReplacement(imageId=" + this.imageId + ", cornerRadius=" + this.cornerRadius + ")";
    }
}

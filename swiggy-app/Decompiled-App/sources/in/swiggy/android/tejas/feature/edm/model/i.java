package in.swiggy.android.tejas.feature.edm.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/i;", "", "", "rating", "F", "a", "()F", "", "review", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("rating")
    private final float rating;

    @SerializedName("review")
    private final String review;

    public /* synthetic */ i(float f2, int i2) {
        this((i2 & 1) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, "");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getReview() {
        return this.review;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.rating, iVar.rating) == 0 && Intrinsics.e(this.review, iVar.review);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.rating) * 31;
        String str = this.review;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ReviewInfo(rating=" + this.rating + ", review=" + this.review + ")";
    }

    public i(float f2, String str) {
        this.rating = f2;
        this.review = str;
    }

    public i() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3);
    }
}

package in.swiggy.android.feature.rating.sampling.data;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/data/b;", "", "Lin/swiggy/android/feature/rating/sampling/data/e;", "a", "Lin/swiggy/android/feature/rating/sampling/data/e;", "b", "()Lin/swiggy/android/feature/rating/sampling/data/e;", "itemRating", "Lin/swiggy/android/feature/rating/sampling/data/d;", "Lin/swiggy/android/feature/rating/sampling/data/d;", "()Lin/swiggy/android/feature/rating/sampling/data/d;", "itemDetail", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"item_rating"}, value = "itemRating")
    private final e itemRating = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(alternate = {"item_detail"}, value = "itemDetail")
    private final d itemDetail = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final d getItemDetail() {
        return this.itemDetail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getItemRating() {
        return this.itemRating;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.itemRating, bVar.itemRating) && Intrinsics.e(this.itemDetail, bVar.itemDetail);
    }

    public final int hashCode() {
        e eVar = this.itemRating;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        d dVar = this.itemDetail;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "RatingSampleEntity(itemRating=" + this.itemRating + ", itemDetail=" + this.itemDetail + ")";
    }
}

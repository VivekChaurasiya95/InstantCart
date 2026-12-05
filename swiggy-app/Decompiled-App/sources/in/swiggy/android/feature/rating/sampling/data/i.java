package in.swiggy.android.feature.rating.sampling.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/data/i;", "", "", "Lin/swiggy/android/feature/rating/sampling/data/f;", "a", "Ljava/util/List;", "getItemRatings", "()Ljava/util/List;", "itemRatings", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"item_ratings"}, value = "itemRatings")
    @NotNull
    private final List<f> itemRatings;

    public i(List list) {
        list.getClass();
        this.itemRatings = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.itemRatings, ((i) obj).itemRatings);
    }

    public final int hashCode() {
        return this.itemRatings.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("RatingSampleSubmitRequest(itemRatings=", ")", this.itemRatings);
    }
}

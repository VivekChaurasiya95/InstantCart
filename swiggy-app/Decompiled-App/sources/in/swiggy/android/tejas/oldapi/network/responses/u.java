package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/u;", "", "", "Lin/swiggy/android/tejas/oldapi/network/responses/h;", "dynamicValues", "Ljava/util/List;", "b", "()Ljava/util/List;", "", "aspectRatio", "Ljava/lang/Float;", "a", "()Ljava/lang/Float;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class u {

    @SerializedName("dynamic_values")
    private final List<h> dynamicValues = null;

    @SerializedName("aspect_ratio")
    private final Float aspectRatio = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getDynamicValues() {
        return this.dynamicValues;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.dynamicValues, uVar.dynamicValues) && Intrinsics.e(this.aspectRatio, uVar.aspectRatio);
    }

    public final int hashCode() {
        List<h> list = this.dynamicValues;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Float f2 = this.aspectRatio;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        return "LottieConfig(dynamicValues=" + this.dynamicValues + ", aspectRatio=" + this.aspectRatio + ")";
    }
}

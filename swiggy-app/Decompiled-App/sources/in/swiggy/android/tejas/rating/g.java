package in.swiggy.android.tejas.rating;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/rating/g;", "", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "", "ratingType", "Ljava/util/List;", "getRatingType", "()Ljava/util/List;", "source", "getSource", "businessLine", "getBusinessLine", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("businessLine")
    @NotNull
    private final String businessLine;

    @SerializedName("orderId")
    @NotNull
    private final String orderId;

    @SerializedName("ratingType")
    @NotNull
    private final List<String> ratingType;

    @SerializedName("source")
    @NotNull
    private final String source;

    public g(String str, List list, String str2) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.orderId = str;
        this.ratingType = list;
        this.source = str2;
        this.businessLine = OrderInfo.JOB_TYPE_INSTAMART;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.orderId, gVar.orderId) && Intrinsics.e(this.ratingType, gVar.ratingType) && Intrinsics.e(this.source, gVar.source) && Intrinsics.e(this.businessLine, gVar.businessLine);
    }

    public final int hashCode() {
        return this.businessLine.hashCode() + w.b(l.d(this.orderId.hashCode() * 31, 31, this.ratingType), 31, this.source);
    }

    public final String toString() {
        String str = this.orderId;
        List<String> list = this.ratingType;
        return l.w(a1.q("RatingReviewMetaRequestData(orderId=", str, ", ratingType=", list, ", source="), this.source, ", businessLine=", this.businessLine, ")");
    }
}

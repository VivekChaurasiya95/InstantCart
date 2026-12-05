package in.swiggy.android.feature.rating.sampling.data;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/data/f;", "", "", "a", "Ljava/lang/String;", "getSpinId", "()Ljava/lang/String;", "spinId", "b", "getOrderId", "orderId", "", "c", "I", "getRating", "()I", "rating", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getReview", "review", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"spin_id"}, value = "spinId")
    @NotNull
    private final String spinId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(alternate = {"order_id"}, value = "orderId")
    @NotNull
    private final String orderId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("rating")
    private final int rating;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("review")
    @NotNull
    private final String review;

    public f(int i2, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.spinId = str;
        this.orderId = str2;
        this.rating = i2;
        this.review = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.spinId, fVar.spinId) && Intrinsics.e(this.orderId, fVar.orderId) && this.rating == fVar.rating && Intrinsics.e(this.review, fVar.review);
    }

    public final int hashCode() {
        return this.review.hashCode() + l.b(this.rating, w.b(this.spinId.hashCode() * 31, 31, this.orderId), 31);
    }

    public final String toString() {
        String str = this.spinId;
        String str2 = this.orderId;
        return com.google.android.gms.internal.ads.a.h(w.w("RatingSampleRatingItem(spinId=", str, ", orderId=", str2, ", rating="), this.rating, ", review=", this.review, ")");
    }
}

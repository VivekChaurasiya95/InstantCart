package in.swiggy.android.payment;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u001a\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/payment/a;", "", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "", "b", "D", "getAspectRatio", "()D", "aspectRatio", "", "c", "I", "getEnabled", "()I", "enabled", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getOrder", "order", "", "e", "Z", "isFoodCard", "()Z", "payments"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("id")
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("aspectRatio")
    private final double aspectRatio;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    private final int enabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("order")
    private final int order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isFoodCard")
    private final boolean isFoodCard;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Double.compare(this.aspectRatio, aVar.aspectRatio) == 0 && this.enabled == aVar.enabled && this.order == aVar.order && this.isFoodCard == aVar.isFoodCard;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isFoodCard) + l.b(this.order, l.b(this.enabled, a1.b(this.aspectRatio, this.id.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        String str = this.id;
        double d2 = this.aspectRatio;
        int i2 = this.enabled;
        int i3 = this.order;
        boolean z = this.isFoodCard;
        StringBuilder sbL = k.l("CardImageViewModel(id=", str, d2, ", aspectRatio=");
        androidx.compose.ui.unit.a.r(i2, i3, ", enabled=", ", order=", sbL);
        return com.airbnb.lottie.compose.a.q(sbL, ", isFoodCard=", z, ")");
    }
}

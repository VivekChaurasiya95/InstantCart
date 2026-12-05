package in.swiggy.android.tejas.commons.feature.freedel;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/freedel/DiscountCalloutInfo;", "Ljava/io/Serializable;", "", "message", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/feature/freedel/FreeDeliveryLogo;", "logoCtx", "Lin/swiggy/android/tejas/commons/feature/freedel/FreeDeliveryLogo;", "a", "()Lin/swiggy/android/tejas/commons/feature/freedel/FreeDeliveryLogo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DiscountCalloutInfo implements Serializable {

    @SerializedName("logoCtx")
    private final FreeDeliveryLogo logoCtx;

    @SerializedName("message")
    private final String message;

    public DiscountCalloutInfo(String str, FreeDeliveryLogo freeDeliveryLogo) {
        this.message = str;
        this.logoCtx = freeDeliveryLogo;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FreeDeliveryLogo getLogoCtx() {
        return this.logoCtx;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscountCalloutInfo)) {
            return false;
        }
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        return Intrinsics.e(this.message, discountCalloutInfo.message) && Intrinsics.e(this.logoCtx, discountCalloutInfo.logoCtx);
    }

    public final int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FreeDeliveryLogo freeDeliveryLogo = this.logoCtx;
        return iHashCode + (freeDeliveryLogo != null ? freeDeliveryLogo.hashCode() : 0);
    }

    public final String toString() {
        return "DiscountCalloutInfo(message=" + this.message + ", logoCtx=" + this.logoCtx + ")";
    }
}

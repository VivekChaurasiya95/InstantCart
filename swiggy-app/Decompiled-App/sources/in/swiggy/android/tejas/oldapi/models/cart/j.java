package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/j;", "", "Lin/swiggy/android/tejas/oldapi/models/cart/m;", "savingsData", "Lin/swiggy/android/tejas/oldapi/models/cart/m;", "c", "()Lin/swiggy/android/tejas/oldapi/models/cart/m;", "", "discountLottie", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "discountLottieFallback", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("savings_data")
    private final m savingsData = null;

    @SerializedName("discount_lottie")
    private final String discountLottie = null;

    @SerializedName("discount_lottie_fallback")
    private final String discountLottieFallback = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDiscountLottie() {
        return this.discountLottie;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDiscountLottieFallback() {
        return this.discountLottieFallback;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final m getSavingsData() {
        return this.savingsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.savingsData, jVar.savingsData) && Intrinsics.e(this.discountLottie, jVar.discountLottie) && Intrinsics.e(this.discountLottieFallback, jVar.discountLottieFallback);
    }

    public final int hashCode() {
        m mVar = this.savingsData;
        int iHashCode = (mVar == null ? 0 : mVar.hashCode()) * 31;
        String str = this.discountLottie;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.discountLottieFallback;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        m mVar = this.savingsData;
        String str = this.discountLottie;
        String str2 = this.discountLottieFallback;
        StringBuilder sb = new StringBuilder("CollapsedCartDiscountData(savingsData=");
        sb.append(mVar);
        sb.append(", discountLottie=");
        sb.append(str);
        sb.append(", discountLottieFallback=");
        return androidx.camera.camera2.internal.l.v(sb, str2, ")");
    }
}

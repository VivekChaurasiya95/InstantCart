package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/i;", "", "", "paymentRedirectionInfo", "Ljava/lang/String;", "getPaymentRedirectionInfo", "()Ljava/lang/String;", "marketplaceReferenceId", "getMarketplaceReferenceId", "paymentMethod", "getPaymentMethod", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("payment_redirection_info")
    private final String paymentRedirectionInfo = null;

    @SerializedName("marketplace_reference_id")
    private final String marketplaceReferenceId = null;

    @SerializedName("payment_method")
    private final String paymentMethod = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.paymentRedirectionInfo, iVar.paymentRedirectionInfo) && Intrinsics.e(this.marketplaceReferenceId, iVar.marketplaceReferenceId) && Intrinsics.e(this.paymentMethod, iVar.paymentMethod);
    }

    public final int hashCode() {
        String str = this.paymentRedirectionInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.marketplaceReferenceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMethod;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.paymentRedirectionInfo;
        String str2 = this.marketplaceReferenceId;
        return androidx.camera.camera2.internal.l.v(w.w("PaymentInfo(paymentRedirectionInfo=", str, ", marketplaceReferenceId=", str2, ", paymentMethod="), this.paymentMethod, ")");
    }
}

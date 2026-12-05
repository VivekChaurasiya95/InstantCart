package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class k0 {

    @SerializedName("payment_mode")
    public String mPaymentMode;

    @SerializedName("promotion_text")
    public String mPromotionText;

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffersItem{mPaymentMode='");
        sb.append(this.mPaymentMode);
        sb.append("', mPromotionText=");
        return androidx.camera.camera2.internal.l.t(sb, this.mPromotionText, '}');
    }
}

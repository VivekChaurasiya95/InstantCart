package in.swiggy.android.tejas.payment.model.swiggypay;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPayMeta;", "Ljava/io/Serializable;", "", "iconUrl", "Ljava/lang/String;", "getIconUrl", "()Ljava/lang/String;", "backgroundColor", "getBackgroundColor", "textColor", "getTextColor", "promoMessage", "getPromoMessage", "disableMessage", "getDisableMessage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SplitPayMeta implements Serializable {

    @SerializedName("backgroundColor")
    private final String backgroundColor;

    @SerializedName(alternate = {"disableMessage"}, value = "disable_message")
    private final String disableMessage;

    @SerializedName(alternate = {"iconUrl"}, value = "icon_url")
    private final String iconUrl;

    @SerializedName(alternate = {"promoMsg"}, value = "promo_msg")
    private final String promoMessage;

    @SerializedName("textColor")
    private final String textColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitPayMeta)) {
            return false;
        }
        SplitPayMeta splitPayMeta = (SplitPayMeta) obj;
        return Intrinsics.e(this.iconUrl, splitPayMeta.iconUrl) && Intrinsics.e(this.backgroundColor, splitPayMeta.backgroundColor) && Intrinsics.e(this.textColor, splitPayMeta.textColor) && Intrinsics.e(this.promoMessage, splitPayMeta.promoMessage) && Intrinsics.e(this.disableMessage, splitPayMeta.disableMessage);
    }

    public final int hashCode() {
        String str = this.iconUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promoMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disableMessage;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.iconUrl;
        String str2 = this.backgroundColor;
        String str3 = this.textColor;
        String str4 = this.promoMessage;
        String str5 = this.disableMessage;
        StringBuilder sbW = w.w("SplitPayMeta(iconUrl=", str, ", backgroundColor=", str2, ", textColor=");
        a.z(sbW, str3, ", promoMessage=", str4, ", disableMessage=");
        return l.v(sbW, str5, ")");
    }
}

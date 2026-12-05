package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/ActionDataModel;", "Ljava/io/Serializable;", "", PaymentConstants.Event.SCREEN, "Ljava/lang/String;", "getScreen", "()Ljava/lang/String;", "code", "getCode", "", "refresh", "Ljava/lang/Boolean;", "getRefresh", "()Ljava/lang/Boolean;", "orderID", "getOrderID", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ActionDataModel implements Serializable {

    @SerializedName("code")
    private final String code;

    @SerializedName(alternate = {"orderId"}, value = "order_id")
    private final String orderID;

    @SerializedName("refresh")
    private final Boolean refresh;

    @SerializedName(PaymentConstants.Event.SCREEN)
    private final String screen;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionDataModel)) {
            return false;
        }
        ActionDataModel actionDataModel = (ActionDataModel) obj;
        return Intrinsics.e(this.screen, actionDataModel.screen) && Intrinsics.e(this.code, actionDataModel.code) && Intrinsics.e(this.refresh, actionDataModel.refresh) && Intrinsics.e(this.orderID, actionDataModel.orderID);
    }

    public final int hashCode() {
        String str = this.screen;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.code;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.refresh;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.orderID;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.screen;
        String str2 = this.code;
        Boolean bool = this.refresh;
        String str3 = this.orderID;
        StringBuilder sbW = w.w("ActionDataModel(screen=", str, ", code=", str2, ", refresh=");
        sbW.append(bool);
        sbW.append(", orderID=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }
}

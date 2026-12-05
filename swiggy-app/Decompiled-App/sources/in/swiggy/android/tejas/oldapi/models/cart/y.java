package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/y;", "", "", "noDeliveryNotification", "Z", "getNoDeliveryNotification", "()Z", "editNotAllowed", "getEditNotAllowed", "cancellationFeeDisabled", "getCancellationFeeDisabled", "cancelNotAllowed", "getCancelNotAllowed", "surgeFeeOverride", "getSurgeFeeOverride", "reorderNotAllowed", "getReorderNotAllowed", "showCutleryOptInWidget", "getShowCutleryOptInWidget", "externalCartValidation", "getExternalCartValidation", "externalRelayInfo", "getExternalRelayInfo", "selfDelivery", "getSelfDelivery", "selfDeliveryV2", "getSelfDeliveryV2", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class y {

    @SerializedName("no_delivery_notification")
    private final boolean noDeliveryNotification = false;

    @SerializedName("edit_not_allowed")
    private final boolean editNotAllowed = false;

    @SerializedName("cancellation_fee_disabled")
    private final boolean cancellationFeeDisabled = false;

    @SerializedName("cancel_not_allowed")
    private final boolean cancelNotAllowed = false;

    @SerializedName("surge_fee_override")
    private final boolean surgeFeeOverride = false;

    @SerializedName("reorder_not_allowed")
    private final boolean reorderNotAllowed = false;

    @SerializedName("show_cutlery_opt_in_widget")
    private final boolean showCutleryOptInWidget = false;

    @SerializedName("external_cart_validation")
    private final boolean externalCartValidation = false;

    @SerializedName("external_relay_info")
    private final boolean externalRelayInfo = false;

    @SerializedName("self_delivery")
    private final boolean selfDelivery = false;

    @SerializedName("self_delivery_v2")
    private final boolean selfDeliveryV2 = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.noDeliveryNotification == yVar.noDeliveryNotification && this.editNotAllowed == yVar.editNotAllowed && this.cancellationFeeDisabled == yVar.cancellationFeeDisabled && this.cancelNotAllowed == yVar.cancelNotAllowed && this.surgeFeeOverride == yVar.surgeFeeOverride && this.reorderNotAllowed == yVar.reorderNotAllowed && this.showCutleryOptInWidget == yVar.showCutleryOptInWidget && this.externalCartValidation == yVar.externalCartValidation && this.externalRelayInfo == yVar.externalRelayInfo && this.selfDelivery == yVar.selfDelivery && this.selfDeliveryV2 == yVar.selfDeliveryV2;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.selfDeliveryV2) + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.noDeliveryNotification) * 31, 31, this.editNotAllowed), 31, this.cancellationFeeDisabled), 31, this.cancelNotAllowed), 31, this.surgeFeeOverride), 31, this.reorderNotAllowed), 31, this.showCutleryOptInWidget), 31, this.externalCartValidation), 31, this.externalRelayInfo), 31, this.selfDelivery);
    }

    public final String toString() {
        boolean z = this.noDeliveryNotification;
        boolean z2 = this.editNotAllowed;
        boolean z3 = this.cancellationFeeDisabled;
        boolean z4 = this.cancelNotAllowed;
        boolean z5 = this.surgeFeeOverride;
        boolean z6 = this.reorderNotAllowed;
        boolean z7 = this.showCutleryOptInWidget;
        boolean z8 = this.externalCartValidation;
        boolean z9 = this.externalRelayInfo;
        boolean z10 = this.selfDelivery;
        boolean z11 = this.selfDeliveryV2;
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("MroCartConfigurations(noDeliveryNotification=", ", editNotAllowed=", ", cancellationFeeDisabled=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", cancelNotAllowed=", z4, ", surgeFeeOverride=");
        com.airbnb.lottie.compose.a.A(sbQ, z5, ", reorderNotAllowed=", z6, ", showCutleryOptInWidget=");
        com.airbnb.lottie.compose.a.A(sbQ, z7, ", externalCartValidation=", z8, ", externalRelayInfo=");
        com.airbnb.lottie.compose.a.A(sbQ, z9, ", selfDelivery=", z10, ", selfDeliveryV2=");
        return defpackage.w.q(sbQ, z11, ")");
    }
}

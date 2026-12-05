package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.payment.model.payment.models.PaymentMetaModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/ActionModel;", "Ljava/io/Serializable;", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "actionType", "getActionType", "displayName", "getDisplayName", "Lin/swiggy/android/tejas/payment/model/placeorder/ActionDataModel;", "actionData", "Lin/swiggy/android/tejas/payment/model/placeorder/ActionDataModel;", "getActionData", "()Lin/swiggy/android/tejas/payment/model/placeorder/ActionDataModel;", "Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "meta", "Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "getMeta", "()Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ActionModel implements Serializable {

    @SerializedName(alternate = {"actionData"}, value = "action_data")
    private final ActionDataModel actionData;

    @SerializedName(alternate = {"actionType"}, value = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE)
    private final String actionType;

    @SerializedName(alternate = {"displayName"}, value = "display_name")
    private final String displayName;

    @SerializedName("meta")
    private final PaymentMetaModel meta;

    @SerializedName("name")
    private final String name;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionModel)) {
            return false;
        }
        ActionModel actionModel = (ActionModel) obj;
        return Intrinsics.e(this.name, actionModel.name) && Intrinsics.e(this.actionType, actionModel.actionType) && Intrinsics.e(this.displayName, actionModel.displayName) && Intrinsics.e(this.actionData, actionModel.actionData) && Intrinsics.e(this.meta, actionModel.meta);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ActionDataModel actionDataModel = this.actionData;
        int iHashCode4 = (iHashCode3 + (actionDataModel == null ? 0 : actionDataModel.hashCode())) * 31;
        PaymentMetaModel paymentMetaModel = this.meta;
        return iHashCode4 + (paymentMetaModel != null ? paymentMetaModel.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.actionType;
        String str3 = this.displayName;
        ActionDataModel actionDataModel = this.actionData;
        PaymentMetaModel paymentMetaModel = this.meta;
        StringBuilder sbW = w.w("ActionModel(name=", str, ", actionType=", str2, ", displayName=");
        sbW.append(str3);
        sbW.append(", actionData=");
        sbW.append(actionDataModel);
        sbW.append(", meta=");
        sbW.append(paymentMetaModel);
        sbW.append(")");
        return sbW.toString();
    }
}

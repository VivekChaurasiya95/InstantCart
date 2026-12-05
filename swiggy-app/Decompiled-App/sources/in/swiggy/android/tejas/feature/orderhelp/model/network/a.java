package in.swiggy.android.tejas.feature.orderhelp.model.network;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/network/a;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "layerConversationId", "getLayerConversationId", "setLayerConversationId", "layerUserId", "getLayerUserId", "setLayerUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "getUserId", "setUserId", "status", "getStatus", "setStatus", "state", "getState", "setState", "subject", "getSubject", "setSubject", "", "createdAt", "J", "getCreatedAt", "()J", "setCreatedAt", "(J)V", "updatedAt", "getUpdatedAt", "setUpdatedAt", "issueId", "getIssueId", "setIssueId", "orderId", "getOrderId", "setOrderId", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/i;", PaymentConstants.ORDER_DETAILS_CAMEL, "Lin/swiggy/android/tejas/feature/orderhelp/model/network/i;", "getOrderDetails", "()Lin/swiggy/android/tejas/feature/orderhelp/model/network/i;", "setOrderDetails", "(Lin/swiggy/android/tejas/feature/orderhelp/model/network/i;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("id")
    private String id = null;

    @SerializedName("layerConversationId")
    private String layerConversationId = null;

    @SerializedName("layerUserId")
    private String layerUserId = null;

    @SerializedName(AnalyticsAttribute.USER_ID_ATTRIBUTE)
    private String userId = null;

    @SerializedName("status")
    private String status = null;

    @SerializedName("state")
    private String state = null;

    @SerializedName("subject")
    private String subject = null;

    @SerializedName("createdAt")
    private long createdAt = 0;

    @SerializedName("updatedAt")
    private long updatedAt = 0;

    @SerializedName("issueId")
    private String issueId = null;

    @SerializedName("orderId")
    private String orderId = null;

    @SerializedName(PaymentConstants.ORDER_DETAILS_CAMEL)
    private i orderDetails = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.layerConversationId, aVar.layerConversationId) && Intrinsics.e(this.layerUserId, aVar.layerUserId) && Intrinsics.e(this.userId, aVar.userId) && Intrinsics.e(this.status, aVar.status) && Intrinsics.e(this.state, aVar.state) && Intrinsics.e(this.subject, aVar.subject) && this.createdAt == aVar.createdAt && this.updatedAt == aVar.updatedAt && Intrinsics.e(this.issueId, aVar.issueId) && Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.orderDetails, aVar.orderDetails);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.layerConversationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.layerUserId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.state;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subject;
        int iC = androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.createdAt), 31, this.updatedAt);
        String str8 = this.issueId;
        int iHashCode7 = (iC + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.orderId;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        i iVar = this.orderDetails;
        return iHashCode8 + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.layerConversationId;
        String str3 = this.layerUserId;
        String str4 = this.userId;
        String str5 = this.status;
        String str6 = this.state;
        String str7 = this.subject;
        long j2 = this.createdAt;
        long j3 = this.updatedAt;
        String str8 = this.issueId;
        String str9 = this.orderId;
        i iVar = this.orderDetails;
        StringBuilder sbW = w.w("Conversation(id=", str, ", layerConversationId=", str2, ", layerUserId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", userId=", str4, ", status=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", state=", str6, ", subject=");
        com.appsflyer.internal.k.r(j2, str7, ", createdAt=", sbW);
        androidx.camera.camera2.internal.l.C(j3, ", updatedAt=", ", issueId=", sbW);
        androidx.compose.ui.unit.a.z(sbW, str8, ", orderId=", str9, ", orderDetails=");
        sbW.append(iVar);
        sbW.append(")");
        return sbW.toString();
    }
}

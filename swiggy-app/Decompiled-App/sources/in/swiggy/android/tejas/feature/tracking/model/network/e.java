package in.swiggy.android.tejas.feature.tracking.model.network;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.timeline.model.IntermediateMarkerPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lin/swiggy/android/tejas/feature/tracking/model/network/e;", "", "", "id", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "", "clientOrderId", "Ljava/lang/String;", "getClientOrderId", "()Ljava/lang/String;", "setClientOrderId", "(Ljava/lang/String;)V", "", "etaInMinutes", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "setEtaInMinutes", "(Ljava/lang/Integer;)V", "", "showRouteLines", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "setShowRouteLines", "(Ljava/lang/Boolean;)V", "", "Lin/swiggy/android/tejas/feature/timeline/model/IntermediateMarkerPoint;", "intermediatePoints", "Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/util/List;", "setIntermediatePoints", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/tracking/model/network/a;", "deDetails", "Lin/swiggy/android/tejas/feature/tracking/model/network/a;", "a", "()Lin/swiggy/android/tejas/feature/tracking/model/network/a;", "setDeDetails", "(Lin/swiggy/android/tejas/feature/tracking/model/network/a;)V", "Lin/swiggy/android/tejas/feature/tracking/model/network/d;", "etaDetails", "Lin/swiggy/android/tejas/feature/tracking/model/network/d;", "b", "()Lin/swiggy/android/tejas/feature/tracking/model/network/d;", "setEtaDetails", "(Lin/swiggy/android/tejas/feature/tracking/model/network/d;)V", "Lin/swiggy/android/tejas/feature/tracking/model/network/b;", PaymentConstants.ORDER_DETAILS_CAMEL, "Lin/swiggy/android/tejas/feature/tracking/model/network/b;", "e", "()Lin/swiggy/android/tejas/feature/tracking/model/network/b;", "setOrderDetails", "(Lin/swiggy/android/tejas/feature/tracking/model/network/b;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("id")
    private Long id = null;

    @SerializedName("client_order_id")
    private String clientOrderId = null;

    @SerializedName("eta_in_minutes")
    private Integer etaInMinutes = null;

    @SerializedName("show_route_lines")
    private Boolean showRouteLines = null;

    @SerializedName("intermediate_points")
    private List<IntermediateMarkerPoint> intermediatePoints = null;

    @SerializedName("de_details")
    private a deDetails = null;

    @SerializedName("eta_details")
    private d etaDetails = null;

    @SerializedName("order_details")
    private b orderDetails = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getDeDetails() {
        return this.deDetails;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getEtaDetails() {
        return this.etaDetails;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getEtaInMinutes() {
        return this.etaInMinutes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getIntermediatePoints() {
        return this.intermediatePoints;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getOrderDetails() {
        return this.orderDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.id, eVar.id) && Intrinsics.e(this.clientOrderId, eVar.clientOrderId) && Intrinsics.e(this.etaInMinutes, eVar.etaInMinutes) && Intrinsics.e(this.showRouteLines, eVar.showRouteLines) && Intrinsics.e(this.intermediatePoints, eVar.intermediatePoints) && Intrinsics.e(this.deDetails, eVar.deDetails) && Intrinsics.e(this.etaDetails, eVar.etaDetails) && Intrinsics.e(this.orderDetails, eVar.orderDetails);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getShowRouteLines() {
        return this.showRouteLines;
    }

    public final int hashCode() {
        Long l2 = this.id;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.clientOrderId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.etaInMinutes;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.showRouteLines;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<IntermediateMarkerPoint> list = this.intermediatePoints;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        a aVar = this.deDetails;
        int iHashCode6 = (iHashCode5 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d dVar = this.etaDetails;
        int iHashCode7 = (iHashCode6 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        b bVar = this.orderDetails;
        return iHashCode7 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrackingResponse(id=" + this.id + ", clientOrderId=" + this.clientOrderId + ", etaInMinutes=" + this.etaInMinutes + ", showRouteLines=" + this.showRouteLines + ", intermediatePoints=" + this.intermediatePoints + ", deDetails=" + this.deDetails + ", etaDetails=" + this.etaDetails + ", orderDetails=" + this.orderDetails + ")";
    }
}

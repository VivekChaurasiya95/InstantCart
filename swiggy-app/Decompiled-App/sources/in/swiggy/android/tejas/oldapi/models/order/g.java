package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001a\u0010#\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/g;", "", "", "trainNumber", "Ljava/lang/String;", "getTrainNumber", "()Ljava/lang/String;", "pnrNumber", "getPnrNumber", "coachNumber", "getCoachNumber", "berth", "getBerth", "stationCode", "getStationCode", "stationName", "getStationName", "platformNumber", "getPlatformNumber", "", "arrivalTime", "Ljava/lang/Long;", "getArrivalTime", "()Ljava/lang/Long;", "departureTime", "getDepartureTime", "haltDuration", "getHaltDuration", "trainOrderTime", "getTrainOrderTime", "userMobileNumber", "getUserMobileNumber", "irctcOrderId", "b", "", "failedIRCTCOrder", "Z", "a", "()Z", "trainName", "getTrainName", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("train_number")
    private final String trainNumber = null;

    @SerializedName("pnr_number")
    private final String pnrNumber = null;

    @SerializedName("coach_number")
    private final String coachNumber = null;

    @SerializedName("berth")
    private final String berth = null;

    @SerializedName("station_code")
    private final String stationCode = null;

    @SerializedName("station_name")
    private final String stationName = null;

    @SerializedName("platform_number")
    private final String platformNumber = null;

    @SerializedName("arrival_time")
    private final Long arrivalTime = null;

    @SerializedName("departure_time")
    private final Long departureTime = null;

    @SerializedName("halt_duration")
    private final Long haltDuration = null;

    @SerializedName("train_order_time")
    private final Long trainOrderTime = null;

    @SerializedName("user_mobile_number")
    private final String userMobileNumber = null;

    @SerializedName("irctc_order_id")
    private final String irctcOrderId = null;

    @SerializedName("failedIRCTCOrder")
    private final boolean failedIRCTCOrder = false;

    @SerializedName("train_name")
    private final String trainName = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFailedIRCTCOrder() {
        return this.failedIRCTCOrder;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIrctcOrderId() {
        return this.irctcOrderId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.trainNumber, gVar.trainNumber) && Intrinsics.e(this.pnrNumber, gVar.pnrNumber) && Intrinsics.e(this.coachNumber, gVar.coachNumber) && Intrinsics.e(this.berth, gVar.berth) && Intrinsics.e(this.stationCode, gVar.stationCode) && Intrinsics.e(this.stationName, gVar.stationName) && Intrinsics.e(this.platformNumber, gVar.platformNumber) && Intrinsics.e(this.arrivalTime, gVar.arrivalTime) && Intrinsics.e(this.departureTime, gVar.departureTime) && Intrinsics.e(this.haltDuration, gVar.haltDuration) && Intrinsics.e(this.trainOrderTime, gVar.trainOrderTime) && Intrinsics.e(this.userMobileNumber, gVar.userMobileNumber) && Intrinsics.e(this.irctcOrderId, gVar.irctcOrderId) && this.failedIRCTCOrder == gVar.failedIRCTCOrder && Intrinsics.e(this.trainName, gVar.trainName);
    }

    public final int hashCode() {
        String str = this.trainNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pnrNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coachNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.berth;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.stationCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.stationName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.platformNumber;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l2 = this.arrivalTime;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.departureTime;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.haltDuration;
        int iHashCode10 = (iHashCode9 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.trainOrderTime;
        int iHashCode11 = (iHashCode10 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str8 = this.userMobileNumber;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.irctcOrderId;
        int iC = w.c((iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.failedIRCTCOrder);
        String str10 = this.trainName;
        return iC + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        String str = this.trainNumber;
        String str2 = this.pnrNumber;
        String str3 = this.coachNumber;
        String str4 = this.berth;
        String str5 = this.stationCode;
        String str6 = this.stationName;
        String str7 = this.platformNumber;
        Long l2 = this.arrivalTime;
        Long l3 = this.departureTime;
        Long l4 = this.haltDuration;
        Long l5 = this.trainOrderTime;
        String str8 = this.userMobileNumber;
        String str9 = this.irctcOrderId;
        boolean z = this.failedIRCTCOrder;
        String str10 = this.trainName;
        StringBuilder sbW = w.w("IrctcData(trainNumber=", str, ", pnrNumber=", str2, ", coachNumber=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", berth=", str4, ", stationCode=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", stationName=", str6, ", platformNumber=");
        sbW.append(str7);
        sbW.append(", arrivalTime=");
        sbW.append(l2);
        sbW.append(", departureTime=");
        sbW.append(l3);
        sbW.append(", haltDuration=");
        sbW.append(l4);
        sbW.append(", trainOrderTime=");
        sbW.append(l5);
        sbW.append(", userMobileNumber=");
        sbW.append(str8);
        sbW.append(", irctcOrderId=");
        androidx.compose.ui.unit.a.A(sbW, str9, ", failedIRCTCOrder=", z, ", trainName=");
        return androidx.camera.camera2.internal.l.v(sbW, str10, ")");
    }
}

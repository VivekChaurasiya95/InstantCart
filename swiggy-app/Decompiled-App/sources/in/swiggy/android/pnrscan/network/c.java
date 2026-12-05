package in.swiggy.android.pnrscan.network;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/pnrscan/network/c;", "", "", "a", "Ljava/lang/String;", "getFlowType", "()Ljava/lang/String;", "flowType", "b", "pnr", "c", "getTrainNumber", "trainNumber", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getPassengerName", "passengerName", "e", "getDateOfJourney", "dateOfJourney", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("flowType")
    private final String flowType = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pnr")
    private final String pnr = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("train_number")
    private final String trainNumber = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("passenger_name")
    private final String passengerName = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("date_of_journey")
    private final String dateOfJourney = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPnr() {
        return this.pnr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.flowType, cVar.flowType) && Intrinsics.e(this.pnr, cVar.pnr) && Intrinsics.e(this.trainNumber, cVar.trainNumber) && Intrinsics.e(this.passengerName, cVar.passengerName) && Intrinsics.e(this.dateOfJourney, cVar.dateOfJourney);
    }

    public final int hashCode() {
        String str = this.flowType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pnr;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trainNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.passengerName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dateOfJourney;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.flowType;
        String str2 = this.pnr;
        String str3 = this.trainNumber;
        String str4 = this.passengerName;
        String str5 = this.dateOfJourney;
        StringBuilder sbW = w.w("PnrAnalyzeResponse(flowType=", str, ", pnr=", str2, ", trainNumber=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", passengerName=", str4, ", dateOfJourney=");
        return l.v(sbW, str5, ")");
    }
}

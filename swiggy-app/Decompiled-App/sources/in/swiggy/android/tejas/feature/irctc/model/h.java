package in.swiggy.android.tejas.feature.irctc.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/model/h;", "", "", "stationId", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "stationName", "e", "arrivalTimeStamp", "a", "", "isSelected", "Z", "f", "()Z", "favouriteBadge", "b", "Lin/swiggy/android/tejas/feature/irctc/model/i;", "serviceability", "Lin/swiggy/android/tejas/feature/irctc/model/i;", "c", "()Lin/swiggy/android/tejas/feature/irctc/model/i;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("arrival_time_stamp")
    @NotNull
    private final String arrivalTimeStamp;

    @SerializedName("favourite_badge")
    private final String favouriteBadge;

    @SerializedName("is_selected")
    private final boolean isSelected;

    @SerializedName("serviceability")
    private final i serviceability;

    @SerializedName("station_id")
    @NotNull
    private final String stationId;

    @SerializedName("station_name")
    @NotNull
    private final String stationName;

    public h(String str, String str2, String str3, boolean z, String str4, i iVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.stationId = str;
        this.stationName = str2;
        this.arrivalTimeStamp = str3;
        this.isSelected = z;
        this.favouriteBadge = str4;
        this.serviceability = iVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getArrivalTimeStamp() {
        return this.arrivalTimeStamp;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFavouriteBadge() {
        return this.favouriteBadge;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final i getServiceability() {
        return this.serviceability;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStationId() {
        return this.stationId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.stationId, hVar.stationId) && Intrinsics.e(this.stationName, hVar.stationName) && Intrinsics.e(this.arrivalTimeStamp, hVar.arrivalTimeStamp) && this.isSelected == hVar.isSelected && Intrinsics.e(this.favouriteBadge, hVar.favouriteBadge) && Intrinsics.e(this.serviceability, hVar.serviceability);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final int hashCode() {
        int iC = w.c(w.b(w.b(this.stationId.hashCode() * 31, 31, this.stationName), 31, this.arrivalTimeStamp), 31, this.isSelected);
        String str = this.favouriteBadge;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        i iVar = this.serviceability;
        return iHashCode + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.stationId;
        String str2 = this.stationName;
        String str3 = this.arrivalTimeStamp;
        boolean z = this.isSelected;
        String str4 = this.favouriteBadge;
        i iVar = this.serviceability;
        StringBuilder sbW = w.w("IrctcStationData(stationId=", str, ", stationName=", str2, ", arrivalTimeStamp=");
        androidx.compose.ui.unit.a.A(sbW, str3, ", isSelected=", z, ", favouriteBadge=");
        sbW.append(str4);
        sbW.append(", serviceability=");
        sbW.append(iVar);
        sbW.append(")");
        return sbW.toString();
    }
}

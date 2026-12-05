package in.swiggy.android.tejas.feature.discovery.pageskeleton.aggregated;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/aggregated/a;", "", "", "tid", "Ljava/lang/String;", "getTid", "()Ljava/lang/String;", "sid", "getSid", CLConstants.SALT_FIELD_DEVICE_ID, "getDeviceId", "", "bcpMode", "Ljava/lang/Boolean;", "getBcpMode", "()Ljava/lang/Boolean;", "requestId", "a", "encodedLocationCtx", "getEncodedLocationCtx", "encodedLoyaltyCtx", "getEncodedLoyaltyCtx", "firstPsegmentId", "getFirstPsegmentId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("bcp_mode")
    private final Boolean bcpMode;

    @SerializedName("device_id")
    private final String deviceId;

    @SerializedName("encoded_location_ctx")
    private final String encodedLocationCtx;

    @SerializedName("encoded_loyalty_ctx")
    private final String encodedLoyaltyCtx;

    @SerializedName("first_psegment_id")
    private final String firstPsegmentId;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)
    private final String requestId;
    private final String sid;
    private final String tid;

    public a(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7) {
        this.tid = str;
        this.sid = str2;
        this.deviceId = str3;
        this.bcpMode = bool;
        this.requestId = str4;
        this.encodedLocationCtx = str5;
        this.encodedLoyaltyCtx = str6;
        this.firstPsegmentId = str7;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.tid, aVar.tid) && Intrinsics.e(this.sid, aVar.sid) && Intrinsics.e(this.deviceId, aVar.deviceId) && Intrinsics.e(this.bcpMode, aVar.bcpMode) && Intrinsics.e(this.requestId, aVar.requestId) && Intrinsics.e(this.encodedLocationCtx, aVar.encodedLocationCtx) && Intrinsics.e(this.encodedLoyaltyCtx, aVar.encodedLoyaltyCtx) && Intrinsics.e(this.firstPsegmentId, aVar.firstPsegmentId);
    }

    public final int hashCode() {
        String str = this.tid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.bcpMode;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.requestId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.encodedLocationCtx;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.encodedLoyaltyCtx;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.firstPsegmentId;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        String str = this.tid;
        String str2 = this.sid;
        String str3 = this.deviceId;
        Boolean bool = this.bcpMode;
        String str4 = this.requestId;
        String str5 = this.encodedLocationCtx;
        String str6 = this.encodedLoyaltyCtx;
        String str7 = this.firstPsegmentId;
        StringBuilder sbW = w.w("MetaResponse(tid=", str, ", sid=", str2, ", deviceId=");
        k.B(sbW, str3, ", bcpMode=", bool, ", requestId=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", encodedLocationCtx=", str5, ", encodedLoyaltyCtx=");
        return l.w(sbW, str6, ", firstPsegmentId=", str7, ")");
    }

    public a() {
        this(null, null, null, null, null, null, null, null);
    }
}

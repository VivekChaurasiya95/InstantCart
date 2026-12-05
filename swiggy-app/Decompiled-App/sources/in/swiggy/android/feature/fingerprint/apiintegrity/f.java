package in.swiggy.android.feature.fingerprint.apiintegrity;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/feature/fingerprint/apiintegrity/f;", "", "Lin/swiggy/android/feature/fingerprint/apiintegrity/c;", "a", "Lin/swiggy/android/feature/fingerprint/apiintegrity/c;", "getAccountDetails", "()Lin/swiggy/android/feature/fingerprint/apiintegrity/c;", "accountDetails", "Lin/swiggy/android/feature/fingerprint/apiintegrity/i;", "b", "Lin/swiggy/android/feature/fingerprint/apiintegrity/i;", "getAppIntegrity", "()Lin/swiggy/android/feature/fingerprint/apiintegrity/i;", "appIntegrity", "Lin/swiggy/android/feature/fingerprint/apiintegrity/l;", "c", "Lin/swiggy/android/feature/fingerprint/apiintegrity/l;", "getDeviceIntegrity", "()Lin/swiggy/android/feature/fingerprint/apiintegrity/l;", "deviceIntegrity", "Lin/swiggy/android/feature/fingerprint/apiintegrity/o;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/feature/fingerprint/apiintegrity/o;", "getRequestDetails", "()Lin/swiggy/android/feature/fingerprint/apiintegrity/o;", "requestDetails", "Companion", "in/swiggy/android/feature/fingerprint/apiintegrity/d", "in/swiggy/android/feature/fingerprint/apiintegrity/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("accountDetails")
    private final c accountDetails;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("appIntegrity")
    private final i appIntegrity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("deviceIntegrity")
    private final l deviceIntegrity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("requestDetails")
    private final o requestDetails;

    public /* synthetic */ f(int i2, c cVar, i iVar, l lVar, o oVar) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, d.f48815a.getDescriptor());
            throw null;
        }
        this.accountDetails = cVar;
        this.appIntegrity = iVar;
        this.deviceIntegrity = lVar;
        this.requestDetails = oVar;
    }

    public static final /* synthetic */ void a(f fVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.i(serialDescriptor, 0, a.f48813a, fVar.accountDetails);
        bVar.i(serialDescriptor, 1, g.f48819a, fVar.appIntegrity);
        bVar.i(serialDescriptor, 2, j.f48824a, fVar.deviceIntegrity);
        bVar.i(serialDescriptor, 3, m.f48826a, fVar.requestDetails);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.accountDetails, fVar.accountDetails) && Intrinsics.e(this.appIntegrity, fVar.appIntegrity) && Intrinsics.e(this.deviceIntegrity, fVar.deviceIntegrity) && Intrinsics.e(this.requestDetails, fVar.requestDetails);
    }

    public final int hashCode() {
        c cVar = this.accountDetails;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        i iVar = this.appIntegrity;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        l lVar = this.deviceIntegrity;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        o oVar = this.requestDetails;
        return iHashCode3 + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "ApiIntegrityResponse(accountDetails=" + this.accountDetails + ", appIntegrity=" + this.appIntegrity + ", deviceIntegrity=" + this.deviceIntegrity + ", requestDetails=" + this.requestDetails + ")";
    }
}

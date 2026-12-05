package in.swiggy.android.feature.fingerprint.apiintegrity;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0002\u0015\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/feature/fingerprint/apiintegrity/i;", "", "", "a", "Ljava/lang/String;", "getAppRecognitionVerdict", "()Ljava/lang/String;", "appRecognitionVerdict", "", "b", "Ljava/util/List;", "getCertificateSha256Digest", "()Ljava/util/List;", "certificateSha256Digest", "c", "getPackageName", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getVersionCode", "versionCode", "Companion", "in/swiggy/android/feature/fingerprint/apiintegrity/g", "in/swiggy/android/feature/fingerprint/apiintegrity/h", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f48820e = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.feature.collection.compose.a(11)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("appRecognitionVerdict")
    private final String appRecognitionVerdict;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("certificateSha256Digest")
    private final List<String> certificateSha256Digest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME)
    private final String packageName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("versionCode")
    private final String versionCode;

    public /* synthetic */ i(int i2, String str, String str2, String str3, List list) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, g.f48819a.getDescriptor());
            throw null;
        }
        this.appRecognitionVerdict = str;
        this.certificateSha256Digest = list;
        this.packageName = str2;
        this.versionCode = str3;
    }

    public static final /* synthetic */ void a(i iVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, iVar.appRecognitionVerdict);
        bVar.i(serialDescriptor, 1, (kotlinx.serialization.h) f48820e[1].getF87262a(), iVar.certificateSha256Digest);
        bVar.i(serialDescriptor, 2, z1Var, iVar.packageName);
        bVar.i(serialDescriptor, 3, z1Var, iVar.versionCode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.appRecognitionVerdict, iVar.appRecognitionVerdict) && Intrinsics.e(this.certificateSha256Digest, iVar.certificateSha256Digest) && Intrinsics.e(this.packageName, iVar.packageName) && Intrinsics.e(this.versionCode, iVar.versionCode);
    }

    public final int hashCode() {
        String str = this.appRecognitionVerdict;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.certificateSha256Digest;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.packageName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.versionCode;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.appRecognitionVerdict;
        List<String> list = this.certificateSha256Digest;
        return androidx.camera.camera2.internal.l.w(a1.q("AppIntegrity(appRecognitionVerdict=", str, ", certificateSha256Digest=", list, ", packageName="), this.packageName, ", versionCode=", this.versionCode, ")");
    }
}

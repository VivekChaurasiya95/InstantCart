package in.swiggy.android.feature.fingerprint.apiintegrity;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000f\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/feature/fingerprint/apiintegrity/o;", "", "", "a", "Ljava/lang/String;", "getNonce", "()Ljava/lang/String;", "nonce", "b", "getRequestPackageName", "requestPackageName", "c", "getTimestampMillis", "timestampMillis", "Companion", "in/swiggy/android/feature/fingerprint/apiintegrity/m", "in/swiggy/android/feature/fingerprint/apiintegrity/n", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nonce")
    private final String nonce;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("requestPackageName")
    private final String requestPackageName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("timestampMillis")
    private final String timestampMillis;

    public /* synthetic */ o(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, m.f48826a.getDescriptor());
            throw null;
        }
        this.nonce = str;
        this.requestPackageName = str2;
        this.timestampMillis = str3;
    }

    public static final /* synthetic */ void a(o oVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, oVar.nonce);
        bVar.i(serialDescriptor, 1, z1Var, oVar.requestPackageName);
        bVar.i(serialDescriptor, 2, z1Var, oVar.timestampMillis);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.nonce, oVar.nonce) && Intrinsics.e(this.requestPackageName, oVar.requestPackageName) && Intrinsics.e(this.timestampMillis, oVar.timestampMillis);
    }

    public final int hashCode() {
        String str = this.nonce;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestPackageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.timestampMillis;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.nonce;
        String str2 = this.requestPackageName;
        return androidx.camera.camera2.internal.l.v(w.w("RequestDetails(nonce=", str, ", requestPackageName=", str2, ", timestampMillis="), this.timestampMillis, ")");
    }
}

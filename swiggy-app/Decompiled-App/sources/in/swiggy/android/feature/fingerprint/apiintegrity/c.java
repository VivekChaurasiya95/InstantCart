package in.swiggy.android.feature.fingerprint.apiintegrity;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u0000 \b2\u00020\u0001:\u0002\t\nR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/feature/fingerprint/apiintegrity/c;", "", "", "a", "Ljava/lang/String;", "getAppLicensingVerdict", "()Ljava/lang/String;", "appLicensingVerdict", "Companion", "in/swiggy/android/feature/fingerprint/apiintegrity/a", "in/swiggy/android/feature/fingerprint/apiintegrity/b", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("appLicensingVerdict")
    private final String appLicensingVerdict;

    public /* synthetic */ c(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.appLicensingVerdict = str;
        } else {
            a2.b(i2, 1, a.f48813a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.appLicensingVerdict, ((c) obj).appLicensingVerdict);
    }

    public final int hashCode() {
        String str = this.appLicensingVerdict;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("AccountDetails(appLicensingVerdict=", this.appLicensingVerdict, ")");
    }
}

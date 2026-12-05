package in.swiggy.android.tejas.feature.auth.models;

import androidx.camera.camera2.internal.l;
import com.swiggy.tns.duplix.v1.CloningSignals;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final CloningSignals cloningSignals;

    @NotNull
    private final String deviceManufacturer;

    @NotNull
    private final String deviceModelName;

    @NotNull
    private final String otp;

    @NotNull
    private final String otpSource;

    public b(CloningSignals cloningSignals, String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.cloningSignals = cloningSignals;
        this.otp = str;
        this.otpSource = str2;
        this.deviceManufacturer = str3;
        this.deviceModelName = str4;
    }

    public final CloningSignals a() {
        return this.cloningSignals;
    }

    public final String b() {
        return this.deviceManufacturer;
    }

    public final String c() {
        return this.deviceModelName;
    }

    public final String d() {
        return this.otp;
    }

    public final String e() {
        return this.otpSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.cloningSignals, bVar.cloningSignals) && Intrinsics.e(this.otp, bVar.otp) && Intrinsics.e(this.otpSource, bVar.otpSource) && Intrinsics.e(this.deviceManufacturer, bVar.deviceManufacturer) && Intrinsics.e(this.deviceModelName, bVar.deviceModelName);
    }

    public final int hashCode() {
        return this.deviceModelName.hashCode() + w.b(w.b(w.b(this.cloningSignals.hashCode() * 31, 31, this.otp), 31, this.otpSource), 31, this.deviceManufacturer);
    }

    public final String toString() {
        CloningSignals cloningSignals = this.cloningSignals;
        String str = this.otp;
        String str2 = this.otpSource;
        String str3 = this.deviceManufacturer;
        String str4 = this.deviceModelName;
        StringBuilder sb = new StringBuilder("OtpVerifyData(cloningSignals=");
        sb.append(cloningSignals);
        sb.append(", otp=");
        sb.append(str);
        sb.append(", otpSource=");
        androidx.compose.ui.unit.a.z(sb, str2, ", deviceManufacturer=", str3, ", deviceModelName=");
        return l.v(sb, str4, ")");
    }
}

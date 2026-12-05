package in.swiggy.android.tejas.feature.auth.models;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final boolean appFilesDirPathInvalid;
    private final boolean developerModeEnabled;
    private final boolean deviceModelVmos;
    private final boolean emulatorStatus;

    @NotNull
    private final String packageName;
    private final boolean workProfileEnabled;

    public a(boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5) {
        str.getClass();
        this.appFilesDirPathInvalid = z;
        this.workProfileEnabled = z2;
        this.deviceModelVmos = z3;
        this.developerModeEnabled = z4;
        this.packageName = str;
        this.emulatorStatus = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.appFilesDirPathInvalid == aVar.appFilesDirPathInvalid && this.workProfileEnabled == aVar.workProfileEnabled && this.deviceModelVmos == aVar.deviceModelVmos && this.developerModeEnabled == aVar.developerModeEnabled && Intrinsics.e(this.packageName, aVar.packageName) && this.emulatorStatus == aVar.emulatorStatus;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.emulatorStatus) + w.b(w.c(w.c(w.c(Boolean.hashCode(this.appFilesDirPathInvalid) * 31, 31, this.workProfileEnabled), 31, this.deviceModelVmos), 31, this.developerModeEnabled), 31, this.packageName);
    }

    public final String toString() {
        boolean z = this.appFilesDirPathInvalid;
        boolean z2 = this.workProfileEnabled;
        boolean z3 = this.deviceModelVmos;
        boolean z4 = this.developerModeEnabled;
        String str = this.packageName;
        boolean z5 = this.emulatorStatus;
        StringBuilder sbQ = x0.q("OtpVerifyCloningSignals(appFilesDirPathInvalid=", ", workProfileEnabled=", ", deviceModelVmos=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", developerModeEnabled=", z4, ", packageName=");
        return x0.n(sbQ, str, ", emulatorStatus=", z5, ")");
    }
}

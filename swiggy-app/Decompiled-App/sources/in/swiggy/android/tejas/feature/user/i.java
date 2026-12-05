package in.swiggy.android.tejas.feature.user;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    private final String otp;

    public i(String str) {
        str.getClass();
        this.otp = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.otp, ((i) obj).otp);
    }

    public final int hashCode() {
        return this.otp.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("OTPVerifyForDeleteUserRequest(otp=", this.otp, ")");
    }
}

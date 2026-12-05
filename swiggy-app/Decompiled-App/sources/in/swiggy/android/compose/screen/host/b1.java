package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34661a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34663d;

    public b1(String str, String str2, boolean z, boolean z2) {
        this.f34661a = z;
        this.b = str;
        this.f34662c = z2;
        this.f34663d = str2;
    }

    public static b1 a(b1 b1Var, boolean z, String str, boolean z2, String str2, int i2) {
        if ((i2 & 1) != 0) {
            z = b1Var.f34661a;
        }
        if ((i2 & 2) != 0) {
            str = b1Var.b;
        }
        if ((i2 & 4) != 0) {
            z2 = b1Var.f34662c;
        }
        if ((i2 & 8) != 0) {
            str2 = b1Var.f34663d;
        }
        b1Var.getClass();
        return new b1(str, str2, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f34661a == b1Var.f34661a && Intrinsics.e(this.b, b1Var.b) && this.f34662c == b1Var.f34662c && Intrinsics.e(this.f34663d, b1Var.f34663d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f34661a) * 31;
        String str = this.b;
        int iC = defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f34662c);
        String str2 = this.f34663d;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("AipSavingsReinforcementUi(showLottie=", ", lottieUrl=", this.b, this.f34661a, ", showFallbackImage=");
        sbH.append(this.f34662c);
        sbH.append(", fallbackImageUrl=");
        sbH.append(this.f34663d);
        sbH.append(")");
        return sbH.toString();
    }
}

package in.swiggy.android.composer.feature.referral.data;

import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38254a;
    public final ThemeColorMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38255c;

    public n0(String str, ThemeColorMode themeColorMode, long j2) {
        str.getClass();
        themeColorMode.getClass();
        this.f38254a = str;
        this.b = themeColorMode;
        this.f38255c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f38254a, n0Var.f38254a) && this.b == n0Var.b && androidx.compose.ui.graphics.a0.d(this.f38255c, n0Var.f38255c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f38254a.hashCode() * 31)) * 31;
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f38255c) + iHashCode;
    }

    public final String toString() {
        String strJ = androidx.compose.ui.graphics.a0.j(this.f38255c);
        StringBuilder sb = new StringBuilder("ReferralPageConfigState(title=");
        sb.append(this.f38254a);
        sb.append(", themeColorMode=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        return androidx.camera.camera2.internal.l.v(sb, strJ, ")");
    }
}

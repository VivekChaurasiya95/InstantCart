package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38281a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38282c;

    public t0(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f38281a = str;
        this.b = str2;
        this.f38282c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.e(this.f38281a, t0Var.f38281a) && Intrinsics.e(this.b, t0Var.b) && Intrinsics.e(this.f38282c, t0Var.f38282c);
    }

    public final int hashCode() {
        return this.f38282c.hashCode() + defpackage.w.b(this.f38281a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("ReferralTextInfoState(imageId=", this.f38281a, ", title=", this.b, ", subtitle="), this.f38282c, ")");
    }
}

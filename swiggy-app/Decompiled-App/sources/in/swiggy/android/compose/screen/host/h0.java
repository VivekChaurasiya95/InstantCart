package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34989a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34990c;

    public h0(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f34989a = str;
        this.b = str2;
        this.f34990c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.f34989a, h0Var.f34989a) && Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f34990c, h0Var.f34990c);
    }

    public final int hashCode() {
        return this.f34990c.hashCode() + defpackage.w.b(this.f34989a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("CollectionFtueUiState(lottieUrl=", this.f34989a, ", ctaAssetId=", this.b, ", backgroundColor="), this.f34990c, ")");
    }
}

package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35303a;
    public final String b;

    public n6(String str, String str2) {
        str.getClass();
        this.f35303a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return Intrinsics.e(this.f35303a, n6Var.f35303a) && Intrinsics.e(this.b, n6Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f35303a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("LandingCollectionOfferPopupCta(type=", this.f35303a, ", link=", this.b, ")");
    }
}

package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34997a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34998c;

    public h4(int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f34997a = i2;
        this.b = str;
        this.f34998c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return this.f34997a == h4Var.f34997a && Intrinsics.e(this.b, h4Var.b) && Intrinsics.e(this.f34998c, h4Var.f34998c);
    }

    public final int hashCode() {
        return this.f34998c.hashCode() + defpackage.w.b(Integer.hashCode(this.f34997a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(androidx.compose.ui.unit.a.n(this.f34997a, "FavouritesEmptyStateContent(imageRes=", ", title=", this.b, ", description="), this.f34998c, ")");
    }
}

package in.swiggy.android.widget.menu.horizontal.carousel.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75687a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f75691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75692g;

    public b(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5) {
        this.f75687a = str;
        this.b = str2;
        this.f75688c = str3;
        this.f75689d = str4;
        this.f75690e = str5;
        this.f75691f = z;
        this.f75692g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f75687a.equals(bVar.f75687a) && this.b.equals(bVar.b) && this.f75688c.equals(bVar.f75688c) && this.f75689d.equals(bVar.f75689d) && Intrinsics.e(this.f75690e, bVar.f75690e) && this.f75691f == bVar.f75691f && this.f75692g == bVar.f75692g;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.f75687a.hashCode() * 31, 31, this.b), 31, this.f75688c), 31, this.f75689d);
        String str = this.f75690e;
        return Boolean.hashCode(this.f75692g) + w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f75691f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuHorizontalCarouselDishUiData(id=", this.f75687a, ", title=", this.b, ", creativeId=");
        androidx.compose.ui.unit.a.z(sbW, this.f75688c, ", price=", this.f75689d, ", struckThroughPrice=");
        androidx.compose.ui.unit.a.A(sbW, this.f75690e, ", isAvailable=", this.f75691f, ", isCustomisable=");
        return w.q(sbW, this.f75692g, ")");
    }
}

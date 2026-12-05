package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75559a;
    public final MenuHeaderSocialMarkerIcon b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75564g;

    public k1(String str, MenuHeaderSocialMarkerIcon menuHeaderSocialMarkerIcon, String str2, String str3, String str4, String str5, String str6, int i2) {
        str2 = (i2 & 8) != 0 ? "" : str2;
        str3 = (i2 & 16) != 0 ? "" : str3;
        str4 = (i2 & 32) != 0 ? "" : str4;
        str5 = (i2 & 64) != 0 ? "" : str5;
        str6 = (i2 & 128) != 0 ? "" : str6;
        menuHeaderSocialMarkerIcon.getClass();
        this.f75559a = str;
        this.b = menuHeaderSocialMarkerIcon;
        this.f75560c = str2;
        this.f75561d = str3;
        this.f75562e = str4;
        this.f75563f = str5;
        this.f75564g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return this.f75559a.equals(k1Var.f75559a) && this.b == k1Var.b && this.f75560c.equals(k1Var.f75560c) && this.f75561d.equals(k1Var.f75561d) && this.f75562e.equals(k1Var.f75562e) && this.f75563f.equals(k1Var.f75563f) && this.f75564g.equals(k1Var.f75564g);
    }

    public final int hashCode() {
        return this.f75564g.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c((this.b.hashCode() + (this.f75559a.hashCode() * 31)) * 31, 31, true), 31, this.f75560c), 31, this.f75561d), 31, this.f75562e), 31, this.f75563f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuHeaderSocialMarkerUiData(text=");
        sb.append(this.f75559a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", hideWhenClosingTimerVisible=true, leftIconId=");
        androidx.compose.ui.unit.a.z(sb, this.f75560c, ", infoIconId=", this.f75561d, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sb, this.f75562e, ", lottieUrl=", this.f75563f, ", deeplink=");
        return androidx.camera.camera2.internal.l.v(sb, this.f75564g, ")");
    }
}

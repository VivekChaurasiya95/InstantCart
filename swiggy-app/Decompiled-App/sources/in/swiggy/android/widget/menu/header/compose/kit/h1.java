package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75530a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f75536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f75537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f75538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f75539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f75540l;

    public h1(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f75530a = str;
        this.b = str2;
        this.f75531c = str3;
        this.f75532d = str4;
        this.f75533e = str5;
        this.f75534f = str6;
        this.f75535g = str7;
        this.f75536h = z;
        this.f75537i = z2;
        this.f75538j = z3;
        this.f75539k = z4;
        this.f75540l = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f75530a.equals(h1Var.f75530a) && this.b.equals(h1Var.b) && this.f75531c.equals(h1Var.f75531c) && this.f75532d.equals(h1Var.f75532d) && this.f75533e.equals(h1Var.f75533e) && this.f75534f.equals(h1Var.f75534f) && this.f75535g.equals(h1Var.f75535g) && this.f75536h == h1Var.f75536h && this.f75537i == h1Var.f75537i && this.f75538j == h1Var.f75538j && this.f75539k == h1Var.f75539k && this.f75540l == h1Var.f75540l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75540l) + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f75530a.hashCode() * 31, 31, this.b), 31, this.f75531c), 31, this.f75532d), 31, this.f75533e), 31, this.f75534f), 31, this.f75535g), 31, this.f75536h), 31, this.f75537i), 31, this.f75538j), 31, this.f75539k);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderOrderabilityUiData(title=", this.f75530a, ", subtitle=", this.b, ", startColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f75531c, ", endColor=", this.f75532d, ", message=");
        androidx.compose.ui.unit.a.z(sbW, this.f75533e, ", messageColor=", this.f75534f, ", iconId=");
        androidx.compose.ui.unit.a.A(sbW, this.f75535g, ", showHangingBanner=", this.f75536h, ", showMessage=");
        com.airbnb.lottie.compose.a.A(sbW, this.f75537i, ", useCompactMessageStyle=", this.f75538j, ", hasRestaurantLogo=");
        return com.appsflyer.internal.k.k(sbW, this.f75539k, ", useLightHangingThread=", this.f75540l, ")");
    }
}

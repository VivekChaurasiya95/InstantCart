package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class j9 implements k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35109a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r9 f35111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f35115h;

    public j9(int i2, String str, int i3, r9 r9Var, boolean z, boolean z2, int i4, String str2) {
        this.f35109a = i2;
        this.b = str;
        this.f35110c = i3;
        this.f35111d = r9Var;
        this.f35112e = z;
        this.f35113f = z2;
        this.f35114g = i4;
        this.f35115h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9)) {
            return false;
        }
        j9 j9Var = (j9) obj;
        return this.f35109a == j9Var.f35109a && this.b.equals(j9Var.b) && this.f35110c == j9Var.f35110c && this.f35111d.equals(j9Var.f35111d) && this.f35112e == j9Var.f35112e && this.f35113f == j9Var.f35113f && this.f35114g == j9Var.f35114g && this.f35115h.equals(j9Var.f35115h);
    }

    public final int hashCode() {
        return this.f35115h.hashCode() + androidx.camera.camera2.internal.l.b(this.f35114g, defpackage.w.c(defpackage.w.c((this.f35111d.hashCode() + androidx.camera.camera2.internal.l.b(this.f35110c, defpackage.w.b(Integer.hashCode(this.f35109a) * 31, 31, this.b), 31)) * 31, 31, this.f35112e), 31, this.f35113f), 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f35109a, "MultiCart(itemCount=", ", restaurantName=", this.b, ", activeCartCount=");
        sbN.append(this.f35110c);
        sbN.append(", nudge=");
        sbN.append(this.f35111d);
        sbN.append(", isToing=");
        com.airbnb.lottie.compose.a.A(sbN, this.f35112e, ", useProgressSurfaceTreatment=", this.f35113f, ", shakeRequestKey=");
        return com.google.android.gms.internal.ads.a.h(sbN, this.f35114g, ", cartSetKey=", this.f35115h, ")");
    }
}

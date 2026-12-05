package in.swiggy.android.widget.entity.masthead.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71351a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f71353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f71354e;

    public n(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.f71351a = str;
        this.b = str2;
        this.f71352c = z;
        this.f71353d = z2;
        this.f71354e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f71351a.equals(nVar.f71351a) && this.b.equals(nVar.b) && this.f71352c == nVar.f71352c && this.f71353d == nVar.f71353d && this.f71354e == nVar.f71354e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f71354e) + w.c(w.c(w.b(this.f71351a.hashCode() * 31, 31, this.b), 31, this.f71352c), 31, this.f71353d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MastheadVideoUi(videoId=", this.f71351a, ", thumbnailUrl=", this.b, ", startMuted=");
        com.airbnb.lottie.compose.a.A(sbW, this.f71352c, ", muted=", this.f71353d, ", autoPlay=");
        return w.q(sbW, this.f71354e, ")");
    }
}

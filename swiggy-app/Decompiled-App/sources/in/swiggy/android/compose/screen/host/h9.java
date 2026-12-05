package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class h9 implements k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35010a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35012d;

    public h9(String str, String str2, String str3, String str4) {
        this.f35010a = str;
        this.b = str2;
        this.f35011c = str3;
        this.f35012d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) obj;
        return this.f35010a.equals(h9Var.f35010a) && this.b.equals(h9Var.b) && this.f35011c.equals(h9Var.f35011c) && this.f35012d.equals(h9Var.f35012d);
    }

    public final int hashCode() {
        return this.f35012d.hashCode() + defpackage.w.b(defpackage.w.b(this.f35010a.hashCode() * 31, 31, this.b), 31, this.f35011c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("GroupCart(itemCountText=", this.f35010a, ", subtitle=", this.b, ", ctaTitle="), this.f35011c, ", groupCartId=", this.f35012d, ")");
    }
}

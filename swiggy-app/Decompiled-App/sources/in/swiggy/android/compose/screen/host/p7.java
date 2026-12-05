package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class p7 implements q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35362a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35363c;

    public p7(String str, int i2, int i3) {
        this.f35362a = str;
        this.b = i2;
        this.f35363c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7)) {
            return false;
        }
        p7 p7Var = (p7) obj;
        return this.f35362a.equals(p7Var.f35362a) && this.b == p7Var.b && this.f35363c == p7Var.f35363c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35363c) + androidx.camera.camera2.internal.l.b(this.b, this.f35362a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(androidx.activity.a.r(this.b, "Lottie(url=", this.f35362a, ", assetRes=", ", repeatCount="), this.f35363c, ")");
    }
}

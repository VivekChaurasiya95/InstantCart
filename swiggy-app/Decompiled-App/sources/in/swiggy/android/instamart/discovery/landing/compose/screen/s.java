package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends com.payu.otpparser.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.g f53878e;

    public s(int i2, in.swiggy.android.tejas.g gVar) {
        this.f53877d = i2;
        this.f53878e = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f53877d == sVar.f53877d && this.f53878e.equals(sVar.f53878e);
    }

    public final int hashCode() {
        return this.f53878e.hashCode() + (Integer.hashCode(this.f53877d) * 31);
    }

    public final String toString() {
        return "Failed(index=" + this.f53877d + ", failure=" + this.f53878e + ")";
    }
}

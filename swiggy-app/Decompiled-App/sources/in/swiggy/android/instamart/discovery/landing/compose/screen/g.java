package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53700a;
    public final in.swiggy.android.tejas.g b;

    public g(int i2, in.swiggy.android.tejas.g gVar) {
        this.f53700a = i2;
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f53700a == gVar.f53700a && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f53700a) * 31);
    }

    public final String toString() {
        return "Failed(index=" + this.f53700a + ", failure=" + this.b + ")";
    }
}

package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53675a;
    public final in.swiggy.android.tejas.g b;

    public f(int i2, in.swiggy.android.tejas.g gVar) {
        this.f53675a = i2;
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f53675a == fVar.f53675a && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f53675a) * 31);
    }

    public final String toString() {
        return "Empty(index=" + this.f53675a + ", failure=" + this.b + ")";
    }
}

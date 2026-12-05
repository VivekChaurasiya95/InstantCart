package in.swiggy.android.gridsectionfactory.reverse;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f51721a;
    public final String b;

    public a(int i2, String str) {
        this.f51721a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f51721a == aVar.f51721a && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f51721a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.f51721a, "ReverseLayoutEntry(layoutResId=", ", name=", this.b, ")");
    }
}

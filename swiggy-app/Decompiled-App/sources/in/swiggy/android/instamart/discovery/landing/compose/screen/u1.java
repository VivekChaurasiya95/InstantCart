package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.g f53899a;
    public final in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a b;

    public u1(in.swiggy.android.tejas.g gVar, in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar) {
        this.f53899a = gVar;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return this.f53899a.equals(u1Var.f53899a) && this.b.equals(u1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f53899a.hashCode() * 961);
    }

    public final String toString() {
        return "Failure(response=" + this.f53899a + ", throwable=null, header=" + this.b + ")";
    }
}

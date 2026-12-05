package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.partialcart.a0 f34618a;
    public final in.swiggy.android.partialcart.w b;

    public a1(in.swiggy.android.partialcart.a0 a0Var, in.swiggy.android.partialcart.w wVar) {
        this.f34618a = a0Var;
        this.b = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f34618a.equals(a1Var.f34618a) && this.b.equals(a1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34618a.hashCode() * 31);
    }

    public final String toString() {
        return "AipOverlayOpenRequest(height=" + this.f34618a + ", config=" + this.b + ")";
    }
}

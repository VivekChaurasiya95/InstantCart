package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35221a;
    public final in.swiggy.android.widget.compose.kit.a0 b;

    public m(int i2, in.swiggy.android.widget.compose.kit.a0 a0Var) {
        this.f35221a = i2;
        this.b = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f35221a == mVar.f35221a && this.b.equals(mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f35221a) * 31);
    }

    public final String toString() {
        return "BrowsabilityCandidate(priority=" + this.f35221a + ", request=" + this.b + ")";
    }
}

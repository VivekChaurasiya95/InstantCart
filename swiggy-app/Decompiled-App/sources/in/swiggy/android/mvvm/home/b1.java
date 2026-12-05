package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57559a;
    public final boolean b;

    public b1(boolean z, boolean z2) {
        this.f57559a = z;
        this.b = z2;
    }

    public final boolean a() {
        return this.f57559a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f57559a == b1Var.f57559a && this.b == b1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f57559a) * 31);
    }

    public final String toString() {
        return "UpdateDineoutLoyaltyStripVisibility(showLoyaltyStrip=" + this.f57559a + ", withAnimation=" + this.b + ")";
    }
}

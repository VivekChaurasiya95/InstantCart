package in.swiggy.android.dls.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43979a;
    public final int b;

    public n(boolean z, int i2) {
        this.f43979a = z;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f43979a == nVar.f43979a && this.b == nVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f43979a) * 31);
    }

    public final String toString() {
        return "AddItemClaimableConfig(isClaimable=" + this.f43979a + ", maxClaimableQuantity=" + this.b + ")";
    }
}

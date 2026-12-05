package in.swiggy.android.dls.titleBar.state;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spacing f45306a;
    public final Spacing b;

    public k(Spacing spacing, Spacing spacing2) {
        spacing.getClass();
        spacing2.getClass();
        this.f45306a = spacing;
        this.b = spacing2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f45306a == kVar.f45306a && this.b == kVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45306a.hashCode() * 31);
    }

    public final String toString() {
        return "LayoutSpacing(startEdgeSpacing=" + this.f45306a + ", endEdgeSpacing=" + this.b + ")";
    }

    public /* synthetic */ k(Spacing spacing, int i2) {
        this((i2 & 1) != 0 ? Spacing.X_SMALL : spacing, Spacing.X_SMALL);
    }
}

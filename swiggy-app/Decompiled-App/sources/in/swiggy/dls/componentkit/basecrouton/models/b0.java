package in.swiggy.dls.componentkit.basecrouton.models;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f79993a;
    public final k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f79994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f79995d;

    public b0(o0 o0Var, k0 k0Var, k0 k0Var2, o0 o0Var2) {
        this.f79993a = o0Var;
        this.b = k0Var;
        this.f79994c = k0Var2;
        this.f79995d = o0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f79993a.equals(b0Var.f79993a) && this.b.equals(b0Var.b) && this.f79994c.equals(b0Var.f79994c) && this.f79995d.equals(b0Var.f79995d);
    }

    public final int hashCode() {
        return this.f79995d.hashCode() + ((this.f79994c.hashCode() + ((this.b.hashCode() + (this.f79993a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EtaPillValue(etaValueTextConfig=" + this.f79993a + ", etaValueMargin=" + this.b + ", etaUnitMargin=" + this.f79994c + ", etaUnitTextConfig=" + this.f79995d + ")";
    }
}

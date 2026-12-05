package in.swiggy.dls.componentkit.basecrouton.models;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f80139a;

    public r0(o0 o0Var) {
        this.f80139a = o0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f80139a.equals(((r0) obj).f80139a);
    }

    public final int hashCode() {
        return this.f80139a.hashCode();
    }

    public final String toString() {
        return "SingleText(textConfig=" + this.f80139a + ")";
    }
}

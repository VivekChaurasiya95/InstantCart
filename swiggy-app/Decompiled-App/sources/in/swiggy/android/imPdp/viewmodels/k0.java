package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.widget.instamart.item.component.x0;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f52901a;

    public k0(x0 x0Var) {
        this.f52901a = x0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && this.f52901a.equals(((k0) obj).f52901a);
    }

    public final int hashCode() {
        return this.f52901a.hashCode();
    }

    public final String toString() {
        return "Emit(request=" + this.f52901a + ")";
    }
}

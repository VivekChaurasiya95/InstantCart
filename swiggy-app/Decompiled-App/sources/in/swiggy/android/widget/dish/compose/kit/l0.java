package in.swiggy.android.widget.dish.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f70923a;

    public l0(m0 m0Var) {
        this.f70923a = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && this.f70923a.equals(((l0) obj).f70923a);
    }

    public final int hashCode() {
        return this.f70923a.hashCode();
    }

    public final String toString() {
        return "MenuComboCartMutationHostEvent(request=" + this.f70923a + ")";
    }
}

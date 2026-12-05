package in.swiggy.android.widget.dish.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f70947a;

    public r0(s0 s0Var) {
        this.f70947a = s0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f70947a.equals(((r0) obj).f70947a);
    }

    public final int hashCode() {
        return this.f70947a.hashCode();
    }

    public final String toString() {
        return "ValueSaverTooltipAnchorChangedHostEvent(candidate=" + this.f70947a + ")";
    }
}

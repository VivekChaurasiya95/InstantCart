package in.swiggy.android.widget.rig.compose.factory;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77593a;
    public final long b;

    public y(String str, long j2) {
        this.f77593a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f77593a.equals(yVar.f77593a) && this.b == yVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f77593a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ResolvedTooltip(text=", this.f77593a, ", durationMillis=");
        sbO.append(")");
        return sbO.toString();
    }
}

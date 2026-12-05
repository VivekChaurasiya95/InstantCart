package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77694a;
    public final in.swiggy.android.widget.compose.kit.h0 b;

    public g(in.swiggy.android.widget.compose.kit.h0 h0Var, String str) {
        this.f77694a = str;
        this.b = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f77694a.equals(gVar.f77694a) && this.b == gVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f77694a.hashCode() * 31);
    }

    public final String toString() {
        return "RigBaseNestedItemSlot(occurrenceKey=" + this.f77694a + ", slot=" + this.b + ")";
    }
}

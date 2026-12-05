package in.swiggy.android.widget.presearchquery.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76147a;
    public final int b;

    public c(int i2, int i3) {
        this.f76147a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f76147a == cVar.f76147a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f76147a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("PreSearchFlowChildSize(width=", ", height=", this.f76147a, this.b, ")");
    }
}

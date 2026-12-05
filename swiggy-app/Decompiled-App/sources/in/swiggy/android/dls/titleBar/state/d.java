package in.swiggy.android.dls.titleBar.state;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.discovery.b {
    public final j b;

    public d(j jVar) {
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.b.equals(((d) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "OneIcon(icon=" + this.b + ")";
    }
}

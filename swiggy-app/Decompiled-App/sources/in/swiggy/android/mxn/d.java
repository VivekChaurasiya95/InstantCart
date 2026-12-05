package in.swiggy.android.mxn;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f58419a;
    public final String b;

    public d(float f2, String str) {
        this.f58419a = f2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f58419a, dVar.f58419a) == 0 && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.f58419a) * 31);
    }

    public final String toString() {
        return "BorderConfig(stroke=" + this.f58419a + ", color=" + this.b + ")";
    }
}

package in.swiggy.android.perfkit.recyclerview;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f62021a;
    public final int b;

    public d(b bVar, int i2) {
        this.f62021a = bVar;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final b b() {
        return this.f62021a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f62021a.equals(dVar.f62021a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f62021a.hashCode() * 31);
    }

    public final String toString() {
        return "WidgetMetricKey(screenKey=" + this.f62021a + ", layoutId=" + this.b + ")";
    }
}

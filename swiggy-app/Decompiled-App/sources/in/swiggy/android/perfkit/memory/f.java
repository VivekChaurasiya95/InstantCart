package in.swiggy.android.perfkit.memory;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61932a;
    public final long b;

    public f(int i2, long j2) {
        this.f61932a = i2;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f61932a == fVar.f61932a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.f61932a) * 31);
    }

    public final String toString() {
        return "TrimMemorySnapshot(level=" + this.f61932a + ", ageMs=" + this.b + ")";
    }
}

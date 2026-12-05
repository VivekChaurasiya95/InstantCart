package in.swiggy.android.perfkit.startup.internal.app_lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f62068a;
    public final long b;

    public e(long j2, boolean z) {
        this.f62068a = z;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f62068a == eVar.f62068a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f62068a) * 31);
    }

    public final String toString() {
        return "OnStartRecord(sameMessage=" + this.f62068a + ", start=" + this.b + ")";
    }
}

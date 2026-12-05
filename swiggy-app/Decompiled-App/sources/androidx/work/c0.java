package androidx.work;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12364a;
    public final long b;

    public c0(long j2, long j3) {
        this.f12364a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0.class.equals(obj.getClass())) {
            c0 c0Var = (c0) obj;
            if (c0Var.f12364a == this.f12364a && c0Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f12364a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PeriodicityInfo{repeatIntervalMillis=");
        sb.append(this.f12364a);
        sb.append(", flexIntervalMillis=");
        return androidx.activity.a.n(sb, this.b, '}');
    }
}

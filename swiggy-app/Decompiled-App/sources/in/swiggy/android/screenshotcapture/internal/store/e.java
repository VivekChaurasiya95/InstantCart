package in.swiggy.android.screenshotcapture.internal.store;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63206a;
    public final long b;

    public e(int i2, long j2) {
        this.f63206a = i2;
        this.b = j2;
    }

    public final int a() {
        return this.f63206a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f63206a == eVar.f63206a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.f63206a) * 31);
    }

    public final String toString() {
        return "ExpiredPurgeResult(count=" + this.f63206a + ", totalBytes=" + this.b + ")";
    }
}

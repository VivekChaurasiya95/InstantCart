package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3789a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f3789a == ((b) obj).f3789a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3789a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f3789a + ')';
    }
}

package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36139a;

    public q0(long j2) {
        this.f36139a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && this.f36139a == ((q0) obj).f36139a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36139a);
    }

    public final String toString() {
        return defpackage.w.h(this.f36139a, "AnnounceSearchContent(requestId=", ")");
    }
}

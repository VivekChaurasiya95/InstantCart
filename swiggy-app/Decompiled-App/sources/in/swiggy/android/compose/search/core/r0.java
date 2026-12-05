package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36141a;

    public r0(long j2) {
        this.f36141a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f36141a == ((r0) obj).f36141a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36141a);
    }

    public final String toString() {
        return defpackage.w.h(this.f36141a, "HideKeyboard(requestId=", ")");
    }
}

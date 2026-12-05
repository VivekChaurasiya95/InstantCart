package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36153a;

    public x0(long j2) {
        this.f36153a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x0) && this.f36153a == ((x0) obj).f36153a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36153a);
    }

    public final String toString() {
        return defpackage.w.h(this.f36153a, "ShowKeyboard(requestId=", ")");
    }
}

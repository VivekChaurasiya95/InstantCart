package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36151a;

    public w0(long j2) {
        this.f36151a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w0) && this.f36151a == ((w0) obj).f36151a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36151a);
    }

    public final String toString() {
        return defpackage.w.h(this.f36151a, "RequestFocus(requestId=", ")");
    }
}

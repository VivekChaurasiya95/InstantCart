package in.swiggy.android.compose.search.suggestion;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37591a;

    public l(long j2) {
        this.f37591a = j2;
    }

    @Override // in.swiggy.android.compose.search.suggestion.q
    public final long a() {
        return this.f37591a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f37591a == ((l) obj).f37591a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f37591a);
    }

    public final String toString() {
        return defpackage.w.h(this.f37591a, "Blank(generation=", ")");
    }
}

package androidx.activity.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends androidx.navigationevent.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f133a;
    public final long b;

    public f(Object obj, long j2) {
        this.f133a = obj;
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
        return this.f133a.equals(fVar.f133a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f133a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackHandlerInfo(owner=");
        sb.append(this.f133a);
        sb.append(", compositeKey=");
        return androidx.activity.a.n(sb, this.b, ')');
    }
}

package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3787a;

    public a(int i2) {
        this.f3787a = i2;
        if (i2 > 0) {
            return;
        }
        androidx.compose.foundation.internal.a.a("Provided count should be larger than zero");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f3787a == ((a) obj).f3787a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.f3787a;
    }
}

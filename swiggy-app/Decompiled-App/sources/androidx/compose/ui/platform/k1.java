package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k1 f8076c = new k1(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8077a;
    public final long b;

    public k1(long j2, long j3) {
        this.f8077a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k1) {
            k1 k1Var = (k1) obj;
            return androidx.compose.ui.unit.m.b(this.f8077a, k1Var.f8077a) && this.b == k1Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f8077a) * 31);
    }
}

package androidx.collection;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2172a;

    public static long a(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f2172a == ((n) obj).f2172a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2172a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j2 = this.f2172a;
        sb.append((int) (j2 >> 32));
        sb.append(", ");
        return defpackage.w.o(sb, (int) (j2 & 4294967295L), ')');
    }
}

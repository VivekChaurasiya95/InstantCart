package kotlin.ranges;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final o f87498e = new o(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f87499f = new p(1, 0);

    public p(long j2, long j3) {
        super(j2, j3, 1L);
    }

    @Override // kotlin.ranges.m
    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        if (isEmpty() && ((p) obj).isEmpty()) {
            return true;
        }
        p pVar = (p) obj;
        return this.f87493a == pVar.f87493a && this.b == pVar.b;
    }

    @Override // kotlin.ranges.m
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.b) + (Long.hashCode(this.f87493a) * 31);
    }

    @Override // kotlin.ranges.m
    public final boolean isEmpty() {
        return this.f87493a > this.b;
    }

    @Override // kotlin.ranges.m
    public final String toString() {
        return this.f87493a + ".." + this.b;
    }
}

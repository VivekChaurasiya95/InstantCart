package io.reactivex.internal.schedulers;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86842a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f86844d;

    public s(Runnable runnable, Long l2, int i2) {
        this.f86842a = runnable;
        this.b = l2.longValue();
        this.f86843c = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i2;
        s sVar = (s) obj;
        long j2 = this.b;
        long j3 = sVar.b;
        if (j2 < j3) {
            i2 = -1;
        } else {
            i2 = j2 > j3 ? 1 : 0;
        }
        if (i2 != 0) {
            return i2;
        }
        int i3 = sVar.f86843c;
        int i4 = this.f86843c;
        if (i4 < i3) {
            return -1;
        }
        return i4 > i3 ? 1 : 0;
    }
}

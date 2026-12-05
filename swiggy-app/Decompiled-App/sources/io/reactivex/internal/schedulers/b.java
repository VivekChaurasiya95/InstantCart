package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86801a;
    public final c[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f86802c;

    public b(int i2, ThreadFactory threadFactory) {
        this.f86801a = i2;
        this.b = new c[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.b[i3] = new c(threadFactory);
        }
    }

    public final c a() {
        int i2 = this.f86801a;
        if (i2 == 0) {
            return d.f86806f;
        }
        long j2 = this.f86802c;
        this.f86802c = 1 + j2;
        return this.b[(int) (j2 % ((long) i2))];
    }
}

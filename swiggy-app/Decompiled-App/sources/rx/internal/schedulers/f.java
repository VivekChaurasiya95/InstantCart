package rx.internal.schedulers;

import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f91029a;
    public final g[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f91030c;

    public f(RxThreadFactory rxThreadFactory, int i2) {
        this.f91029a = i2;
        this.b = new g[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.b[i3] = new g(rxThreadFactory);
        }
    }
}

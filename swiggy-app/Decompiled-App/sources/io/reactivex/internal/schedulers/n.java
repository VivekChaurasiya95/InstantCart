package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends io.reactivex.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RxThreadFactory f86833c = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), false);
    public final ThreadFactory b = f86833c;

    @Override // io.reactivex.s
    public final io.reactivex.r a() {
        return new o(this.b);
    }
}

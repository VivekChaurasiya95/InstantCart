package io.reactivex.internal.queue;

import com.google.gson.internal.c;
import io.reactivex.internal.fuseable.f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes3.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f86771f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86772a;
    public final AtomicLong b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f86773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f86774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86775e;

    public SpscArrayQueue(int i2) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i2 - 1)));
        this.f86772a = length() - 1;
        this.b = new AtomicLong();
        this.f86774d = new AtomicLong();
        this.f86775e = Math.min(i2 / 4, f86771f.intValue());
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.b.get() == this.f86774d.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        if (obj == 0) {
            c.s("Null is not a valid element");
            return false;
        }
        AtomicLong atomicLong = this.b;
        long j2 = atomicLong.get();
        int i2 = this.f86772a;
        int i3 = ((int) j2) & i2;
        if (j2 >= this.f86773c) {
            long j3 = ((long) this.f86775e) + j2;
            if (get(i2 & ((int) j3)) == null) {
                this.f86773c = j3;
            } else if (get(i3) != null) {
                return false;
            }
        }
        lazySet(i3, obj);
        atomicLong.lazySet(j2 + 1);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        AtomicLong atomicLong = this.f86774d;
        long j2 = atomicLong.get();
        int i2 = ((int) j2) & this.f86772a;
        E e2 = get(i2);
        if (e2 == null) {
            return null;
        }
        atomicLong.lazySet(j2 + 1);
        lazySet(i2, null);
        return e2;
    }
}

package rx.internal.util.atomic;

import com.google.gson.internal.c;
import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.Pow2;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends AbstractQueue {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer f91054g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f91055a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f91056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f91057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f91058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f91059f;

    public a(int i2) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i2);
        this.b = iRoundToPowerOfTwo - 1;
        this.f91055a = new AtomicReferenceArray(iRoundToPowerOfTwo);
        this.f91056c = new AtomicLong();
        this.f91058e = new AtomicLong();
        this.f91059f = Math.min(i2 / 4, f91054g.intValue());
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f91056c.get() == this.f91058e.get();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        if (obj == null) {
            c.s("Null is not a valid element");
            return false;
        }
        AtomicLong atomicLong = this.f91056c;
        long j2 = atomicLong.get();
        int i2 = this.b;
        int i3 = ((int) j2) & i2;
        long j3 = this.f91057d;
        AtomicReferenceArray atomicReferenceArray = this.f91055a;
        if (j2 >= j3) {
            long j4 = ((long) this.f91059f) + j2;
            if (atomicReferenceArray.get(i2 & ((int) j4)) == null) {
                this.f91057d = j4;
            } else if (atomicReferenceArray.get(i3) != null) {
                return false;
            }
        }
        atomicReferenceArray.lazySet(i3, obj);
        atomicLong.lazySet(j2 + 1);
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        return this.f91055a.get(((int) this.f91058e.get()) & this.b);
    }

    @Override // java.util.Queue
    public final Object poll() {
        AtomicLong atomicLong = this.f91058e;
        long j2 = atomicLong.get();
        int i2 = ((int) j2) & this.b;
        AtomicReferenceArray atomicReferenceArray = this.f91055a;
        Object obj = atomicReferenceArray.get(i2);
        if (obj == null) {
            return null;
        }
        atomicReferenceArray.lazySet(i2, null);
        atomicLong.lazySet(j2 + 1);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        AtomicLong atomicLong = this.f91058e;
        long j2 = atomicLong.get();
        while (true) {
            long j3 = this.f91056c.get();
            long j4 = atomicLong.get();
            if (j2 == j4) {
                return (int) (j3 - j4);
            }
            j2 = j4;
        }
    }
}

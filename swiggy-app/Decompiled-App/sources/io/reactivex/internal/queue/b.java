package io.reactivex.internal.queue;

import com.google.gson.internal.c;
import io.reactivex.internal.fuseable.f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f86777i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f86778j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f86779a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f86780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray f86782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray f86784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f86785h;

    public b(int i2) {
        AtomicLong atomicLong = new AtomicLong();
        this.f86779a = atomicLong;
        this.f86785h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i2) - 1));
        int i3 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iNumberOfLeadingZeros + 1);
        this.f86782e = atomicReferenceArray;
        this.f86781d = i3;
        this.b = Math.min(iNumberOfLeadingZeros / 4, f86777i);
        this.f86784g = atomicReferenceArray;
        this.f86783f = i3;
        this.f86780c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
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
        return this.f86779a.get() == this.f86785h.get();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        if (obj == null) {
            c.s("Null is not a valid element");
            return false;
        }
        AtomicReferenceArray atomicReferenceArray = this.f86782e;
        AtomicLong atomicLong = this.f86779a;
        long j2 = atomicLong.get();
        int i2 = this.f86781d;
        int i3 = ((int) j2) & i2;
        if (j2 < this.f86780c) {
            atomicReferenceArray.lazySet(i3, obj);
            atomicLong.lazySet(j2 + 1);
            return true;
        }
        long j3 = ((long) this.b) + j2;
        if (atomicReferenceArray.get(((int) j3) & i2) == null) {
            this.f86780c = j3 - 1;
            atomicReferenceArray.lazySet(i3, obj);
            atomicLong.lazySet(j2 + 1);
            return true;
        }
        long j4 = j2 + 1;
        if (atomicReferenceArray.get(((int) j4) & i2) == null) {
            atomicReferenceArray.lazySet(i3, obj);
            atomicLong.lazySet(j4);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f86782e = atomicReferenceArray2;
        this.f86780c = (j2 + ((long) i2)) - 1;
        atomicReferenceArray2.lazySet(i3, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i3, f86778j);
        atomicLong.lazySet(j4);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f86784g;
        AtomicLong atomicLong = this.f86785h;
        long j2 = atomicLong.get();
        int i2 = this.f86783f;
        int i3 = ((int) j2) & i2;
        Object obj = atomicReferenceArray.get(i3);
        boolean z = obj == f86778j;
        if (obj != null && !z) {
            atomicReferenceArray.lazySet(i3, null);
            atomicLong.lazySet(j2 + 1);
            return obj;
        }
        if (!z) {
            return null;
        }
        int i4 = i2 + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i4);
        atomicReferenceArray.lazySet(i4, null);
        this.f86784g = atomicReferenceArray2;
        Object obj2 = atomicReferenceArray2.get(i3);
        if (obj2 != null) {
            atomicReferenceArray2.lazySet(i3, null);
            atomicLong.lazySet(j2 + 1);
        }
        return obj2;
    }
}

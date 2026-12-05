package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableFlatMap$MergeSubscriber<T, U> extends AtomicInteger implements io.reactivex.f, org.reactivestreams.c {
    public static final FlowableFlatMap$InnerSubscriber[] q = new FlowableFlatMap$InnerSubscriber[0];
    public static final FlowableFlatMap$InnerSubscriber[] r = new FlowableFlatMap$InnerSubscriber[0];
    private static final long serialVersionUID = -2117620485640801370L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86492a;
    public final io.reactivex.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile io.reactivex.internal.fuseable.f f86495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f86496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicThrowable f86497g = new AtomicThrowable();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f86498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f86499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicLong f86500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public org.reactivestreams.c f86501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f86502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f86503m;
    public int n;
    public int o;
    public final int p;

    public FlowableFlatMap$MergeSubscriber(org.reactivestreams.b bVar, io.reactivex.functions.c cVar, int i2, int i3) {
        AtomicReference atomicReference = new AtomicReference();
        this.f86499i = atomicReference;
        this.f86500j = new AtomicLong();
        this.f86492a = bVar;
        this.b = cVar;
        this.f86493c = i2;
        this.f86494d = i3;
        this.p = Math.max(1, i2 >> 1);
        atomicReference.lazySet(q);
    }

    public final boolean a() {
        if (this.f86498h) {
            io.reactivex.internal.fuseable.f fVar = this.f86495e;
            if (fVar != null) {
                fVar.clear();
                return true;
            }
        } else {
            if (this.f86497g.get() == null) {
                return false;
            }
            io.reactivex.internal.fuseable.f fVar2 = this.f86495e;
            if (fVar2 != null) {
                fVar2.clear();
            }
            AtomicThrowable atomicThrowable = this.f86497g;
            atomicThrowable.getClass();
            Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
            if (thB != io.reactivex.internal.util.b.f86876a) {
                this.f86492a.onError(thB);
            }
        }
        return true;
    }

    public final void c() {
        if (getAndIncrement() == 0) {
            d();
        }
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        io.reactivex.internal.fuseable.f fVar;
        FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr;
        if (this.f86498h) {
            return;
        }
        this.f86498h = true;
        this.f86501k.cancel();
        AtomicReference atomicReference = this.f86499i;
        FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr2 = (FlowableFlatMap$InnerSubscriber[]) atomicReference.get();
        FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr3 = r;
        if (flowableFlatMap$InnerSubscriberArr2 != flowableFlatMap$InnerSubscriberArr3 && (flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) atomicReference.getAndSet(flowableFlatMap$InnerSubscriberArr3)) != flowableFlatMap$InnerSubscriberArr3) {
            for (FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber : flowableFlatMap$InnerSubscriberArr) {
                flowableFlatMap$InnerSubscriber.getClass();
                SubscriptionHelper.cancel(flowableFlatMap$InnerSubscriber);
            }
            AtomicThrowable atomicThrowable = this.f86497g;
            atomicThrowable.getClass();
            Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
            if (thB != null && thB != io.reactivex.internal.util.b.f86876a) {
                com.facebook.appevents.j.G(thB);
            }
        }
        if (getAndIncrement() != 0 || (fVar = this.f86495e) == null) {
            return;
        }
        fVar.clear();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:115:0x0183  */
    /* JADX WARN: Code duplicated, block: B:117:0x0187  */
    /* JADX WARN: Code duplicated, block: B:133:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0181 A[EDGE_INSN: B:153:0x0181->B:114:0x0181 BREAK  A[LOOP:3: B:65:0x00dc->B:118:0x0188], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x013c A[EDGE_INSN: B:160:0x013c->B:91:0x013c BREAK  A[LOOP:5: B:77:0x00fc->B:85:0x0112], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:82:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112 A[LOOP:5: B:77:0x00fc->B:85:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:95:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    public final void d() {
        boolean z;
        long j2;
        long j3;
        boolean z2;
        long j4;
        int i2;
        boolean z3;
        int i3;
        FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber;
        Object objPoll;
        io.reactivex.internal.fuseable.g gVar;
        boolean z4;
        Object obj;
        org.reactivestreams.b bVar = this.f86492a;
        int iAddAndGet = 1;
        while (!a()) {
            io.reactivex.internal.fuseable.f fVar = this.f86495e;
            long jAddAndGet = this.f86500j.get();
            boolean z5 = jAddAndGet == Long.MAX_VALUE;
            long j5 = 0;
            if (fVar != null) {
                j2 = 0;
                do {
                    long j6 = 0;
                    obj = null;
                    while (true) {
                        if (jAddAndGet == 0) {
                            z = true;
                            break;
                        }
                        z = true;
                        Object objPoll2 = fVar.poll();
                        if (a()) {
                            return;
                        }
                        if (objPoll2 == null) {
                            obj = objPoll2;
                            break;
                        }
                        bVar.onNext(objPoll2);
                        j2++;
                        j6++;
                        jAddAndGet--;
                        obj = objPoll2;
                    }
                    if (j6 != 0) {
                        jAddAndGet = z5 ? Long.MAX_VALUE : this.f86500j.addAndGet(-j6);
                    }
                    if (jAddAndGet == 0) {
                        break;
                    }
                } while (obj != null);
            } else {
                z = true;
                j2 = 0;
            }
            boolean z6 = this.f86496f;
            io.reactivex.internal.fuseable.f fVar2 = this.f86495e;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) this.f86499i.get();
            int length = flowableFlatMap$InnerSubscriberArr.length;
            if (z6 && ((fVar2 == null || fVar2.isEmpty()) && length == 0)) {
                AtomicThrowable atomicThrowable = this.f86497g;
                atomicThrowable.getClass();
                Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
                if (thB != io.reactivex.internal.util.b.f86876a) {
                    if (thB == null) {
                        bVar.onComplete();
                        return;
                    } else {
                        bVar.onError(thB);
                        return;
                    }
                }
                return;
            }
            if (length != 0) {
                long j7 = this.f86503m;
                int i4 = this.n;
                if (length > i4) {
                    j4 = 1;
                    if (flowableFlatMap$InnerSubscriberArr[i4].f86485a != j7) {
                    }
                    i2 = i4;
                    z3 = false;
                    i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            j3 = j5;
                            break;
                        }
                        if (a()) {
                            return;
                        }
                        flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i2];
                        objPoll = null;
                        while (!a()) {
                            gVar = flowableFlatMap$InnerSubscriber.f86489f;
                            if (gVar == null) {
                                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                                j3 = j5;
                            } else {
                                j3 = j5;
                                while (jAddAndGet != j3) {
                                    try {
                                        objPoll = gVar.poll();
                                        if (objPoll == null) {
                                            break;
                                        }
                                        bVar.onNext(objPoll);
                                        if (a()) {
                                            return;
                                        }
                                        jAddAndGet -= j4;
                                        j5 += j4;
                                    } catch (Throwable th) {
                                        in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                                        SubscriptionHelper.cancel(flowableFlatMap$InnerSubscriber);
                                        AtomicThrowable atomicThrowable2 = this.f86497g;
                                        atomicThrowable2.getClass();
                                        io.reactivex.internal.util.b.a(atomicThrowable2, th);
                                        this.f86501k.cancel();
                                        if (a()) {
                                            return;
                                        }
                                        f(flowableFlatMap$InnerSubscriber);
                                        i3++;
                                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                                        z3 = z;
                                    }
                                }
                                if (j5 != j3) {
                                    if (z5) {
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        jAddAndGet = this.f86500j.addAndGet(-j5);
                                    }
                                    flowableFlatMap$InnerSubscriber.a(j5);
                                } else {
                                    flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                                }
                                if (jAddAndGet == j3 && objPoll != null) {
                                    flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                                    j5 = j3;
                                }
                            }
                            z4 = flowableFlatMap$InnerSubscriber.f86488e;
                            io.reactivex.internal.fuseable.g gVar2 = flowableFlatMap$InnerSubscriber.f86489f;
                            if (z4 && (gVar2 == null || gVar2.isEmpty())) {
                                f(flowableFlatMap$InnerSubscriber);
                                if (a()) {
                                    return;
                                }
                                j2 += j4;
                                z3 = z;
                            }
                            if (jAddAndGet == j3) {
                                break;
                            }
                            i2++;
                            if (i2 == length) {
                                i2 = 0;
                            }
                            i3++;
                            flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            j5 = j3;
                        }
                        return;
                    }
                    z2 = z3;
                    this.n = i2;
                    this.f86503m = flowableFlatMap$InnerSubscriberArr[i2].f86485a;
                } else {
                    j4 = 1;
                }
                if (length <= i4) {
                    i4 = 0;
                }
                for (int i5 = 0; i5 < length && flowableFlatMap$InnerSubscriberArr[i4].f86485a != j7; i5++) {
                    i4++;
                    if (i4 == length) {
                        i4 = 0;
                    }
                }
                this.n = i4;
                this.f86503m = flowableFlatMap$InnerSubscriberArr[i4].f86485a;
                i2 = i4;
                z3 = false;
                i3 = 0;
                while (true) {
                    if (i3 < length) {
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                        j3 = j5;
                        break;
                    }
                    if (a()) {
                        return;
                    }
                    flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i2];
                    objPoll = null;
                    while (!a()) {
                        gVar = flowableFlatMap$InnerSubscriber.f86489f;
                        if (gVar == null) {
                            flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            j3 = j5;
                        } else {
                            j3 = j5;
                            while (jAddAndGet != j3) {
                                objPoll = gVar.poll();
                                if (objPoll == null) {
                                    break;
                                    break;
                                }
                                bVar.onNext(objPoll);
                                if (a()) {
                                    return;
                                }
                                jAddAndGet -= j4;
                                j5 += j4;
                            }
                            if (j5 != j3) {
                                if (z5) {
                                    jAddAndGet = this.f86500j.addAndGet(-j5);
                                } else {
                                    jAddAndGet = Long.MAX_VALUE;
                                }
                                flowableFlatMap$InnerSubscriber.a(j5);
                            } else {
                                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            }
                            if (jAddAndGet == j3) {
                            }
                        }
                        z4 = flowableFlatMap$InnerSubscriber.f86488e;
                        io.reactivex.internal.fuseable.g gVar3 = flowableFlatMap$InnerSubscriber.f86489f;
                        if (z4) {
                            f(flowableFlatMap$InnerSubscriber);
                            if (a()) {
                                return;
                            }
                            j2 += j4;
                            z3 = z;
                        }
                        if (jAddAndGet == j3) {
                            break;
                            break;
                        }
                        i2++;
                        if (i2 == length) {
                            i2 = 0;
                        }
                        i3++;
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                        j5 = j3;
                    }
                    return;
                }
                z2 = z3;
                this.n = i2;
                this.f86503m = flowableFlatMap$InnerSubscriberArr[i2].f86485a;
            } else {
                j3 = 0;
                z2 = false;
            }
            long j8 = j2;
            if (j8 != j3 && !this.f86498h) {
                this.f86501k.request(j8);
            }
            if (!z2 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                return;
            }
        }
    }

    public final io.reactivex.internal.fuseable.f e() {
        io.reactivex.internal.fuseable.f bVar = this.f86495e;
        if (bVar == null) {
            bVar = this.f86493c == Integer.MAX_VALUE ? new io.reactivex.internal.queue.b(this.f86494d) : new SpscArrayQueue(this.f86493c);
            this.f86495e = bVar;
        }
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber) {
        FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr;
        while (true) {
            AtomicReference atomicReference = this.f86499i;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr2 = (FlowableFlatMap$InnerSubscriber[]) atomicReference.get();
            int length = flowableFlatMap$InnerSubscriberArr2.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (flowableFlatMap$InnerSubscriberArr2[i2] == flowableFlatMap$InnerSubscriber) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                flowableFlatMap$InnerSubscriberArr = q;
            } else {
                FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr3 = new FlowableFlatMap$InnerSubscriber[length - 1];
                System.arraycopy(flowableFlatMap$InnerSubscriberArr2, 0, flowableFlatMap$InnerSubscriberArr3, 0, i2);
                System.arraycopy(flowableFlatMap$InnerSubscriberArr2, i2 + 1, flowableFlatMap$InnerSubscriberArr3, i2, (length - i2) - 1);
                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr3;
            }
            while (!atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr2, flowableFlatMap$InnerSubscriberArr)) {
                if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr2) {
                }
            }
            return;
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86496f) {
            return;
        }
        this.f86496f = true;
        c();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86496f) {
            com.facebook.appevents.j.G(th);
            return;
        }
        AtomicThrowable atomicThrowable = this.f86497g;
        atomicThrowable.getClass();
        if (!io.reactivex.internal.util.b.a(atomicThrowable, th)) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f86496f = true;
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86496f) {
            return;
        }
        try {
            Object objApply = this.b.apply(obj);
            io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null Publisher");
            org.reactivestreams.a aVar = (org.reactivestreams.a) objApply;
            if (aVar instanceof Callable) {
                try {
                    Object objCall = ((Callable) aVar).call();
                    if (objCall == null) {
                        if (this.f86493c == Integer.MAX_VALUE || this.f86498h) {
                            return;
                        }
                        int i2 = this.o + 1;
                        this.o = i2;
                        int i3 = this.p;
                        if (i2 == i3) {
                            this.o = 0;
                            this.f86501k.request(i3);
                            return;
                        }
                        return;
                    }
                    if (get() == 0 && compareAndSet(0, 1)) {
                        long j2 = this.f86500j.get();
                        io.reactivex.internal.fuseable.f fVarE = this.f86495e;
                        if (j2 == 0 || !(fVarE == null || fVarE.isEmpty())) {
                            if (fVarE == null) {
                                fVarE = e();
                            }
                            if (!fVarE.offer(objCall)) {
                                onError(new IllegalStateException("Scalar queue full?!"));
                                return;
                            }
                        } else {
                            this.f86492a.onNext(objCall);
                            if (j2 != Long.MAX_VALUE) {
                                this.f86500j.decrementAndGet();
                            }
                            if (this.f86493c != Integer.MAX_VALUE && !this.f86498h) {
                                int i4 = this.o + 1;
                                this.o = i4;
                                int i5 = this.p;
                                if (i4 == i5) {
                                    this.o = 0;
                                    this.f86501k.request(i5);
                                }
                            }
                        }
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } else if (!e().offer(objCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    } else if (getAndIncrement() != 0) {
                        return;
                    }
                    d();
                    return;
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    AtomicThrowable atomicThrowable = this.f86497g;
                    atomicThrowable.getClass();
                    io.reactivex.internal.util.b.a(atomicThrowable, th);
                    c();
                    return;
                }
            }
            long j3 = this.f86502l;
            this.f86502l = 1 + j3;
            FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber = new FlowableFlatMap$InnerSubscriber(this, j3);
            AtomicReference atomicReference = this.f86499i;
            while (true) {
                FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) atomicReference.get();
                if (flowableFlatMap$InnerSubscriberArr == r) {
                    SubscriptionHelper.cancel(flowableFlatMap$InnerSubscriber);
                    return;
                }
                int length = flowableFlatMap$InnerSubscriberArr.length;
                FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr2 = new FlowableFlatMap$InnerSubscriber[length + 1];
                System.arraycopy(flowableFlatMap$InnerSubscriberArr, 0, flowableFlatMap$InnerSubscriberArr2, 0, length);
                flowableFlatMap$InnerSubscriberArr2[length] = flowableFlatMap$InnerSubscriber;
                do {
                    if (atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr, flowableFlatMap$InnerSubscriberArr2)) {
                        aVar.a(flowableFlatMap$InnerSubscriber);
                        return;
                    }
                } while (atomicReference.get() == flowableFlatMap$InnerSubscriberArr);
            }
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            this.f86501k.cancel();
            onError(th2);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86501k, cVar)) {
            this.f86501k = cVar;
            this.f86492a.onSubscribe(this);
            if (this.f86498h) {
                return;
            }
            int i2 = this.f86493c;
            if (i2 == Integer.MAX_VALUE) {
                cVar.request(Long.MAX_VALUE);
            } else {
                cVar.request(i2);
            }
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this.f86500j, j2);
            c();
        }
    }
}

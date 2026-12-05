package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableFlatMap$InnerSubscriber<T, U> extends AtomicReference<org.reactivestreams.c> implements io.reactivex.f, io.reactivex.disposables.b {
    private static final long serialVersionUID = -4606175640614850599L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86485a;
    public final FlowableFlatMap$MergeSubscriber b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile io.reactivex.internal.fuseable.g f86489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f86490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86491h;

    public FlowableFlatMap$InnerSubscriber(FlowableFlatMap$MergeSubscriber flowableFlatMap$MergeSubscriber, long j2) {
        this.f86485a = j2;
        this.b = flowableFlatMap$MergeSubscriber;
        int i2 = flowableFlatMap$MergeSubscriber.f86494d;
        this.f86487d = i2;
        this.f86486c = i2 >> 2;
    }

    public final void a(long j2) {
        if (this.f86491h != 1) {
            long j3 = this.f86490g + j2;
            if (j3 < this.f86486c) {
                this.f86490g = j3;
            } else {
                this.f86490g = 0L;
                get().request(j3);
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86488e = true;
        this.b.c();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        lazySet(SubscriptionHelper.CANCELLED);
        FlowableFlatMap$MergeSubscriber flowableFlatMap$MergeSubscriber = this.b;
        AtomicThrowable atomicThrowable = flowableFlatMap$MergeSubscriber.f86497g;
        atomicThrowable.getClass();
        if (!io.reactivex.internal.util.b.a(atomicThrowable, th)) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86488e = true;
        flowableFlatMap$MergeSubscriber.f86501k.cancel();
        for (FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber : (FlowableFlatMap$InnerSubscriber[]) flowableFlatMap$MergeSubscriber.f86499i.getAndSet(FlowableFlatMap$MergeSubscriber.r)) {
            flowableFlatMap$InnerSubscriber.getClass();
            SubscriptionHelper.cancel(flowableFlatMap$InnerSubscriber);
        }
        flowableFlatMap$MergeSubscriber.c();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        int i2 = this.f86491h;
        FlowableFlatMap$MergeSubscriber flowableFlatMap$MergeSubscriber = this.b;
        if (i2 == 2) {
            flowableFlatMap$MergeSubscriber.c();
            return;
        }
        if (flowableFlatMap$MergeSubscriber.get() == 0 && flowableFlatMap$MergeSubscriber.compareAndSet(0, 1)) {
            long j2 = flowableFlatMap$MergeSubscriber.f86500j.get();
            io.reactivex.internal.fuseable.g spscArrayQueue = this.f86489f;
            if (j2 == 0 || !(spscArrayQueue == null || spscArrayQueue.isEmpty())) {
                if (spscArrayQueue == null && (spscArrayQueue = this.f86489f) == null) {
                    spscArrayQueue = new SpscArrayQueue(flowableFlatMap$MergeSubscriber.f86494d);
                    this.f86489f = spscArrayQueue;
                }
                if (!spscArrayQueue.offer(obj)) {
                    flowableFlatMap$MergeSubscriber.onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                }
            } else {
                flowableFlatMap$MergeSubscriber.f86492a.onNext(obj);
                if (j2 != Long.MAX_VALUE) {
                    flowableFlatMap$MergeSubscriber.f86500j.decrementAndGet();
                }
                a(1L);
            }
            if (flowableFlatMap$MergeSubscriber.decrementAndGet() == 0) {
                return;
            }
        } else {
            io.reactivex.internal.fuseable.g spscArrayQueue2 = this.f86489f;
            if (spscArrayQueue2 == null) {
                spscArrayQueue2 = new SpscArrayQueue(flowableFlatMap$MergeSubscriber.f86494d);
                this.f86489f = spscArrayQueue2;
            }
            if (!spscArrayQueue2.offer(obj)) {
                flowableFlatMap$MergeSubscriber.onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            } else if (flowableFlatMap$MergeSubscriber.getAndIncrement() != 0) {
                return;
            }
        }
        flowableFlatMap$MergeSubscriber.d();
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.setOnce(this, cVar)) {
            if (cVar instanceof io.reactivex.internal.fuseable.d) {
                io.reactivex.internal.fuseable.d dVar = (io.reactivex.internal.fuseable.d) cVar;
                int iRequestFusion = dVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.f86491h = iRequestFusion;
                    this.f86489f = dVar;
                    this.f86488e = true;
                    this.b.c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.f86491h = iRequestFusion;
                    this.f86489f = dVar;
                }
            }
            cVar.request(this.f86487d);
        }
    }
}

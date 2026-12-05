package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
final class FlowableDebounceTimed$DebounceTimedSubscriber<T> extends AtomicLong implements io.reactivex.f, org.reactivestreams.c {
    private static final long serialVersionUID = -9102637559663639004L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.subscribers.c f86474a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f86475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.r f86476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.reactivestreams.c f86477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.reactivex.disposables.b f86478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f86479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f86480h;

    public FlowableDebounceTimed$DebounceTimedSubscriber(io.reactivex.subscribers.c cVar, long j2, TimeUnit timeUnit, io.reactivex.r rVar) {
        this.f86474a = cVar;
        this.b = j2;
        this.f86475c = timeUnit;
        this.f86476d = rVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.f86477e.cancel();
        this.f86476d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86480h) {
            return;
        }
        this.f86480h = true;
        io.reactivex.disposables.b bVar = this.f86478f;
        if (bVar != null) {
            ((FlowableDebounceTimed$DebounceEmitter) bVar).dispose();
        }
        FlowableDebounceTimed$DebounceEmitter flowableDebounceTimed$DebounceEmitter = (FlowableDebounceTimed$DebounceEmitter) bVar;
        if (flowableDebounceTimed$DebounceEmitter != null) {
            flowableDebounceTimed$DebounceEmitter.a();
        }
        this.f86474a.onComplete();
        this.f86476d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86480h) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86480h = true;
        io.reactivex.disposables.b bVar = this.f86478f;
        if (bVar != null) {
            ((FlowableDebounceTimed$DebounceEmitter) bVar).dispose();
        }
        this.f86474a.onError(th);
        this.f86476d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86480h) {
            return;
        }
        long j2 = this.f86479g + 1;
        this.f86479g = j2;
        io.reactivex.disposables.b bVar = this.f86478f;
        if (bVar != null) {
            ((FlowableDebounceTimed$DebounceEmitter) bVar).dispose();
        }
        FlowableDebounceTimed$DebounceEmitter flowableDebounceTimed$DebounceEmitter = new FlowableDebounceTimed$DebounceEmitter(obj, j2, this);
        this.f86478f = flowableDebounceTimed$DebounceEmitter;
        flowableDebounceTimed$DebounceEmitter.b(this.f86476d.b(flowableDebounceTimed$DebounceEmitter, this.b, this.f86475c));
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86477e, cVar)) {
            this.f86477e = cVar;
            this.f86474a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this, j2);
        }
    }
}

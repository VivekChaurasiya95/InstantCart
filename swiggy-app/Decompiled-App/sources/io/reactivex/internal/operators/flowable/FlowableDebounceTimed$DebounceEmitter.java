package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableDebounceTimed$DebounceEmitter<T> extends AtomicReference<io.reactivex.disposables.b> implements Runnable, io.reactivex.disposables.b {
    private static final long serialVersionUID = 6812032969491025141L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f86471a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FlowableDebounceTimed$DebounceTimedSubscriber f86472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f86473d = new AtomicBoolean();

    public FlowableDebounceTimed$DebounceEmitter(Object obj, long j2, FlowableDebounceTimed$DebounceTimedSubscriber flowableDebounceTimed$DebounceTimedSubscriber) {
        this.f86471a = obj;
        this.b = j2;
        this.f86472c = flowableDebounceTimed$DebounceTimedSubscriber;
    }

    public final void a() {
        if (this.f86473d.compareAndSet(false, true)) {
            FlowableDebounceTimed$DebounceTimedSubscriber flowableDebounceTimed$DebounceTimedSubscriber = this.f86472c;
            long j2 = this.b;
            Object obj = this.f86471a;
            if (j2 == flowableDebounceTimed$DebounceTimedSubscriber.f86479g) {
                if (flowableDebounceTimed$DebounceTimedSubscriber.get() == 0) {
                    flowableDebounceTimed$DebounceTimedSubscriber.cancel();
                    flowableDebounceTimed$DebounceTimedSubscriber.f86474a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                } else {
                    flowableDebounceTimed$DebounceTimedSubscriber.f86474a.onNext(obj);
                    com.facebook.appevents.f.N(flowableDebounceTimed$DebounceTimedSubscriber, 1L);
                    DisposableHelper.dispose(this);
                }
            }
        }
    }

    public final void b(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace(this, bVar);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
    }
}

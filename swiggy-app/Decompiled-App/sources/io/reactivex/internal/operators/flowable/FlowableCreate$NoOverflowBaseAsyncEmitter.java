package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
abstract class FlowableCreate$NoOverflowBaseAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 4127754106204442833L;

    public abstract void h();

    @Override // io.reactivex.c
    public final void onNext(Object obj) {
        if (this.b.isDisposed()) {
            return;
        }
        if (obj == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else if (get() == 0) {
            h();
        } else {
            this.f86462a.onNext(obj);
            com.facebook.appevents.f.N(this, 1L);
        }
    }
}

package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObservableUnsubscribeOn$UnsubscribeObserver f86738a;

    public w(ObservableUnsubscribeOn$UnsubscribeObserver observableUnsubscribeOn$UnsubscribeObserver) {
        this.f86738a = observableUnsubscribeOn$UnsubscribeObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f86738a.f86699c.dispose();
    }
}

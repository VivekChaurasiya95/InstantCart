package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableSubscribeOn$SubscribeOnObserver f86731a;
    public final /* synthetic */ s b;

    public r(s sVar, ObservableSubscribeOn$SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver) {
        this.b = sVar;
        this.f86731a = observableSubscribeOn$SubscribeOnObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f86704a.subscribe(this.f86731a);
    }
}

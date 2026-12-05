package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends a {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86732c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(io.reactivex.j jVar, Object obj, int i2) {
        super(jVar);
        this.b = i2;
        this.f86732c = obj;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        int i2 = this.b;
        io.reactivex.m mVar = this.f86704a;
        Object obj = this.f86732c;
        switch (i2) {
            case 0:
                ObservableSubscribeOn$SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver = new ObservableSubscribeOn$SubscribeOnObserver(nVar);
                nVar.onSubscribe(observableSubscribeOn$SubscribeOnObserver);
                DisposableHelper.setOnce(observableSubscribeOn$SubscribeOnObserver, ((io.reactivex.s) obj).b(new r(this, observableSubscribeOn$SubscribeOnObserver)));
                break;
            case 1:
                mVar.subscribe(new e(nVar, (io.reactivex.functions.d) obj, 0));
                break;
            default:
                mVar.subscribe(new e(nVar, (io.reactivex.functions.c) obj, 1));
                break;
        }
    }
}

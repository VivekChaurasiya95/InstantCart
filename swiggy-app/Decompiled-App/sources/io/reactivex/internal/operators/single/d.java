package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.s;
import io.reactivex.t;
import io.reactivex.u;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86767a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f86768c;

    public /* synthetic */ d(t tVar, s sVar, int i2) {
        this.f86767a = i2;
        this.b = tVar;
        this.f86768c = sVar;
    }

    @Override // io.reactivex.t
    public final void d(u uVar) {
        int i2 = this.f86767a;
        t tVar = this.b;
        s sVar = this.f86768c;
        switch (i2) {
            case 0:
                tVar.c(new SingleObserveOn$ObserveOnSingleObserver(uVar, sVar));
                break;
            case 1:
                SingleSubscribeOn$SubscribeOnObserver singleSubscribeOn$SubscribeOnObserver = new SingleSubscribeOn$SubscribeOnObserver(uVar, tVar);
                uVar.onSubscribe(singleSubscribeOn$SubscribeOnObserver);
                io.reactivex.disposables.b bVarB = sVar.b(singleSubscribeOn$SubscribeOnObserver);
                SequentialDisposable sequentialDisposable = singleSubscribeOn$SubscribeOnObserver.b;
                sequentialDisposable.getClass();
                DisposableHelper.replace(sequentialDisposable, bVarB);
                break;
            default:
                SingleTimeout$TimeoutMainObserver singleTimeout$TimeoutMainObserver = new SingleTimeout$TimeoutMainObserver(uVar);
                uVar.onSubscribe(singleTimeout$TimeoutMainObserver);
                DisposableHelper.replace(singleTimeout$TimeoutMainObserver.b, sVar.c(singleTimeout$TimeoutMainObserver, 5000L, TimeUnit.MILLISECONDS));
                tVar.c(singleTimeout$TimeoutMainObserver);
                break;
        }
    }
}

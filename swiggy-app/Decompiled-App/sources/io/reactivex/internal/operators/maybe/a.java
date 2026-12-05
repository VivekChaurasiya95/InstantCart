package io.reactivex.internal.operators.maybe;

import io.reactivex.h;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements h, io.reactivex.disposables.b, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86658a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f86660d;

    public /* synthetic */ a(h hVar, Object obj, int i2) {
        this.f86658a = i2;
        this.b = hVar;
        this.f86660d = obj;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        switch (this.f86658a) {
            case 0:
                io.reactivex.disposables.b bVar = this.f86659c;
                this.f86659c = DisposableHelper.DISPOSED;
                bVar.dispose();
                break;
            case 1:
                io.reactivex.disposables.b bVar2 = this.f86659c;
                this.f86659c = DisposableHelper.DISPOSED;
                bVar2.dispose();
                break;
            default:
                io.reactivex.disposables.b bVar3 = this.f86659c;
                this.f86659c = DisposableHelper.DISPOSED;
                bVar3.dispose();
                break;
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        switch (this.f86658a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f86659c.isDisposed();
    }

    @Override // io.reactivex.h
    public void onComplete() {
        int i2 = this.f86658a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.onComplete();
                break;
            default:
                hVar.onComplete();
                break;
        }
    }

    @Override // io.reactivex.h, io.reactivex.u
    public final void onError(Throwable th) {
        int i2 = this.f86658a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.onError(th);
                break;
            case 1:
                hVar.onError(th);
                break;
            default:
                hVar.onError(th);
                break;
        }
    }

    @Override // io.reactivex.h, io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        int i2 = this.f86658a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                if (DisposableHelper.validate(this.f86659c, bVar)) {
                    this.f86659c = bVar;
                    hVar.onSubscribe(this);
                }
                break;
            case 1:
                if (DisposableHelper.validate(this.f86659c, bVar)) {
                    this.f86659c = bVar;
                    hVar.onSubscribe(this);
                }
                break;
            default:
                if (DisposableHelper.validate(this.f86659c, bVar)) {
                    this.f86659c = bVar;
                    hVar.onSubscribe(this);
                }
                break;
        }
    }

    @Override // io.reactivex.h, io.reactivex.u
    public final void onSuccess(Object obj) {
        int i2 = this.f86658a;
        Object obj2 = this.f86660d;
        h hVar = this.b;
        switch (i2) {
            case 0:
                try {
                    if (!((in.swiggy.android.tejas.feature.order.a) obj2).test(obj)) {
                        hVar.onComplete();
                    } else {
                        hVar.onSuccess(obj);
                    }
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    hVar.onError(th);
                    return;
                }
                break;
            case 1:
                try {
                    if (!((io.reactivex.functions.d) obj2).test(obj)) {
                        hVar.onComplete();
                    } else {
                        hVar.onSuccess(obj);
                    }
                } catch (Throwable th2) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
                    hVar.onError(th2);
                }
                break;
            default:
                try {
                    Object objApply = ((io.reactivex.functions.c) obj2).apply(obj);
                    io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null item");
                    hVar.onSuccess(objApply);
                } catch (Throwable th3) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
                    hVar.onError(th3);
                    return;
                }
                break;
        }
    }
}

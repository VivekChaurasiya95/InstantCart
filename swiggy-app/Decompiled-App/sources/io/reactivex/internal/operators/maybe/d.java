package io.reactivex.internal.operators.maybe;

import io.reactivex.h;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.n;
import io.reactivex.u;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements h, io.reactivex.disposables.b, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86664a;
    public io.reactivex.disposables.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86665c;

    public /* synthetic */ d(Object obj, int i2) {
        this.f86664a = i2;
        this.f86665c = obj;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        switch (this.f86664a) {
            case 0:
                this.b.dispose();
                this.b = DisposableHelper.DISPOSED;
                break;
            default:
                this.b.dispose();
                break;
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        switch (this.f86664a) {
            case 0:
                break;
        }
        return this.b.isDisposed();
    }

    @Override // io.reactivex.h
    public final void onComplete() {
        int i2 = this.f86664a;
        Object obj = this.f86665c;
        switch (i2) {
            case 0:
                this.b = DisposableHelper.DISPOSED;
                ((u) obj).onError(new NoSuchElementException("The MaybeSource is empty"));
                break;
            default:
                ((n) obj).onComplete();
                break;
        }
    }

    @Override // io.reactivex.h, io.reactivex.u
    public final void onError(Throwable th) {
        int i2 = this.f86664a;
        Object obj = this.f86665c;
        switch (i2) {
            case 0:
                this.b = DisposableHelper.DISPOSED;
                ((u) obj).onError(th);
                break;
            default:
                ((n) obj).onError(th);
                break;
        }
    }

    @Override // io.reactivex.h, io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        int i2 = this.f86664a;
        Object obj = this.f86665c;
        switch (i2) {
            case 0:
                if (DisposableHelper.validate(this.b, bVar)) {
                    this.b = bVar;
                    ((u) obj).onSubscribe(this);
                }
                break;
            default:
                this.b = bVar;
                ((n) obj).onSubscribe(this);
                break;
        }
    }

    @Override // io.reactivex.h, io.reactivex.u
    public void onSuccess(Object obj) {
        this.b = DisposableHelper.DISPOSED;
        ((u) this.f86665c).onSuccess(obj);
    }

    @Override // io.reactivex.n
    public void onNext(Object obj) {
    }
}

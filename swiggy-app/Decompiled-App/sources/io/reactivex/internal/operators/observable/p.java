package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements io.reactivex.n, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86726a;
    public io.reactivex.disposables.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f86727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f86729e;

    public /* synthetic */ p(Object obj, int i2) {
        this.f86726a = i2;
        this.f86729e = obj;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        switch (this.f86726a) {
            case 0:
                this.b.dispose();
                break;
            default:
                this.b.dispose();
                break;
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        switch (this.f86726a) {
            case 0:
                break;
        }
        return this.b.isDisposed();
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        int i2 = this.f86726a;
        Object obj = this.f86729e;
        switch (i2) {
            case 0:
                if (!this.f86728d) {
                    this.f86728d = true;
                    Object obj2 = this.f86727c;
                    this.f86727c = null;
                    io.reactivex.h hVar = (io.reactivex.h) obj;
                    if (obj2 != null) {
                        hVar.onSuccess(obj2);
                    } else {
                        hVar.onComplete();
                    }
                    break;
                }
                break;
            default:
                if (!this.f86728d) {
                    this.f86728d = true;
                    Object obj3 = this.f86727c;
                    this.f86727c = null;
                    Object obj4 = obj3 != null ? obj3 : null;
                    io.reactivex.u uVar = (io.reactivex.u) obj;
                    if (obj4 == null) {
                        uVar.onError(new NoSuchElementException());
                    } else {
                        uVar.onSuccess(obj4);
                    }
                    break;
                }
                break;
        }
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        int i2 = this.f86726a;
        Object obj = this.f86729e;
        switch (i2) {
            case 0:
                if (!this.f86728d) {
                    this.f86728d = true;
                    ((io.reactivex.h) obj).onError(th);
                } else {
                    com.facebook.appevents.j.G(th);
                }
                break;
            default:
                if (!this.f86728d) {
                    this.f86728d = true;
                    ((io.reactivex.u) obj).onError(th);
                } else {
                    com.facebook.appevents.j.G(th);
                }
                break;
        }
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        int i2 = this.f86726a;
        Object obj2 = this.f86729e;
        switch (i2) {
            case 0:
                if (!this.f86728d) {
                    if (this.f86727c == null) {
                        this.f86727c = obj;
                    } else {
                        this.f86728d = true;
                        this.b.dispose();
                        ((io.reactivex.h) obj2).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
            default:
                if (!this.f86728d) {
                    if (this.f86727c == null) {
                        this.f86727c = obj;
                    } else {
                        this.f86728d = true;
                        this.b.dispose();
                        ((io.reactivex.u) obj2).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        int i2 = this.f86726a;
        Object obj = this.f86729e;
        switch (i2) {
            case 0:
                if (DisposableHelper.validate(this.b, bVar)) {
                    this.b = bVar;
                    ((io.reactivex.h) obj).onSubscribe(this);
                }
                break;
            default:
                if (DisposableHelper.validate(this.b, bVar)) {
                    this.b = bVar;
                    ((io.reactivex.u) obj).onSubscribe(this);
                }
                break;
        }
    }
}

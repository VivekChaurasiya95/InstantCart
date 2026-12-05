package io.reactivex.subjects;

import com.facebook.appevents.j;
import io.reactivex.n;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PublishSubject$PublishDisposable[] f86945c = new PublishSubject$PublishDisposable[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PublishSubject$PublishDisposable[] f86946d = new PublishSubject$PublishDisposable[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f86947a = new AtomicReference(f86946d);
    public Throwable b;

    public final void a(PublishSubject$PublishDisposable publishSubject$PublishDisposable) {
        AtomicReference atomicReference;
        PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr;
        PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr2;
        do {
            atomicReference = this.f86947a;
            publishSubject$PublishDisposableArr = (PublishSubject$PublishDisposable[]) atomicReference.get();
            if (publishSubject$PublishDisposableArr == f86945c || publishSubject$PublishDisposableArr == (publishSubject$PublishDisposableArr2 = f86946d)) {
                return;
            }
            int length = publishSubject$PublishDisposableArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (publishSubject$PublishDisposableArr[i2] == publishSubject$PublishDisposable) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length != 1) {
                publishSubject$PublishDisposableArr2 = new PublishSubject$PublishDisposable[length - 1];
                System.arraycopy(publishSubject$PublishDisposableArr, 0, publishSubject$PublishDisposableArr2, 0, i2);
                System.arraycopy(publishSubject$PublishDisposableArr, i2 + 1, publishSubject$PublishDisposableArr2, i2, (length - i2) - 1);
            }
        } while (!in.swiggy.android.widget.deal.and.offer.compose.kit.b.g(atomicReference, publishSubject$PublishDisposableArr, publishSubject$PublishDisposableArr2));
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        AtomicReference atomicReference = this.f86947a;
        Object obj = atomicReference.get();
        Object obj2 = f86945c;
        if (obj == obj2) {
            return;
        }
        PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr = (PublishSubject$PublishDisposable[]) atomicReference.getAndSet(obj2);
        for (PublishSubject$PublishDisposable publishSubject$PublishDisposable : publishSubject$PublishDisposableArr) {
            if (!publishSubject$PublishDisposable.get()) {
                publishSubject$PublishDisposable.f86929a.onComplete();
            }
        }
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        io.reactivex.internal.functions.d.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference = this.f86947a;
        Object obj = atomicReference.get();
        Object obj2 = f86945c;
        if (obj == obj2) {
            j.G(th);
            return;
        }
        this.b = th;
        for (PublishSubject$PublishDisposable publishSubject$PublishDisposable : (PublishSubject$PublishDisposable[]) atomicReference.getAndSet(obj2)) {
            if (publishSubject$PublishDisposable.get()) {
                j.G(th);
            } else {
                publishSubject$PublishDisposable.f86929a.onError(th);
            }
        }
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubject$PublishDisposable publishSubject$PublishDisposable : (PublishSubject$PublishDisposable[]) this.f86947a.get()) {
            if (!publishSubject$PublishDisposable.get()) {
                publishSubject$PublishDisposable.f86929a.onNext(obj);
            }
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f86947a.get() == f86945c) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.j
    public final void subscribeActual(n nVar) {
        PublishSubject$PublishDisposable publishSubject$PublishDisposable = new PublishSubject$PublishDisposable(nVar, this);
        nVar.onSubscribe(publishSubject$PublishDisposable);
        while (true) {
            AtomicReference atomicReference = this.f86947a;
            PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr = (PublishSubject$PublishDisposable[]) atomicReference.get();
            if (publishSubject$PublishDisposableArr == f86945c) {
                Throwable th = this.b;
                if (th != null) {
                    nVar.onError(th);
                    return;
                } else {
                    nVar.onComplete();
                    return;
                }
            }
            int length = publishSubject$PublishDisposableArr.length;
            PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr2 = new PublishSubject$PublishDisposable[length + 1];
            System.arraycopy(publishSubject$PublishDisposableArr, 0, publishSubject$PublishDisposableArr2, 0, length);
            publishSubject$PublishDisposableArr2[length] = publishSubject$PublishDisposable;
            do {
                if (atomicReference.compareAndSet(publishSubject$PublishDisposableArr, publishSubject$PublishDisposableArr2)) {
                    if (publishSubject$PublishDisposable.get()) {
                        a(publishSubject$PublishDisposable);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == publishSubject$PublishDisposableArr);
        }
    }
}

package io.reactivex.internal.operators.single;

import com.facebook.appevents.j;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.u;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements io.reactivex.f, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86763a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f86764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86766e;

    public c(u uVar) {
        this.f86763a = uVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86766e = true;
        this.b.cancel();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86766e;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86765d) {
            return;
        }
        this.f86765d = true;
        Object obj = this.f86764c;
        this.f86764c = null;
        u uVar = this.f86763a;
        if (obj == null) {
            uVar.onError(new NoSuchElementException("The source Publisher is empty"));
        } else {
            uVar.onSuccess(obj);
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86765d) {
            j.G(th);
            return;
        }
        this.f86765d = true;
        this.f86764c = null;
        this.f86763a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86765d) {
            return;
        }
        if (this.f86764c == null) {
            this.f86764c = obj;
            return;
        }
        this.b.cancel();
        this.f86765d = true;
        this.f86764c = null;
        this.f86763a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            this.f86763a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }
}

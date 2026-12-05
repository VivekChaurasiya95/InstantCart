package rx.internal.util;

import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rx.e f91052e;

    public a(rx.e eVar) {
        this.f91052e = eVar;
    }

    @Override // rx.e
    public final void d() {
        this.f91052e.d();
    }

    @Override // rx.e
    public final void onError(Throwable th) {
        this.f91052e.onError(th);
    }

    @Override // rx.e
    public final void onNext(Object obj) {
        this.f91052e.onNext(obj);
    }
}

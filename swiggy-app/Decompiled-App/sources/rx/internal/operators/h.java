package rx.internal.operators;

import in.swiggy.android.mndutils.n;
import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Thread f91008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f91009f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, j jVar, Thread thread) {
        super(jVar, true);
        this.f91009f = iVar;
        this.f91008e = thread;
    }

    @Override // rx.e
    public final void d() {
        i iVar = this.f91009f;
        rx.h hVar = iVar.b;
        try {
            iVar.f91010a.d();
        } finally {
            hVar.b();
        }
    }

    @Override // rx.j
    public final void f(rx.f fVar) {
        this.f91009f.f91010a.f(new n(28, this, fVar));
    }

    @Override // rx.e
    public final void onError(Throwable th) {
        i iVar = this.f91009f;
        rx.h hVar = iVar.b;
        try {
            iVar.f91010a.onError(th);
        } finally {
            hVar.b();
        }
    }

    @Override // rx.e
    public final void onNext(Object obj) {
        this.f91009f.f91010a.onNext(obj);
    }
}

package rx.internal.operators;

import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements rx.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f90988a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rx.h f90989c;

    public c(j jVar, rx.h hVar) {
        this.b = jVar;
        this.f90989c = hVar;
    }

    @Override // rx.functions.a
    public final void call() {
        j jVar = this.b;
        try {
            long j2 = this.f90988a;
            this.f90988a = 1 + j2;
            jVar.onNext(Long.valueOf(j2));
        } catch (Throwable th) {
            try {
                this.f90989c.b();
            } finally {
                rx.exceptions.b.b(th);
                jVar.onError(th);
            }
        }
    }
}

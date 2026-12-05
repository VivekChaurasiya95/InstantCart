package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8880a;
    public m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f8881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8882d;

    public final void a(Runnable runnable, Executor executor) {
        o oVar = this.f8881c;
        if (oVar != null) {
            oVar.addListener(runnable, executor);
        }
    }

    public final boolean b(Object obj) {
        this.f8882d = true;
        m mVar = this.b;
        boolean z = mVar != null && mVar.b.set(obj);
        if (z) {
            this.f8880a = null;
            this.b = null;
            this.f8881c = null;
        }
        return z;
    }

    public final void c() {
        this.f8882d = true;
        m mVar = this.b;
        if (mVar == null || !mVar.b.cancel(true)) {
            return;
        }
        this.f8880a = null;
        this.b = null;
        this.f8881c = null;
    }

    public final boolean d(Throwable th) {
        this.f8882d = true;
        m mVar = this.b;
        boolean z = mVar != null && mVar.b.setException(th);
        if (z) {
            this.f8880a = null;
            this.b = null;
            this.f8881c = null;
        }
        return z;
    }

    public final void finalize() {
        o oVar;
        m mVar = this.b;
        if (mVar != null && !mVar.b.isDone()) {
            final String str = "The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f8880a;
            mVar.a(new Throwable(str) { // from class: androidx.concurrent.futures.CallbackToFutureAdapter$FutureGarbageCollectedException
                @Override // java.lang.Throwable
                public final synchronized Throwable fillInStackTrace() {
                    return this;
                }
            });
        }
        if (this.f8882d || (oVar = this.f8881c) == null) {
            return;
        }
        oVar.set(null);
    }
}

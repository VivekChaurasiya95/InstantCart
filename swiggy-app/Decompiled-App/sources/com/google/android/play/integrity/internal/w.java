package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes.dex */
public final class w extends u {
    public final /* synthetic */ e b;

    public w(e eVar) {
        this.b = eVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        synchronized (this.b.f22876f) {
            try {
                if (this.b.f22882l.get() > 0 && this.b.f22882l.decrementAndGet() > 0) {
                    this.b.b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                e eVar = this.b;
                if (eVar.n != null) {
                    eVar.b.b("Unbind from service.", new Object[0]);
                    e eVar2 = this.b;
                    eVar2.f22872a.unbindService(eVar2.f22883m);
                    e eVar3 = this.b;
                    eVar3.f22877g = false;
                    eVar3.n = null;
                    eVar3.f22883m = null;
                }
                this.b.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

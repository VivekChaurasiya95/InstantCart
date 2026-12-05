package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends m {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22646c;

    public /* synthetic */ n(Object obj, int i2) {
        this.b = i2;
        this.f22646c = obj;
    }

    @Override // com.google.android.play.core.appupdate.internal.m
    public final void a() {
        switch (this.b) {
            case 0:
                synchronized (((q) this.f22646c).f22653f) {
                    try {
                        if (((q) this.f22646c).f22658k.get() > 0 && ((q) this.f22646c).f22658k.decrementAndGet() > 0) {
                            ((q) this.f22646c).b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        q qVar = (q) this.f22646c;
                        if (qVar.f22660m != null) {
                            qVar.b.d("Unbind from service.", new Object[0]);
                            q qVar2 = (q) this.f22646c;
                            qVar2.f22649a.unbindService(qVar2.f22659l);
                            q qVar3 = (q) this.f22646c;
                            qVar3.f22654g = false;
                            qVar3.f22660m = null;
                            qVar3.f22659l = null;
                        }
                        ((q) this.f22646c).d();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                q qVar4 = (q) ((p) this.f22646c).b;
                qVar4.b.d("unlinkToDeath", new Object[0]);
                qVar4.f22660m.asBinder().unlinkToDeath(qVar4.f22657j, 0);
                qVar4.f22660m = null;
                qVar4.f22654g = false;
                return;
        }
    }
}

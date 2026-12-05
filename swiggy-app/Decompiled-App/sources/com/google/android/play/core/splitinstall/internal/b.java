package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends s {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22785c;

    public /* synthetic */ b(Object obj, int i2) {
        this.b = i2;
        this.f22785c = obj;
    }

    @Override // com.google.android.play.core.splitinstall.internal.s
    public final void a() {
        switch (this.b) {
            case 0:
                c cVar = (c) ((com.google.android.play.core.appupdate.internal.p) this.f22785c).b;
                cVar.b.d("unlinkToDeath", new Object[0]);
                cVar.f22797m.asBinder().unlinkToDeath(cVar.f22794j, 0);
                cVar.f22797m = null;
                cVar.f22791g = false;
                return;
            default:
                synchronized (((c) this.f22785c).f22790f) {
                    try {
                        if (((c) this.f22785c).f22795k.get() > 0 && ((c) this.f22785c).f22795k.decrementAndGet() > 0) {
                            ((c) this.f22785c).b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        c cVar2 = (c) this.f22785c;
                        if (cVar2.f22797m != null) {
                            cVar2.b.d("Unbind from service.", new Object[0]);
                            c cVar3 = (c) this.f22785c;
                            cVar3.f22786a.unbindService(cVar3.f22796l);
                            c cVar4 = (c) this.f22785c;
                            cVar4.f22791g = false;
                            cVar4.f22797m = null;
                            cVar4.f22796l = null;
                        }
                        ((c) this.f22785c).d();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}

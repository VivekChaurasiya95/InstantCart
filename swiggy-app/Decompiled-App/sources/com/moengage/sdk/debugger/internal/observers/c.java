package com.moengage.sdk.debugger.internal.observers;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24875a;
    public final /* synthetic */ com.moengage.firebase.internal.observer.c b;

    public /* synthetic */ c(com.moengage.firebase.internal.observer.c cVar, int i2) {
        this.f24875a = i2;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24875a;
        com.moengage.firebase.internal.observer.c cVar = this.b;
        switch (i2) {
            case 0:
                com.moengage.firebase.internal.observer.c.b(cVar);
                break;
            default:
                com.moengage.firebase.internal.observer.c.b(cVar);
                break;
        }
    }
}

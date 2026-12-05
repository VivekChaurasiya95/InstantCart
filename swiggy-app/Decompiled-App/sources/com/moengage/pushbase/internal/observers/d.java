package com.moengage.pushbase.internal.observers;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24709a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f24709a = i2;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24709a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                new com.moengage.core.internal.initialisation.b(eVar.b, 4).a(eVar.f24710a, false);
                break;
            case 1:
                e.c(eVar);
                break;
            default:
                e.c(eVar);
                break;
        }
    }
}

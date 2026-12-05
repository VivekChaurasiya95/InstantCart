package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.play.core.appupdate.internal.q;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.play.core.appupdate.internal.m {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f22626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, com.google.android.gms.tasks.i iVar, String str, com.google.android.gms.tasks.i iVar2) {
        super(iVar);
        this.b = 0;
        this.f22628e = jVar;
        this.f22627d = str;
        this.f22626c = iVar2;
    }

    @Override // com.google.android.play.core.appupdate.internal.m
    public final void a() {
        switch (this.b) {
            case 0:
                com.google.android.gms.tasks.i iVar = this.f22626c;
                j jVar = (j) this.f22628e;
                String str = (String) this.f22627d;
                try {
                    jVar.f22663a.f22660m.l0(jVar.b, j.a(jVar, str), new i(jVar, iVar, str));
                    return;
                } catch (RemoteException e2) {
                    j.f22661e.c(e2, "requestUpdateInfo(%s)", str);
                    iVar.c(new RuntimeException(e2));
                    return;
                }
            case 1:
                com.google.android.gms.tasks.i iVar2 = this.f22626c;
                j jVar2 = (j) this.f22628e;
                try {
                    jVar2.f22663a.f22660m.T(jVar2.b, j.b(), new h(jVar2, new com.google.android.play.core.appupdate.internal.l("OnCompleteUpdateCallback", 0), iVar2));
                    return;
                } catch (RemoteException e3) {
                    j.f22661e.c(e3, "completeUpdate(%s)", (String) this.f22627d);
                    iVar2.c(new RuntimeException(e3));
                    return;
                }
            default:
                synchronized (((q) this.f22628e).f22653f) {
                    try {
                        q qVar = (q) this.f22628e;
                        com.google.android.gms.tasks.i iVar3 = this.f22626c;
                        qVar.f22652e.add(iVar3);
                        iVar3.f21802a.addOnCompleteListener(new com.airbnb.lottie.network.f(10, qVar, iVar3));
                        if (((q) this.f22628e).f22658k.getAndIncrement() > 0) {
                            ((q) this.f22628e).b.d("Already connected to the service.", new Object[0]);
                        }
                        q.b((q) this.f22628e, (com.google.android.play.core.appupdate.internal.m) this.f22627d);
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, com.google.android.gms.tasks.i iVar, com.google.android.gms.tasks.i iVar2, Object obj2, int i2) {
        super(iVar);
        this.b = i2;
        this.f22628e = obj;
        this.f22626c = iVar2;
        this.f22627d = obj2;
    }
}

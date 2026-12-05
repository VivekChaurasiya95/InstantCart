package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.appupdate.internal.p;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends f {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22734d;

    public h(p pVar, IBinder iBinder) {
        this.b = 1;
        this.f22734d = pVar;
        this.f22733c = iBinder;
    }

    @Override // com.google.android.play.core.review.internal.f
    public final void a() {
        e cVar;
        int i2 = this.b;
        Object obj = this.f22734d;
        Object obj2 = this.f22733c;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                h hVar = (h) obj2;
                e eVar = jVar.f22747m;
                androidx.camera.camera2.internal.compat.workaround.b bVar = jVar.b;
                ArrayList<f> arrayList = jVar.f22738d;
                if (eVar == null && !jVar.f22741g) {
                    bVar.d("Initiate binding to the service.", new Object[0]);
                    arrayList.add(hVar);
                    p pVar = new p(jVar, 1);
                    jVar.f22746l = pVar;
                    jVar.f22741g = true;
                    if (!jVar.f22736a.bindService(jVar.f22742h, pVar, 1)) {
                        bVar.d("Failed to bind to the service.", new Object[0]);
                        jVar.f22741g = false;
                        for (f fVar : arrayList) {
                            zzu zzuVar = new zzu("Failed to bind to the service.");
                            com.google.android.gms.tasks.i iVar = fVar.f22731a;
                            if (iVar != null) {
                                iVar.c(zzuVar);
                            }
                        }
                        arrayList.clear();
                    }
                } else if (jVar.f22741g) {
                    bVar.d("Waiting to bind to the service.", new Object[0]);
                    arrayList.add(hVar);
                } else {
                    hVar.run();
                }
                break;
            case 1:
                j jVar2 = (j) ((p) obj).b;
                IBinder iBinder = (IBinder) obj2;
                int i3 = d.f22730a;
                if (iBinder == null) {
                    cVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    cVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new c(iBinder);
                }
                jVar2.f22747m = cVar;
                jVar2.b.d("linkToDeath", new Object[0]);
                try {
                    jVar2.f22747m.asBinder().linkToDeath(jVar2.f22744j, 0);
                } catch (RemoteException e2) {
                    androidx.camera.camera2.internal.compat.workaround.b bVar2 = jVar2.b;
                    Object[] objArr = new Object[0];
                    bVar2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        LogInstrumentation.e("PlayCore", androidx.camera.camera2.internal.compat.workaround.b.e(bVar2.b, "linkToDeath failed", objArr), e2);
                    }
                }
                jVar2.f22741g = false;
                Iterator it = jVar2.f22738d.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                jVar2.f22738d.clear();
                break;
            default:
                com.google.android.gms.tasks.i iVar2 = (com.google.android.gms.tasks.i) obj2;
                com.google.android.play.core.review.d dVar = (com.google.android.play.core.review.d) obj;
                try {
                    dVar.f22726a.f22747m.b(dVar.b, com.google.android.play.core.review.e.a(), new com.google.android.play.core.review.c(dVar, iVar2));
                } catch (RemoteException e3) {
                    androidx.camera.camera2.internal.compat.workaround.b bVar3 = com.google.android.play.core.review.d.f22725c;
                    Object[] objArr2 = {dVar.b};
                    bVar3.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        LogInstrumentation.e("PlayCore", androidx.camera.camera2.internal.compat.workaround.b.e(bVar3.b, "error requesting in-app review for %s", objArr2), e3);
                    }
                    iVar2.c(new RuntimeException(e3));
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Object obj, com.google.android.gms.tasks.i iVar, Object obj2, int i2) {
        super(iVar);
        this.b = i2;
        this.f22734d = obj;
        this.f22733c = obj2;
    }
}

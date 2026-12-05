package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.play.core.splitinstall.internal.s;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22732a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f22732a = i2;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i2 = this.f22732a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                String str = jVar.f22737c;
                androidx.camera.camera2.internal.compat.workaround.b bVar = jVar.b;
                bVar.d("reportBinderDeath", new Object[0]);
                if (jVar.f22743i.get() != null) {
                    defpackage.e.c();
                    return;
                }
                bVar.d("%s : Binder has died.", str);
                ArrayList<f> arrayList = jVar.f22738d;
                for (f fVar : arrayList) {
                    RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                    com.google.android.gms.tasks.i iVar = fVar.f22731a;
                    if (iVar != null) {
                        iVar.c(remoteException);
                    }
                }
                arrayList.clear();
                jVar.b();
                return;
            default:
                com.google.android.play.core.splitinstall.internal.c cVar = (com.google.android.play.core.splitinstall.internal.c) obj;
                cVar.b.d("reportBinderDeath", new Object[0]);
                if (cVar.f22793i.get() != null) {
                    defpackage.e.c();
                    return;
                }
                cVar.b.d("%s : Binder has died.", cVar.f22787c);
                for (s sVar : cVar.f22788d) {
                    RemoteException remoteException2 = new RemoteException(String.valueOf(cVar.f22787c).concat(" : Binder has died."));
                    com.google.android.gms.tasks.i iVar2 = sVar.f22815a;
                    if (iVar2 != null) {
                        iVar2.c(remoteException2);
                    }
                }
                cVar.f22788d.clear();
                synchronized (cVar.f22790f) {
                    cVar.d();
                    break;
                }
                return;
        }
    }
}

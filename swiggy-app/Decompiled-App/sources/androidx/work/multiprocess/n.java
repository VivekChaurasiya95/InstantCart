package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final class n implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12871a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f12871a = i2;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f12871a) {
            case 0:
                kotlin.coroutines.j jVar = (kotlin.coroutines.j) this.b;
                kotlin.k kVar = Result.b;
                jVar.resumeWith(new Result.Failure(new RuntimeException("Binder died")));
                return;
            case 1:
                com.google.android.play.core.appupdate.internal.q qVar = (com.google.android.play.core.appupdate.internal.q) this.b;
                qVar.b.d("reportBinderDeath", new Object[0]);
                androidx.activity.a.z(qVar.f22656i.get());
                qVar.b.d("%s : Binder has died.", qVar.f22650c);
                Iterator it = qVar.f22651d.iterator();
                while (it.hasNext()) {
                    ((com.google.android.play.core.appupdate.internal.m) it.next()).c(new RemoteException(String.valueOf(qVar.f22650c).concat(" : Binder has died.")));
                }
                qVar.f22651d.clear();
                synchronized (qVar.f22653f) {
                    qVar.d();
                    break;
                }
                return;
            default:
                com.google.android.play.integrity.internal.e eVar = (com.google.android.play.integrity.internal.e) this.b;
                eVar.b.b("reportBinderDeath", new Object[0]);
                androidx.activity.a.z(eVar.f22880j.get());
                eVar.b.b("%s : Binder has died.", eVar.f22873c);
                Iterator it2 = eVar.f22874d.iterator();
                while (it2.hasNext()) {
                    ((com.google.android.play.integrity.internal.u) it2.next()).a(new RemoteException(String.valueOf(eVar.f22873c).concat(" : Binder has died.")));
                }
                eVar.f22874d.clear();
                synchronized (eVar.f22876f) {
                    eVar.d();
                    break;
                }
                return;
        }
    }
}

package androidx.camera.camera2.interop;

import androidx.camera.camera2.internal.k;
import androidx.camera.camera2.internal.l;
import androidx.camera.camera2.internal.q;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.m;
import androidx.concurrent.futures.o;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1281a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f1282c;

    public /* synthetic */ b(c cVar, j jVar, int i2) {
        this.f1281a = i2;
        this.b = cVar;
        this.f1282c = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1281a;
        j jVar = this.f1282c;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.b = true;
                CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                j jVar2 = (j) cVar.f1288g;
                if (jVar2 != null) {
                    jVar2.d(cameraControl$OperationCanceledException);
                    cVar.f1288g = null;
                }
                cVar.f1288g = jVar;
                if (cVar.f1283a) {
                    q qVar = (q) cVar.f1284c;
                    qVar.getClass();
                    j jVar3 = new j();
                    jVar3.f8881c = new o();
                    m mVar = new m(jVar3);
                    jVar3.b = mVar;
                    jVar3.f8880a = l.class;
                    try {
                        qVar.f1168c.execute(new k(1, qVar, jVar3));
                        jVar3.f8880a = "updateSessionConfigAsync";
                    } catch (Exception e2) {
                        mVar.a(e2);
                    }
                    androidx.camera.core.impl.utils.futures.k.d(mVar).addListener(new androidx.activity.o(cVar, 3), (androidx.camera.core.impl.utils.executor.k) cVar.f1285d);
                    cVar.b = false;
                }
                break;
            default:
                cVar.b = true;
                CameraControl$OperationCanceledException cameraControl$OperationCanceledException2 = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                j jVar4 = (j) cVar.f1288g;
                if (jVar4 != null) {
                    jVar4.d(cameraControl$OperationCanceledException2);
                    cVar.f1288g = null;
                }
                cVar.f1288g = jVar;
                if (cVar.f1283a) {
                    q qVar2 = (q) cVar.f1284c;
                    qVar2.getClass();
                    j jVar5 = new j();
                    jVar5.f8881c = new o();
                    m mVar2 = new m(jVar5);
                    jVar5.b = mVar2;
                    jVar5.f8880a = l.class;
                    try {
                        qVar2.f1168c.execute(new k(1, qVar2, jVar5));
                        jVar5.f8880a = "updateSessionConfigAsync";
                    } catch (Exception e3) {
                        mVar2.a(e3);
                    }
                    androidx.camera.core.impl.utils.futures.k.d(mVar2).addListener(new androidx.activity.o(cVar, 3), (androidx.camera.core.impl.utils.executor.k) cVar.f1285d);
                    cVar.b = false;
                }
                break;
        }
    }
}

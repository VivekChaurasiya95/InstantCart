package androidx.camera.camera2.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f942a;
    public final /* synthetic */ io.ktor.client.plugins.api.c b;

    public /* synthetic */ c0(io.ktor.client.plugins.api.c cVar, int i2) {
        this.f942a = i2;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f942a;
        io.ktor.client.plugins.api.c cVar = this.b;
        switch (i2) {
            case 0:
                Camera2CameraImpl$InternalState camera2CameraImpl$InternalState = ((g0) ((e) cVar.f85984d).b).f1079e;
                Camera2CameraImpl$InternalState camera2CameraImpl$InternalState2 = Camera2CameraImpl$InternalState.OPENING;
                e eVar = (e) cVar.f85984d;
                if (camera2CameraImpl$InternalState == camera2CameraImpl$InternalState2) {
                    ((g0) eVar.b).u("Camera onError timeout, reopen it.", null);
                    ((g0) ((e) cVar.f85984d).b).F(Camera2CameraImpl$InternalState.REOPENING);
                    ((g0) ((e) cVar.f85984d).b).f1083i.b();
                } else {
                    ((g0) eVar.b).u("Camera skip reopen at state: " + ((g0) ((e) cVar.f85984d).b).f1079e, null);
                }
                break;
            default:
                if (!((AtomicBoolean) cVar.f85983c).getAndSet(true)) {
                    ((g0) ((e) cVar.f85984d).b).f1077c.execute(new c0(cVar, 0));
                    break;
                }
                break;
        }
    }
}

package androidx.camera.camera2.internal;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1258a;
    public final /* synthetic */ a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f1259c;

    public /* synthetic */ v1(a2 a2Var, long j2, int i2) {
        this.f1258a = i2;
        this.b = a2Var;
        this.f1259c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1258a;
        int i3 = 1;
        long j2 = this.f1259c;
        a2 a2Var = this.b;
        switch (i2) {
            case 0:
                if (j2 == a2Var.f928k) {
                    a2Var.b();
                }
                break;
            case 1:
                if (j2 == a2Var.f928k) {
                    ScheduledFuture scheduledFuture = a2Var.f927j;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        a2Var.f927j = null;
                    }
                    androidx.concurrent.futures.j jVar = a2Var.r;
                    if (jVar != null) {
                        jVar.b(new androidx.camera.core.z0(1));
                        a2Var.r = null;
                    }
                }
                break;
            case 2:
                a2Var.b.execute(new v1(a2Var, j2, i3));
                break;
            default:
                a2Var.b.execute(new v1(a2Var, j2, 0));
                break;
        }
    }
}

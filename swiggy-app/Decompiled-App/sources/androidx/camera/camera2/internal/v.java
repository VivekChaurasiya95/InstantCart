package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements androidx.concurrent.futures.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1249a;
    public final /* synthetic */ g0 b;

    public /* synthetic */ v(g0 g0Var, int i2) {
        this.f1249a = i2;
        this.b = g0Var;
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        int i2 = this.f1249a;
        g0 g0Var = this.b;
        switch (i2) {
            case 0:
                try {
                    ArrayList arrayList = new ArrayList(g0Var.f1076a.q().b().f1518c);
                    arrayList.add((i1) g0Var.y.f1071f);
                    arrayList.add(new y(g0Var, jVar));
                    g0Var.b.f1030a.L(g0Var.f1084j.f1113a, g0Var.f1077c, com.facebook.appevents.ml.g.u(arrayList));
                    return "configAndCloseTask";
                } catch (CameraAccessExceptionCompat | SecurityException e2) {
                    g0Var.u("Unable to open camera for configAndClose: " + e2.getMessage(), e2);
                    jVar.d(e2);
                    return "configAndCloseTask";
                }
            default:
                try {
                    g0Var.f1077c.execute(new k(5, g0Var, jVar));
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    jVar.d(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
        }
    }
}

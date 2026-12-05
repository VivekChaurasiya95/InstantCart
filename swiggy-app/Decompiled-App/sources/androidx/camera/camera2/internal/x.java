package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1265a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i2) {
        this.f1265a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1265a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                g0 g0Var = (g0) obj;
                g0Var.v = false;
                g0Var.u = false;
                g0Var.u("OpenCameraConfigAndClose is done, state: " + g0Var.f1079e, null);
                int iOrdinal = g0Var.f1079e.ordinal();
                if (iOrdinal == 1 || iOrdinal == 4) {
                    in.swiggy.android.feature.logout.a.o(g0Var.n.isEmpty(), null);
                    g0Var.v();
                    return;
                }
                if (iOrdinal != 6) {
                    g0Var.u("OpenCameraConfigAndClose finished while in state: " + g0Var.f1079e, null);
                    return;
                }
                int i3 = g0Var.f1086l;
                if (i3 == 0) {
                    g0Var.K(false);
                    return;
                } else {
                    g0Var.u("OpenCameraConfigAndClose in error: ".concat(g0.w(i3)), null);
                    g0Var.f1083i.b();
                    return;
                }
            case 1:
                e0 e0Var = (e0) obj;
                if (e0Var.b) {
                    return;
                }
                in.swiggy.android.feature.logout.a.o(((f0) e0Var.f1058d).f1066f.f1079e == Camera2CameraImpl$InternalState.REOPENING || ((f0) e0Var.f1058d).f1066f.f1079e == Camera2CameraImpl$InternalState.REOPENING_QUIRK, null);
                boolean zC = ((f0) e0Var.f1058d).c();
                g0 g0Var2 = ((f0) e0Var.f1058d).f1066f;
                if (zC) {
                    g0Var2.J(true);
                    return;
                } else {
                    g0Var2.K(true);
                    return;
                }
            case 2:
                ((CameraDevice) obj).close();
                return;
            case 3:
                ((v0) obj).f1257i.c();
                return;
            case 4:
                ((androidx.camera.core.s0) obj).clear();
                return;
            case 5:
                r1 r1Var = (r1) obj;
                synchronized (r1Var.f1194a) {
                    if (r1Var.b.isEmpty()) {
                        return;
                    }
                    try {
                        r1Var.h(r1Var.b);
                        r1Var.b.clear();
                        return;
                    } catch (Throwable th) {
                        r1Var.b.clear();
                        throw th;
                    }
                }
            case 6:
                for (m2 m2Var : (LinkedHashSet) obj) {
                    m2Var.getClass();
                    m2Var.c(m2Var);
                }
                return;
            default:
                ((defpackage.b) obj).c();
                return;
        }
    }
}

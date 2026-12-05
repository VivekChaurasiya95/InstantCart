package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1127a;
    public final /* synthetic */ m2 b;

    public /* synthetic */ k2(m2 m2Var, int i2) {
        this.f1127a = i2;
        this.b = m2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1127a;
        m2 m2Var = this.b;
        switch (i2) {
            case 0:
                m2Var.g(m2Var);
                return;
            default:
                m2Var.l("Session call super.close()");
                in.swiggy.android.feature.logout.a.n(m2Var.f1140g, "Need to call openCaptureSession before using this API.");
                f2 f2Var = m2Var.b;
                synchronized (f2Var.b) {
                    ((LinkedHashSet) f2Var.f1069d).add(m2Var);
                    break;
                }
                ((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.f1140g.b).f23455a).close();
                m2Var.f1137d.execute(new k2(m2Var, 0));
                return;
        }
    }
}

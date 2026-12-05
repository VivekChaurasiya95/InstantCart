package androidx.camera.camera2.internal;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1121a;
    public final /* synthetic */ m2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m2 f1122c;

    public /* synthetic */ j2(m2 m2Var, m2 m2Var2, int i2) {
        this.f1121a = i2;
        this.b = m2Var;
        this.f1122c = m2Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1121a) {
            case 0:
                m2 m2Var = this.b;
                m2 m2Var2 = this.f1122c;
                f2 f2Var = m2Var.b;
                synchronized (f2Var.b) {
                    ((LinkedHashSet) f2Var.f1068c).remove(m2Var);
                    ((LinkedHashSet) f2Var.f1069d).remove(m2Var);
                    break;
                }
                m2Var.g(m2Var2);
                if (m2Var.f1140g != null) {
                    Objects.requireNonNull(m2Var.f1139f);
                    m2Var.f1139f.c(m2Var2);
                    return;
                } else {
                    in.swiggy.android.instamart_widgets.di.b.h0("SyncCaptureSessionBase", "[" + m2Var + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
                    return;
                }
            default:
                m2 m2Var3 = this.b;
                m2 m2Var4 = this.f1122c;
                Objects.requireNonNull(m2Var3.f1139f);
                m2Var3.f1139f.g(m2Var4);
                return;
        }
    }
}

package androidx.camera.core.processing;

import androidx.camera.core.impl.h0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1793a;
    public final /* synthetic */ h0 b;

    public /* synthetic */ i(h0 h0Var, int i2) {
        this.f1793a = i2;
        this.b = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1793a;
        h0 h0Var = this.b;
        switch (i2) {
            case 0:
                h0Var.a();
                break;
            default:
                h0Var.b();
                break;
        }
    }
}

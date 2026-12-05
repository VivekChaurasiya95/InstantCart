package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.core.os.OperationCanceledException;
import in.juspay.hypersdk.core.SdkTracker;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1690a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1696h;

    public /* synthetic */ j0(k0 k0Var, x0 x0Var, Matrix matrix, x0 x0Var2, Rect rect, d0 d0Var, androidx.concurrent.futures.j jVar) {
        this.b = k0Var;
        this.f1691c = x0Var;
        this.f1693e = matrix;
        this.f1692d = x0Var2;
        this.f1694f = rect;
        this.f1695g = d0Var;
        this.f1696h = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1690a) {
            case 0:
                k0 k0Var = (k0) this.b;
                x0 x0Var = (x0) this.f1691c;
                Matrix matrix = (Matrix) this.f1693e;
                x0 x0Var2 = (x0) this.f1692d;
                Rect rect = (Rect) this.f1694f;
                d0 d0Var = (d0) this.f1695g;
                androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.f1696h;
                if (!k0Var.s) {
                    jVar.d(new OperationCanceledException("ImageAnalysis is detached"));
                } else {
                    j1 j1Var = new j1(x0Var2, null, new f(x0Var.T0().b(), x0Var.T0().getTimestamp(), k0Var.f1709e ? 0 : k0Var.b, matrix));
                    if (!rect.isEmpty()) {
                        j1Var.d(rect);
                    }
                    d0Var.analyze(j1Var);
                    jVar.b(null);
                }
                break;
            default:
                ((SdkTracker) this.b).lambda$trackAndLogException$15((String) this.f1691c, (String) this.f1692d, (String) this.f1693e, (Throwable) this.f1694f, (String) this.f1695g, (String) this.f1696h);
                break;
        }
    }

    public /* synthetic */ j0(SdkTracker sdkTracker, String str, String str2, String str3, Throwable th, String str4, String str5) {
        this.b = sdkTracker;
        this.f1691c = str;
        this.f1692d = str2;
        this.f1693e = str3;
        this.f1694f = th;
        this.f1695g = str4;
        this.f1696h = str5;
    }
}

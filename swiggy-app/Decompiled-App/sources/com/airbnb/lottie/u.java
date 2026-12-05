package com.airbnb.lottie;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14532a;
    public final /* synthetic */ x b;

    public /* synthetic */ u(x xVar, int i2) {
        this.f14532a = i2;
        this.b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14532a;
        x xVar = this.b;
        switch (i2) {
            case 0:
                Drawable.Callback callback = xVar.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(xVar);
                    return;
                }
                return;
            default:
                Semaphore semaphore = xVar.P;
                com.airbnb.lottie.model.layer.d dVar = xVar.r;
                if (dVar == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    dVar.r(xVar.b.d());
                    if (x.U && xVar.N) {
                        if (xVar.Q == null) {
                            xVar.Q = new Handler(Looper.getMainLooper());
                            xVar.R = new u(xVar, 0);
                        }
                        xVar.Q.post(xVar.R);
                    }
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
        }
    }
}

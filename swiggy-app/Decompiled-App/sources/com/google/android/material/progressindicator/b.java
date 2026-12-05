package com.google.android.material.progressindicator;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22204a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f22204a = i2;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f22204a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                if (dVar.f22211e > 0) {
                    SystemClock.uptimeMillis();
                }
                dVar.setVisibility(0);
                break;
            default:
                ((l) dVar.getCurrentDrawable()).c(false, false, true);
                if (dVar.getProgressDrawable() == null || !dVar.getProgressDrawable().isVisible()) {
                    if (dVar.getIndeterminateDrawable() == null || !dVar.getIndeterminateDrawable().isVisible()) {
                        dVar.setVisibility(4);
                    }
                }
                break;
        }
    }
}

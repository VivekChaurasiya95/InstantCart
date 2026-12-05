package com.bumptech.glide.load.engine;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15144a;
    public final Runnable b;

    public /* synthetic */ a(Runnable runnable, int i2) {
        this.f15144a = i2;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15144a) {
            case 0:
                Process.setThreadPriority(10);
                this.b.run();
                break;
            case 1:
                try {
                    this.b.run();
                } catch (Exception e2) {
                    com.facebook.appevents.internal.e.p("Executor", "Background execution failure.", e2);
                    return;
                }
                break;
            default:
                Process.setThreadPriority(0);
                this.b.run();
                break;
        }
    }
}

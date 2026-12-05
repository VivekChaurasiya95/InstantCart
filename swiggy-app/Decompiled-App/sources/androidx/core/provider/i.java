package androidx.core.provider;

import android.os.Process;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9833a;

    public i(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f9833a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f9833a);
        super.run();
    }
}

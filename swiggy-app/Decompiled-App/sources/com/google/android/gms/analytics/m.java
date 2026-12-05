package com.google.android.gms.analytics;

import android.os.Process;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        super.run();
    }
}

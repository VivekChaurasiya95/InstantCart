package org.apache.commons.io.function;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88966a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i2) {
        this.f88966a = i2;
        this.b = obj;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i2 = this.f88966a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((Runnable) obj).run();
                break;
            default:
                ((IOIterator) obj).remove();
                break;
        }
    }
}

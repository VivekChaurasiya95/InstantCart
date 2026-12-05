package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88942a;
    public final /* synthetic */ IORunnable b;

    public /* synthetic */ c(IORunnable iORunnable, int i2) {
        this.f88942a = i2;
        this.b = iORunnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f88942a;
        IORunnable iORunnable = this.b;
        switch (i2) {
            case 0:
                Erase.run(iORunnable);
                break;
            default:
                iORunnable.lambda$asRunnable$0();
                break;
        }
    }
}

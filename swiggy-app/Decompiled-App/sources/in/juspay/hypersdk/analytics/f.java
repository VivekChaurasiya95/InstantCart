package in.juspay.hypersdk.analytics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27553a;
    public final /* synthetic */ LogSessioniser b;

    public /* synthetic */ f(LogSessioniser logSessioniser, int i2) {
        this.f27553a = i2;
        this.b = logSessioniser;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27553a;
        LogSessioniser logSessioniser = this.b;
        switch (i2) {
            case 0:
                logSessioniser.lambda$pushLogsToPusher$2();
                break;
            case 1:
                logSessioniser.lambda$stopLogSessioniserOnTerminate$3();
                break;
            case 2:
                logSessioniser.lambda$startLogSessioniserOnLogCount$1();
                break;
            default:
                logSessioniser.lambda$startLogSessioniser$0();
                break;
        }
    }
}

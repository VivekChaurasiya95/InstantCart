package in.juspay.hypersdk.analytics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27550a;
    public final /* synthetic */ LogPusher.LogPushTimerTask b;

    public /* synthetic */ c(LogPusher.LogPushTimerTask logPushTimerTask, int i2) {
        this.f27550a = i2;
        this.b = logPushTimerTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27550a;
        LogPusher.LogPushTimerTask logPushTimerTask = this.b;
        switch (i2) {
            case 0:
                logPushTimerTask.lambda$run$1();
                break;
            default:
                logPushTimerTask.lambda$pushAllLogs$0();
                break;
        }
    }
}

package in.juspay.hypersdk.analytics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27552a;
    public final /* synthetic */ LogPusherExp b;

    public /* synthetic */ e(LogPusherExp logPusherExp, int i2) {
        this.f27552a = i2;
        this.b = logPusherExp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27552a;
        LogPusherExp logPusherExp = this.b;
        switch (i2) {
            case 0:
                logPusherExp.lambda$pushAllLogs$6();
                break;
            case 1:
                logPusherExp.pushCrashLogFile();
                break;
            case 2:
                logPusherExp.lambda$clearBacklog$1();
                break;
            default:
                logPusherExp.stopLogPusherOnTerminate();
                break;
        }
    }
}

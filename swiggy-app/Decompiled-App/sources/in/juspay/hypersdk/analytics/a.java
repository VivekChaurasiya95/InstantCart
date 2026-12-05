package in.juspay.hypersdk.analytics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27546a;
    public final /* synthetic */ LogManager b;

    public /* synthetic */ a(LogManager logManager, int i2) {
        this.f27546a = i2;
        this.b = logManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27546a;
        LogManager logManager = this.b;
        switch (i2) {
            case 0:
                LogManager.initialize$lambda$0(logManager);
                break;
            case 1:
                LogManager.initialize$lambda$1(logManager);
                break;
            case 2:
                LogManager.initialize$lambda$2(logManager);
                break;
            case 3:
                LogManager.stopLogPusherOnTerminate$lambda$5(logManager);
                break;
            default:
                LogManager.startLogPusherTimer$lambda$4(logManager);
                break;
        }
    }
}

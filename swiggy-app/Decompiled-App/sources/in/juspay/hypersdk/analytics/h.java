package in.juspay.hypersdk.analytics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27555a;
    public final /* synthetic */ LogSessioniserExp b;

    public /* synthetic */ h(LogSessioniserExp logSessioniserExp, int i2) {
        this.f27555a = i2;
        this.b = logSessioniserExp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27555a;
        LogSessioniserExp logSessioniserExp = this.b;
        switch (i2) {
            case 0:
                LogSessioniserExp.access$200(logSessioniserExp);
                break;
            case 1:
                logSessioniserExp.updatePushFile();
                break;
            case 2:
                logSessioniserExp.lambda$startPushing$2();
                break;
            default:
                logSessioniserExp.lambda$stopLogSessioniserOnTerminate$0();
                break;
        }
    }
}

package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27628a;
    public final /* synthetic */ DuiInterface b;

    public /* synthetic */ n(DuiInterface duiInterface, int i2) {
        this.f27628a = i2;
        this.b = duiInterface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27628a;
        DuiInterface duiInterface = this.b;
        switch (i2) {
            case 0:
                duiInterface.lambda$requestKeyboardHide$9();
                break;
            case 1:
                duiInterface.lambda$onDuiReady$2();
                break;
            default:
                duiInterface.lambda$suppressKeyboard$8();
                break;
        }
    }
}

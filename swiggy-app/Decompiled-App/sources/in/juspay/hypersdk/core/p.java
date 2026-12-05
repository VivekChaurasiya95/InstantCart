package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27637a;
    public final /* synthetic */ DynamicUI b;

    public /* synthetic */ p(DynamicUI dynamicUI, int i2) {
        this.f27637a = i2;
        this.b = dynamicUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27637a;
        DynamicUI dynamicUI = this.b;
        switch (i2) {
            case 0:
                dynamicUI.createWebView();
                break;
            default:
                dynamicUI.loadData();
                break;
        }
    }
}

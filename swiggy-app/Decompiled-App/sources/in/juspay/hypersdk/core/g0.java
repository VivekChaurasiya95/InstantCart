package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27592a;
    public final /* synthetic */ JBridge b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27593c;

    public /* synthetic */ g0(JBridge jBridge, String str, int i2) {
        this.f27592a = i2;
        this.b = jBridge;
        this.f27593c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27592a;
        String str = this.f27593c;
        JBridge jBridge = this.b;
        switch (i2) {
            case 0:
                jBridge.lambda$showJuspayLoader$0(str);
                break;
            default:
                jBridge.lambda$hideJuspayLoader$1(str);
                break;
        }
    }
}

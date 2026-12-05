package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27577a;
    public final /* synthetic */ AndroidInterface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27579d;

    public /* synthetic */ e(int i2, AndroidInterface androidInterface, String str, String str2) {
        this.f27577a = i2;
        this.b = androidInterface;
        this.f27578c = str;
        this.f27579d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27577a;
        String str = this.f27579d;
        String str2 = this.f27578c;
        AndroidInterface androidInterface = this.b;
        switch (i2) {
            case 0:
                androidInterface.lambda$runCmdsInBg$9(str2, str);
                break;
            case 1:
                androidInterface.lambda$updateProperties$11(str2, str);
                break;
            case 2:
                androidInterface.lambda$runInUI$8(str2, str);
                break;
            default:
                androidInterface.lambda$runCmdsInUI$10(str2, str);
                break;
        }
    }
}

package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27581a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27583d;

    public /* synthetic */ f(AndroidInterface androidInterface, String str, int i2) {
        this.f27583d = androidInterface;
        this.f27582c = str;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27581a;
        String str = this.f27582c;
        int i3 = this.b;
        Object obj = this.f27583d;
        switch (i2) {
            case 0:
                ((AndroidInterface) obj).lambda$removeView$6(str, i3);
                break;
            default:
                ((DuiInterface) obj).lambda$attachMerchantView$1(i3, str);
                break;
        }
    }

    public /* synthetic */ f(DuiInterface duiInterface, int i2, String str) {
        this.f27583d = duiInterface;
        this.b = i2;
        this.f27582c = str;
    }
}

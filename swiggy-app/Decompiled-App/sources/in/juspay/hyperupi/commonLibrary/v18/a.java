package in.juspay.hyperupi.commonLibrary.v18;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27737a;
    public final /* synthetic */ CL18 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f27742g;

    public /* synthetic */ a(CL18 cl18, String str, String str2, String str3, String str4, String str5, int i2) {
        this.f27737a = i2;
        this.b = cl18;
        this.f27738c = str;
        this.f27739d = str2;
        this.f27740e = str3;
        this.f27741f = str4;
        this.f27742g = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27737a) {
            case 0:
                CL18.registerApp$lambda$5(this.b, this.f27738c, this.f27739d, this.f27740e, this.f27741f, this.f27742g);
                break;
            case 1:
                CL18.registerUPILiteOnboarding$lambda$9(this.b, this.f27738c, this.f27739d, this.f27740e, this.f27741f, this.f27742g);
                break;
            default:
                CL18.registerUPILiteState$lambda$10(this.b, this.f27738c, this.f27739d, this.f27740e, this.f27741f, this.f27742g);
                break;
        }
    }
}

package in.juspay.hyperupi.commonLibrary.v18;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27743a;
    public final /* synthetic */ CL18 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27747f;

    public /* synthetic */ b(CL18 cl18, String str, String str2, String str3, String str4, int i2) {
        this.f27743a = i2;
        this.b = cl18;
        this.f27744c = str;
        this.f27745d = str2;
        this.f27746e = str3;
        this.f27747f = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27743a;
        String str = this.f27747f;
        String str2 = this.f27746e;
        String str3 = this.f27745d;
        String str4 = this.f27744c;
        CL18 cl18 = this.b;
        switch (i2) {
            case 0:
                CL18.getUPILiteBalance$lambda$11(cl18, str4, str3, str2, str);
                break;
            case 1:
                CL18.isUpiLiteBound$lambda$7(cl18, str4, str3, str2, str);
                break;
            default:
                CL18.unBindDevice$lambda$8(cl18, str4, str3, str2, str);
                break;
        }
    }
}

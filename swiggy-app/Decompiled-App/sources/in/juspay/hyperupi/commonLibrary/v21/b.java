package in.juspay.hyperupi.commonLibrary.v21;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27751a;
    public final /* synthetic */ CL21 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27752c;

    public /* synthetic */ b(CL21 cl21, String str, int i2) {
        this.f27751a = i2;
        this.b = cl21;
        this.f27752c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27751a;
        String str = this.f27752c;
        CL21 cl21 = this.b;
        switch (i2) {
            case 0:
                CL21.isUpiLiteSupported$lambda$7(cl21, str);
                break;
            default:
                CL21.isDeviceSupported$lambda$5(cl21, str);
                break;
        }
    }
}

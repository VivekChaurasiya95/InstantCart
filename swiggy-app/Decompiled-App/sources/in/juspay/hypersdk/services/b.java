package in.juspay.hypersdk.services;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27708a;
    public final /* synthetic */ HyperPaymentsServices b;

    public /* synthetic */ b(HyperPaymentsServices hyperPaymentsServices, int i2) {
        this.f27708a = i2;
        this.b = hyperPaymentsServices;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27708a;
        HyperPaymentsServices hyperPaymentsServices = this.b;
        switch (i2) {
            case 0:
                hyperPaymentsServices.lambda$runProcessWaitQueue$5();
                break;
            case 1:
                hyperPaymentsServices.lambda$initiate$3();
                break;
            case 2:
                hyperPaymentsServices.lambda$handleOnEvent$1();
                break;
            default:
                hyperPaymentsServices.lambda$handleOnEvent$0();
                break;
        }
    }
}

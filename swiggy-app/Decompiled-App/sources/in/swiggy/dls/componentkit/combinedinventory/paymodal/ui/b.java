package in.swiggy.dls.componentkit.combinedinventory.paymodal.ui;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80292a;
    public final /* synthetic */ PayModalOfferWidget b;

    public /* synthetic */ b(PayModalOfferWidget payModalOfferWidget, int i2) {
        this.f80292a = i2;
        this.b = payModalOfferWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f80292a;
        PayModalOfferWidget payModalOfferWidget = this.b;
        switch (i2) {
            case 0:
                PayModalOfferWidget.m(payModalOfferWidget);
                break;
            default:
                PayModalOfferWidget.p(payModalOfferWidget);
                break;
        }
    }
}

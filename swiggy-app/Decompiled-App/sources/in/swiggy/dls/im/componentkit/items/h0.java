package in.swiggy.dls.im.componentkit.items;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83842a;
    public final /* synthetic */ OfferFlippingView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f83843c;

    public /* synthetic */ h0(OfferFlippingView offerFlippingView, long j2, int i2) {
        this.f83842a = i2;
        this.b = offerFlippingView;
        this.f83843c = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83842a;
        long j2 = this.f83843c;
        OfferFlippingView offerFlippingView = this.b;
        switch (i2) {
            case 0:
                offerFlippingView.g(offerFlippingView.f83731c, j2);
                break;
            default:
                offerFlippingView.g(offerFlippingView.f83731c, j2);
                break;
        }
        return Unit.f87273a;
    }
}

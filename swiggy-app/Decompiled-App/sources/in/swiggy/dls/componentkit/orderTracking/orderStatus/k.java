package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import com.airbnb.lottie.z;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81288a;
    public final /* synthetic */ OrderTrackingStatusCardView b;

    public /* synthetic */ k(OrderTrackingStatusCardView orderTrackingStatusCardView, int i2) {
        this.f81288a = i2;
        this.b = orderTrackingStatusCardView;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f81288a;
        OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
        switch (i2) {
            case 0:
                orderTrackingStatusCardView.binding.I.setVisibility(8);
                break;
            default:
                orderTrackingStatusCardView.binding.f80777c.setVisibility(8);
                break;
        }
    }
}

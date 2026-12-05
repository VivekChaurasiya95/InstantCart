package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import com.airbnb.lottie.z;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81286a;
    public final /* synthetic */ OrderTrackingStatusCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.lottie.a f81287c;

    public /* synthetic */ j(OrderTrackingStatusCardView orderTrackingStatusCardView, in.swiggy.dls.componentkit.lottie.a aVar, int i2) {
        this.f81286a = i2;
        this.b = orderTrackingStatusCardView;
        this.f81287c = aVar;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f81286a;
        in.swiggy.dls.componentkit.lottie.a aVar = this.f81287c;
        OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
        com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
        switch (i2) {
            case 0:
                DLSLottieAnimationView dLSLottieAnimationView = orderTrackingStatusCardView.binding.I;
                dLSLottieAnimationView.setComposition(jVar);
                dLSLottieAnimationView.setVisibility(0);
                dLSLottieAnimationView.setRepeatMode(aVar.b);
                dLSLottieAnimationView.setRepeatCount(aVar.f80912c);
                dLSLottieAnimationView.setClipToOutline(true);
                dLSLottieAnimationView.setOutlineProvider(new q(orderTrackingStatusCardView, 1));
                if (!orderTrackingStatusCardView.isSetDataModelFromMinimized) {
                    dLSLottieAnimationView.j();
                }
                break;
            default:
                DLSLottieAnimationView dLSLottieAnimationView2 = orderTrackingStatusCardView.binding.f80777c;
                dLSLottieAnimationView2.setComposition(jVar);
                dLSLottieAnimationView2.setVisibility(orderTrackingStatusCardView.isMinimized ? 8 : 0);
                dLSLottieAnimationView2.setRepeatMode(aVar.b);
                dLSLottieAnimationView2.setRepeatCount(aVar.f80912c);
                dLSLottieAnimationView2.setClipToOutline(true);
                dLSLottieAnimationView2.setOutlineProvider(new q(orderTrackingStatusCardView, 2));
                if (!orderTrackingStatusCardView.isSetDataModelFromMinimized) {
                    dLSLottieAnimationView2.j();
                }
                break;
        }
    }
}

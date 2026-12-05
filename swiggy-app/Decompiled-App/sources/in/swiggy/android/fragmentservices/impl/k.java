package in.swiggy.android.fragmentservices.impl;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51572a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f51573c;

    public /* synthetic */ k(View view, LottieAnimationView lottieAnimationView, int i2) {
        this.f51572a = i2;
        this.b = view;
        this.f51573c = lottieAnimationView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f51572a;
        LottieAnimationView lottieAnimationView = this.f51573c;
        View view = this.b;
        switch (i2) {
            case 0:
                view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(1000L).withEndAction(new k(view, lottieAnimationView, 1)).start();
                break;
            default:
                view.setVisibility(8);
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.k();
                lottieAnimationView.setLayerType(0, null);
                break;
        }
    }
}

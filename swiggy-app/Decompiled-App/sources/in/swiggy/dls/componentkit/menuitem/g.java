package in.swiggy.dls.componentkit.menuitem;

import android.animation.StateListAnimator;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements com.airbnb.lottie.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81057a;
    public final /* synthetic */ LottieAnimationView b;

    public /* synthetic */ g(LottieAnimationView lottieAnimationView, int i2) {
        this.f81057a = i2;
        this.b = lottieAnimationView;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f81057a;
        LottieAnimationView lottieAnimationView = this.b;
        switch (i2) {
            case 0:
                int i3 = HorizontalMenuItem.n;
                lottieAnimationView.setVisibility(8);
                break;
            case 1:
                StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                lottieAnimationView.setVisibility(8);
                break;
            default:
                int i4 = RecommendedDishFirstRevampedItemToingV2.o;
                lottieAnimationView.setVisibility(8);
                break;
        }
    }
}

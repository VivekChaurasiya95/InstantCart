package in.swiggy.android.itemcollection;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.j;
import com.airbnb.lottie.z;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55329a;
    public final /* synthetic */ LottieAnimationView b;

    public /* synthetic */ a(LottieAnimationView lottieAnimationView, int i2) {
        this.f55329a = i2;
        this.b = lottieAnimationView;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f55329a;
        LottieAnimationView lottieAnimationView = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                if (jVar != null) {
                    lottieAnimationView.setComposition(jVar);
                    lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                break;
            default:
                lottieAnimationView.setVisibility(8);
                break;
        }
    }
}

package in.swiggy.android.commonsui.bindingadapters;

import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32220a;
    public final /* synthetic */ DLSLottieAnimationView b;

    public /* synthetic */ y(DLSLottieAnimationView dLSLottieAnimationView, int i2) {
        this.f32220a = i2;
        this.b = dLSLottieAnimationView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f32220a;
        DLSLottieAnimationView dLSLottieAnimationView = this.b;
        switch (i2) {
            case 0:
                dLSLottieAnimationView.j();
                dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                dLSLottieAnimationView.i();
                dLSLottieAnimationView.k();
                break;
            case 1:
                dLSLottieAnimationView.f();
                break;
            default:
                dLSLottieAnimationView.j();
                break;
        }
    }
}

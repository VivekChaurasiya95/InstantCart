package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.content.SharedPreferences;
import android.widget.LinearLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DLSLottieAnimationView f56436a;
    public final /* synthetic */ OfferNudgePresentationInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f56437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f56439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56442h;

    public q(DLSLottieAnimationView dLSLottieAnimationView, OfferNudgePresentationInfo offerNudgePresentationInfo, LinearLayout linearLayout, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f56436a = dLSLottieAnimationView;
        this.b = offerNudgePresentationInfo;
        this.f56437c = linearLayout;
        this.f56438d = menuFragmentV4;
        this.f56439e = str;
        this.f56440f = kVar;
        this.f56441g = aVar;
        this.f56442h = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.removeAllListeners();
        DLSLottieAnimationView dLSLottieAnimationView = this.f56436a;
        dLSLottieAnimationView.setVisibility(0);
        dLSLottieAnimationView.setMinProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        dLSLottieAnimationView.setMaxProgress(1.0f);
        dLSLottieAnimationView.setAlpha(1.0f);
        dLSLottieAnimationView.setMinFrame(33);
        if (this.b.getShowUnlockAnimation()) {
            this.f56437c.performHapticFeedback(1);
        }
        dLSLottieAnimationView.j();
        DLSLottieAnimationView dLSLottieAnimationView2 = this.f56436a;
        dLSLottieAnimationView2.c(new in.swiggy.android.instamart_widgets_kit.bindingadapters.k(dLSLottieAnimationView2, this.f56438d, this.f56439e, this.f56440f, this.f56441g, this.f56442h, 2));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

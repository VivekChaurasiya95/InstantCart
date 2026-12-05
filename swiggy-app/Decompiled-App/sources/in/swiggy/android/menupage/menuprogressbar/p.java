package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.SharedPreferences;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f56427a;
    public final /* synthetic */ CircularProgressIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DLSLottieAnimationView f56428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DLSLottieAnimationView f56430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f56432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56435j;

    public p(AnimatorSet animatorSet, CircularProgressIndicator circularProgressIndicator, DLSLottieAnimationView dLSLottieAnimationView, OfferNudgePresentationInfo offerNudgePresentationInfo, DLSLottieAnimationView dLSLottieAnimationView2, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f56427a = animatorSet;
        this.b = circularProgressIndicator;
        this.f56428c = dLSLottieAnimationView;
        this.f56429d = offerNudgePresentationInfo;
        this.f56430e = dLSLottieAnimationView2;
        this.f56431f = menuFragmentV4;
        this.f56432g = str;
        this.f56433h = kVar;
        this.f56434i = aVar;
        this.f56435j = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f56427a.removeAllListeners();
        CircularProgressIndicator circularProgressIndicator = this.b;
        circularProgressIndicator.setProgress(100);
        circularProgressIndicator.setVisibility(0);
        this.f56428c.j();
        if (this.f56429d.getShowUnlockAnimation()) {
            DLSLottieAnimationView dLSLottieAnimationView = this.f56430e;
            dLSLottieAnimationView.setVisibility(0);
            dLSLottieAnimationView.j();
        }
        u.f56471a.o(this.f56431f, this.f56432g, this.f56433h, this.f56434i, this.f56435j);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

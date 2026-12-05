package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f56443a;
    public final /* synthetic */ CircularProgressIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DLSLottieAnimationView f56448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CircularProgressIndicator f56449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f56451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56454m;

    public r(AnimatorSet animatorSet, CircularProgressIndicator circularProgressIndicator, DlsTextView dlsTextView, DlsTextView dlsTextView2, OfferNudgePresentationInfo offerNudgePresentationInfo, DlsTextView dlsTextView3, DLSLottieAnimationView dLSLottieAnimationView, CircularProgressIndicator circularProgressIndicator2, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f56443a = animatorSet;
        this.b = circularProgressIndicator;
        this.f56444c = dlsTextView;
        this.f56445d = dlsTextView2;
        this.f56446e = offerNudgePresentationInfo;
        this.f56447f = dlsTextView3;
        this.f56448g = dLSLottieAnimationView;
        this.f56449h = circularProgressIndicator2;
        this.f56450i = menuFragmentV4;
        this.f56451j = str;
        this.f56452k = kVar;
        this.f56453l = aVar;
        this.f56454m = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f56443a.removeAllListeners();
        CircularProgressIndicator circularProgressIndicator = this.b;
        circularProgressIndicator.setVisibility(8);
        this.f56444c.setVisibility(8);
        DlsTextView dlsTextView = this.f56445d;
        dlsTextView.setVisibility(0);
        OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56446e;
        String header = offerNudgePresentationInfo.getHeader();
        if (header == null) {
            header = "";
        }
        u.k(dlsTextView, header, offerNudgePresentationInfo.getHeaderImage(), false);
        DlsTextView dlsTextView2 = this.f56447f;
        dlsTextView2.setVisibility(0);
        String subHeader = offerNudgePresentationInfo.getSubHeader();
        u.k(dlsTextView2, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), true);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorC = j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
        ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
        objectAnimatorC2.addListener(new l(circularProgressIndicator, 1));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f56448g, (Property<DLSLottieAnimationView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
        duration.getClass();
        CircularProgressIndicator circularProgressIndicator2 = this.f56449h;
        int progress = circularProgressIndicator2.getProgress();
        Integer progress2 = offerNudgePresentationInfo.getProgress();
        long jD = u.d(progress, progress2 != null ? progress2.intValue() : 0);
        Integer progress3 = offerNudgePresentationInfo.getProgress();
        ObjectAnimator objectAnimatorH = u.h(circularProgressIndicator2, progress3 != null ? progress3.intValue() : 0, jD);
        objectAnimatorH.setStartDelay(250L);
        animatorSet.play(objectAnimatorC).with(objectAnimatorC2).with(duration).with(objectAnimatorH);
        animatorSet.start();
        animatorSet.addListener(new o(animatorSet, this.f56448g, this.f56450i, this.f56451j, this.f56452k, this.f56453l, this.f56454m, 1));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

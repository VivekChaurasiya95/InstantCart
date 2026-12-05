package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56455a;
    public final /* synthetic */ CircularProgressIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f56459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DLSLottieAnimationView f56460g;

    public s(DlsTextView dlsTextView, CircularProgressIndicator circularProgressIndicator, DlsTextView dlsTextView2, OfferNudgePresentationInfo offerNudgePresentationInfo, DlsTextView dlsTextView3, float f2, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f56455a = dlsTextView;
        this.b = circularProgressIndicator;
        this.f56456c = dlsTextView2;
        this.f56457d = offerNudgePresentationInfo;
        this.f56458e = dlsTextView3;
        this.f56459f = f2;
        this.f56460g = dLSLottieAnimationView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f56455a.setVisibility(8);
        CircularProgressIndicator circularProgressIndicator = this.b;
        circularProgressIndicator.setVisibility(0);
        DlsTextView dlsTextView = this.f56456c;
        dlsTextView.setVisibility(0);
        OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56457d;
        String header = offerNudgePresentationInfo.getHeader();
        if (header == null) {
            header = "";
        }
        u.k(dlsTextView, header, offerNudgePresentationInfo.getHeaderImage(), false);
        DlsTextView dlsTextView2 = this.f56458e;
        dlsTextView2.setVisibility(0);
        String subHeader = offerNudgePresentationInfo.getSubHeader();
        u.k(dlsTextView2, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), false);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.TRANSLATION_X;
        float f2 = this.f56459f;
        ObjectAnimator duration = ObjectAnimator.ofFloat(circularProgressIndicator, (Property<CircularProgressIndicator, Float>) property, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
        duration.getClass();
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f56460g, (Property<DLSLottieAnimationView, Float>) property, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
        duration2.getClass();
        Property property2 = View.ALPHA;
        ObjectAnimator objectAnimatorC = j4.c(dlsTextView, property2, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
        objectAnimatorC.setStartDelay(150L);
        objectAnimatorC.addListener(new l(circularProgressIndicator, 2));
        ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView2, property2, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
        objectAnimatorC2.setStartDelay(150L);
        animatorSet.play(duration).with(duration2).with(objectAnimatorC).with(objectAnimatorC2);
        animatorSet.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

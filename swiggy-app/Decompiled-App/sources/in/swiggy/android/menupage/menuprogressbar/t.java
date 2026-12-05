package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56461a;
    public final /* synthetic */ CircularProgressIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f56465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f56467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56470k;

    public t(DlsTextView dlsTextView, CircularProgressIndicator circularProgressIndicator, DlsTextView dlsTextView2, OfferNudgePresentationInfo offerNudgePresentationInfo, DlsTextView dlsTextView3, float f2, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f56461a = dlsTextView;
        this.b = circularProgressIndicator;
        this.f56462c = dlsTextView2;
        this.f56463d = offerNudgePresentationInfo;
        this.f56464e = dlsTextView3;
        this.f56465f = f2;
        this.f56466g = menuFragmentV4;
        this.f56467h = str;
        this.f56468i = kVar;
        this.f56469j = aVar;
        this.f56470k = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f56461a.setVisibility(8);
        CircularProgressIndicator circularProgressIndicator = this.b;
        circularProgressIndicator.setVisibility(0);
        circularProgressIndicator.setProgress(0);
        ViewGroup.LayoutParams layoutParams = circularProgressIndicator.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(40);
        }
        u.g(circularProgressIndicator);
        DlsTextView dlsTextView = this.f56462c;
        dlsTextView.setVisibility(0);
        OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56463d;
        String header = offerNudgePresentationInfo.getHeader();
        if (header == null) {
            header = "";
        }
        u.k(dlsTextView, header, offerNudgePresentationInfo.getHeaderImage(), false);
        DlsTextView dlsTextView2 = this.f56464e;
        dlsTextView2.setVisibility(0);
        String subHeader = offerNudgePresentationInfo.getSubHeader();
        u.k(dlsTextView2, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), true);
        AnimatorSet animatorSet = new AnimatorSet();
        Integer progress = offerNudgePresentationInfo.getProgress();
        ObjectAnimator objectAnimatorH = u.h(circularProgressIndicator, progress != null ? progress.intValue() : 0, 250L);
        objectAnimatorH.setStartDelay(250L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(circularProgressIndicator, (Property<CircularProgressIndicator, Float>) View.TRANSLATION_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f56465f).setDuration(250L);
        duration.getClass();
        Property property = View.ALPHA;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(circularProgressIndicator, (Property<CircularProgressIndicator, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(250L);
        duration2.getClass();
        animatorSet.play(duration).with(duration2).with(j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L)).with(j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L)).with(objectAnimatorH);
        animatorSet.start();
        animatorSet.addListener(new in.swiggy.android.feature.rating.ui.d(this.f56466g, this.f56467h, this.f56468i, this.f56469j, this.f56470k, 1));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

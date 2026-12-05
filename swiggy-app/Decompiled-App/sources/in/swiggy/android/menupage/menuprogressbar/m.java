package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56405a = 0;
    public final /* synthetic */ DLSLottieAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f56406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CircularProgressIndicator f56408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f56410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f56414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f56415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f56416m;
    public final /* synthetic */ View n;

    public m(AnimatorSet animatorSet, DLSLottieAnimationView dLSLottieAnimationView, DlsTextView dlsTextView, DlsTextView dlsTextView2, OfferNudgePresentationInfo offerNudgePresentationInfo, DlsTextView dlsTextView3, CircularProgressIndicator circularProgressIndicator, float f2, in.swiggy.android.mvvm.services.k kVar, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f56414k = animatorSet;
        this.b = dLSLottieAnimationView;
        this.f56415l = dlsTextView;
        this.f56416m = dlsTextView2;
        this.f56407d = offerNudgePresentationInfo;
        this.n = dlsTextView3;
        this.f56408e = circularProgressIndicator;
        this.f56406c = f2;
        this.f56411h = kVar;
        this.f56409f = menuFragmentV4;
        this.f56410g = str;
        this.f56412i = aVar;
        this.f56413j = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f56405a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f56405a;
        View view = this.n;
        View view2 = this.f56416m;
        View view3 = this.f56415l;
        Object obj = this.f56414k;
        float f2 = this.f56406c;
        DLSLottieAnimationView dLSLottieAnimationView = this.b;
        switch (i2) {
            case 0:
                DlsTextView dlsTextView = (DlsTextView) view;
                ((AnimatorSet) obj).removeAllListeners();
                dLSLottieAnimationView.setVisibility(8);
                ((DlsTextView) view3).setVisibility(8);
                DlsTextView dlsTextView2 = (DlsTextView) view2;
                dlsTextView2.setVisibility(0);
                OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56407d;
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                u.k(dlsTextView2, header, offerNudgePresentationInfo.getHeaderImage(), false);
                dlsTextView.setVisibility(0);
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), true);
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorC = j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                in.swiggy.android.mvvm.services.k kVar = this.f56411h;
                CircularProgressIndicator circularProgressIndicator = this.f56408e;
                objectAnimatorC.addListener(new in.swiggy.android.clusterwidget.b(8, circularProgressIndicator, kVar));
                ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                Integer progress = offerNudgePresentationInfo.getProgress();
                ObjectAnimator objectAnimatorH = u.h(circularProgressIndicator, progress != null ? progress.intValue() : 0, 250L);
                ObjectAnimator duration = ObjectAnimator.ofFloat(circularProgressIndicator, (Property<CircularProgressIndicator, Float>) View.TRANSLATION_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2).setDuration(250L);
                duration.getClass();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorC).with(objectAnimatorC2).with(objectAnimatorH).with(duration);
                animatorSet.start();
                animatorSet.addListener(new k(animatorSet, this.f56409f, this.f56410g, this.f56411h, this.f56412i, this.f56413j, 1));
                break;
            default:
                dLSLottieAnimationView.setVisibility(0);
                dLSLottieAnimationView.setAlpha(1.0f);
                dLSLottieAnimationView.setTranslationX(f2);
                dLSLottieAnimationView.setMinFrame(33);
                dLSLottieAnimationView.setMaxProgress(1.0f);
                OfferNudgePresentationInfo offerNudgePresentationInfo2 = this.f56407d;
                if (offerNudgePresentationInfo2.getShowUnlockAnimation()) {
                    ((LinearLayout) obj).performHapticFeedback(1);
                }
                dLSLottieAnimationView.j();
                CircularProgressIndicator circularProgressIndicator2 = this.f56408e;
                DLSLottieAnimationView dLSLottieAnimationView2 = this.b;
                dLSLottieAnimationView2.c(new j((DLSLottieAnimationView) view3, circularProgressIndicator2, dLSLottieAnimationView2, (CircularProgressIndicator) view2, offerNudgePresentationInfo2, (DLSLottieAnimationView) view, this.f56409f, this.f56410g, this.f56411h, this.f56412i, this.f56413j, 1));
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f56405a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f56405a;
    }

    public m(DLSLottieAnimationView dLSLottieAnimationView, float f2, OfferNudgePresentationInfo offerNudgePresentationInfo, LinearLayout linearLayout, DLSLottieAnimationView dLSLottieAnimationView2, CircularProgressIndicator circularProgressIndicator, CircularProgressIndicator circularProgressIndicator2, DLSLottieAnimationView dLSLottieAnimationView3, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.b = dLSLottieAnimationView;
        this.f56406c = f2;
        this.f56407d = offerNudgePresentationInfo;
        this.f56414k = linearLayout;
        this.f56415l = dLSLottieAnimationView2;
        this.f56408e = circularProgressIndicator;
        this.f56416m = circularProgressIndicator2;
        this.n = dLSLottieAnimationView3;
        this.f56409f = menuFragmentV4;
        this.f56410g = str;
        this.f56411h = kVar;
        this.f56412i = aVar;
        this.f56413j = sharedPreferences;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }
}

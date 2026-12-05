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
public final class j implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56387a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f56390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f56394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f56395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f56396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f56397l;

    public j(DlsTextView dlsTextView, DlsTextView dlsTextView2, OfferNudgePresentationInfo offerNudgePresentationInfo, LinearLayout linearLayout, DLSLottieAnimationView dLSLottieAnimationView, DLSLottieAnimationView dLSLottieAnimationView2, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f56387a = 3;
        this.f56395j = dlsTextView;
        this.f56396k = dlsTextView2;
        this.f56388c = offerNudgePresentationInfo;
        this.f56394i = linearLayout;
        this.b = dLSLottieAnimationView;
        this.f56397l = dLSLottieAnimationView2;
        this.f56389d = menuFragmentV4;
        this.f56390e = str;
        this.f56391f = kVar;
        this.f56392g = aVar;
        this.f56393h = sharedPreferences;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f56387a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f56387a;
        View view = this.f56396k;
        View view2 = this.f56395j;
        Object obj = this.f56394i;
        OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56388c;
        View view3 = this.b;
        View view4 = this.f56397l;
        switch (i2) {
            case 0:
                DlsTextView dlsTextView = (DlsTextView) view4;
                ((AnimatorSet) obj).removeAllListeners();
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) view3;
                circularProgressIndicator.setVisibility(8);
                ((DlsTextView) view2).setVisibility(8);
                DlsTextView dlsTextView2 = (DlsTextView) view;
                dlsTextView2.setVisibility(0);
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                u.k(dlsTextView2, header, offerNudgePresentationInfo.getHeaderImage(), false);
                dlsTextView.setVisibility(0);
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), false);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorC = j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                objectAnimatorC.addListener(new l(circularProgressIndicator, 0));
                animatorSet.play(objectAnimatorC).with(j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L));
                animatorSet.start();
                animatorSet.addListener(new k(animatorSet, this.f56389d, this.f56390e, this.f56391f, this.f56392g, this.f56393h, 0));
                break;
            case 1:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) view4;
                animator.getClass();
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) obj;
                dLSLottieAnimationView2.setVisibility(0);
                dLSLottieAnimationView2.setProgress(1.0f);
                ((CircularProgressIndicator) view3).setVisibility(0);
                DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) view2;
                dLSLottieAnimationView3.setVisibility(8);
                ((CircularProgressIndicator) view).setVisibility(8);
                dLSLottieAnimationView3.k();
                if (offerNudgePresentationInfo.getShowUnlockAnimation()) {
                    dLSLottieAnimationView.setVisibility(0);
                    dLSLottieAnimationView.j();
                }
                u.f56471a.o(this.f56389d, this.f56390e, this.f56391f, this.f56392g, this.f56393h);
                break;
            case 2:
                DlsTextView dlsTextView3 = (DlsTextView) view4;
                ((AnimatorSet) obj).removeAllListeners();
                ((DLSLottieAnimationView) view3).setVisibility(8);
                ((DlsTextView) view2).setVisibility(8);
                DlsTextView dlsTextView4 = (DlsTextView) view;
                dlsTextView4.setVisibility(0);
                String header2 = offerNudgePresentationInfo.getHeader();
                if (header2 == null) {
                    header2 = "";
                }
                u.k(dlsTextView4, header2, offerNudgePresentationInfo.getHeaderImage(), false);
                dlsTextView3.setVisibility(0);
                String subHeader2 = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView3, subHeader2 != null ? subHeader2 : "", offerNudgePresentationInfo.getSubheaderImage(), true);
                Property property2 = View.ALPHA;
                ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView4, property2, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                ObjectAnimator objectAnimatorC3 = j4.c(dlsTextView3, property2, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(objectAnimatorC2).with(objectAnimatorC3);
                animatorSet2.start();
                animatorSet2.addListener(new k(animatorSet2, this.f56389d, this.f56390e, this.f56391f, this.f56392g, this.f56393h, 4));
                break;
            default:
                DLSLottieAnimationView dLSLottieAnimationView4 = (DLSLottieAnimationView) view4;
                animator.getClass();
                DLSLottieAnimationView dLSLottieAnimationView5 = (DLSLottieAnimationView) view3;
                dLSLottieAnimationView5.setVisibility(8);
                dLSLottieAnimationView5.k();
                if (offerNudgePresentationInfo.getShowUnlockAnimation()) {
                    dLSLottieAnimationView4.setVisibility(0);
                    dLSLottieAnimationView4.j();
                }
                u.f56471a.o(this.f56389d, this.f56390e, this.f56391f, this.f56392g, this.f56393h);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f56387a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f56387a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                break;
            default:
                animator.getClass();
                AnimatorSet animatorSet = new AnimatorSet();
                DlsTextView dlsTextView = (DlsTextView) this.f56395j;
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorC = j4.c(dlsTextView, property, new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 250L);
                DlsTextView dlsTextView2 = (DlsTextView) this.f56396k;
                OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56388c;
                objectAnimatorC.addListener(new n(dlsTextView, offerNudgePresentationInfo, dlsTextView2, 2));
                ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView2, property, new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 250L);
                ObjectAnimator objectAnimatorC3 = j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                objectAnimatorC3.setStartDelay(250L);
                ObjectAnimator objectAnimatorC4 = j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                objectAnimatorC4.setStartDelay(250L);
                animatorSet.play(objectAnimatorC).with(objectAnimatorC2).with(objectAnimatorC3).with(objectAnimatorC4);
                animatorSet.start();
                if (offerNudgePresentationInfo.getShowUnlockAnimation()) {
                    ((LinearLayout) this.f56394i).performHapticFeedback(1);
                }
                break;
        }
    }

    public /* synthetic */ j(Object obj, View view, View view2, View view3, OfferNudgePresentationInfo offerNudgePresentationInfo, View view4, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, int i2) {
        this.f56387a = i2;
        this.f56394i = obj;
        this.b = view;
        this.f56395j = view2;
        this.f56396k = view3;
        this.f56388c = offerNudgePresentationInfo;
        this.f56397l = view4;
        this.f56389d = menuFragmentV4;
        this.f56390e = str;
        this.f56391f = kVar;
        this.f56392g = aVar;
        this.f56393h = sharedPreferences;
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

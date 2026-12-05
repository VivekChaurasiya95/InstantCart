package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dochatbot.viewmodels.p;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.menuprogressbar.u;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55003a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f55006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f55007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f55008g;

    public k(Ref$IntRef ref$IntRef, LottieAnimationView lottieAnimationView, Ref$BooleanRef ref$BooleanRef, Function0 function0, in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.c cVar, Ref$IntRef ref$IntRef2) {
        this.f55003a = 0;
        this.b = ref$IntRef;
        this.f55005d = lottieAnimationView;
        this.f55006e = ref$BooleanRef;
        this.f55007f = function0;
        this.f55008g = cVar;
        this.f55004c = ref$IntRef2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f55003a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f55003a;
        Object obj = this.f55008g;
        Object obj2 = this.f55007f;
        Object obj3 = this.f55006e;
        Object obj4 = this.f55005d;
        Object obj5 = this.f55004c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj5;
                Function0 function0 = (Function0) obj2;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj4;
                animator.getClass();
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj6;
                if (ref$IntRef2.f87427a < 20) {
                    Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                    if (!ref$BooleanRef.f87424a) {
                        if (((in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.c) obj).f55050a && ref$IntRef.f87427a == 0) {
                            ref$IntRef.f87427a = 2;
                        }
                        int i3 = ref$IntRef.f87427a;
                        if (i3 > 0) {
                            if (i3 == 1) {
                                ref$BooleanRef.f87424a = true;
                            }
                            ref$IntRef.f87427a = i3 - 1;
                        }
                        ref$IntRef2.f87427a++;
                        lottieAnimationView.j();
                    } else {
                        in.swiggy.android.instamart_widgets.di.b.T(lottieAnimationView);
                        lottieAnimationView.setVisibility(8);
                        function0.invoke();
                    }
                } else {
                    in.swiggy.android.instamart_widgets.di.b.T(lottieAnimationView);
                    lottieAnimationView.setVisibility(8);
                    function0.invoke();
                }
                break;
            case 1:
                DlsTextView dlsTextView = (DlsTextView) obj2;
                ((AnimatorSet) obj6).removeAllListeners();
                ((DlsTextView) obj5).setVisibility(8);
                AnimatorSet animatorSet = new AnimatorSet();
                DlsTextView dlsTextView2 = (DlsTextView) obj4;
                dlsTextView2.setVisibility(0);
                OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj3;
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                u.k(dlsTextView2, header, offerNudgePresentationInfo.getHeaderImage(), false);
                dlsTextView.setVisibility(0);
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), false);
                Property property = View.ALPHA;
                animatorSet.play(j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L)).with(j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L));
                animatorSet.start();
                animatorSet.addListener(new p(1, animatorSet, offerNudgePresentationInfo, (DLSLottieAnimationView) obj));
                break;
            default:
                animator.getClass();
                ((DLSLottieAnimationView) obj6).k();
                u.f56471a.o((MenuFragmentV4) obj5, (String) obj4, (in.swiggy.android.mvvm.services.k) obj3, (in.swiggy.android.analytics.interfaces.a) obj2, (SharedPreferences) obj);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f55003a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f55003a) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f55005d;
                animator.getClass();
                int i2 = ((Ref$IntRef) this.b).f87427a;
                if (i2 != 0) {
                    int i3 = i2 % 2;
                    boolean z = ((Ref$BooleanRef) this.f55006e).f87424a;
                    if (i3 != 1) {
                        if (!z) {
                            lottieAnimationView.o(0.25380227f, 0.3426806f);
                            lottieAnimationView.setSpeed(1.0f);
                        } else {
                            lottieAnimationView.o(0.9030418f, 0.92205316f);
                            lottieAnimationView.setSpeed(1.0f);
                        }
                    } else if (!z) {
                        lottieAnimationView.o(0.10931558f, 0.25380227f);
                        lottieAnimationView.setSpeed(1.0f);
                    } else {
                        lottieAnimationView.o(0.48003802f, 0.4990494f);
                        lottieAnimationView.setSpeed(1.0f);
                    }
                } else {
                    lottieAnimationView.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.10931558f);
                    lottieAnimationView.setSpeed(1.0f);
                }
                break;
            case 1:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.f55003a = i2;
        this.b = obj;
        this.f55004c = obj2;
        this.f55005d = obj3;
        this.f55006e = obj4;
        this.f55007f = obj5;
        this.f55008g = obj6;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}

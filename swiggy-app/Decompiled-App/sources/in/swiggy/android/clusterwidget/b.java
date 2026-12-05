package in.swiggy.android.clusterwidget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import app.rive.runtime.kotlin.RiveAnimationView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.internal.x;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commonsui.bindingadapters.y;
import in.swiggy.android.commonsui.ui.view.HorizontalTextLayout;
import in.swiggy.android.commonsui.utils.b0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.nux.onboarding.ProgressAnimation$Progress;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31131a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31132c;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f31131a = i2;
        this.b = obj;
        this.f31132c = obj2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f31131a;
        Object obj = this.b;
        Object obj2 = this.f31132c;
        switch (i2) {
            case 0:
            case 1:
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
            case 4:
                break;
            case 5:
                animator.getClass();
                break;
            case 6:
                Function0 function0 = (Function0) obj2;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                break;
            case 15:
                animator.getClass();
                break;
            case 16:
                break;
            case 17:
                animator.getClass();
                ((in.swiggy.dls.componentkit.util.b) obj).b((in.swiggy.android.dls.c) obj2, this);
                break;
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            default:
                animator.getClass();
                in.swiggy.dls.im.componentkit.utils.c.a((in.swiggy.dls.im.componentkit.utils.c) obj, (in.swiggy.android.dls.c) obj2);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        DLSLottieAnimationView dLSLottieAnimationView;
        DLSLottieAnimationView dLSLottieAnimationView2;
        ObservableBoolean observableBoolean;
        Function0 function0;
        int i2 = this.f31131a;
        int i3 = 1;
        Object obj = this.f31132c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ClusterWidget clusterWidget = (ClusterWidget) obj2;
                clusterWidget.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ((g) obj).invoke();
                in.swiggy.android.clusterwidget.datamodel.i iVar = clusterWidget.b;
                if (iVar != null) {
                    clusterWidget.b = in.swiggy.android.clusterwidget.datamodel.i.a(iVar, null);
                    clusterWidget.f31085a.f31137c.removeAllViews();
                    clusterWidget.f31095l.setVisibility(8);
                    in.swiggy.android.clusterwidget.databinding.f fVar = clusterWidget.f31096m;
                    if (fVar != null && (dLSLottieAnimationView2 = fVar.w) != null) {
                        dLSLottieAnimationView2.i();
                    }
                    in.swiggy.android.clusterwidget.databinding.f fVar2 = clusterWidget.f31096m;
                    if (fVar2 != null && (dLSLottieAnimationView = fVar2.w) != null) {
                        dLSLottieAnimationView.setVisibility(8);
                    }
                    clusterWidget.o();
                    in.swiggy.android.clusterwidget.databinding.g gVar = clusterWidget.n;
                    if (gVar != null) {
                        ((RiveAnimationView) gVar.f31142d).setVisibility(8);
                    }
                    break;
                }
                break;
            case 1:
                ClusterWidget clusterWidget2 = (ClusterWidget) obj2;
                clusterWidget2.setAlpha(1.0f);
                clusterWidget2.setCanAnimate(false);
                clusterWidget2.s();
                ((g) obj).invoke();
                break;
            case 2:
                animator.getClass();
                HorizontalTextLayout horizontalTextLayout = (HorizontalTextLayout) obj2;
                horizontalTextLayout.removeAllViews();
                horizontalTextLayout.b.clear();
                ((in.swiggy.android.commonsui.ui.view.m) obj).invoke();
                break;
            case 3:
                if (!((AddItemButtonV2) obj2).f43923l) {
                    ((DLSLottieAnimationView) ((in.swiggy.android.clusterwidget.databinding.g) obj).f31142d).j();
                }
                break;
            case 4:
                FloatingVideoFragment floatingVideoFragment = (FloatingVideoFragment) obj2;
                floatingVideoFragment.O1();
                ((w1) floatingVideoFragment.t1()).G.startAnimation((b0) obj);
                CardView cardView = ((w1) floatingVideoFragment.t1()).z;
                cardView.setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                cardView.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                cardView.setUseCompatPadding(false);
                floatingVideoFragment.R1(false);
                break;
            case 5:
                animator.getClass();
                ((View) obj2).setVisibility(8);
                x.L(new androidx.work.impl.utils.g((in.swiggy.android.feature.landing.service.c) obj, 7), 300L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
                break;
            case 6:
                Function0 function1 = (Function0) obj2;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
            case 7:
                DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) obj;
                animator.getClass();
                in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) obj2;
                if (lVar != null && (observableBoolean = lVar.f55623m) != null) {
                    observableBoolean.f(true);
                }
                dLSLottieAnimationView3.k();
                dLSLottieAnimationView3.post(new y(dLSLottieAnimationView3, i3));
                break;
            case 8:
            case 9:
                break;
            case 10:
                ((ObjectAnimator) obj2).removeAllListeners();
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) obj;
                ViewGroup.LayoutParams layoutParams = circularProgressIndicator.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(0);
                }
                circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams2 = circularProgressIndicator.getLayoutParams();
                layoutParams2.height = circularProgressIndicator.getMeasuredHeight();
                circularProgressIndicator.setLayoutParams(layoutParams2);
                break;
            case 11:
                View view = (View) obj2;
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams3.height = -2;
                    view.setLayoutParams(layoutParams3);
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                    }
                    View view2 = (View) obj;
                    if (view2 != null) {
                        ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                        if (layoutParams4 == null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        } else {
                            layoutParams4.height = -2;
                            view2.setLayoutParams(layoutParams4);
                        }
                    }
                }
                break;
            case 12:
                break;
            case 13:
                ProgressAnimation$Progress progressAnimation$Progress = (ProgressAnimation$Progress) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                Context context = lottieAnimationView.getContext();
                context.getClass();
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 33) {
                    androidx.compose.ui.graphics.b.a(context, "android.permission.POST_NOTIFICATIONS");
                    if (progressAnimation$Progress == ProgressAnimation$Progress.FIVE) {
                        lottieAnimationView.setVisibility(8);
                    }
                }
                Context context2 = lottieAnimationView.getContext();
                context2.getClass();
                if (i4 >= 33) {
                    androidx.compose.ui.graphics.b.a(context2, "android.permission.POST_NOTIFICATIONS");
                } else if (progressAnimation$Progress == ProgressAnimation$Progress.FOUR) {
                    lottieAnimationView.setVisibility(8);
                }
                break;
            case 14:
                if (((in.swiggy.android.track.v4.service.l) obj2).p() && (function0 = (Function0) obj) != null) {
                    function0.invoke();
                }
                break;
            case 15:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                animator.getClass();
                View view3 = (View) obj2;
                if (view3.getTag() == animator) {
                    view3.setTag(animatorSet);
                    animatorSet.start();
                }
                break;
            case 16:
                View view4 = (View) obj;
                ((Function0) obj2).invoke();
                view4.setVisibility(8);
                view4.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 17:
                animator.getClass();
                ((in.swiggy.dls.componentkit.util.b) obj2).b((in.swiggy.android.dls.c) obj, this);
                break;
            case 18:
                View view5 = (View) obj2;
                view5.setLayerType(0, null);
                view5.setClipToOutline(false);
                view5.setOutlineProvider((ViewOutlineProvider) obj);
                in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.b.f83274a.remove(Integer.valueOf(view5.hashCode()));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.dls.im.componentkit.croutons.cart.e eVar = (in.swiggy.dls.im.componentkit.croutons.cart.e) obj2;
                int i5 = eVar.w + 1;
                eVar.w = i5;
                if (i5 <= 3) {
                    eVar.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    eVar.postDelayed(new in.swiggy.dls.im.componentkit.croutons.cart.d((ValueAnimator) obj), 1000L);
                } else {
                    eVar.a();
                }
                break;
            default:
                animator.getClass();
                in.swiggy.dls.im.componentkit.utils.c.a((in.swiggy.dls.im.componentkit.utils.c) obj2, (in.swiggy.android.dls.c) obj);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f31131a) {
            case 0:
            case 1:
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
            case 4:
                break;
            case 5:
                animator.getClass();
                break;
            case 6:
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                break;
            case 15:
                animator.getClass();
                break;
            case 16:
                break;
            case 17:
                animator.getClass();
                break;
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f31131a;
        Object obj = this.f31132c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
            case 1:
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
            case 4:
                break;
            case 5:
                animator.getClass();
                break;
            case 6:
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) obj2;
                ViewGroup.LayoutParams layoutParams = circularProgressIndicator.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(((in.swiggy.android.mvvm.services.k) obj).n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                }
                circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams2 = circularProgressIndicator.getLayoutParams();
                layoutParams2.height = circularProgressIndicator.getMeasuredHeight();
                circularProgressIndicator.setLayoutParams(layoutParams2);
                break;
            case 9:
                if (((OfferNudgePresentationInfo) obj2).getShowUnlockAnimation()) {
                    ((LinearLayout) obj).performHapticFeedback(1);
                }
                break;
            case 10:
            case 11:
                break;
            case 12:
                ((TooltipHighlightFragment) obj2).U = true;
                ((in.swiggy.dls.im.componentkit.items.tooltip.c) obj).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 13:
            case 14:
                break;
            case 15:
                animator.getClass();
                break;
            case 16:
                break;
            case 17:
                animator.getClass();
                ((in.swiggy.dls.componentkit.util.b) obj2).f82233a.setClickable(false);
                break;
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            default:
                animator.getClass();
                in.swiggy.dls.im.componentkit.utils.c cVar = (in.swiggy.dls.im.componentkit.utils.c) obj2;
                cVar.f84337f = this;
                cVar.f84333a.setClickable(false);
                break;
        }
    }

    private final void A(Animator animator) {
    }

    private final void B(Animator animator) {
    }

    private final void C(Animator animator) {
    }

    private final void D(Animator animator) {
    }

    private final void E(Animator animator) {
    }

    private final void F(Animator animator) {
    }

    private final void G(Animator animator) {
    }

    private final void H(Animator animator) {
    }

    private final void I(Animator animator) {
    }

    private final void J(Animator animator) {
    }

    private final void K(Animator animator) {
    }

    private final void L(Animator animator) {
    }

    private final void M(Animator animator) {
    }

    private final void N(Animator animator) {
    }

    private final void O(Animator animator) {
    }

    private final void P(Animator animator) {
    }

    private final void Q(Animator animator) {
    }

    private final void R(Animator animator) {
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

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }

    private final void p(Animator animator) {
    }

    private final void q(Animator animator) {
    }

    private final void r(Animator animator) {
    }

    private final void s(Animator animator) {
    }

    private final void t(Animator animator) {
    }

    private final void u(Animator animator) {
    }

    private final void v(Animator animator) {
    }

    private final void w(Animator animator) {
    }

    private final void x(Animator animator) {
    }

    private final void y(Animator animator) {
    }

    private final void z(Animator animator) {
    }
}

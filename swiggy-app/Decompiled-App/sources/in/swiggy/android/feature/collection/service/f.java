package in.swiggy.android.feature.collection.service;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.z;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.moengage.pushbase.internal.r;
import in.swiggy.android.accounts.components.ui.screen.i;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.mvvm.home.services.j;
import in.swiggy.android.track.databinding.h;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48177a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48180e;

    public f(RatingSampleHalfCardFragment ratingSampleHalfCardFragment, FrameLayout frameLayout, BottomSheetBehavior bottomSheetBehavior, ValueAnimator valueAnimator) {
        this.f48177a = 1;
        this.f48178c = ratingSampleHalfCardFragment;
        this.b = frameLayout;
        this.f48179d = bottomSheetBehavior;
        this.f48180e = valueAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f48177a) {
            case 0:
                animator.getClass();
                ((Function0) this.f48179d).invoke();
                ((ViewGroup) this.f48180e).removeView((FrameLayout) this.b);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f48177a;
        Object obj = this.f48178c;
        Object obj2 = this.b;
        Object obj3 = this.f48180e;
        Object obj4 = this.f48179d;
        switch (i2) {
            case 0:
                animator.getClass();
                ((Function0) obj4).invoke();
                ((ViewGroup) obj3).removeView((FrameLayout) obj2);
                break;
            case 1:
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) obj;
                if (ratingSampleHalfCardFragment.isAdded() && ((FrameLayout) obj2).isAttachedToWindow()) {
                    ((BottomSheetBehavior) obj4).L(3);
                }
                ((ValueAnimator) obj3).removeAllUpdateListeners();
                ratingSampleHalfCardFragment.Z1 = null;
                ratingSampleHalfCardFragment.b2 = false;
                break;
            case 2:
                n5 n5Var = (n5) ((z) obj4);
                ((i) obj3).invoke(ActivityOptions.makeSceneTransitionAnimation(((j) obj).f57658a, n5Var.w, "onBoard_shared_image").toBundle(), Integer.valueOf(n5Var.x.getHeight()), Boolean.valueOf(((Ref$BooleanRef) obj2).f87424a));
                break;
            default:
                l lVar = (l) obj;
                boolean z = lVar.f67275k == ((ValueAnimator) obj4);
                if (z) {
                    lVar.f67275k = null;
                }
                if (z && lVar.p()) {
                    ((h) lVar.f67267c.t1()).S.setLocked(false);
                }
                if (!((Ref$BooleanRef) obj3).f87424a && z && lVar.p()) {
                    com.google.common.util.concurrent.c.D(lVar, (OrderTrackingStatusCardView) obj2);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f48177a) {
            case 0:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f48177a) {
            case 0:
                animator.getClass();
                ((r) this.f48178c).invoke();
                break;
        }
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f48177a = i2;
        this.f48178c = obj;
        this.f48179d = obj2;
        this.f48180e = obj3;
        this.b = obj4;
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
}

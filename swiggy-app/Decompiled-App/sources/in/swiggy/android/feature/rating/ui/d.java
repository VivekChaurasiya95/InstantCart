package in.swiggy.android.feature.rating.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.menuprogressbar.u;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49979a;
    public final /* synthetic */ Fragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f49981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f49982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f49983f;

    public /* synthetic */ d(Fragment fragment, Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f49979a = i2;
        this.b = fragment;
        this.f49980c = obj;
        this.f49981d = obj2;
        this.f49982e = obj3;
        this.f49983f = obj4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f49979a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f49979a;
        Object obj = this.f49983f;
        Object obj2 = this.f49982e;
        Object obj3 = this.f49981d;
        Object obj4 = this.f49980c;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = (RatingBottomSheetDialogFragment) fragment;
                if (ratingBottomSheetDialogFragment.isAdded() && ((FrameLayout) obj4).isAttachedToWindow()) {
                    ((BottomSheetBehavior) obj3).L(3);
                }
                ((ValueAnimator) obj2).removeAllUpdateListeners();
                ratingBottomSheetDialogFragment.Z1 = null;
                ((Ref$BooleanRef) obj).f87424a = false;
                break;
            default:
                u.f56471a.o((MenuFragmentV4) fragment, (String) obj4, (k) obj3, (in.swiggy.android.analytics.interfaces.a) obj2, (SharedPreferences) obj);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f49979a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f49979a;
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

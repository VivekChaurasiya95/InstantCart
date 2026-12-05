package in.swiggy.android.commonsui.ui.fragment;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32437a;
    public final /* synthetic */ BottomsheetFragment b;

    public /* synthetic */ a(BottomsheetFragment bottomsheetFragment, int i2) {
        this.f32437a = i2;
        this.b = bottomsheetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FrameLayout frameLayout;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration2;
        int i2 = this.f32437a;
        BottomsheetFragment bottomsheetFragment = this.b;
        switch (i2) {
            case 0:
                View view = bottomsheetFragment.getView();
                if (view != null) {
                    return (FrameLayout) view.findViewById(in.swiggy.android.commonsui.ui.j.container);
                }
                return null;
            case 1:
                View view2 = bottomsheetFragment.getView();
                if (view2 != null) {
                    return view2.findViewById(in.swiggy.android.commonsui.ui.j.background);
                }
                return null;
            case 2:
                FragmentActivity activity = bottomsheetFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            default:
                Lazy lazy = bottomsheetFragment.R;
                bottomsheetFragment.Q = true;
                View view3 = (View) bottomsheetFragment.S.getF87262a();
                if (view3 != null && (viewPropertyAnimatorAnimate2 = view3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
                    duration2.setInterpolator(new DecelerateInterpolator(1.0f));
                }
                FrameLayout frameLayout2 = (FrameLayout) lazy.getF87262a();
                if (frameLayout2 != null && (frameLayout = (FrameLayout) lazy.getF87262a()) != null && (viewPropertyAnimatorAnimate = frameLayout.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(-frameLayout2.getHeight())) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(200L)) != null) {
                    duration.setInterpolator(new DecelerateInterpolator(1.0f));
                }
                return Unit.f87273a;
        }
    }
}

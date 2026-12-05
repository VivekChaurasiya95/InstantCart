package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f10704e;

    public f(c2 c2Var, androidx.core.os.f fVar, boolean z) {
        super(c2Var, fVar);
        this.f10702c = z;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00f3 A[Catch: RuntimeException -> 0x00f9, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00f9, blocks: (B:72:0x00ed, B:74:0x00f3), top: B:85:0x00ed }] */
    public final e0 e(Context context) {
        int enterAnim;
        e0 e0Var;
        Animator animatorLoadAnimator;
        int iF;
        context.getClass();
        if (this.f10703d) {
            return this.f10704e;
        }
        c2 c2Var = this.f10713a;
        Fragment fragment = c2Var.f10688c;
        boolean z = c2Var.f10687a == SpecialEffectsController$Operation$State.VISIBLE;
        int nextTransition = fragment.getNextTransition();
        if (this.f10702c) {
            enterAnim = z ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        } else {
            enterAnim = z ? fragment.getEnterAnim() : fragment.getExitAnim();
        }
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        e0 e0Var2 = null;
        if (viewGroup != null && viewGroup.getTag(androidx.fragment.b.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(androidx.fragment.b.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z, enterAnim);
            if (animationOnCreateAnimation != null) {
                e0Var2 = new e0(animationOnCreateAnimation);
            } else {
                Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z, enterAnim);
                if (animatorOnCreateAnimator != null) {
                    e0Var2 = new e0(animatorOnCreateAnimator);
                } else {
                    if (enterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            iF = z ? androidx.fragment.a.fragment_open_enter : androidx.fragment.a.fragment_open_exit;
                        } else if (nextTransition == 8194) {
                            iF = z ? androidx.fragment.a.fragment_close_enter : androidx.fragment.a.fragment_close_exit;
                        } else if (nextTransition == 8197) {
                            iF = z ? in.swiggy.android.widget.instamart.item.kit.marker.c.F(context, R.attr.activityCloseEnterAnimation) : in.swiggy.android.widget.instamart.item.kit.marker.c.F(context, R.attr.activityCloseExitAnimation);
                        } else if (nextTransition == 4099) {
                            iF = z ? androidx.fragment.a.fragment_fade_enter : androidx.fragment.a.fragment_fade_exit;
                        } else if (nextTransition != 4100) {
                            iF = -1;
                        } else {
                            iF = z ? in.swiggy.android.widget.instamart.item.kit.marker.c.F(context, R.attr.activityOpenEnterAnimation) : in.swiggy.android.widget.instamart.item.kit.marker.c.F(context, R.attr.activityOpenExitAnimation);
                        }
                        enterAnim = iF;
                    }
                    if (enterAnim != 0) {
                        boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                        if (zEquals) {
                            try {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                if (animationLoadAnimation != null) {
                                    e0Var = new e0(animationLoadAnimation);
                                    e0Var2 = e0Var;
                                }
                            } catch (Resources.NotFoundException e2) {
                                throw e2;
                            } catch (RuntimeException unused) {
                                try {
                                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                    if (animatorLoadAnimator != null) {
                                        e0Var = new e0(animatorLoadAnimator);
                                        e0Var2 = e0Var;
                                    }
                                } catch (RuntimeException e3) {
                                    if (zEquals) {
                                        throw e3;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        e0Var2 = new e0(animationLoadAnimation2);
                                    }
                                }
                            }
                        } else {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                            if (animatorLoadAnimator != null) {
                                e0Var = new e0(animatorLoadAnimator);
                                e0Var2 = e0Var;
                            }
                        }
                    }
                }
            }
        }
        this.f10704e = e0Var2;
        this.f10703d = true;
        return e0Var2;
    }
}

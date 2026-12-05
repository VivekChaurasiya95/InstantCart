package in.swiggy.android.apputils.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Animation;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import in.swiggy.android.apputils.v;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.viewmodels.j;
import java.util.Iterator;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final void a(View view) {
        try {
            Animator animator = (Animator) view.getTag(v.expand_fade_animator);
            if (animator != null) {
                animator.removeAllListeners();
                if (animator instanceof AnimatorSet) {
                    Iterator<Animator> it = ((AnimatorSet) animator).getChildAnimations().iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        Animator next = it.next();
                        if (next instanceof ValueAnimator) {
                            ((ValueAnimator) next).removeAllUpdateListeners();
                        }
                        next.removeAllListeners();
                    }
                }
                view.setTag(v.expand_fade_animator, null);
            }
        } catch (Exception e2) {
            w.l("AnimationBindingAdapter", e2);
        }
    }

    public static final void b(View view, boolean z) {
        view.getClass();
        Animation animation = view.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        if (z) {
            view.animate().scaleX(0.7f).scaleY(0.7f).start();
        } else {
            view.animate().scaleX(1.0f).scaleY(1.0f).start();
        }
    }

    public static final void c(View view, boolean z, j jVar) {
        view.getClass();
        jVar.getClass();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
        LifecycleCoroutineScope lifecycleScope = lifecycleOwner != null ? LifecycleOwnerKt.getLifecycleScope(lifecycleOwner) : null;
        if (z) {
            if (lifecycleScope != null) {
                n.w(lifecycleScope, null, null, new AnimationBindingAdapterKt$shakeAnimation$1(jVar, view, null), 3);
            }
        } else if (view.getAnimation() != null) {
            if (lifecycleScope != null) {
                n.h(lifecycleScope, null);
            }
            view.clearAnimation();
        }
    }
}

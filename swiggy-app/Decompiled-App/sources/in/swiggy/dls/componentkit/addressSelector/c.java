package in.swiggy.dls.componentkit.addressSelector;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.widget.s0;
import kotlin.Pair;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f79935a = new Handler(Looper.getMainLooper());

    public static Pair a(LinearLayout linearLayout, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(linearLayout, "scaleX", 1.0f, f2), ObjectAnimator.ofFloat(linearLayout, "scaleY", 1.0f, f2));
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, "scaleX", f2, 1.0f), ObjectAnimator.ofFloat(linearLayout, "scaleY", f2, 1.0f));
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        return new Pair(animatorSet, animatorSet2);
    }

    public static void b(View view, LinearLayout linearLayout) {
        view.getClass();
        linearLayout.getClass();
        f79935a.post(new s0(view, linearLayout));
    }
}

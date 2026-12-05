package in.swiggy.android.nux.onboarding;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 {
    public static void a(LottieAnimationView lottieAnimationView, float f2, ProgressAnimation$Progress progressAnimation$Progress) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lottieAnimationView, "translationX", f2);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addListener(new in.swiggy.android.clusterwidget.b(13, lottieAnimationView, progressAnimation$Progress));
    }

    public static int b(Context context, int i2) {
        return (int) (context.getResources().getDisplayMetrics().density * i2);
    }

    public static void c(ProgressAnimation$Progress progressAnimation$Progress, Context context, FragmentActivity fragmentActivity, RelativeLayout relativeLayout) {
        int i2;
        float x;
        int iB;
        progressAnimation$Progress.getClass();
        context.getClass();
        fragmentActivity.getClass();
        relativeLayout.getClass();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            androidx.compose.ui.graphics.b.a(context, "android.permission.POST_NOTIFICATIONS");
            i2 = 5;
        } else {
            i2 = 4;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (i3 >= 30) {
            Display display = fragmentActivity.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics);
            }
        } else {
            fragmentActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        relativeLayout.removeAllViews();
        View view = new View(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, b(context, 3));
        layoutParams.addRule(15);
        layoutParams.topMargin = b(context, 48);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(context.getColor(in.swiggy.android.nux.c.orange_gift_progress));
        View view2 = new View(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, b(context, 3));
        layoutParams2.addRule(15);
        view2.setLayoutParams(layoutParams2);
        view2.setBackgroundColor(context.getColor(in.swiggy.android.nux.c.color_2602060C));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(in.swiggy.android.nux.e.login_mystery_gift_box);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(b(context, 28), b(context, 24));
        layoutParams3.addRule(15);
        lottieAnimationView.setLayoutParams(layoutParams3);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        lottieAnimationView.setImageAssetsFolder("login_progressbar_lottie");
        lottieAnimationView.setAnimation("login_progressbar_lottie/scissors.json");
        lottieAnimationView.f13953e.b.setRepeatCount(-1);
        relativeLayout.addView(view);
        relativeLayout.addView(view2);
        relativeLayout.addView(imageView);
        relativeLayout.addView(lottieAnimationView);
        lottieAnimationView.j();
        int i4 = displayMetrics.widthPixels;
        int iB2 = (i4 / 5) - b(context, 14);
        float fB = (i4 - iB2) - b(context, 24);
        float f2 = iB2;
        float f3 = fB - f2;
        float f4 = f3 / (i2 - 1);
        imageView.setX(fB);
        int i5 = f0.f60879a[progressAnimation$Progress.ordinal()];
        if (i5 == 1) {
            view.setVisibility(8);
            view2.setX(f2);
            view2.getLayoutParams().width = kotlin.math.c.b(f3);
            lottieAnimationView.setX(f2 - b(context, 14));
            return;
        }
        if (i5 == 2) {
            lottieAnimationView.setX(f2);
            view.setX(f2);
            view.getLayoutParams().width = (int) f4;
            view2.setX(f2 + f4);
            view2.getLayoutParams().width = (int) (f4 * (i2 - 2));
            a(lottieAnimationView, view2.getX() - b(context, 14), progressAnimation$Progress);
            return;
        }
        if (i5 == 3) {
            view.setX(f2);
            float f5 = 2.0f * f4;
            view.getLayoutParams().width = (int) f5;
            view2.setX(f5 + f2);
            view2.getLayoutParams().width = (int) ((i2 - 3) * f4);
            lottieAnimationView.setX(f2 + f4);
            a(lottieAnimationView, view2.getX() - b(context, 14), progressAnimation$Progress);
            return;
        }
        if (i5 != 4) {
            if (i5 != 5) {
                androidx.work.impl.model.p.j();
                return;
            }
            view.setX(f2);
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            float f6 = 4.0f * f4;
            layoutParams4.width = (int) f6;
            view2.setX(f6 + f2);
            view2.getLayoutParams().width = 0;
            lottieAnimationView.setX((f4 * 3.0f) + f2);
            a(lottieAnimationView, view2.getX() - b(context, 25), progressAnimation$Progress);
            return;
        }
        view.setX(f2);
        float f7 = 3.0f * f4;
        view.getLayoutParams().width = (int) f7;
        view2.setX(f7 + f2);
        view2.getLayoutParams().width = (int) ((i2 - 4) * f4);
        lottieAnimationView.setX((f4 * 2.0f) + f2);
        if (i2 == 4) {
            x = view2.getX();
            iB = b(context, 25);
        } else {
            x = view2.getX();
            iB = b(context, 14);
        }
        a(lottieAnimationView, x - iB, progressAnimation$Progress);
    }
}

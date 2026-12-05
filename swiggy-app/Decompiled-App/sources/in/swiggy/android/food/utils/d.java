package in.swiggy.android.food.utils;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51082a = 0;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f51083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f51084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f51085e;

    public /* synthetic */ d(View view, View view2, View view3, Function1 function1) {
        this.b = view;
        this.f51083c = view2;
        this.f51085e = view3;
        this.f51084d = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f51082a;
        View view = this.f51085e;
        Function1 function1 = this.f51084d;
        View view2 = this.f51083c;
        View view3 = this.b;
        switch (i2) {
            case 0:
                ConstraintLayout constraintLayout = (ConstraintLayout) view3;
                if (constraintLayout.getWidth() != 0) {
                    int dimensionPixelSize = view2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
                    int width = (constraintLayout.getWidth() - constraintLayout.getPaddingLeft()) - constraintLayout.getPaddingRight();
                    int measuredWidth = (width - view.getMeasuredWidth()) - dimensionPixelSize;
                    if (view2.getLayoutParams().width > 0) {
                        width = view2.getLayoutParams().width;
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width, measuredWidth);
                    valueAnimatorOfInt.setDuration(500L);
                    valueAnimatorOfInt.setInterpolator(new OvershootInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 9));
                    valueAnimatorOfInt.addListener(new e(0, view3, function1));
                    valueAnimatorOfInt.start();
                    view.animate().alpha(1.0f).setDuration(500L).start();
                    break;
                }
                break;
            default:
                int width2 = view3.getWidth();
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(width2, view3.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_6dp) + (width2 - view2.getMeasuredWidth()));
                valueAnimatorOfInt2.setDuration(500L);
                valueAnimatorOfInt2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view3, 23));
                valueAnimatorOfInt2.addListener(new e(1, view, function1));
                valueAnimatorOfInt2.start();
                view2.animate().alpha(1.0f).setDuration(500L).start();
                break;
        }
    }

    public /* synthetic */ d(View view, View view2, Function1 function1, View view3) {
        this.b = view;
        this.f51083c = view2;
        this.f51084d = function1;
        this.f51085e = view3;
    }
}

package in.swiggy.android.mxn.feature.container;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.mxn.feature.container.model.AnimationStatus;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardContainerWidget f58440a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f58442d;

    public c(CardContainerWidget cardContainerWidget, int i2, int i3, int i4) {
        this.f58440a = cardContainerWidget;
        this.b = i2;
        this.f58441c = i3;
        this.f58442d = i4;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        CardContainerWidget cardContainerWidget = this.f58440a;
        cardContainerWidget.t = false;
        cardContainerWidget.setInitialHeight(this.f58442d);
        in.swiggy.android.mxn.feature.container.model.b bVar = cardContainerWidget.model;
        if (bVar != null) {
            bVar.s.invoke();
        }
        in.swiggy.android.mxn.feature.container.model.b bVar2 = cardContainerWidget.model;
        if (bVar2 != null) {
            AnimationStatus animationStatus = AnimationStatus.COMPLETED;
            animationStatus.getClass();
            bVar2.w = animationStatus;
        }
        in.swiggy.android.mxn.feature.container.model.b bVar3 = cardContainerWidget.model;
        String str = bVar3 != null ? bVar3.f58459c : null;
        if (str == null || StringsKt.T(str)) {
            cardContainerWidget.getTitleAndRecyclerAnimator().start();
        } else {
            cardContainerWidget.l();
        }
        in.swiggy.android.mxn.feature.container.model.b bVar4 = cardContainerWidget.model;
        AnimationStatus animationStatus2 = bVar4 != null ? bVar4.v : null;
        AnimationStatus animationStatus3 = AnimationStatus.COMPLETED;
        if (animationStatus2 != animationStatus3) {
            if ((bVar4 != null ? bVar4.w : null) != animationStatus3) {
                return;
            }
        }
        if (bVar4 == null || bVar4.f58462f == null) {
            return;
        }
        AppCompatImageView appCompatImageView = cardContainerWidget.w.C;
        appCompatImageView.getClass();
        androidx.work.impl.utils.a.q(appCompatImageView, false);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.f58441c);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        CardContainerWidget cardContainerWidget = this.f58440a;
        valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(cardContainerWidget, 27));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, this.b);
        valueAnimatorOfInt2.setDuration(100L);
        valueAnimatorOfInt2.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(cardContainerWidget, 28));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
        animatorSet.start();
    }
}

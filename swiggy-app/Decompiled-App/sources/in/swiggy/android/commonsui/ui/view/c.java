package in.swiggy.android.commonsui.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32473a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f32473a = i2;
        this.b = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f32473a;
        d dVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                if (!dVar.n && dVar.f32485m) {
                    a aVar = new a(dVar, 1);
                    dVar.o = aVar;
                    dVar.f32482j.postDelayed(aVar, 1000L);
                } else {
                    dVar.a();
                }
                break;
            default:
                dVar.e(1.0f);
                boolean z = dVar.n;
                if (z) {
                    dVar.a();
                    break;
                } else {
                    boolean z2 = dVar.f32485m;
                    if (z2 && z2) {
                        if (!z) {
                            ValueAnimator valueAnimator = dVar.f32484l;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
                            valueAnimatorOfInt.setDuration(500L);
                            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                            valueAnimatorOfInt.addUpdateListener(new b(dVar, 1));
                            valueAnimatorOfInt.addListener(new c(dVar, 0));
                            valueAnimatorOfInt.start();
                            dVar.f32484l = valueAnimatorOfInt;
                        } else {
                            dVar.a();
                        }
                        break;
                    }
                }
                break;
        }
    }
}

package in.swiggy.android.mvvm.home.services;

import android.animation.Animator;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.splashcommon.view.SwiggySplashImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57655a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f57656c;

    public h(View view, Function0 function0) {
        this.f57655a = 3;
        this.f57656c = view;
        this.b = function0;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f57655a) {
            case 0:
                animator.getClass();
                animator.removeAllListeners();
                j jVar = (j) this.b;
                jVar.h();
                jVar.y = (byte) 0;
                break;
            case 2:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 3:
                animator.getClass();
                animator.removeAllListeners();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f57655a;
        Object obj = this.f57656c;
        Object obj2 = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                j jVar = (j) obj2;
                jVar.h();
                ((View) obj).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                jVar.y = (byte) 0;
                break;
            case 1:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                if (lottieAnimationView.getProgress() == 1.0f) {
                    lottieAnimationView.post(new in.swiggy.android.imPdp.views.g(21, lottieAnimationView, (Function1) obj));
                }
                break;
            case 2:
                animator.removeListener(this);
                ((SwiggySplashImageView) obj2).setVisibility(8);
                ((Function0) obj).invoke();
                break;
            default:
                animator.removeListener(this);
                ((Function0) obj2).invoke();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f57655a) {
            case 0:
                animator.getClass();
                ((j) this.b).y = (byte) 2;
                break;
            case 3:
                animator.getClass();
                ((View) this.f57656c).setVisibility(0);
                break;
        }
    }

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f57655a = i2;
        this.b = obj;
        this.f57656c = obj2;
    }
}

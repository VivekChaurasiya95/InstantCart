package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11457a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11460e;

    public h(in.swiggy.dls.componentkit.util.b bVar, Function0 function0, in.swiggy.android.dls.c cVar, Function0 function1) {
        this.b = bVar;
        this.f11459d = function0;
        this.f11458c = cVar;
        this.f11460e = function1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f11457a;
        Object obj = this.f11458c;
        switch (i2) {
            case 1:
                ((View) obj).setAlpha(1.0f);
                break;
            case 2:
                animator.getClass();
                ((in.swiggy.dls.componentkit.util.b) this.b).b((in.swiggy.android.dls.c) obj, this);
                ((Function0) this.f11460e).invoke();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f11457a;
        Object obj = this.f11459d;
        Object obj2 = this.f11458c;
        Object obj3 = this.f11460e;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((ViewPropertyAnimator) obj).setListener(null);
                ((View) obj2).setAlpha(1.0f);
                m mVar = (m) obj3;
                w1 w1Var = (w1) obj4;
                mVar.c(w1Var);
                mVar.q.remove(w1Var);
                mVar.n();
                break;
            case 1:
                ((ViewPropertyAnimator) obj).setListener(null);
                m mVar2 = (m) obj3;
                w1 w1Var2 = (w1) obj4;
                mVar2.c(w1Var2);
                mVar2.o.remove(w1Var2);
                mVar2.n();
                break;
            default:
                animator.getClass();
                ((in.swiggy.dls.componentkit.util.b) obj4).b((in.swiggy.android.dls.c) obj2, this);
                ((Function0) obj3).invoke();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f11457a) {
            case 0:
            case 1:
                break;
            default:
                animator.getClass();
                LottieAnimationView lottieAnimationView = ((in.swiggy.dls.componentkit.util.b) this.b).f82233a;
                lottieAnimationView.setClickable(false);
                lottieAnimationView.setAlpha(1.0f);
                ((Function0) this.f11459d).invoke();
                break;
        }
    }

    public h(m mVar, w1 w1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f11460e = mVar;
        this.b = w1Var;
        this.f11459d = viewPropertyAnimator;
        this.f11458c = view;
    }

    public h(m mVar, w1 w1Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f11460e = mVar;
        this.b = w1Var;
        this.f11458c = view;
        this.f11459d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}

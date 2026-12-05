package in.swiggy.android.view.overscroll.base;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.network.f;
import com.caverock.androidsvg.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.view.overscroll.horizontal.a f68278a;
    public final DecelerateInterpolator b = new DecelerateInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f68279c = -1.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68280d = -3.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u1 f68281e;

    public a(in.swiggy.android.view.overscroll.horizontal.a aVar) {
        this.f68278a = aVar;
        u1 u1Var = new u1();
        u1Var.f15840c = View.TRANSLATION_X;
        this.f68281e = u1Var;
    }

    public final ObjectAnimator a(float f2) {
        in.swiggy.android.view.overscroll.horizontal.a aVar = this.f68278a;
        RecyclerView recyclerView = (RecyclerView) aVar.b.f23455a;
        float fAbs = Math.abs(f2);
        u1 u1Var = this.f68281e;
        float f3 = (fAbs / u1Var.b) * 2000.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, (Property<RecyclerView, Float>) u1Var.f15840c, aVar.f68284a.b);
        objectAnimatorOfFloat.setDuration(Math.max((int) f3, 200));
        objectAnimatorOfFloat.setInterpolator(this.b);
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }

    public final void b(c cVar) {
        Animator animatorA;
        in.swiggy.android.view.overscroll.horizontal.a aVar = this.f68278a;
        in.swiggy.android.perfkit.perfprofiling.network.a aVar2 = aVar.f68289g;
        cVar.getClass();
        com.google.net.cronet.okhttptransport.b bVar = aVar.b;
        b bVar2 = aVar.f68284a;
        RecyclerView recyclerView = (RecyclerView) bVar.f23455a;
        u1 u1Var = this.f68281e;
        u1Var.getClass();
        u1Var.f15839a = recyclerView.getTranslationX();
        u1Var.b = recyclerView.getWidth();
        float f2 = aVar.f68295m;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && bVar2.f68283c) || (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !bVar2.f68283c))) {
            animatorA = a(u1Var.f15839a);
        } else {
            float f4 = -f2;
            float f5 = f4 / this.f68279c;
            if (f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f3 = f5;
            }
            float f6 = u1Var.f15839a + ((f4 * f2) / this.f68280d);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, (Property<RecyclerView, Float>) u1Var.f15840c, f6);
            objectAnimatorOfFloat.setDuration((int) f3);
            objectAnimatorOfFloat.setInterpolator(this.b);
            objectAnimatorOfFloat.addUpdateListener(this);
            ObjectAnimator objectAnimatorA = a(f6);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorA);
            animatorA = animatorSet;
        }
        animatorA.addListener(this);
        animatorA.start();
    }

    @Override // in.swiggy.android.view.overscroll.base.c
    public final boolean c() {
        return true;
    }

    @Override // in.swiggy.android.view.overscroll.base.c
    public final boolean h(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        in.swiggy.android.view.overscroll.horizontal.a aVar = this.f68278a;
        f fVar = aVar.f68285c;
        c cVar = aVar.f68288f;
        aVar.f68288f = fVar;
        fVar.x(cVar);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        in.swiggy.android.perfkit.perfprofiling.network.a aVar = this.f68278a.f68290h;
        ((Float) valueAnimator.getAnimatedValue()).getClass();
    }
}

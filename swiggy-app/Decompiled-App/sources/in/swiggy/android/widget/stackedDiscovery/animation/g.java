package in.swiggy.android.widget.stackedDiscovery.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.stackedDiscovery.viewmodels.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AccelerateDecelerateInterpolator f78579f = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f78580a = new in.swiggy.android.widget.restaurant.commons.i(27);
    public final Lazy b = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(28));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnimatorSet f78581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f78582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f78583e;

    public static void f(AnimatorSet animatorSet) {
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        childAnimations.getClass();
        for (Animator animator : childAnimations) {
            ValueAnimator valueAnimator = animator instanceof ValueAnimator ? (ValueAnimator) animator : null;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            animator.removeAllListeners();
        }
        animatorSet.removeAllListeners();
    }

    @Override // in.swiggy.android.widget.stackedDiscovery.viewmodels.d
    public final boolean a() {
        return true;
    }

    @Override // in.swiggy.android.widget.stackedDiscovery.viewmodels.d
    public final boolean b() {
        return true;
    }

    @Override // in.swiggy.android.widget.stackedDiscovery.viewmodels.d
    public final boolean c() {
        return true;
    }

    public final void d() {
        AnimatorSet animatorSet = this.f78581c;
        if (animatorSet == null) {
            return;
        }
        this.f78581c = null;
        this.f78583e = true;
        try {
            animatorSet.cancel();
        } finally {
            f(animatorSet);
            this.f78583e = false;
        }
    }

    public final i e() {
        return (i) this.b.getF87262a();
    }

    public final void g(d dVar) {
        dVar.getClass();
        d();
        i iVarE = e();
        float fD = dVar.d();
        iVarE.getClass();
        dVar.a(i.c(1.0f, fD));
        dVar.c();
        dVar.f(dVar.e());
        if (!this.f78582d) {
            this.f78582d = true;
            this.f78580a.invoke();
        }
        dVar.g();
    }
}

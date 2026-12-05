package in.swiggy.android.widget.stackedDiscovery.animation;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d1;
import androidx.work.impl.model.p;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f78562a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f78563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public StackedDiscoveryAnimationCommand f78564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f78565e;

    public b(in.swiggy.android.widget.stackedDiscovery.databinding.c cVar, g gVar) {
        this.f78562a = gVar;
        ConstraintLayout constraintLayout = cVar.x;
        constraintLayout.getClass();
        this.b = constraintLayout;
        this.f78563c = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(cVar, 19));
        this.f78564d = StackedDiscoveryAnimationCommand.IDLE;
    }

    public final void a() {
        this.f78562a.d();
        if (this.f78563c.isInitialized()) {
            c().b();
            d dVarC = c();
            dVarC.f78570e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dVarC.f78569d = null;
        }
        int i2 = in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable;
        ConstraintLayout constraintLayout = this.b;
        Object tag = constraintLayout.getTag(i2);
        Runnable runnable = tag instanceof Runnable ? (Runnable) tag : null;
        if (runnable != null) {
            constraintLayout.removeCallbacks(runnable);
            constraintLayout.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable, null);
        }
        constraintLayout.removeOnAttachStateChangeListener(this);
        if (constraintLayout.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_animation_binding) == this) {
            constraintLayout.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_animation_binding, null);
        }
    }

    public final void b() {
        if (this.f78565e) {
            return;
        }
        this.f78565e = true;
        int i2 = a.f78561a[this.f78564d.ordinal()];
        final g gVar = this.f78562a;
        if (i2 == 1) {
            gVar.d();
            d dVarC = c();
            dVarC.getClass();
            if (!gVar.f78582d) {
                ConstraintLayout constraintLayout = dVarC.f78567a.F;
                constraintLayout.getClass();
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                layoutParams.height = (int) (dVarC.f78573h * 48.0f);
                constraintLayout.setLayoutParams(layoutParams);
                gVar.e().getClass();
                dVarC.a(i.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            }
            if (this.f78563c.isInitialized()) {
                c().b();
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                gVar.g(c());
                return;
            } else {
                p.j();
                return;
            }
        }
        final d dVarC2 = c();
        dVarC2.getClass();
        AnimatorSet animatorSet = gVar.f78581c;
        if (animatorSet == null || !animatorSet.isStarted()) {
            if (gVar.f78582d) {
                i iVarE = gVar.e();
                float fD = dVarC2.d();
                iVarE.getClass();
                dVarC2.a(i.c(1.0f, fD));
                dVarC2.c();
                dVarC2.f(dVarC2.e());
                dVarC2.g();
                return;
            }
            gVar.d();
            ConstraintLayout constraintLayout2 = dVarC2.f78567a.F;
            constraintLayout2.getClass();
            ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
            layoutParams2.height = (int) (dVarC2.f78573h * 48.0f);
            constraintLayout2.setLayoutParams(layoutParams2);
            gVar.e().getClass();
            dVarC2.a(i.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            dVarC2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            final float fD2 = dVarC2.d();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat.setDuration(400L);
            AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = g.f78579f;
            valueAnimatorOfFloat.setInterpolator(accelerateDecelerateInterpolator);
            valueAnimatorOfFloat.addUpdateListener(new d1(5, dVarC2, gVar));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat2.setDuration(400L);
            valueAnimatorOfFloat2.setInterpolator(accelerateDecelerateInterpolator);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.widget.stackedDiscovery.animation.e
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    valueAnimator.getClass();
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    g gVar2 = gVar;
                    gVar2.e().getClass();
                    h hVarC = i.c(animatedFraction, fD2);
                    d dVar = dVarC2;
                    dVar.a(hVarC);
                    if (gVar2.f78582d) {
                        return;
                    }
                    gVar2.e().getClass();
                    if (animatedFraction >= 0.5f) {
                        gVar2.f78582d = true;
                        gVar2.f78580a.invoke();
                        dVar.g();
                    }
                }
            });
            valueAnimatorOfFloat2.addListener(new f(fD2, dVarC2, gVar));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVarC2.e());
            valueAnimatorOfFloat3.setDuration(600L);
            valueAnimatorOfFloat3.setInterpolator(accelerateDecelerateInterpolator);
            valueAnimatorOfFloat3.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(dVarC2, 5));
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat3);
            animatorSet2.play(valueAnimatorOfFloat2).after(valueAnimatorOfFloat);
            animatorSet2.addListener(new androidx.appcompat.widget.c(gVar, 21));
            animatorSet2.start();
            gVar.f78581c = animatorSet2;
        }
    }

    public final d c() {
        return (d) this.f78563c.getF87262a();
    }

    public final void d(StackedDiscoveryAnimationCommand stackedDiscoveryAnimationCommand) {
        if (this.f78565e && this.f78564d == stackedDiscoveryAnimationCommand) {
            return;
        }
        this.f78564d = stackedDiscoveryAnimationCommand;
        this.f78565e = false;
        if (this.b.isAttachedToWindow()) {
            b();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        b();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        StackedDiscoveryAnimationCommand stackedDiscoveryAnimationCommand = this.f78564d;
        StackedDiscoveryAnimationCommand stackedDiscoveryAnimationCommand2 = StackedDiscoveryAnimationCommand.PLAY;
        g gVar = this.f78562a;
        if (stackedDiscoveryAnimationCommand == stackedDiscoveryAnimationCommand2) {
            gVar.g(c());
        } else {
            gVar.d();
        }
        if (this.f78563c.isInitialized()) {
            c().b();
            d dVarC = c();
            dVarC.f78570e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dVarC.f78569d = null;
        }
        int i2 = in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable;
        ConstraintLayout constraintLayout = this.b;
        Object tag = constraintLayout.getTag(i2);
        Runnable runnable = tag instanceof Runnable ? (Runnable) tag : null;
        if (runnable != null) {
            constraintLayout.removeCallbacks(runnable);
            constraintLayout.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable, null);
        }
        this.f78565e = false;
    }
}

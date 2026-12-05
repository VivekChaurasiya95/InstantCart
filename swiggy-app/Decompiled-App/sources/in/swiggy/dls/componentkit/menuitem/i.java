package in.swiggy.dls.componentkit.menuitem;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81067a;
    public final /* synthetic */ LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f81068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.d f81069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f81070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.interpolator.view.animation.b f81071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f81072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f81073h;

    public /* synthetic */ i(float f2, int i2, int i3, LinearLayout linearLayout, ConstraintLayout constraintLayout, androidx.interpolator.view.animation.b bVar, in.swiggy.android.dls.imageloading.d dVar, Function0 function0) {
        this.f81067a = i3;
        this.f81072g = constraintLayout;
        this.b = linearLayout;
        this.f81073h = function0;
        this.f81068c = i2;
        this.f81069d = dVar;
        this.f81070e = f2;
        this.f81071f = bVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f81067a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f81067a;
        androidx.interpolator.view.animation.b bVar = this.f81071f;
        in.swiggy.android.dls.imageloading.d dVar = this.f81069d;
        ConstraintLayout constraintLayout = this.f81072g;
        LinearLayout linearLayout = this.b;
        Function0 function0 = this.f81073h;
        int i3 = this.f81068c;
        float f2 = this.f81070e;
        switch (i2) {
            case 0:
                androidx.compose.foundation.pager.h0 h0Var = (androidx.compose.foundation.pager.h0) function0;
                HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) constraintLayout;
                if (!horizontalMenuItem.isAttachedToWindow() || !horizontalMenuItem.o()) {
                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    h0Var.invoke();
                } else if (i3 >= 0 && i3 < horizontalMenuItem.f80935g.size()) {
                    List list = horizontalMenuItem.f80935g;
                    if (dVar != null) {
                        horizontalMenuItem.m((u) list.get(i3), dVar);
                    } else {
                        horizontalMenuItem.n((u) list.get(i3));
                    }
                    linearLayout.setTranslationY(f2);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat.setDuration(400L);
                    objectAnimatorOfFloat.setInterpolator(bVar);
                    objectAnimatorOfFloat.addListener(new androidx.camera.view.n(h0Var, 25));
                    objectAnimatorOfFloat.start();
                } else {
                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    h0Var.invoke();
                }
                break;
            case 1:
                androidx.compose.foundation.pager.h0 h0Var2 = (androidx.compose.foundation.pager.h0) function0;
                RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2 = (RecommendedDishFirstRevampedItemToingBoldV2) constraintLayout;
                if (!recommendedDishFirstRevampedItemToingBoldV2.isAttachedToWindow() || !recommendedDishFirstRevampedItemToingBoldV2.o()) {
                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    h0Var2.invoke();
                } else if (i3 >= 0 && i3 < recommendedDishFirstRevampedItemToingBoldV2.f80976g.size()) {
                    recommendedDishFirstRevampedItemToingBoldV2.n((u) recommendedDishFirstRevampedItemToingBoldV2.f80976g.get(i3), dVar);
                    linearLayout.setTranslationY(f2);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat2.setDuration(400L);
                    objectAnimatorOfFloat2.setInterpolator(bVar);
                    objectAnimatorOfFloat2.addListener(new androidx.camera.view.n(h0Var2, 27));
                    objectAnimatorOfFloat2.start();
                } else {
                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    h0Var2.invoke();
                }
                break;
            default:
                in.swiggy.dls.im.componentkit.items.q qVar = (in.swiggy.dls.im.componentkit.items.q) function0;
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) constraintLayout;
                if (!recommendedDishFirstRevampedItemToingV2.isAttachedToWindow() || !recommendedDishFirstRevampedItemToingV2.o()) {
                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    qVar.invoke();
                } else if (i3 >= 0 && i3 < recommendedDishFirstRevampedItemToingV2.f80989h.size()) {
                    recommendedDishFirstRevampedItemToingV2.n((u) recommendedDishFirstRevampedItemToingV2.f80989h.get(i3), dVar);
                    linearLayout.setTranslationY(f2);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat3.setDuration(400L);
                    objectAnimatorOfFloat3.setInterpolator(bVar);
                    objectAnimatorOfFloat3.addListener(new androidx.camera.view.n(qVar, 28));
                    objectAnimatorOfFloat3.start();
                } else {
                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    qVar.invoke();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f81067a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f81067a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }
}

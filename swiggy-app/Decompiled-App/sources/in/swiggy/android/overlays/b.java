package in.swiggy.android.overlays;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.g f61346a;
    public final Function1 b;

    public b(q0 q0Var, LifecycleCoroutineScope lifecycleCoroutineScope, Function1 function1) {
        q0Var.getClass();
        lifecycleCoroutineScope.getClass();
        this.f61346a = q0Var;
        this.b = function1;
        n.w(lifecycleCoroutineScope, null, null, new NewOverlayCroutonUIService$1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kotlin.coroutines.d dVar) {
        NewOverlayCroutonUIService$animateAndHide$1 newOverlayCroutonUIService$animateAndHide$1;
        View view;
        if (dVar instanceof NewOverlayCroutonUIService$animateAndHide$1) {
            newOverlayCroutonUIService$animateAndHide$1 = (NewOverlayCroutonUIService$animateAndHide$1) dVar;
            int i2 = newOverlayCroutonUIService$animateAndHide$1.f61339d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                newOverlayCroutonUIService$animateAndHide$1.f61339d = i2 - Integer.MIN_VALUE;
            } else {
                newOverlayCroutonUIService$animateAndHide$1 = new NewOverlayCroutonUIService$animateAndHide$1(this, dVar);
            }
        } else {
            newOverlayCroutonUIService$animateAndHide$1 = new NewOverlayCroutonUIService$animateAndHide$1(this, dVar);
        }
        Object obj = newOverlayCroutonUIService$animateAndHide$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = newOverlayCroutonUIService$animateAndHide$1.f61339d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            view = (View) this.b.invoke(Boolean.FALSE);
            if (view == null) {
                return Unit.f87273a;
            }
            view.animate().cancel();
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(d.crouton_translation);
            androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h(view, androidx.dynamicanimation.animation.h.o);
            float f2 = -(0.005f * dimensionPixelSize);
            androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i(f2);
            iVar.a(0.5f);
            iVar.c(1500.0f);
            hVar.f(iVar);
            hVar.h();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, dimensionPixelSize);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 19));
            valueAnimatorOfFloat.start();
            newOverlayCroutonUIService$animateAndHide$1.f61337a = view;
            newOverlayCroutonUIService$animateAndHide$1.f61339d = 1;
            if (in.swiggy.android.overlays.utils.a.a(valueAnimatorOfFloat, newOverlayCroutonUIService$animateAndHide$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            view = newOverlayCroutonUIService$animateAndHide$1.f61337a;
            kotlin.l.b(obj);
        }
        view.setVisibility(8);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0211, code lost:
    
        if (r0 == r3) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(kotlin.coroutines.d dVar) {
        NewOverlayCroutonUIService$animateAndShow$1 newOverlayCroutonUIService$animateAndShow$1;
        float f2;
        float f3;
        androidx.dynamicanimation.animation.h hVar;
        View viewFindViewById;
        Object objA;
        if (dVar instanceof NewOverlayCroutonUIService$animateAndShow$1) {
            newOverlayCroutonUIService$animateAndShow$1 = (NewOverlayCroutonUIService$animateAndShow$1) dVar;
            int i2 = newOverlayCroutonUIService$animateAndShow$1.f61344f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                newOverlayCroutonUIService$animateAndShow$1.f61344f = i2 - Integer.MIN_VALUE;
            } else {
                newOverlayCroutonUIService$animateAndShow$1 = new NewOverlayCroutonUIService$animateAndShow$1(this, dVar);
            }
        } else {
            newOverlayCroutonUIService$animateAndShow$1 = new NewOverlayCroutonUIService$animateAndShow$1(this, dVar);
        }
        Object obj = newOverlayCroutonUIService$animateAndShow$1.f61342d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = newOverlayCroutonUIService$animateAndShow$1.f61344f;
        Function1 function1 = this.b;
        if (i3 != 0) {
            if (i3 == 1) {
                f3 = newOverlayCroutonUIService$animateAndShow$1.f61341c;
                f2 = newOverlayCroutonUIService$animateAndShow$1.b;
                hVar = newOverlayCroutonUIService$animateAndShow$1.f61340a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        View view = (View) function1.invoke(Boolean.TRUE);
        if (view == null) {
            return Unit.f87273a;
        }
        view.animate().cancel();
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(f.container);
        if (constraintLayout == null) {
            return Unit.f87273a;
        }
        View viewFindViewById2 = view.findViewById(f.dot_indicator_container);
        if (viewFindViewById2 == null) {
            return Unit.f87273a;
        }
        if (view.getVisibility() == 0) {
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            return Unit.f87273a;
        }
        viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.android.instamart_widgets.di.b.X(viewFindViewById2, 0);
        float dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(d.new_track_crouton_translation);
        float f4 = 0.18f * dimensionPixelSize;
        constraintLayout.setTranslationY(dimensionPixelSize);
        view.setVisibility(0);
        androidx.dynamicanimation.animation.h hVar2 = new androidx.dynamicanimation.animation.h(constraintLayout, androidx.dynamicanimation.animation.h.o);
        androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        iVar.a(0.75f);
        iVar.c(1500.0f);
        hVar2.f(iVar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(dimensionPixelSize, -f4);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new androidx.camera.view.l(constraintLayout, 17));
        valueAnimatorOfFloat.start();
        newOverlayCroutonUIService$animateAndShow$1.f61340a = hVar2;
        newOverlayCroutonUIService$animateAndShow$1.b = dimensionPixelSize;
        newOverlayCroutonUIService$animateAndShow$1.f61341c = f4;
        newOverlayCroutonUIService$animateAndShow$1.f61344f = 1;
        if (in.swiggy.android.overlays.utils.a.a(valueAnimatorOfFloat, newOverlayCroutonUIService$animateAndShow$1) != obj2) {
            f2 = dimensionPixelSize;
            f3 = f4;
            hVar = hVar2;
        }
        return obj2;
        hVar.h();
        newOverlayCroutonUIService$animateAndShow$1.f61340a = null;
        newOverlayCroutonUIService$animateAndShow$1.b = f2;
        newOverlayCroutonUIService$animateAndShow$1.f61341c = f3;
        newOverlayCroutonUIService$animateAndShow$1.f61344f = 2;
        View view2 = (View) function1.invoke(Boolean.TRUE);
        if (view2 == null || (viewFindViewById = view2.findViewById(f.dot_indicator_container)) == null) {
            objA = Unit.f87273a;
        } else {
            Object tag = viewFindViewById.getTag();
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null && num.intValue() == 0) {
                viewFindViewById.animate().cancel();
                int i4 = viewFindViewById.getLayoutParams().height;
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i5 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
                int paddingTop = viewFindViewById.getPaddingTop();
                int paddingBottom = viewFindViewById.getPaddingBottom();
                in.swiggy.android.instamart_widgets.di.b.X(viewFindViewById, 0);
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = 0;
                }
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), 0);
                viewFindViewById.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                viewFindViewById.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                viewFindViewById.requestLayout();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i4);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfInt.setStartDelay(400L);
                valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(viewFindViewById, 20));
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, i5);
                valueAnimatorOfInt2.setDuration(300L);
                valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfInt2.setStartDelay(400L);
                valueAnimatorOfInt2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(viewFindViewById, 21));
                ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, paddingTop + paddingBottom);
                valueAnimatorOfInt3.setDuration(300L);
                valueAnimatorOfInt3.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfInt3.setStartDelay(400L);
                valueAnimatorOfInt3.addUpdateListener(new in.swiggy.android.menupage.bindingadapters.c(viewFindViewById, paddingTop, paddingBottom));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimatorOfFloat2.setDuration(200L);
                valueAnimatorOfFloat2.setStartDelay(300L);
                valueAnimatorOfFloat2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(viewFindViewById, 22));
                valueAnimatorOfInt.start();
                valueAnimatorOfInt2.start();
                valueAnimatorOfInt3.start();
                valueAnimatorOfFloat2.start();
                objA = in.swiggy.android.overlays.utils.a.a(valueAnimatorOfInt, newOverlayCroutonUIService$animateAndShow$1);
                if (objA != obj2) {
                    objA = Unit.f87273a;
                }
            } else {
                viewFindViewById.setAlpha(1.0f);
                objA = Unit.f87273a;
            }
        }
    }
}

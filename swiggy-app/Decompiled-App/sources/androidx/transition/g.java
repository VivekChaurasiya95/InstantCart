package androidx.transition;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends l0 {
    public g(int i2) {
        this.C = i2;
    }

    public static float O(d0 d0Var, float f2) {
        Float f3;
        return (d0Var == null || (f3 = (Float) d0Var.f12085a.get("android:fade:transitionAlpha")) == null) ? f2 : f3.floatValue();
    }

    @Override // androidx.transition.l0
    public final ObjectAnimator L(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2) {
        f0.f12095a.getClass();
        return N(view, O(d0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), 1.0f);
    }

    @Override // androidx.transition.l0
    public final ObjectAnimator M(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2) {
        g0 g0Var = f0.f12095a;
        g0Var.getClass();
        ObjectAnimator objectAnimatorN = N(view, O(d0Var, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (objectAnimatorN == null) {
            g0Var.C(view, O(d0Var2, 1.0f));
        }
        return objectAnimatorN;
    }

    public final ObjectAnimator N(View view, float f2, float f3) {
        if (f2 == f3) {
            return null;
        }
        f0.f12095a.C(view, f2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, f0.b, f3);
        f fVar = new f(view);
        objectAnimatorOfFloat.addListener(fVar);
        o().a(fVar);
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.v
    public final void g(d0 d0Var) {
        l0.J(d0Var);
        View view = d0Var.b;
        Float fValueOf = (Float) view.getTag(m.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(f0.f12095a.x(view)) : Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        d0Var.f12085a.put("android:fade:transitionAlpha", fValueOf);
    }

    public g() {
    }
}

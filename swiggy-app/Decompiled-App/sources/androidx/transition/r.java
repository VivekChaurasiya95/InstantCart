package androidx.transition;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends l0 {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public static final AccelerateInterpolator G = new AccelerateInterpolator();
    public static final p H = new p();
    public final q E = H;

    public r() {
        this.v = new n();
    }

    @Override // androidx.transition.l0
    public final ObjectAnimator L(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2) {
        if (d0Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) d0Var2.f12085a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        q qVar = this.E;
        return com.facebook.appevents.iap.t.r(view, d0Var2, iArr[0], iArr[1], qVar.b(viewGroup, view), qVar.a(viewGroup, view), translationX, translationY, F, this);
    }

    @Override // androidx.transition.l0
    public final ObjectAnimator M(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2) {
        if (d0Var == null) {
            return null;
        }
        int[] iArr = (int[]) d0Var.f12085a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        q qVar = this.E;
        return com.facebook.appevents.iap.t.r(view, d0Var, iArr[0], iArr[1], translationX, translationY, qVar.b(viewGroup, view), qVar.a(viewGroup, view), G, this);
    }

    @Override // androidx.transition.l0, androidx.transition.v
    public final void d(d0 d0Var) {
        l0.J(d0Var);
        int[] iArr = new int[2];
        d0Var.b.getLocationOnScreen(iArr);
        d0Var.f12085a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.v
    public final void g(d0 d0Var) {
        l0.J(d0Var);
        int[] iArr = new int[2];
        d0Var.b.getLocationOnScreen(iArr);
        d0Var.f12085a.put("android:slide:screenPosition", iArr);
    }
}

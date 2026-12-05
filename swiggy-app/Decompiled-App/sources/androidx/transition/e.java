package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.q2;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends v {
    public static final String[] C = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final q2 D = new q2(PointF.class, "topLeft", 1);
    public static final q2 E = new q2(PointF.class, "bottomRight", 2);
    public static final q2 F = new q2(PointF.class, "bottomRight", 3);
    public static final q2 G = new q2(PointF.class, "topLeft", 4);
    public static final q2 H = new q2(PointF.class, "position", 5);

    public static void J(d0 d0Var) {
        View view = d0Var.b;
        HashMap map = d0Var.f12085a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // androidx.transition.v
    public final void d(d0 d0Var) {
        J(d0Var);
    }

    @Override // androidx.transition.v
    public final void g(d0 d0Var) {
        J(d0Var);
    }

    @Override // androidx.transition.v
    public final Animator k(ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        int i2;
        e eVar;
        Animator animatorOfObject;
        if (d0Var == null) {
            return null;
        }
        HashMap map = d0Var.f12085a;
        if (d0Var2 == null) {
            return null;
        }
        HashMap map2 = d0Var2.f12085a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = d0Var2.b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i3 = rect.left;
        int i4 = rect2.left;
        int i5 = rect.top;
        int i6 = rect2.top;
        int i7 = rect.right;
        int i8 = rect2.right;
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
            i2 = 0;
        } else {
            i2 = (i3 == i4 && i5 == i6) ? 0 : 1;
            if (i7 != i8 || i9 != i10) {
                i2++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i2++;
        }
        int i15 = i2;
        if (i15 <= 0) {
            return null;
        }
        f0.a(view, i3, i5, i7, i9);
        if (i15 != 2) {
            eVar = this;
            if (i3 == i4 && i5 == i6) {
                eVar.x.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, F, (TypeConverter) null, n.a(i7, i9, i8, i10));
            } else {
                eVar.x.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, G, (TypeConverter) null, n.a(i3, i5, i4, i6));
            }
        } else if (i11 == i13 && i12 == i14) {
            eVar = this;
            eVar.x.getClass();
            animatorOfObject = ObjectAnimator.ofObject(view, H, (TypeConverter) null, n.a(i3, i5, i4, i6));
        } else {
            eVar = this;
            d dVar = new d(view);
            eVar.x.getClass();
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(dVar, D, (TypeConverter) null, n.a(i3, i5, i4, i6));
            eVar.x.getClass();
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(dVar, E, (TypeConverter) null, n.a(i7, i9, i8, i10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new b(dVar));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            com.google.android.play.core.splitinstall.o.Q(viewGroup4, true);
            eVar.o().a(new c(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // androidx.transition.v
    public final String[] q() {
        return C;
    }
}

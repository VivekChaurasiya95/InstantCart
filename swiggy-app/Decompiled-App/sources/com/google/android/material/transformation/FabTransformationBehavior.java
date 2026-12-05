package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.a1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.facebook.appevents.iap.t;
import com.google.android.gms.measurement.internal.v;
import com.google.android.material.animation.e;
import com.google.android.material.animation.f;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f22563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f22564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f22565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f22566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22568h;

    public FabTransformationBehavior() {
        this.f22563c = new Rect();
        this.f22564d = new RectF();
        this.f22565e = new RectF();
        this.f22566f = new int[2];
    }

    public static Pair u(float f2, float f3, boolean z, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        f fVarD;
        f fVarD2;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fVarD = ((e) aVar.b).d("translationXLinear");
            fVarD2 = ((e) aVar.b).d("translationYLinear");
        } else if ((!z || f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && (z || f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            fVarD = ((e) aVar.b).d("translationXCurveDownwards");
            fVarD2 = ((e) aVar.b).d("translationYCurveDownwards");
        } else {
            fVarD = ((e) aVar.b).d("translationXCurveUpwards");
            fVarD2 = ((e) aVar.b).d("translationYCurveUpwards");
        }
        return new Pair(fVarD, fVarD2);
    }

    public static float x(in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, f fVar, float f2) {
        long j2 = fVar.f21835a;
        long j3 = fVar.b;
        f fVarD = ((e) aVar.b).d("expansion");
        float interpolation = fVar.b().getInterpolation((((fVarD.f21835a + fVarD.b) + 17) - j2) / j3);
        LinearInterpolator linearInterpolator = com.google.android.material.animation.a.f21828a;
        return a1.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, interpolation, f2);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.b
    public final boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            return (view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId());
        }
        defpackage.e.f("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final void c(androidx.coordinatorlayout.widget.e eVar) {
        if (eVar.f9573h == 0) {
            eVar.f9573h = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet t(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        int i2;
        float f2;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVarZ = z(view2.getContext(), z);
        if (z) {
            this.f22567g = view.getTranslationX();
            this.f22568h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        WeakHashMap weakHashMap = x0.f10008a;
        float fE = o0.e(view2) - o0.e(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-fE);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fE);
        }
        ((e) aVarZ.b).d("elevation").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        float fV = v(view, view2, (v) aVarZ.f73123c);
        float fW = w(view, view2, (v) aVarZ.f73123c);
        Pair pairU = u(fV, fW, z, aVarZ);
        f fVar = (f) pairU.first;
        f fVar2 = (f) pairU.second;
        RectF rectF = this.f22564d;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fV);
                view2.setTranslationY(-fW);
            }
            i2 = 0;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            f2 = 0.0f;
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float fX = x(aVarZ, fVar, -fV);
            float fX2 = x(aVarZ, fVar2, -fW);
            Rect rect = this.f22563c;
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            RectF rectF2 = this.f22565e;
            y(view2, rectF2);
            rectF2.offset(fX, fX2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
        } else {
            i2 = 0;
            f2 = 0.0f;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fV);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fW);
        }
        fVar.a(objectAnimatorOfFloat2);
        fVar2.a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat3);
        rectF.width();
        rectF.height();
        float fV2 = v(view, view2, (v) aVarZ.f73123c);
        float fW2 = w(view, view2, (v) aVarZ.f73123c);
        Pair pairU2 = u(fV2, fW2, z, aVarZ);
        f fVar3 = (f) pairU2.first;
        f fVar4 = (f) pairU2.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fV2 = this.f22567g;
        }
        float[] fArr = new float[1];
        fArr[i2] = fV2;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            fW2 = this.f22568h;
        }
        float[] fArr2 = new float[1];
        fArr2[i2] = fW2;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        fVar3.a(objectAnimatorOfFloat5);
        fVar4.a(objectAnimatorOfFloat6);
        arrayList.add(objectAnimatorOfFloat5);
        arrayList.add(objectAnimatorOfFloat6);
        if (view2 instanceof ViewGroup) {
            View viewFindViewById = view2.findViewById(com.google.android.material.f.mtrl_child_content_container);
            ViewGroup viewGroup = viewFindViewById != null ? viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null : (ViewGroup) view2;
            if (viewGroup != null) {
                if (z) {
                    if (!z2) {
                        com.google.android.material.animation.c.f21832a.set(viewGroup, Float.valueOf(f2));
                    }
                    com.google.android.material.animation.c cVar = com.google.android.material.animation.c.f21832a;
                    float[] fArr3 = new float[1];
                    fArr3[i2] = 1.0f;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, cVar, fArr3);
                } else {
                    com.google.android.material.animation.c cVar2 = com.google.android.material.animation.c.f21832a;
                    float[] fArr4 = new float[1];
                    fArr4[i2] = f2;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, cVar2, fArr4);
                }
                ((e) aVarZ.b).d("contentFade").a(objectAnimatorOfFloat4);
                arrayList.add(objectAnimatorOfFloat4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        t.K(animatorSet, arrayList);
        animatorSet.addListener(new b(z, view2, view));
        int size = arrayList2.size();
        for (int i3 = i2; i3 < size; i3++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i3));
        }
        return animatorSet;
    }

    public final float v(View view, View view2, v vVar) {
        RectF rectF = this.f22564d;
        y(view, rectF);
        rectF.offset(this.f22567g, this.f22568h);
        RectF rectF2 = this.f22565e;
        y(view2, rectF2);
        vVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final float w(View view, View view2, v vVar) {
        RectF rectF = this.f22564d;
        y(view, rectF);
        rectF.offset(this.f22567g, this.f22568h);
        RectF rectF2 = this.f22565e;
        y(view2, rectF2);
        vVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void y(View view, RectF rectF) {
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getWidth(), view.getHeight());
        int[] iArr = this.f22566f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract in.swiggy.android.widget.horizontal.menu.item.compose.factory.a z(Context context, boolean z);

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22563c = new Rect();
        this.f22564d = new RectF();
        this.f22565e = new RectF();
        this.f22566f = new int[2];
    }
}

package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.facebook.appevents.iap.t;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f22154a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RippleDrawable f22155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f22156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RippleDrawable f22157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22158f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.material.animation.e f22164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.material.animation.e f22165m;
    public Animator n;
    public com.google.android.material.animation.e o;
    public com.google.android.material.animation.e p;
    public int r;
    public final FloatingActionButton t;
    public final com.google.android.exoplayer2.text.cea.i u;
    public static final androidx.interpolator.view.animation.a z = com.google.android.material.animation.a.f21829c;
    public static final int[] A = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] B = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] C = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] D = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] E = {R.attr.state_enabled};
    public static final int[] F = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22159g = true;
    public float q = 1.0f;
    public int s = 0;
    public final Rect v = new Rect();
    public final RectF w = new RectF();
    public final RectF x = new RectF();
    public final Matrix y = new Matrix();

    public h(FloatingActionButton floatingActionButton, com.google.android.exoplayer2.text.cea.i iVar) {
        int i2 = 0;
        this.t = floatingActionButton;
        this.u = iVar;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = new in.swiggy.android.widget.compact.item.compose.factory.j((byte) 0, 9);
        j jVar2 = (j) this;
        jVar.d(c(new f(jVar2, 1)));
        jVar.d(c(new f(jVar2, i2)));
        jVar.d(c(new f(jVar2, i2)));
        jVar.d(c(new f(jVar2, i2)));
        jVar.d(c(new f(jVar2, 2)));
        jVar.d(c(new e(jVar2)));
        floatingActionButton.getRotation();
    }

    public static ValueAnimator c(g gVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(z);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(gVar);
        valueAnimator.addUpdateListener(gVar);
        valueAnimator.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        return valueAnimator;
    }

    public final void a(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.t.getDrawable();
        if (drawable == null || this.r == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF = this.w;
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, intrinsicWidth, intrinsicHeight);
        float f3 = this.r;
        RectF rectF2 = this.x;
        rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f4 = this.r / 2.0f;
        matrix.postScale(f2, f2, f4, f4);
    }

    public final AnimatorSet b(com.google.android.material.animation.e eVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.t;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        eVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        eVar.d("scale").a(objectAnimatorOfFloat2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 26) {
            d dVar = new d();
            dVar.f22148a = new FloatEvaluator();
            objectAnimatorOfFloat2.setEvaluator(dVar);
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        eVar.d("scale").a(objectAnimatorOfFloat3);
        if (i2 == 26) {
            d dVar2 = new d();
            dVar2.f22148a = new FloatEvaluator();
            objectAnimatorOfFloat3.setEvaluator(dVar2);
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.y;
        a(f4, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new com.google.android.material.animation.d(), new c(this), new Matrix(matrix));
        eVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        t.K(animatorSet, arrayList);
        return animatorSet;
    }

    public abstract void d(float f2, float f3, float f4);

    public final void e() {
    }

    public final void f(o oVar) {
        this.f22154a = oVar;
        i iVar = this.b;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(oVar);
        }
        Drawable.Callback callback = this.f22155c;
        if (callback instanceof z) {
            ((z) callback).setShapeAppearanceModel(oVar);
        }
        a aVar = this.f22156d;
        if (aVar != null) {
            aVar.o = oVar;
            aVar.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    public final void g() {
        j jVar = (j) this;
        com.google.android.exoplayer2.text.cea.i iVar = jVar.u;
        boolean z2 = ((FloatingActionButton) iVar.b).f22129k;
        boolean z3 = jVar.f22158f;
        Rect rect = this.v;
        FloatingActionButton floatingActionButton = jVar.t;
        if (z2) {
            int sizeDimension = z3 ? (jVar.f22163k - floatingActionButton.getSizeDimension()) / 2 : 0;
            float elevation = jVar.f22159g ? floatingActionButton.getElevation() + jVar.f22162j : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            int iMax = Math.max(sizeDimension, (int) Math.ceil(elevation));
            int iMax2 = Math.max(sizeDimension, (int) Math.ceil(elevation * 1.5f));
            rect.set(iMax, iMax2, iMax, iMax2);
        } else if (z3) {
            int sizeDimension2 = floatingActionButton.getSizeDimension();
            int i2 = jVar.f22163k;
            if (sizeDimension2 >= i2) {
                rect.set(0, 0, 0, 0);
            } else {
                int sizeDimension3 = (i2 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension3, sizeDimension3, sizeDimension3, sizeDimension3);
            }
        } else {
            rect.set(0, 0, 0, 0);
        }
        in.swiggy.android.feature.logout.a.n(this.f22157e, "Didn't initialize content background");
        boolean z4 = ((FloatingActionButton) iVar.b).f22129k;
        com.google.android.exoplayer2.text.cea.i iVar2 = this.u;
        if (z4 || (jVar.f22158f && floatingActionButton.getSizeDimension() < jVar.f22163k)) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f22157e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            RippleDrawable rippleDrawable = this.f22157e;
            if (rippleDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(rippleDrawable);
            } else {
                iVar2.getClass();
            }
        }
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        int i6 = rect.bottom;
        FloatingActionButton floatingActionButton2 = (FloatingActionButton) iVar2.b;
        floatingActionButton2.f22130l.set(i3, i4, i5, i6);
        int i7 = floatingActionButton2.f22127i;
        floatingActionButton2.setPadding(i3 + i7, i4 + i7, i5 + i7, i6 + i7);
    }
}

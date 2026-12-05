package com.google.android.material.progressindicator;

import android.R;
import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends ProgressBar {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f22207m = com.google.android.material.k.Widget_MaterialComponents_ProgressIndicator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f22208a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f22212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f22215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f22216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f22217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f22218l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i2) {
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, f22207m), attributeSet, i2);
        int i3 = CircularProgressIndicator.n;
        this.f22213g = false;
        this.f22214h = 4;
        this.f22215i = new b(this, 0);
        this.f22216j = new b(this, 1);
        this.f22217k = new c(this, 0);
        this.f22218l = new c(this, 1);
        Context context2 = getContext();
        int i4 = com.google.android.material.b.circularProgressIndicatorStyle;
        h hVar = new h();
        hVar.f22237c = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_progress_track_thickness);
        int[] iArr = com.google.android.material.l.BaseProgressIndicator;
        com.google.android.material.internal.k.a(context2, attributeSet, i4, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr, i4, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i4, i3);
        hVar.f22236a = com.bumptech.glide.e.p(context2, typedArrayObtainStyledAttributes, com.google.android.material.l.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        hVar.b = Math.min(com.bumptech.glide.e.p(context2, typedArrayObtainStyledAttributes, com.google.android.material.l.BaseProgressIndicator_trackCornerRadius, 0), hVar.f22236a / 2);
        hVar.f22239e = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.BaseProgressIndicator_showAnimationBehavior, 0);
        hVar.f22240f = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.BaseProgressIndicator_hideAnimationBehavior, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.BaseProgressIndicator_indicatorColor)) {
            TypedValue typedValueT = com.facebook.appevents.cloudbridge.c.T(context2, com.google.android.material.b.colorPrimary);
            hVar.f22237c = new int[]{typedValueT != null ? typedValueT.data : -1};
        } else if (typedArrayObtainStyledAttributes.peekValue(com.google.android.material.l.BaseProgressIndicator_indicatorColor).type != 1) {
            hVar.f22237c = new int[]{typedArrayObtainStyledAttributes.getColor(com.google.android.material.l.BaseProgressIndicator_indicatorColor, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.BaseProgressIndicator_indicatorColor, -1));
            hVar.f22237c = intArray;
            if (intArray.length == 0) {
                com.google.gson.internal.c.t("indicatorColors cannot be empty when indicatorColor is not used.");
                throw null;
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.BaseProgressIndicator_trackColor)) {
            hVar.f22238d = typedArrayObtainStyledAttributes.getColor(com.google.android.material.l.BaseProgressIndicator_trackColor, -1);
        } else {
            hVar.f22238d = hVar.f22237c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
            float f2 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            hVar.f22238d = u.u(hVar.f22238d, (int) (f2 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_progress_circular_size_medium);
        int dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_progress_circular_inset_medium);
        int[] iArr2 = com.google.android.material.l.CircularProgressIndicator;
        com.google.android.material.internal.k.a(context2, attributeSet, i4, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr2, i4, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, i4, i3);
        hVar.f22241g = Math.max(com.bumptech.glide.e.p(context2, typedArrayObtainStyledAttributes3, com.google.android.material.l.CircularProgressIndicator_indicatorSize, dimensionPixelSize2), hVar.f22236a * 2);
        hVar.f22242h = com.bumptech.glide.e.p(context2, typedArrayObtainStyledAttributes3, com.google.android.material.l.CircularProgressIndicator_indicatorInset, dimensionPixelSize3);
        hVar.f22243i = typedArrayObtainStyledAttributes3.getInt(com.google.android.material.l.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayObtainStyledAttributes3.recycle();
        this.f22208a = hVar;
        int[] iArr3 = com.google.android.material.l.BaseProgressIndicator;
        com.google.android.material.internal.k.a(context2, attributeSet, i2, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr3, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr3, i2, i3);
        typedArrayObtainStyledAttributes4.getInt(com.google.android.material.l.BaseProgressIndicator_showDelay, -1);
        this.f22211e = Math.min(typedArrayObtainStyledAttributes4.getInt(com.google.android.material.l.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayObtainStyledAttributes4.recycle();
        this.f22212f = new a();
        this.f22210d = true;
    }

    private m getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f22258l;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f22244l;
    }

    public final void a(int i2, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i2);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.b = i2;
            this.f22209c = z;
            this.f22213g = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f22212f;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    g gVar = getIndeterminateDrawable().f22259m;
                    if (gVar.f22229e.isRunning()) {
                        return;
                    }
                    if (gVar.f22226a.isVisible()) {
                        gVar.f22229e.start();
                        return;
                    }
                    ObjectAnimator objectAnimator = gVar.f22228d;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                        return;
                    }
                    return;
                }
            }
            getIndeterminateDrawable();
            this.f22217k.a();
        }
    }

    public final boolean b() {
        WeakHashMap weakHashMap = x0.f10008a;
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f22208a.f22240f;
    }

    @Override // android.widget.ProgressBar
    public n getIndeterminateDrawable() {
        return (n) super.getIndeterminateDrawable();
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f22208a.f22237c;
    }

    @Override // android.widget.ProgressBar
    public j getProgressDrawable() {
        return (j) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f22208a.f22239e;
    }

    public int getTrackColor() {
        return this.f22208a.f22238d;
    }

    public int getTrackCornerRadius() {
        return this.f22208a.b;
    }

    public int getTrackThickness() {
        return this.f22208a.f22236a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f22259m.f22235k = this.f22217k;
        }
        j progressDrawable = getProgressDrawable();
        c cVar = this.f22218l;
        if (progressDrawable != null) {
            j progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f22252f == null) {
                progressDrawable2.f22252f = new ArrayList();
            }
            if (!progressDrawable2.f22252f.contains(cVar)) {
                progressDrawable2.f22252f.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            n indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f22252f == null) {
                indeterminateDrawable.f22252f = new ArrayList();
            }
            if (!indeterminateDrawable.f22252f.contains(cVar)) {
                indeterminateDrawable.f22252f.add(cVar);
            }
        }
        if (b()) {
            if (this.f22211e > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f22216j);
        removeCallbacks(this.f22215i);
        ((l) getCurrentDrawable()).c(false, false, false);
        n indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.f22218l;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(cVar);
            getIndeterminateDrawable().f22259m.f22235k = null;
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i2, int i3) {
        try {
            super.onMeasure(i2, i3);
            m currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            int iE = ((e) currentDrawingDelegate).e();
            int iE2 = ((e) currentDrawingDelegate).e();
            setMeasuredDimension(iE < 0 ? getMeasuredWidth() : iE + getPaddingLeft() + getPaddingRight(), iE2 < 0 ? getMeasuredHeight() : iE2 + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        boolean z = i2 == 0;
        if (this.f22210d) {
            ((l) getCurrentDrawable()).c(b(), false, z);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (this.f22210d) {
            ((l) getCurrentDrawable()).c(b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(@NonNull a aVar) {
        this.f22212f = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f22249c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f22249c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i2) {
        this.f22208a.f22240f = i2;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            if (b() && z) {
                throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
            }
            l lVar = (l) getCurrentDrawable();
            if (lVar != null) {
                lVar.c(false, false, false);
            }
            super.setIndeterminate(z);
            l lVar2 = (l) getCurrentDrawable();
            if (lVar2 != null) {
                lVar2.c(b(), false, false);
            }
            this.f22213g = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (!(drawable instanceof n)) {
            com.google.gson.internal.c.t("Cannot set framework drawable as indeterminate drawable.");
        } else {
            ((l) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            TypedValue typedValueT = com.facebook.appevents.cloudbridge.c.T(getContext(), com.google.android.material.b.colorPrimary);
            iArr = new int[]{typedValueT != null ? typedValueT.data : -1};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f22208a.f22237c = iArr;
        g gVar = getIndeterminateDrawable().f22259m;
        gVar.f22232h = 0;
        gVar.f22227c[0] = u.u(gVar.f22231g.f22237c[0], gVar.f22226a.f22256j);
        gVar.f22234j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i2) {
        if (isIndeterminate()) {
            return;
        }
        a(i2, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
            return;
        }
        if (!(drawable instanceof j)) {
            com.google.gson.internal.c.t("Cannot set framework drawable as progress drawable.");
            return;
        }
        j jVar = (j) drawable;
        jVar.c(false, false, false);
        super.setProgressDrawable(jVar);
        jVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
    }

    public void setShowAnimationBehavior(int i2) {
        this.f22208a.f22239e = i2;
        invalidate();
    }

    public void setTrackColor(int i2) {
        h hVar = this.f22208a;
        if (hVar.f22238d != i2) {
            hVar.f22238d = i2;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i2) {
        h hVar = this.f22208a;
        if (hVar.b != i2) {
            hVar.b = Math.min(i2, hVar.f22236a / 2);
        }
    }

    public void setTrackThickness(int i2) {
        h hVar = this.f22208a;
        if (hVar.f22236a != i2) {
            hVar.f22236a = i2;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i2) {
        if (i2 == 0 || i2 == 4 || i2 == 8) {
            this.f22214h = i2;
        } else {
            com.google.gson.internal.c.t("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
    }
}

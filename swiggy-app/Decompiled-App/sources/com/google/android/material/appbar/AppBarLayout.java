package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.collection.z0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.t;
import androidx.core.view.x0;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements androidx.coordinatorlayout.widget.a {
    public static final int q = com.google.android.material.k.Widget_Design_AppBarLayout;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21839a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k2 f21844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f21845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f21847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f21848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f21850m;
    public ValueAnimator n;
    public int[] o;
    public Drawable p;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i2) {
        int i3 = q;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.b = -1;
        this.f21840c = -1;
        this.f21841d = -1;
        this.f21843f = 0;
        Context context2 = getContext();
        setOrientation(1);
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        Context context3 = getContext();
        TypedArray typedArrayD = com.google.android.material.internal.k.d(context3, attributeSet, m.f21895a, i2, i3, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = com.google.android.material.internal.k.d(context2, attributeSet, com.google.android.material.l.AppBarLayout, i2, i3, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(com.google.android.material.l.AppBarLayout_android_background);
            WeakHashMap weakHashMap = x0.f10008a;
            setBackground(drawable);
            if (getBackground() instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) getBackground();
                com.google.android.material.shape.i iVar = new com.google.android.material.shape.i();
                iVar.l(ColorStateList.valueOf(colorDrawable.getColor()));
                iVar.i(context2);
                setBackground(iVar);
            }
            if (typedArrayD2.hasValue(com.google.android.material.l.AppBarLayout_expanded)) {
                e(typedArrayD2.getBoolean(com.google.android.material.l.AppBarLayout_expanded, false), false, false);
            }
            if (typedArrayD2.hasValue(com.google.android.material.l.AppBarLayout_elevation)) {
                m.a(this, typedArrayD2.getDimensionPixelSize(com.google.android.material.l.AppBarLayout_elevation, 0));
            }
            if (Build.VERSION.SDK_INT >= 26) {
                if (typedArrayD2.hasValue(com.google.android.material.l.AppBarLayout_android_keyboardNavigationCluster)) {
                    setKeyboardNavigationCluster(typedArrayD2.getBoolean(com.google.android.material.l.AppBarLayout_android_keyboardNavigationCluster, false));
                }
                if (typedArrayD2.hasValue(com.google.android.material.l.AppBarLayout_android_touchscreenBlocksFocus)) {
                    setTouchscreenBlocksFocus(typedArrayD2.getBoolean(com.google.android.material.l.AppBarLayout_android_touchscreenBlocksFocus, false));
                }
            }
            this.f21848k = typedArrayD2.getBoolean(com.google.android.material.l.AppBarLayout_liftOnScroll, false);
            this.f21849l = typedArrayD2.getResourceId(com.google.android.material.l.AppBarLayout_liftOnScrollTargetViewId, -1);
            setStatusBarForeground(typedArrayD2.getDrawable(com.google.android.material.l.AppBarLayout_statusBarForeground));
            typedArrayD2.recycle();
            o0.m(this, new com.google.android.exoplayer2.text.cea.i(this, 5));
        } catch (Throwable th) {
            typedArrayD.recycle();
            throw th;
        }
    }

    public static e c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            e eVar = new e((LinearLayout.LayoutParams) layoutParams);
            eVar.f21877a = 1;
            return eVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            e eVar2 = new e((ViewGroup.MarginLayoutParams) layoutParams);
            eVar2.f21877a = 1;
            return eVar2;
        }
        e eVar3 = new e(layoutParams);
        eVar3.f21877a = 1;
        return eVar3;
    }

    public final void a(f fVar) {
        if (this.f21845h == null) {
            this.f21845h = new ArrayList();
        }
        if (fVar == null || this.f21845h.contains(fVar)) {
            return;
        }
        this.f21845h.add(fVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        e eVar = new e(context, attributeSet);
        eVar.f21877a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.l.AppBarLayout_Layout);
        eVar.f21877a = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.AppBarLayout_Layout_layout_scrollFlags, 0);
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.AppBarLayout_Layout_layout_scrollInterpolator)) {
            eVar.b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.AppBarLayout_Layout_layout_scrollInterpolator, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return eVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public final void d(int i2) {
        this.f21839a = i2;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = x0.f10008a;
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.f21845h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                f fVar = (f) this.f21845h.get(i3);
                if (fVar != null) {
                    fVar.a(this, i2);
                }
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.p == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -this.f21839a);
        this.p.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.p;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(boolean z, boolean z2, boolean z3) {
        this.f21843f = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    public final boolean f(boolean z) {
        if (this.f21847j == z) {
            return false;
        }
        this.f21847j = z;
        refreshDrawableState();
        int i2 = 1;
        if (this.f21848k && (getBackground() instanceof com.google.android.material.shape.i)) {
            com.google.android.material.shape.i iVar = (com.google.android.material.shape.i) getBackground();
            float dimension = getResources().getDimension(com.google.android.material.d.design_appbar_elevation);
            float f2 = z ? 0.0f : dimension;
            if (!z) {
                dimension = 0.0f;
            }
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, dimension);
            this.n = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(getResources().getInteger(com.google.android.material.g.app_bar_elevation_anim_duration));
            this.n.setInterpolator(com.google.android.material.animation.a.f21828a);
            this.n.addUpdateListener(new w(iVar, i2));
            this.n.start();
        }
        return true;
    }

    public final boolean g(View view) {
        int i2;
        if (this.f21850m == null && (i2 = this.f21849l) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i2) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f21849l);
            }
            if (viewFindViewById != null) {
                this.f21850m = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f21850m;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        e eVar = new e(-1, -2);
        eVar.f21877a = 1;
        return eVar;
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NonNull
    public androidx.coordinatorlayout.widget.b getBehavior() {
        return new Behavior();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i2 = this.f21840c;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            e eVar = (e) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = eVar.f21877a;
            if ((i4 & 5) != 5) {
                if (i3 > 0) {
                    break;
                }
            } else {
                int i5 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                if ((i4 & 8) != 0) {
                    WeakHashMap weakHashMap = x0.f10008a;
                    minimumHeight = childAt.getMinimumHeight();
                } else {
                    if ((i4 & 2) != 0) {
                        WeakHashMap weakHashMap2 = x0.f10008a;
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        iMin = i5 + measuredHeight;
                    }
                    if (childCount == 0) {
                        WeakHashMap weakHashMap3 = x0.f10008a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i3 += iMin;
                }
                iMin = minimumHeight + i5;
                if (childCount == 0) {
                    WeakHashMap weakHashMap4 = x0.f10008a;
                    if (childAt.getFitsSystemWindows()) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                }
                i3 += iMin;
            }
        }
        int iMax = Math.max(0, i3);
        this.f21840c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i2 = this.f21841d;
        if (i2 != -1) {
            return i2;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            e eVar = (e) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin + childAt.getMeasuredHeight();
            int i4 = eVar.f21877a;
            if ((i4 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i4 & 2) != 0) {
                WeakHashMap weakHashMap = x0.f10008a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f21841d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f21849l;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = x0.f10008a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f21843f;
    }

    public Drawable getStatusBarForeground() {
        return this.p;
    }

    @Deprecated
    public float getTargetElevation() {
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final int getTopInset() {
        k2 k2Var = this.f21844g;
        if (k2Var != null) {
            return k2Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i2 = this.b;
        if (i2 != -1) {
            return i2;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            e eVar = (e) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = eVar.f21877a;
            if ((i4 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin + minimumHeight;
            if (i3 == 0) {
                WeakHashMap weakHashMap = x0.f10008a;
                if (childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
            }
            minimumHeight = topInset;
            if ((i4 & 2) != 0) {
                WeakHashMap weakHashMap2 = x0.f10008a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof com.google.android.material.shape.i) {
            com.facebook.appevents.internal.e.U(this, (com.google.android.material.shape.i) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        if (this.o == null) {
            this.o = new int[4];
        }
        int[] iArr = this.o;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + iArr.length);
        boolean z = this.f21846i;
        int i3 = com.google.android.material.b.state_liftable;
        if (!z) {
            i3 = -i3;
        }
        iArr[0] = i3;
        iArr[1] = (z && this.f21847j) ? com.google.android.material.b.state_lifted : -com.google.android.material.b.state_lifted;
        int i4 = com.google.android.material.b.state_collapsible;
        if (!z) {
            i4 = -i4;
        }
        iArr[2] = i4;
        iArr[3] = (z && this.f21847j) ? com.google.android.material.b.state_collapsed : -com.google.android.material.b.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f21850m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f21850m = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        WeakHashMap weakHashMap = x0.f10008a;
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        this.b = -1;
        this.f21840c = -1;
        this.f21841d = -1;
        this.f21842e = false;
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            if (((e) getChildAt(i6).getLayoutParams()).b != null) {
                this.f21842e = true;
                break;
            }
        }
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f21848k) {
            int childCount3 = getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i8 = ((e) getChildAt(i7).getLayoutParams()).f21877a;
                if ((i8 & 1) == 1 && (i8 & 10) != 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        if (this.f21846i != z2) {
            this.f21846i = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i3);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = u.t(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i3));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        this.b = -1;
        this.f21840c = -1;
        this.f21841d = -1;
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        Drawable background = getBackground();
        if (background instanceof com.google.android.material.shape.i) {
            ((com.google.android.material.shape.i) background).k(f2);
        }
    }

    public void setExpanded(boolean z) {
        WeakHashMap weakHashMap = x0.f10008a;
        e(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.f21848k = z;
    }

    public void setLiftOnScrollTargetViewId(int i2) {
        this.f21849l = i2;
        WeakReference weakReference = this.f21850m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f21850m = null;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i2) {
        if (i2 == 1) {
            super.setOrientation(i2);
        } else {
            com.google.gson.internal.c.t("AppBarLayout is always vertical and does not support horizontal orientation");
        }
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.p = drawableMutate;
            boolean z = false;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.p.setState(getDrawableState());
                }
                Drawable drawable3 = this.p;
                WeakHashMap weakHashMap = x0.f10008a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.p.setVisible(getVisibility() == 0, false);
                this.p.setCallback(this);
            }
            if (this.p != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(true ^ z);
            WeakHashMap weakHashMap2 = x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i2) {
        setStatusBarForeground(new ColorDrawable(i2));
    }

    public void setStatusBarForegroundResource(int i2) {
        setStatusBarForeground(com.bumptech.glide.e.q(getContext(), i2));
    }

    @Deprecated
    public void setTargetElevation(float f2) {
        m.a(this, f2);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z = i2 == 0;
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.p;
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    public static class BaseBehavior<T extends AppBarLayout> extends i {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f21851j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f21852k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f21853l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f21854m;
        public boolean n;
        public float o;
        public WeakReference p;

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new d();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f21855c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public float f21856d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f21857e;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f21855c = parcel.readInt();
                this.f21856d = parcel.readFloat();
                this.f21857e = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i2) {
                super.writeToParcel(parcel, i2);
                parcel.writeInt(this.f21855c);
                parcel.writeFloat(this.f21856d);
                parcel.writeByte(this.f21857e ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f21883f = -1;
            this.f21885h = -1;
            this.f21854m = -1;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        public static void B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i2, int i3, boolean z) {
            View childAt;
            boolean zG;
            int iAbs = Math.abs(i2);
            int childCount = appBarLayout.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i4);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i4++;
                }
            }
            if (childAt != null) {
                int i5 = ((e) childAt.getLayoutParams()).f21877a;
                if ((i5 & 1) != 0) {
                    WeakHashMap weakHashMap = x0.f10008a;
                    int minimumHeight = childAt.getMinimumHeight();
                    zG = true;
                    if (i3 <= 0 || (i5 & 12) == 0 ? (i5 & 2) == 0 || (-i2) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i2) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zG = false;
                    }
                } else {
                    zG = false;
                }
                if (appBarLayout.f21848k) {
                    zG = appBarLayout.g(x(coordinatorLayout));
                }
                boolean zF = appBarLayout.f(zG);
                if (!z) {
                    if (zF) {
                        List list = (List) ((z0) coordinatorLayout.b.f371e).get(appBarLayout);
                        ArrayList arrayList = coordinatorLayout.f9555d;
                        arrayList.clear();
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            androidx.coordinatorlayout.widget.b bVar = ((androidx.coordinatorlayout.widget.e) ((View) arrayList.get(i6)).getLayoutParams()).f9567a;
                            if (bVar instanceof ScrollingViewBehavior) {
                                if (((ScrollingViewBehavior) bVar).f21890f == 0) {
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                appBarLayout.jumpDrawablesToCurrentState();
            }
        }

        public static View x(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if ((childAt instanceof t) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public final void A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            androidx.core.view.accessibility.b bVar = androidx.core.view.accessibility.b.f9873i;
            x0.l(coordinatorLayout, bVar.a());
            x0.i(coordinatorLayout, 0);
            androidx.core.view.accessibility.b bVar2 = androidx.core.view.accessibility.b.f9874j;
            x0.l(coordinatorLayout, bVar2.a());
            x0.i(coordinatorLayout, 0);
            View viewX = x(coordinatorLayout);
            if (viewX == null || appBarLayout.getTotalScrollRange() == 0 || !(((androidx.coordinatorlayout.widget.e) viewX.getLayoutParams()).f9567a instanceof ScrollingViewBehavior)) {
                return;
            }
            if (u() != (-appBarLayout.getTotalScrollRange()) && viewX.canScrollVertically(1)) {
                x0.m(coordinatorLayout, bVar, null, new c(appBarLayout, false));
            }
            if (u() != 0) {
                if (!viewX.canScrollVertically(-1)) {
                    x0.m(coordinatorLayout, bVar2, null, new c(appBarLayout, true));
                    return;
                }
                int i2 = -appBarLayout.getDownNestedPreScrollRange();
                if (i2 != 0) {
                    x0.m(coordinatorLayout, bVar2, null, new b(this, coordinatorLayout, appBarLayout, viewX, i2));
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0096  */
        /* JADX WARN: Code duplicated, block: B:33:0x009a  */
        @Override // com.google.android.material.appbar.k, androidx.coordinatorlayout.widget.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            int i3;
            int iT;
            l lVar;
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i2);
            int pendingAction = appBarLayout.getPendingAction();
            int i4 = this.f21854m;
            if (i4 < 0 || (pendingAction & 8) != 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i5 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z) {
                            baseBehavior.w(coordinatorLayout2, appBarLayout, i5);
                        } else {
                            baseBehavior.v(coordinatorLayout2, appBarLayout, i5, Integer.MIN_VALUE, Integer.MAX_VALUE);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            baseBehavior.w(coordinatorLayout2, appBarLayout, 0);
                        } else {
                            i3 = 0;
                            baseBehavior.v(coordinatorLayout2, appBarLayout, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
                        }
                    }
                }
                appBarLayout.f21843f = i3;
                baseBehavior.f21854m = -1;
                iT = u.t(baseBehavior.s(), -appBarLayout.getTotalScrollRange(), i3);
                lVar = baseBehavior.f21891a;
                if (lVar != null) {
                    lVar.b(iT);
                } else {
                    baseBehavior.b = iT;
                }
                B(coordinatorLayout2, appBarLayout, baseBehavior.s(), 0, true);
                appBarLayout.d(baseBehavior.s());
                baseBehavior.A(coordinatorLayout2, appBarLayout);
                return true;
            }
            View childAt = appBarLayout.getChildAt(i4);
            int i6 = -childAt.getBottom();
            if (this.n) {
                WeakHashMap weakHashMap = x0.f10008a;
                iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i6;
            } else {
                iRound = Math.round(childAt.getHeight() * this.o) + i6;
            }
            int i7 = iRound;
            baseBehavior = this;
            coordinatorLayout2 = coordinatorLayout;
            baseBehavior.v(coordinatorLayout2, appBarLayout, i7, Integer.MIN_VALUE, Integer.MAX_VALUE);
            i3 = 0;
            appBarLayout.f21843f = i3;
            baseBehavior.f21854m = -1;
            iT = u.t(baseBehavior.s(), -appBarLayout.getTotalScrollRange(), i3);
            lVar = baseBehavior.f21891a;
            if (lVar != null) {
                lVar.b(iT);
            } else {
                baseBehavior.b = iT;
            }
            B(coordinatorLayout2, appBarLayout, baseBehavior.s(), 0, true);
            appBarLayout.d(baseBehavior.s());
            baseBehavior.A(coordinatorLayout2, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((androidx.coordinatorlayout.widget.e) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.s(i2, i3, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr, int i4) {
            y(coordinatorLayout, (AppBarLayout) view, view2, i3, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void l(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4, int[] iArr) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i4 < 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = baseBehavior.v(coordinatorLayout2, appBarLayout, u() - i4, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i4 == 0) {
                baseBehavior.A(coordinatorLayout2, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void n(View view, Parcelable parcelable) {
            if (!(parcelable instanceof SavedState)) {
                this.f21854m = -1;
                return;
            }
            SavedState savedState = (SavedState) parcelable;
            this.f21854m = savedState.f21855c;
            this.o = savedState.f21856d;
            this.n = savedState.f21857e;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final Parcelable o(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            android.view.AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int iS = s();
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                int bottom = childAt.getBottom() + iS;
                if (childAt.getTop() + iS <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(absSavedState);
                    savedState.f21855c = i2;
                    WeakHashMap weakHashMap = x0.f10008a;
                    savedState.f21857e = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    savedState.f21856d = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return absSavedState;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z = (i2 & 2) != 0 && (appBarLayout.f21848k || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z && (valueAnimator = this.f21853l) != null) {
                valueAnimator.cancel();
            }
            this.p = null;
            this.f21852k = i3;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i2) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f21852k == 0 || i2 == 1) {
                z(coordinatorLayout, appBarLayout);
                if (appBarLayout.f21848k) {
                    appBarLayout.f(appBarLayout.g(view2));
                }
            }
            this.p = new WeakReference(view2);
        }

        @Override // com.google.android.material.appbar.i
        public final int u() {
            return s() + this.f21851j;
        }

        @Override // com.google.android.material.appbar.i
        public final int v(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
            int top;
            boolean zB;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iU = u();
            int i5 = 0;
            if (i3 == 0 || iU < i3 || iU > i4) {
                this.f21851j = 0;
            } else {
                int iT = u.t(i2, i3, i4);
                if (iU != iT) {
                    if (!appBarLayout.f21842e) {
                        top = iT;
                        break;
                    }
                    int iAbs = Math.abs(iT);
                    int childCount = appBarLayout.getChildCount();
                    int i6 = 0;
                    while (true) {
                        if (i6 < childCount) {
                            View childAt = appBarLayout.getChildAt(i6);
                            e eVar = (e) childAt.getLayoutParams();
                            Interpolator interpolator = eVar.b;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i7 = eVar.f21877a;
                                    if ((i7 & 1) != 0) {
                                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                                        if ((i7 & 2) != 0) {
                                            WeakHashMap weakHashMap = x0.f10008a;
                                            topInset -= childAt.getMinimumHeight();
                                        }
                                    } else {
                                        topInset = 0;
                                    }
                                    WeakHashMap weakHashMap2 = x0.f10008a;
                                    if (childAt.getFitsSystemWindows()) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f2 = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f2) * f2)) * Integer.signum(iT);
                                        break;
                                    }
                                }
                            } else {
                                i6++;
                            }
                        }
                        top = iT;
                        break;
                    }
                    l lVar = this.f21891a;
                    if (lVar != null) {
                        zB = lVar.b(top);
                    } else {
                        this.b = top;
                        zB = false;
                    }
                    int i8 = iU - iT;
                    this.f21851j = iT - top;
                    if (!zB && appBarLayout.f21842e) {
                        coordinatorLayout.g(appBarLayout);
                    }
                    appBarLayout.d(s());
                    B(coordinatorLayout, appBarLayout, iT, iT < iU ? -1 : 1, false);
                    i5 = i8;
                }
            }
            A(coordinatorLayout, appBarLayout);
            return i5;
        }

        public final void w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i2) {
            int iAbs = Math.abs(u() - i2);
            float fAbs = Math.abs(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int iRound = fAbs > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iU = u();
            ValueAnimator valueAnimator = this.f21853l;
            if (iU == i2) {
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f21853l.cancel();
                return;
            }
            if (valueAnimator == null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f21853l = valueAnimator2;
                valueAnimator2.setInterpolator(com.google.android.material.animation.a.f21831e);
                this.f21853l.addUpdateListener(new a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator.cancel();
            }
            this.f21853l.setDuration(Math.min(iRound, 600));
            this.f21853l.setIntValues(iU, i2);
            this.f21853l.start();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        public final void y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i2, int[] iArr) {
            AppBarLayout appBarLayout2;
            int i3;
            int downNestedPreScrollRange;
            if (i2 == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i2 < 0) {
                    i3 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i3;
                } else {
                    i3 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i4 = i3;
                int i5 = downNestedPreScrollRange;
                if (i4 != i5) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = v(coordinatorLayout, appBarLayout2, u() - i2, i4, i5);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.f21848k) {
                appBarLayout2.f(appBarLayout2.g(view));
            }
        }

        public final void z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int iU = u();
            int childCount = appBarLayout.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    i2 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                e eVar = (e) childAt.getLayoutParams();
                if ((eVar.f21877a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i3 = -iU;
                if (top <= i3 && bottom >= i3) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i2);
                e eVar2 = (e) childAt2.getLayoutParams();
                int i4 = eVar2.f21877a;
                if ((i4 & 17) == 17) {
                    int i5 = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i2 == appBarLayout.getChildCount() - 1) {
                        minimumHeight += appBarLayout.getTopInset();
                    }
                    if ((i4 & 2) == 2) {
                        WeakHashMap weakHashMap = x0.f10008a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i4 & 5) == 5) {
                        WeakHashMap weakHashMap2 = x0.f10008a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iU < minimumHeight2) {
                            i5 = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i4 & 32) == 32) {
                        i5 += ((LinearLayout.LayoutParams) eVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) eVar2).bottomMargin;
                    }
                    if (iU < (minimumHeight + i5) / 2) {
                        i5 = minimumHeight;
                    }
                    w(coordinatorLayout, appBarLayout, u.t(i5, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        public BaseBehavior() {
            this.f21883f = -1;
            this.f21885h = -1;
            this.f21854m = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        e eVar = new e(-1, -2);
        eVar.f21877a = 1;
        return eVar;
    }

    public static class ScrollingViewBehavior extends j {
        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.l.ScrollingViewBehavior_Layout);
            this.f21890f = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.ScrollingViewBehavior_Layout_behavior_overlapTop, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public static AppBarLayout v(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = (View) arrayList.get(i2);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            androidx.coordinatorlayout.widget.b bVar = ((androidx.coordinatorlayout.widget.e) view2.getLayoutParams()).f9567a;
            if (bVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) bVar).f21851j) + this.f21889e) - u(view2);
                WeakHashMap weakHashMap = x0.f10008a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f21848k) {
                return false;
            }
            appBarLayout.f(appBarLayout.g(view));
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void e(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                x0.l(coordinatorLayout, androidx.core.view.accessibility.b.f9873i.a());
                x0.i(coordinatorLayout, 0);
                x0.l(coordinatorLayout, androidx.core.view.accessibility.b.f9874j.a());
                x0.i(coordinatorLayout, 0);
            }
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout appBarLayoutV = v(coordinatorLayout.i(view));
            if (appBarLayoutV != null) {
                rect.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect2 = this.f21887c;
                rect2.set(0, 0, width, height);
                if (!rect2.contains(rect)) {
                    appBarLayoutV.e(false, !z, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior() {
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.appBarLayoutStyle);
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }
}

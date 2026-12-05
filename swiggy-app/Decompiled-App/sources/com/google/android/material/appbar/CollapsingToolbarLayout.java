package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.k2;
import androidx.core.view.m0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w;
import com.google.android.material.internal.CollapsingTextHelper;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public static final int z = com.google.android.material.k.Widget_Design_CollapsingToolbar;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21858a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f21859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f21860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f21861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f21866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CollapsingTextHelper f21867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.material.elevation.a f21868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21869m;
    public boolean n;
    public Drawable o;
    public Drawable p;
    public int q;
    public boolean r;
    public ValueAnimator s;
    public long t;
    public int u;
    public h v;
    public int w;
    public int x;
    public k2 y;

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i2) {
        int i3 = z;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f21858a = true;
        this.f21866j = new Rect();
        this.u = -1;
        Context context2 = getContext();
        CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper(this);
        this.f21867k = collapsingTextHelper;
        collapsingTextHelper.setTextSizeInterpolator(com.google.android.material.animation.a.f21831e);
        this.f21868l = new com.google.android.material.elevation.a(context2);
        int[] iArr = com.google.android.material.l.CollapsingToolbarLayout;
        com.google.android.material.internal.k.a(context2, attributeSet, i2, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, i3);
        collapsingTextHelper.setExpandedTextGravity(typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        collapsingTextHelper.setCollapsedTextGravity(typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f21865i = dimensionPixelSize;
        this.f21864h = dimensionPixelSize;
        this.f21863g = dimensionPixelSize;
        this.f21862f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f21862f = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f21864h = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f21863g = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f21865i = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f21869m = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.l.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayObtainStyledAttributes.getText(com.google.android.material.l.CollapsingToolbarLayout_title));
        collapsingTextHelper.setExpandedTextAppearance(com.google.android.material.k.TextAppearance_Design_CollapsingToolbar_Expanded);
        collapsingTextHelper.setCollapsedTextAppearance(androidx.appcompat.i.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            collapsingTextHelper.setExpandedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            collapsingTextHelper.setCollapsedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.CollapsingToolbarLayout_maxLines)) {
            collapsingTextHelper.setMaxLines(typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.CollapsingToolbarLayout_maxLines, 1));
        }
        this.t = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(com.google.android.material.l.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(com.google.android.material.l.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.b = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.CollapsingToolbarLayout_toolbarId, -1);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        com.google.android.gms.dynamic.d dVar = new com.google.android.gms.dynamic.d(this, 1);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(this, dVar);
    }

    public static l b(View view) {
        l lVar = (l) view.getTag(com.google.android.material.f.view_offset_helper);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(view);
        view.setTag(com.google.android.material.f.view_offset_helper, lVar2);
        return lVar2;
    }

    public final void a() {
        if (this.f21858a) {
            ViewGroup viewGroup = null;
            this.f21859c = null;
            this.f21860d = null;
            int i2 = this.b;
            if (i2 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i2);
                this.f21859c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f21860d = view;
                }
            }
            if (this.f21859c == null) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f21859c = viewGroup;
            }
            c();
            this.f21858a = false;
        }
    }

    public final void c() {
        View view;
        if (!this.f21869m && (view = this.f21861e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f21861e);
            }
        }
        if (!this.f21869m || this.f21859c == null) {
            return;
        }
        if (this.f21861e == null) {
            this.f21861e = new View(getContext());
        }
        if (this.f21861e.getParent() == null) {
            this.f21859c.addView(this.f21861e, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g;
    }

    public final void d() {
        if (this.o == null && this.p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.w < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.f21859c == null && (drawable = this.o) != null && this.q > 0) {
            drawable.mutate().setAlpha(this.q);
            this.o.draw(canvas);
        }
        if (this.f21869m && this.n) {
            ViewGroup viewGroup = this.f21859c;
            CollapsingTextHelper collapsingTextHelper = this.f21867k;
            if (viewGroup == null || this.o == null || this.q <= 0 || this.x != 1 || collapsingTextHelper.getExpansionFraction() >= collapsingTextHelper.getFadeModeThresholdFraction()) {
                collapsingTextHelper.draw(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.o.getBounds(), Region.Op.DIFFERENCE);
                collapsingTextHelper.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.p == null || this.q <= 0) {
            return;
        }
        k2 k2Var = this.y;
        int iD = k2Var != null ? k2Var.d() : 0;
        if (iD > 0) {
            this.p.setBounds(0, -this.w, getWidth(), iD - this.w);
            this.p.mutate().setAlpha(this.q);
            this.p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        boolean z2;
        View view2;
        Drawable drawable = this.o;
        if (drawable == null || this.q <= 0 || ((view2 = this.f21860d) == null || view2 == this ? view != this.f21859c : view != view2)) {
            z2 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.x == 1 && view != null && this.f21869m) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.o.mutate().setAlpha(this.q);
            this.o.draw(canvas);
            z2 = true;
        }
        return super.drawChild(canvas, view, j2) || z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.p;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.o;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper collapsingTextHelper = this.f21867k;
        if (collapsingTextHelper != null) {
            state |= collapsingTextHelper.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        g gVar = new g(-1, -1);
        gVar.f21878a = 0;
        gVar.b = 0.5f;
        return gVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        gVar.f21878a = 0;
        gVar.b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.l.CollapsingToolbarLayout_Layout);
        gVar.f21878a = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
        gVar.b = typedArrayObtainStyledAttributes.getFloat(com.google.android.material.l.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    public int getCollapsedTitleGravity() {
        return this.f21867k.getCollapsedTextGravity();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f21867k.getCollapsedTypeface();
    }

    public Drawable getContentScrim() {
        return this.o;
    }

    public int getExpandedTitleGravity() {
        return this.f21867k.getExpandedTextGravity();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f21865i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f21864h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f21862f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f21863g;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f21867k.getExpandedTypeface();
    }

    public int getHyphenationFrequency() {
        return this.f21867k.getHyphenationFrequency();
    }

    public int getLineCount() {
        return this.f21867k.getLineCount();
    }

    public float getLineSpacingAdd() {
        return this.f21867k.getLineSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f21867k.getLineSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f21867k.getMaxLines();
    }

    public int getScrimAlpha() {
        return this.q;
    }

    public long getScrimAnimationDuration() {
        return this.t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i2 = this.u;
        if (i2 >= 0) {
            return i2;
        }
        k2 k2Var = this.y;
        int iD = k2Var != null ? k2Var.d() : 0;
        WeakHashMap weakHashMap = x0.f10008a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.p;
    }

    public CharSequence getTitle() {
        if (this.f21869m) {
            return this.f21867k.getText();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.x == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = x0.f10008a;
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.v == null) {
                this.v = new h(this);
            }
            appBarLayout.a(this.v);
            m0.c(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        h hVar = this.v;
        if (hVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f21845h) != null) {
            arrayList.remove(hVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        View view;
        int titleMarginBottom;
        int titleMarginStart;
        int titleMarginEnd;
        int titleMarginTop;
        super.onLayout(z2, i2, i3, i4, i5);
        k2 k2Var = this.y;
        if (k2Var != null) {
            int iD = k2Var.d();
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                WeakHashMap weakHashMap = x0.f10008a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            l lVarB = b(getChildAt(i7));
            View view2 = lVarB.f21892a;
            lVarB.b = view2.getTop();
            lVarB.f21893c = view2.getLeft();
        }
        boolean z3 = this.f21869m;
        CollapsingTextHelper collapsingTextHelper = this.f21867k;
        if (z3 && (view = this.f21861e) != null) {
            WeakHashMap weakHashMap2 = x0.f10008a;
            boolean z4 = view.isAttachedToWindow() && this.f21861e.getVisibility() == 0;
            this.n = z4;
            if (z4) {
                boolean z5 = getLayoutDirection() == 1;
                View view3 = this.f21860d;
                if (view3 == null) {
                    view3 = this.f21859c;
                }
                int height = ((getHeight() - b(view3).b) - view3.getHeight()) - ((FrameLayout.LayoutParams) ((g) view3.getLayoutParams())).bottomMargin;
                View view4 = this.f21861e;
                ThreadLocal threadLocal = com.google.android.material.internal.b.f22185a;
                int width = view4.getWidth();
                int height2 = view4.getHeight();
                Rect rect = this.f21866j;
                rect.set(0, 0, width, height2);
                com.google.android.material.internal.b.b(this, view4, rect);
                ViewGroup viewGroup = this.f21859c;
                if (viewGroup instanceof Toolbar) {
                    Toolbar toolbar = (Toolbar) viewGroup;
                    titleMarginStart = toolbar.getTitleMarginStart();
                    titleMarginEnd = toolbar.getTitleMarginEnd();
                    titleMarginTop = toolbar.getTitleMarginTop();
                    titleMarginBottom = toolbar.getTitleMarginBottom();
                } else if (viewGroup instanceof android.widget.Toolbar) {
                    android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                    titleMarginStart = toolbar2.getTitleMarginStart();
                    titleMarginEnd = toolbar2.getTitleMarginEnd();
                    titleMarginTop = toolbar2.getTitleMarginTop();
                    titleMarginBottom = toolbar2.getTitleMarginBottom();
                } else {
                    titleMarginBottom = 0;
                    titleMarginStart = 0;
                    titleMarginEnd = 0;
                    titleMarginTop = 0;
                }
                int i8 = rect.left + (z5 ? titleMarginEnd : titleMarginStart);
                int i9 = rect.top + height + titleMarginTop;
                int i10 = rect.right;
                if (!z5) {
                    titleMarginStart = titleMarginEnd;
                }
                collapsingTextHelper.setCollapsedBounds(i8, i9, i10 - titleMarginStart, (rect.bottom + height) - titleMarginBottom);
                collapsingTextHelper.setExpandedBounds(z5 ? this.f21864h : this.f21862f, rect.top + this.f21863g, (i4 - i2) - (z5 ? this.f21862f : this.f21864h), (i5 - i3) - this.f21865i);
                collapsingTextHelper.recalculate();
            }
        }
        if (this.f21859c != null && this.f21869m && TextUtils.isEmpty(collapsingTextHelper.getText())) {
            ViewGroup viewGroup2 = this.f21859c;
            setTitle(viewGroup2 instanceof Toolbar ? ((Toolbar) viewGroup2).getTitle() : viewGroup2 instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup2).getTitle() : null);
        }
        d();
        int childCount3 = getChildCount();
        for (int i11 = 0; i11 < childCount3; i11++) {
            b(getChildAt(i11)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i3);
        k2 k2Var = this.y;
        int iD = k2Var != null ? k2Var.d() : 0;
        if (mode == 0 && iD > 0) {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        ViewGroup viewGroup = this.f21859c;
        if (viewGroup != null) {
            View view = this.f21860d;
            if (view == null || view == this) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Drawable drawable = this.o;
        if (drawable != null) {
            ViewGroup viewGroup = this.f21859c;
            if (this.x == 1 && viewGroup != null && this.f21869m) {
                i3 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i2, i3);
        }
    }

    public void setCollapsedTitleGravity(int i2) {
        this.f21867k.setCollapsedTextGravity(i2);
    }

    public void setCollapsedTitleTextAppearance(int i2) {
        this.f21867k.setCollapsedTextAppearance(i2);
    }

    public void setCollapsedTitleTextColor(int i2) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f21867k.setCollapsedTypeface(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.o = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.f21859c;
                if (this.x == 1 && viewGroup != null && this.f21869m) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.o.setCallback(this);
                this.o.setAlpha(this.q);
            }
            WeakHashMap weakHashMap = x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i2) {
        setContentScrim(new ColorDrawable(i2));
    }

    public void setContentScrimResource(int i2) {
        setContentScrim(getContext().getDrawable(i2));
    }

    public void setExpandedTitleColor(int i2) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setExpandedTitleGravity(int i2) {
        this.f21867k.setExpandedTextGravity(i2);
    }

    public void setExpandedTitleMarginBottom(int i2) {
        this.f21865i = i2;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i2) {
        this.f21864h = i2;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i2) {
        this.f21862f = i2;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i2) {
        this.f21863g = i2;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i2) {
        this.f21867k.setExpandedTextAppearance(i2);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f21867k.setExpandedTextColor(colorStateList);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f21867k.setExpandedTypeface(typeface);
    }

    public void setHyphenationFrequency(int i2) {
        this.f21867k.setHyphenationFrequency(i2);
    }

    public void setLineSpacingAdd(float f2) {
        this.f21867k.setLineSpacingAdd(f2);
    }

    public void setLineSpacingMultiplier(float f2) {
        this.f21867k.setLineSpacingMultiplier(f2);
    }

    public void setMaxLines(int i2) {
        this.f21867k.setMaxLines(i2);
    }

    public void setScrimAlpha(int i2) {
        ViewGroup viewGroup;
        if (i2 != this.q) {
            if (this.o != null && (viewGroup = this.f21859c) != null) {
                WeakHashMap weakHashMap = x0.f10008a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.q = i2;
            WeakHashMap weakHashMap2 = x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j2) {
        this.t = j2;
    }

    public void setScrimVisibleHeightTrigger(int i2) {
        if (this.u != i2) {
            this.u = i2;
            d();
        }
    }

    public void setScrimsShown(boolean z2) {
        WeakHashMap weakHashMap = x0.f10008a;
        boolean z3 = isLaidOut() && !isInEditMode();
        if (this.r != z2) {
            if (z3) {
                int i2 = z2 ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.s;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.s = valueAnimator2;
                    valueAnimator2.setDuration(this.t);
                    this.s.setInterpolator(i2 > this.q ? com.google.android.material.animation.a.f21829c : com.google.android.material.animation.a.f21830d);
                    this.s.addUpdateListener(new w(this, 2));
                } else if (valueAnimator.isRunning()) {
                    this.s.cancel();
                }
                this.s.setIntValues(this.q, i2);
                this.s.start();
            } else {
                setScrimAlpha(z2 ? 255 : 0);
            }
            this.r = z2;
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.p.setState(getDrawableState());
                }
                Drawable drawable3 = this.p;
                WeakHashMap weakHashMap = x0.f10008a;
                androidx.transition.h.R(drawable3, getLayoutDirection());
                this.p.setVisible(getVisibility() == 0, false);
                this.p.setCallback(this);
                this.p.setAlpha(this.q);
            }
            WeakHashMap weakHashMap2 = x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i2) {
        setStatusBarScrim(new ColorDrawable(i2));
    }

    public void setStatusBarScrimResource(int i2) {
        setStatusBarScrim(getContext().getDrawable(i2));
    }

    public void setTitle(CharSequence charSequence) {
        this.f21867k.setText(charSequence);
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i2) {
        this.x = i2;
        boolean z2 = i2 == 1;
        this.f21867k.setFadeModeEnabled(z2);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.x == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z2 && this.o == null) {
            float dimension = getResources().getDimension(com.google.android.material.d.design_appbar_elevation);
            com.google.android.material.elevation.a aVar = this.f21868l;
            setContentScrimColor(aVar.a(dimension, aVar.f22119c));
        }
    }

    public void setTitleEnabled(boolean z2) {
        if (z2 != this.f21869m) {
            this.f21869m = z2;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z2 = i2 == 0;
        Drawable drawable = this.p;
        if (drawable != null && drawable.isVisible() != z2) {
            this.p.setVisible(z2, false);
        }
        Drawable drawable2 = this.o;
        if (drawable2 == null || drawable2.isVisible() == z2) {
            return;
        }
        this.o.setVisible(z2, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o || drawable == this.p;
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f21867k.setCollapsedTextColor(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        g gVar = new g(-1, -1);
        gVar.f21878a = 0;
        gVar.b = 0.5f;
        return gVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        g gVar = new g(layoutParams);
        gVar.f21878a = 0;
        gVar.b = 0.5f;
        return gVar;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.collapsingToolbarLayoutStyle);
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }
}

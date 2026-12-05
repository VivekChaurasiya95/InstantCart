package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.measurement.internal.x;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class TabLayout extends HorizontalScrollView {
    public static final int P = com.google.android.material.k.Widget_Design_TabLayout;
    public static final androidx.core.util.d Q = new androidx.core.util.d(16);
    public boolean A;
    public int B;
    public boolean C;
    public x D;
    public c E;
    public final ArrayList F;
    public l G;
    public ValueAnimator H;
    public ViewPager I;
    public androidx.viewpager.widget.a J;
    public a2 K;
    public i L;
    public b M;
    public boolean N;
    public final androidx.constraintlayout.core.e O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22431a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f22432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f22438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f22439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f22440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f22441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22442m;
    public final float n;
    public final float o;
    public final int p;
    public int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public int v;
    public final int w;
    public int x;
    public int y;
    public boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i2) {
        int i3 = P;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f22431a = new ArrayList();
        this.f22441l = new GradientDrawable();
        this.f22442m = 0;
        this.q = Integer.MAX_VALUE;
        this.F = new ArrayList();
        this.O = new androidx.constraintlayout.core.e(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        g gVar = new g(this, context2);
        this.f22432c = gVar;
        super.addView(gVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = com.google.android.material.internal.k.d(context2, attributeSet, com.google.android.material.l.TabLayout, i2, i3, com.google.android.material.l.TabLayout_tabTextAppearance);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            com.google.android.material.shape.i iVar = new com.google.android.material.shape.i();
            iVar.l(ColorStateList.valueOf(colorDrawable.getColor()));
            iVar.i(context2);
            WeakHashMap weakHashMap = x0.f10008a;
            iVar.k(o0.e(this));
            setBackground(iVar);
        }
        setSelectedTabIndicator(com.bumptech.glide.e.r(context2, typedArrayD, com.google.android.material.l.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayD.getColor(com.google.android.material.l.TabLayout_tabIndicatorColor, 0));
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabIndicatorHeight, -1);
        Rect bounds = this.f22441l.getBounds();
        this.f22441l.setBounds(bounds.left, 0, bounds.right, dimensionPixelSize);
        gVar.requestLayout();
        setSelectedTabIndicatorGravity(typedArrayD.getInt(com.google.android.material.l.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(com.google.android.material.l.TabLayout_tabIndicatorFullWidth, true));
        setTabIndicatorAnimationMode(typedArrayD.getInt(com.google.android.material.l.TabLayout_tabIndicatorAnimationMode, 0));
        int dimensionPixelSize2 = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabPadding, 0);
        this.f22436g = dimensionPixelSize2;
        this.f22435f = dimensionPixelSize2;
        this.f22434e = dimensionPixelSize2;
        this.f22433d = dimensionPixelSize2;
        this.f22433d = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabPaddingStart, dimensionPixelSize2);
        this.f22434e = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabPaddingTop, dimensionPixelSize2);
        this.f22435f = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabPaddingEnd, dimensionPixelSize2);
        this.f22436g = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabPaddingBottom, dimensionPixelSize2);
        int resourceId = typedArrayD.getResourceId(com.google.android.material.l.TabLayout_tabTextAppearance, com.google.android.material.k.TextAppearance_Design_Tab);
        this.f22437h = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, androidx.appcompat.j.TextAppearance);
        try {
            this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.j.TextAppearance_android_textSize, 0);
            this.f22438i = com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, androidx.appcompat.j.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(com.google.android.material.l.TabLayout_tabTextColor)) {
                this.f22438i = com.bumptech.glide.e.m(context2, typedArrayD, com.google.android.material.l.TabLayout_tabTextColor);
            }
            if (typedArrayD.hasValue(com.google.android.material.l.TabLayout_tabSelectedTextColor)) {
                this.f22438i = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayD.getColor(com.google.android.material.l.TabLayout_tabSelectedTextColor, 0), this.f22438i.getDefaultColor()});
            }
            this.f22439j = com.bumptech.glide.e.m(context2, typedArrayD, com.google.android.material.l.TabLayout_tabIconTint);
            com.facebook.appevents.c.L(typedArrayD.getInt(com.google.android.material.l.TabLayout_tabIconTintMode, -1), null);
            this.f22440k = com.bumptech.glide.e.m(context2, typedArrayD, com.google.android.material.l.TabLayout_tabRippleColor);
            this.w = typedArrayD.getInt(com.google.android.material.l.TabLayout_tabIndicatorAnimationDuration, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            this.r = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabMinWidth, -1);
            this.s = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabMaxWidth, -1);
            this.p = typedArrayD.getResourceId(com.google.android.material.l.TabLayout_tabBackground, 0);
            this.u = typedArrayD.getDimensionPixelSize(com.google.android.material.l.TabLayout_tabContentStart, 0);
            this.y = typedArrayD.getInt(com.google.android.material.l.TabLayout_tabMode, 1);
            this.v = typedArrayD.getInt(com.google.android.material.l.TabLayout_tabGravity, 0);
            this.z = typedArrayD.getBoolean(com.google.android.material.l.TabLayout_tabInlineLabel, false);
            this.C = typedArrayD.getBoolean(com.google.android.material.l.TabLayout_tabUnboundedRipple, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.o = resources.getDimensionPixelSize(com.google.android.material.d.design_tab_text_size_2line);
            this.t = resources.getDimensionPixelSize(com.google.android.material.d.design_tab_scrollable_min_width);
            d();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f22431a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i2 = this.r;
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.y;
        if (i3 == 0 || i3 == 2) {
            return this.t;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f22432c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i2) {
        g gVar = this.f22432c;
        int childCount = gVar.getChildCount();
        if (i2 < childCount) {
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = gVar.getChildAt(i3);
                boolean z = true;
                childAt.setSelected(i3 == i2);
                if (i3 != i2) {
                    z = false;
                }
                childAt.setActivated(z);
                i3++;
            }
        }
    }

    public final void a(c cVar) {
        ArrayList arrayList = this.F;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b(h hVar, boolean z) {
        ArrayList arrayList = this.f22431a;
        int size = arrayList.size();
        if (hVar.f22452c != this) {
            com.google.gson.internal.c.t("Tab belongs to a different TabLayout.");
            return;
        }
        hVar.f22451a = size;
        arrayList.add(size, hVar);
        int size2 = arrayList.size();
        for (int i2 = size + 1; i2 < size2; i2++) {
            ((h) arrayList.get(i2)).f22451a = i2;
        }
        k kVar = hVar.f22453d;
        kVar.setSelected(false);
        kVar.setActivated(false);
        int i3 = hVar.f22451a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.y == 1 && this.v == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        this.f22432c.addView(kVar, i3, layoutParams);
        if (z) {
            hVar.a();
        }
    }

    public final void c(int i2) {
        if (i2 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (isLaidOut()) {
                g gVar = this.f22432c;
                int childCount = gVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    if (gVar.getChildAt(i3).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iE = e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2);
                if (scrollX != iE) {
                    f();
                    this.H.setIntValues(scrollX, iE);
                    this.H.start();
                }
                ValueAnimator valueAnimator = gVar.f22448a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    gVar.f22448a.cancel();
                }
                gVar.c(i2, this.w, true);
                return;
            }
        }
        q(i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true);
    }

    public final void d() {
        int i2 = this.y;
        int iMax = (i2 == 0 || i2 == 2) ? Math.max(0, this.u - this.f22433d) : 0;
        WeakHashMap weakHashMap = x0.f10008a;
        g gVar = this.f22432c;
        gVar.setPaddingRelative(iMax, 0, 0, 0);
        int i3 = this.y;
        if (i3 == 0) {
            int i4 = this.v;
            if (i4 == 0) {
                LogInstrumentation.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i4 == 1) {
                gVar.setGravity(1);
            } else if (i4 == 2) {
            }
            gVar.setGravity(8388611);
        } else if (i3 == 1 || i3 == 2) {
            if (this.v == 2) {
                LogInstrumentation.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            gVar.setGravity(1);
        }
        s(true);
    }

    public final int e(float f2, int i2) {
        int i3 = this.y;
        if (i3 != 0 && i3 != 2) {
            return 0;
        }
        g gVar = this.f22432c;
        View childAt = gVar.getChildAt(i2);
        int i4 = i2 + 1;
        View childAt2 = i4 < gVar.getChildCount() ? gVar.getChildAt(i4) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i5 = (int) ((width + width2) * 0.5f * f2);
        WeakHashMap weakHashMap = x0.f10008a;
        return getLayoutDirection() == 0 ? left + i5 : left - i5;
    }

    public final void f() {
        if (this.H == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.H = valueAnimator;
            valueAnimator.setInterpolator(com.google.android.material.animation.a.b);
            this.H.setDuration(this.w);
            this.H.addUpdateListener(new w(this, 5));
        }
    }

    public final h g(int i2) {
        if (i2 < 0 || i2 >= getTabCount()) {
            return null;
        }
        return (h) this.f22431a.get(i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        h hVar = this.b;
        if (hVar != null) {
            return hVar.f22451a;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f22431a.size();
    }

    public int getTabGravity() {
        return this.v;
    }

    public ColorStateList getTabIconTint() {
        return this.f22439j;
    }

    public int getTabIndicatorAnimationMode() {
        return this.B;
    }

    public int getTabIndicatorGravity() {
        return this.x;
    }

    public int getTabMaxWidth() {
        return this.q;
    }

    public int getTabMode() {
        return this.y;
    }

    public ColorStateList getTabRippleColor() {
        return this.f22440k;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f22441l;
    }

    public ColorStateList getTabTextColors() {
        return this.f22438i;
    }

    public final h h() {
        h hVar = (h) Q.acquire();
        if (hVar == null) {
            hVar = new h();
            hVar.f22451a = -1;
        }
        hVar.f22452c = this;
        androidx.constraintlayout.core.e eVar = this.O;
        k kVar = eVar != null ? (k) eVar.acquire() : null;
        if (kVar == null) {
            kVar = new k(this, getContext());
        }
        kVar.setTab(hVar);
        kVar.setFocusable(true);
        kVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(null)) {
            kVar.setContentDescription(null);
        } else {
            kVar.setContentDescription(null);
        }
        hVar.f22453d = kVar;
        return hVar;
    }

    public final void i() {
        int currentItem;
        j();
        androidx.viewpager.widget.a aVar = this.J;
        if (aVar != null) {
            int iB = aVar.b();
            for (int i2 = 0; i2 < iB; i2++) {
                h hVarH = h();
                this.J.getClass();
                if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(null)) {
                    hVarH.f22453d.setContentDescription(null);
                }
                k kVar = hVarH.f22453d;
                if (kVar != null) {
                    kVar.d();
                }
                b(hVarH, false);
            }
            ViewPager viewPager = this.I;
            if (viewPager == null || iB <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            n(g(currentItem));
        }
    }

    public final void j() {
        for (int childCount = this.f22432c.getChildCount() - 1; childCount >= 0; childCount--) {
            m(childCount);
        }
        Iterator it = this.f22431a.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            it.remove();
            hVar.f22452c = null;
            hVar.f22453d = null;
            hVar.f22451a = -1;
            hVar.b = null;
            Q.a(hVar);
        }
        this.b = null;
    }

    public final void k(c cVar) {
        this.F.remove(cVar);
    }

    public final void l(int i2) {
        h hVar = this.b;
        int i3 = hVar != null ? hVar.f22451a : 0;
        m(i2);
        ArrayList arrayList = this.f22431a;
        h hVar2 = (h) arrayList.remove(i2);
        if (hVar2 != null) {
            hVar2.f22452c = null;
            hVar2.f22453d = null;
            hVar2.f22451a = -1;
            hVar2.b = null;
            Q.a(hVar2);
        }
        int size = arrayList.size();
        for (int i4 = i2; i4 < size; i4++) {
            ((h) arrayList.get(i4)).f22451a = i4;
        }
        if (i3 == i2) {
            n(arrayList.isEmpty() ? null : (h) arrayList.get(Math.max(0, i2 - 1)));
        }
    }

    public final void m(int i2) {
        g gVar = this.f22432c;
        k kVar = (k) gVar.getChildAt(i2);
        gVar.removeViewAt(i2);
        if (kVar != null) {
            kVar.setTab(null);
            kVar.setSelected(false);
            this.O.a(kVar);
        }
        requestLayout();
    }

    public void n(h hVar) {
        o(hVar, true);
    }

    public final void o(h hVar, boolean z) {
        h hVar2 = this.b;
        ArrayList arrayList = this.F;
        if (hVar2 == hVar) {
            if (hVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((c) arrayList.get(size)).getClass();
                }
                c(hVar.f22451a);
                return;
            }
            return;
        }
        int i2 = hVar != null ? hVar.f22451a : -1;
        if (z) {
            if ((hVar2 == null || hVar2.f22451a == -1) && i2 != -1) {
                q(i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true);
            } else {
                c(i2);
            }
            if (i2 != -1) {
                setSelectedTabView(i2);
            }
        }
        this.b = hVar;
        if (hVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((c) arrayList.get(size2)).b(hVar2);
            }
        }
        if (hVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((c) arrayList.get(size3)).a(hVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof com.google.android.material.shape.i) {
            com.facebook.appevents.internal.e.U(this, (com.google.android.material.shape.i) background);
        }
        if (this.I == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                r((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.N) {
            setupWithViewPager(null);
            this.N = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        k kVar;
        Drawable drawable;
        int i2 = 0;
        while (true) {
            g gVar = this.f22432c;
            if (i2 >= gVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = gVar.getChildAt(i2);
            if ((childAt instanceof k) && (drawable = (kVar = (k) childAt).f22466i) != null) {
                drawable.setBounds(kVar.getLeft(), kVar.getTop(), kVar.getRight(), kVar.getBottom());
                kVar.f22466i.draw(canvas);
            }
            i2++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) androidx.core.view.accessibility.d.a(1, getTabCount(), 1).f9881a);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int iRound = Math.round(com.facebook.appevents.c.p(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i3);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i3 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i3) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) != 0) {
            int iP = this.s;
            if (iP <= 0) {
                iP = (int) (size - com.facebook.appevents.c.p(getContext(), 56));
            }
            this.q = iP;
        }
        super.onMeasure(i2, i3);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.y;
            if (i4 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i4 != 1) {
                if (i4 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    public final void p(androidx.viewpager.widget.a aVar, boolean z) {
        a2 a2Var;
        androidx.viewpager.widget.a aVar2 = this.J;
        if (aVar2 != null && (a2Var = this.K) != null) {
            aVar2.f12244a.unregisterObserver(a2Var);
        }
        this.J = aVar;
        if (z && aVar != null) {
            if (this.K == null) {
                this.K = new a2(this, 2);
            }
            aVar.f12244a.registerObserver(this.K);
        }
        i();
    }

    public final void q(int i2, float f2, boolean z, boolean z2) {
        int iRound = Math.round(i2 + f2);
        if (iRound >= 0) {
            g gVar = this.f22432c;
            if (iRound >= gVar.getChildCount()) {
                return;
            }
            if (z2) {
                ValueAnimator valueAnimator = gVar.f22448a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    gVar.f22448a.cancel();
                }
                gVar.b = i2;
                gVar.f22449c = f2;
                gVar.b(gVar.getChildAt(i2), gVar.getChildAt(gVar.b + 1), gVar.f22449c);
            }
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.H.cancel();
            }
            scrollTo(e(f2, i2), 0);
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void r(ViewPager viewPager, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.I;
        if (viewPager2 != null) {
            i iVar = this.L;
            if (iVar != null && (arrayList2 = viewPager2.Q) != null) {
                arrayList2.remove(iVar);
            }
            b bVar = this.M;
            if (bVar != null && (arrayList = this.I.S) != null) {
                arrayList.remove(bVar);
            }
        }
        c cVar = this.G;
        if (cVar != null) {
            k(cVar);
            this.G = null;
        }
        int i2 = 0;
        if (viewPager != null) {
            this.I = viewPager;
            if (this.L == null) {
                this.L = new i(this);
            }
            i iVar2 = this.L;
            iVar2.f22455c = 0;
            iVar2.b = 0;
            viewPager.b(iVar2);
            l lVar = new l(i2, viewPager);
            this.G = lVar;
            a(lVar);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                p(adapter, true);
            }
            if (this.M == null) {
                this.M = new b(this);
            }
            b bVar2 = this.M;
            bVar2.f22443a = true;
            if (viewPager.S == null) {
                viewPager.S = new ArrayList();
            }
            viewPager.S.add(bVar2);
            q(viewPager.getCurrentItem(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true);
        } else {
            this.I = null;
            p(null, false);
        }
        this.N = z;
    }

    public final void s(boolean z) {
        int i2 = 0;
        while (true) {
            g gVar = this.f22432c;
            if (i2 >= gVar.getChildCount()) {
                return;
            }
            View childAt = gVar.getChildAt(i2);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.y == 1 && this.v == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if (z) {
                childAt.requestLayout();
            }
            i2++;
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        Drawable background = getBackground();
        if (background instanceof com.google.android.material.shape.i) {
            ((com.google.android.material.shape.i) background).k(f2);
        }
    }

    public void setInlineLabel(boolean z) {
        if (this.z == z) {
            return;
        }
        this.z = z;
        int i2 = 0;
        while (true) {
            g gVar = this.f22432c;
            if (i2 >= gVar.getChildCount()) {
                d();
                return;
            }
            View childAt = gVar.getChildAt(i2);
            if (childAt instanceof k) {
                k kVar = (k) childAt;
                kVar.setOrientation(!kVar.f22468k.z ? 1 : 0);
                TextView textView = kVar.f22464g;
                if (textView == null && kVar.f22465h == null) {
                    kVar.f(kVar.b, kVar.f22460c);
                } else {
                    kVar.f(textView, kVar.f22465h);
                }
            }
            i2++;
        }
    }

    public void setInlineLabelResource(int i2) {
        setInlineLabel(getResources().getBoolean(i2));
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.E;
        if (cVar2 != null) {
            k(cVar2);
        }
        this.E = cVar;
        if (cVar != null) {
            a(cVar);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        f();
        this.H.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i2) {
        if (i2 != 0) {
            setSelectedTabIndicator(com.bumptech.glide.e.q(getContext(), i2));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setSelectedTabIndicatorColor(int i2) {
        this.f22442m = i2;
    }

    public void setSelectedTabIndicatorGravity(int i2) {
        if (this.x != i2) {
            this.x = i2;
            WeakHashMap weakHashMap = x0.f10008a;
            this.f22432c.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i2) {
        g gVar = this.f22432c;
        TabLayout tabLayout = gVar.f22450d;
        Rect bounds = tabLayout.f22441l.getBounds();
        tabLayout.f22441l.setBounds(bounds.left, 0, bounds.right, i2);
        gVar.requestLayout();
    }

    public void setTabGravity(int i2) {
        if (this.v != i2) {
            this.v = i2;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f22439j != colorStateList) {
            this.f22439j = colorStateList;
            ArrayList arrayList = this.f22431a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                k kVar = ((h) arrayList.get(i2)).f22453d;
                if (kVar != null) {
                    kVar.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i2) {
        setTabIconTint(androidx.compose.ui.graphics.b.b(getContext(), i2));
    }

    public void setTabIndicatorAnimationMode(int i2) {
        this.B = i2;
        int i3 = 13;
        if (i2 == 0) {
            this.D = new x(i3);
        } else {
            if (i2 == 1) {
                this.D = new a(i3);
                return;
            }
            throw new IllegalArgumentException(i2 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.A = z;
        WeakHashMap weakHashMap = x0.f10008a;
        this.f22432c.postInvalidateOnAnimation();
    }

    public void setTabMode(int i2) {
        if (i2 != this.y) {
            this.y = i2;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f22440k == colorStateList) {
            return;
        }
        this.f22440k = colorStateList;
        int i2 = 0;
        while (true) {
            g gVar = this.f22432c;
            if (i2 >= gVar.getChildCount()) {
                return;
            }
            View childAt = gVar.getChildAt(i2);
            if (childAt instanceof k) {
                Context context = getContext();
                int i3 = k.f22458l;
                ((k) childAt).e(context);
            }
            i2++;
        }
    }

    public void setTabRippleColorResource(int i2) {
        setTabRippleColor(androidx.compose.ui.graphics.b.b(getContext(), i2));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f22438i != colorStateList) {
            this.f22438i = colorStateList;
            ArrayList arrayList = this.f22431a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                k kVar = ((h) arrayList.get(i2)).f22453d;
                if (kVar != null) {
                    kVar.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        p(aVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.C == z) {
            return;
        }
        this.C = z;
        int i2 = 0;
        while (true) {
            g gVar = this.f22432c;
            if (i2 >= gVar.getChildCount()) {
                return;
            }
            View childAt = gVar.getChildAt(i2);
            if (childAt instanceof k) {
                Context context = getContext();
                int i3 = k.f22458l;
                ((k) childAt).e(context);
            }
            i2++;
        }
    }

    public void setUnboundedRippleResource(int i2) {
        setUnboundedRipple(getResources().getBoolean(i2));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        r(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i2) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f22441l != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f22441l = drawable;
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.tabStyle);
    }

    public TabLayout(Context context) {
        this(context, null);
    }
}

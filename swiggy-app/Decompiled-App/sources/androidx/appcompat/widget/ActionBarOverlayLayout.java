package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ActionBarOverlayLayout extends ViewGroup implements androidx.core.view.v, androidx.core.view.w {
    public static final int[] C = {androidx.appcompat.a.actionBarSize, R.attr.windowContentOverlay};
    public static final androidx.core.view.k2 D;
    public static final Rect E;
    public final androidx.compose.foundation.text.t2 A;
    public final g B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f541a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i1 f544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f552m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public androidx.core.view.k2 q;
    public androidx.core.view.k2 r;
    public androidx.core.view.k2 s;
    public androidx.core.view.k2 t;
    public e u;
    public OverScroller v;
    public ViewPropertyAnimator w;
    public final c x;
    public final d y;
    public final d z;

    static {
        androidx.core.view.y1 u1Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            u1Var = new androidx.core.view.x1();
        } else if (i2 >= 31) {
            u1Var = new androidx.core.view.w1();
        } else if (i2 >= 30) {
            u1Var = new androidx.core.view.v1();
        } else {
            u1Var = i2 >= 29 ? new androidx.core.view.u1() : new androidx.core.view.t1();
        }
        u1Var.g(androidx.core.graphics.c.c(0, 1, 0, 1));
        D = u1Var.b();
        E = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.f552m = new Rect();
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        androidx.core.view.k2 k2Var = androidx.core.view.k2.b;
        this.q = k2Var;
        this.r = k2Var;
        this.s = k2Var;
        this.t = k2Var;
        this.x = new c(this, 0);
        this.y = new d(this, 0);
        this.z = new d(this, 1);
        l(context);
        this.A = new androidx.compose.foundation.text.t2();
        g gVar = new g(context);
        gVar.setWillNotDraw(true);
        this.B = gVar;
        addView(gVar);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        f fVar = (f) view.getLayoutParams();
        int i2 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
        int i3 = rect.left;
        if (i2 != i3) {
            ((ViewGroup.MarginLayoutParams) fVar).leftMargin = i3;
            z2 = true;
        } else {
            z2 = false;
        }
        int i4 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
        int i5 = rect.top;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) fVar).topMargin = i5;
            z2 = true;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
        int i7 = rect.right;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) fVar).rightMargin = i7;
            z2 = true;
        }
        if (z) {
            int i8 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
            int i9 = rect.bottom;
            if (i8 != i9) {
                ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = i9;
                return true;
            }
        }
        return z2;
    }

    public final boolean b() {
        ActionMenuView actionMenuView;
        p();
        Toolbar toolbar = ((d3) this.f544e).f659a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f614a) != null && actionMenuView.s;
    }

    @Override // androidx.core.view.v
    public final void c(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f;
    }

    @Override // androidx.core.view.v
    public final void d(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f545f != null) {
            if (this.f543d.getVisibility() == 0) {
                translationY = (int) (this.f543d.getTranslationY() + this.f543d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f545f.setBounds(0, translationY, getWidth(), this.f545f.getIntrinsicHeight() + translationY);
            this.f545f.draw(canvas);
        }
    }

    @Override // androidx.core.view.v
    public final void e(View view, int i2, int i3, int[] iArr, int i4) {
    }

    @Override // androidx.core.view.w
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        j(view, i2, i3, i4, i5, i6);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final void g() {
        m mVar;
        p();
        ActionMenuView actionMenuView = ((d3) this.f544e).f659a.f614a;
        if (actionMenuView == null || (mVar = actionMenuView.t) == null) {
            return;
        }
        mVar.j();
        h hVar = mVar.t;
        if (hVar == null || !hVar.b()) {
            return;
        }
        hVar.f518i.dismiss();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f543d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        androidx.compose.foundation.text.t2 t2Var = this.A;
        return t2Var.b | t2Var.f5242a;
    }

    public CharSequence getTitle() {
        p();
        return ((d3) this.f544e).f659a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.y);
        removeCallbacks(this.z);
        ViewPropertyAnimator viewPropertyAnimator = this.w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final boolean i() {
        m mVar;
        p();
        ActionMenuView actionMenuView = ((d3) this.f544e).f659a.f614a;
        return (actionMenuView == null || (mVar = actionMenuView.t) == null || !mVar.j()) ? false : true;
    }

    @Override // androidx.core.view.v
    public final void j(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    @Override // androidx.core.view.v
    public final boolean k(View view, View view2, int i2, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i2);
    }

    public final void l(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(C);
        this.f541a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f545f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.v = new OverScroller(context);
    }

    public final void m(int i2) {
        p();
        if (i2 == 2) {
            ((d3) this.f544e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i2 == 5) {
            ((d3) this.f544e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i2 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final boolean n() {
        m mVar;
        p();
        ActionMenuView actionMenuView = ((d3) this.f544e).f659a.f614a;
        if (actionMenuView == null || (mVar = actionMenuView.t) == null) {
            return false;
        }
        return mVar.u != null || mVar.k();
    }

    public final boolean o() {
        p();
        return ((d3) this.f544e).f659a.p();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        p();
        androidx.core.view.k2 k2VarH = androidx.core.view.k2.h(this, windowInsets);
        boolean zA = a(this.f543d, new Rect(k2VarH.b(), k2VarH.d(), k2VarH.c(), k2VarH.a()), false);
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        Rect rect = this.f552m;
        androidx.core.view.o0.b(this, k2VarH, rect);
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        androidx.core.view.h2 h2Var = k2VarH.f9964a;
        androidx.core.view.k2 k2VarN = h2Var.n(i2, i3, i4, i5);
        this.q = k2VarN;
        boolean z = true;
        if (!this.r.equals(k2VarN)) {
            this.r = this.q;
            zA = true;
        }
        Rect rect2 = this.n;
        if (rect2.equals(rect)) {
            z = zA;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return h2Var.a().f9964a.c().f9964a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l(getContext());
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.m0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin + paddingLeft;
                int i8 = ((ViewGroup.MarginLayoutParams) fVar).topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int measuredHeight;
        androidx.core.view.k2 k2Var;
        int i4;
        androidx.core.view.y1 t1Var;
        p();
        measureChildWithMargins(this.f543d, i2, 0, i3, 0);
        f fVar = (f) this.f543d.getLayoutParams();
        int iMax = Math.max(0, this.f543d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
        int iMax2 = Math.max(0, this.f543d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f543d.getMeasuredState());
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.f541a;
            if (this.f547h && this.f543d.getTabContainer() != null) {
                measuredHeight += this.f541a;
            }
        } else {
            measuredHeight = this.f543d.getVisibility() != 8 ? this.f543d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f552m;
        Rect rect2 = this.o;
        rect2.set(rect);
        this.s = this.q;
        if (this.f546g || z) {
            androidx.core.graphics.c cVarC = androidx.core.graphics.c.c(this.s.b(), this.s.d() + measuredHeight, this.s.c(), this.s.a());
            k2Var = this.s;
            i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                t1Var = new androidx.core.view.x1(k2Var);
            } else if (i4 >= 31) {
                t1Var = new androidx.core.view.w1(k2Var);
            } else if (i4 >= 30) {
                t1Var = new androidx.core.view.v1(k2Var);
            } else if (i4 >= 29) {
                t1Var = new androidx.core.view.u1(k2Var);
            } else {
                t1Var = new androidx.core.view.t1(k2Var);
            }
            t1Var.g(cVarC);
            this.s = t1Var.b();
        } else {
            g gVar = this.B;
            androidx.core.view.k2 k2Var2 = D;
            Rect rect3 = this.p;
            androidx.core.view.o0.b(gVar, k2Var2, rect3);
            if (rect3.equals(E)) {
                androidx.core.graphics.c cVarC2 = androidx.core.graphics.c.c(this.s.b(), this.s.d() + measuredHeight, this.s.c(), this.s.a());
                k2Var = this.s;
                i4 = Build.VERSION.SDK_INT;
                if (i4 >= 34) {
                    t1Var = new androidx.core.view.x1(k2Var);
                } else if (i4 >= 31) {
                    t1Var = new androidx.core.view.w1(k2Var);
                } else if (i4 >= 30) {
                    t1Var = new androidx.core.view.v1(k2Var);
                } else if (i4 >= 29) {
                    t1Var = new androidx.core.view.u1(k2Var);
                } else {
                    t1Var = new androidx.core.view.t1(k2Var);
                }
                t1Var.g(cVarC2);
                this.s = t1Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.s = this.s.f9964a.n(0, measuredHeight, 0, 0);
            }
        }
        a(this.f542c, rect2, true);
        if (!this.t.equals(this.s)) {
            androidx.core.view.k2 k2Var3 = this.s;
            this.t = k2Var3;
            androidx.core.view.x0.d(this.f542c, k2Var3);
        }
        measureChildWithMargins(this.f542c, i2, 0, i3, 0);
        f fVar2 = (f) this.f542c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f542c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar2).leftMargin + ((ViewGroup.MarginLayoutParams) fVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f542c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar2).topMargin + ((ViewGroup.MarginLayoutParams) fVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f542c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i2, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        if (!this.f548i || !z) {
            return false;
        }
        this.v.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.v.getFinalY() > this.f543d.getHeight()) {
            h();
            this.z.run();
        } else {
            h();
            this.y.run();
        }
        this.f549j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.f550k + i3;
        this.f550k = i6;
        setActionBarHideOffset(i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        androidx.appcompat.app.z0 z0Var;
        androidx.appcompat.view.l lVar;
        this.A.f5242a = i2;
        this.f550k = getActionBarHideOffset();
        h();
        e eVar = this.u;
        if (eVar == null || (lVar = (z0Var = (androidx.appcompat.app.z0) eVar).s) == null) {
            return;
        }
        lVar.a();
        z0Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.f543d.getVisibility() != 0) {
            return false;
        }
        return this.f548i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f548i || this.f549j) {
            return;
        }
        if (this.f550k <= this.f543d.getHeight()) {
            h();
            postDelayed(this.y, 600L);
        } else {
            h();
            postDelayed(this.z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i2) {
        super.onWindowSystemUiVisibilityChanged(i2);
        p();
        int i3 = this.f551l ^ i2;
        this.f551l = i2;
        boolean z = (i2 & 4) == 0;
        boolean z2 = (i2 & 256) != 0;
        e eVar = this.u;
        if (eVar != null) {
            androidx.appcompat.app.z0 z0Var = (androidx.appcompat.app.z0) eVar;
            z0Var.o = !z2;
            if (z || !z2) {
                if (z0Var.p) {
                    z0Var.p = false;
                    z0Var.u(true);
                }
            } else if (!z0Var.p) {
                z0Var.p = true;
                z0Var.u(true);
            }
        }
        if ((i3 & 256) == 0 || this.u == null) {
            return;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.m0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.b = i2;
        e eVar = this.u;
        if (eVar != null) {
            ((androidx.appcompat.app.z0) eVar).n = i2;
        }
    }

    public final void p() {
        i1 wrapper;
        if (this.f542c == null) {
            this.f542c = (ContentFrameLayout) findViewById(androidx.appcompat.f.action_bar_activity_content);
            this.f543d = (ActionBarContainer) findViewById(androidx.appcompat.f.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(androidx.appcompat.f.action_bar);
            if (callbackFindViewById instanceof i1) {
                wrapper = (i1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    defpackage.e.f("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f544e = wrapper;
        }
    }

    public final void q(Menu menu, androidx.appcompat.view.menu.y yVar) {
        p();
        d3 d3Var = (d3) this.f544e;
        Toolbar toolbar = d3Var.f659a;
        if (d3Var.f670m == null) {
            d3Var.f670m = new m(toolbar.getContext());
        }
        m mVar = d3Var.f670m;
        mVar.f744e = yVar;
        androidx.appcompat.view.menu.n nVar = (androidx.appcompat.view.menu.n) menu;
        if (nVar == null && toolbar.f614a == null) {
            return;
        }
        toolbar.f();
        androidx.appcompat.view.menu.n nVar2 = toolbar.f614a.p;
        if (nVar2 == nVar) {
            return;
        }
        if (nVar2 != null) {
            nVar2.s(toolbar.L);
            nVar2.s(toolbar.M);
        }
        if (toolbar.M == null) {
            toolbar.M = new y2(toolbar);
        }
        mVar.q = true;
        Context context = toolbar.f622j;
        if (nVar != null) {
            nVar.c(mVar, context);
            nVar.c(toolbar.M, toolbar.f622j);
        } else {
            mVar.i(context, null);
            toolbar.M.i(toolbar.f622j, null);
            mVar.e();
            toolbar.M.e();
        }
        toolbar.f614a.setPopupTheme(toolbar.f623k);
        toolbar.f614a.setPresenter(mVar);
        toolbar.L = mVar;
        toolbar.w();
    }

    public final void r() {
        p();
        ((d3) this.f544e).f669l = true;
    }

    public final boolean s() {
        p();
        return ((d3) this.f544e).f659a.v();
    }

    public void setActionBarHideOffset(int i2) {
        h();
        this.f543d.setTranslationY(-Math.max(0, Math.min(i2, this.f543d.getHeight())));
    }

    public void setActionBarVisibilityCallback(e eVar) {
        this.u = eVar;
        if (getWindowToken() != null) {
            ((androidx.appcompat.app.z0) this.u).n = this.b;
            int i2 = this.f551l;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                androidx.core.view.m0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f547h = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f548i) {
            this.f548i = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i2) {
        p();
        d3 d3Var = (d3) this.f544e;
        d3Var.f661d = i2 != 0 ? com.bumptech.glide.e.q(d3Var.f659a.getContext(), i2) : null;
        d3Var.c();
    }

    public void setLogo(int i2) {
        p();
        d3 d3Var = (d3) this.f544e;
        d3Var.f662e = i2 != 0 ? com.bumptech.glide.e.q(d3Var.f659a.getContext(), i2) : null;
        d3Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.f546g = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i2) {
    }

    public void setWindowCallback(Window.Callback callback) {
        p();
        ((d3) this.f544e).f668k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        p();
        d3 d3Var = (d3) this.f544e;
        if (d3Var.f664g) {
            return;
        }
        Toolbar toolbar = d3Var.f659a;
        d3Var.f665h = charSequence;
        if ((d3Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (d3Var.f664g) {
                androidx.core.view.x0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new f(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        p();
        d3 d3Var = (d3) this.f544e;
        d3Var.f661d = drawable;
        d3Var.c();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }
}

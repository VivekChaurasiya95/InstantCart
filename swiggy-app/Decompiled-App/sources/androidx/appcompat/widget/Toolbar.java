package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.m {
    public ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public final ArrayList E;
    public final int[] F;
    public final androidx.core.view.q G;
    public ArrayList H;
    public a3 I;
    public final f.b J;
    public d3 K;
    public m L;
    public y2 M;
    public androidx.appcompat.app.t0 N;
    public in.swiggy.android.mvvm.home.e1 O;
    public boolean P;
    public OnBackInvokedCallback Q;
    public OnBackInvokedDispatcher R;
    public boolean S;
    public final androidx.appcompat.app.y T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f614a;
    public AppCompatTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatTextView f615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AppCompatImageButton f616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatImageButton f620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f625m;
    public final int n;
    public final int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public m2 t;
    public int u;
    public int v;
    public final int w;
    public CharSequence x;
    public CharSequence y;
    public ColorStateList z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f627d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f626c = parcel.readInt();
            this.f627d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f626c);
            parcel.writeInt(this.f627d ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.w = 8388627;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new int[2];
        this.G = new androidx.core.view.q(new w2(this, 1));
        this.H = new ArrayList();
        this.J = new f.b(this);
        this.T = new androidx.appcompat.app.y(this, 4);
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(getContext(), attributeSet, androidx.appcompat.j.Toolbar, i2);
        androidx.core.view.x0.n(this, context, androidx.appcompat.j.Toolbar, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        int i3 = androidx.appcompat.j.Toolbar_titleTextAppearance;
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        this.f624l = typedArray.getResourceId(i3, 0);
        this.f625m = typedArray.getResourceId(androidx.appcompat.j.Toolbar_subtitleTextAppearance, 0);
        this.w = typedArray.getInteger(androidx.appcompat.j.Toolbar_android_gravity, 8388627);
        this.n = typedArray.getInteger(androidx.appcompat.j.Toolbar_buttonGravity, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_titleMargin, 0);
        dimensionPixelOffset = typedArray.hasValue(androidx.appcompat.j.Toolbar_titleMargins) ? typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_titleMargins, dimensionPixelOffset) : dimensionPixelOffset;
        this.s = dimensionPixelOffset;
        this.r = dimensionPixelOffset;
        this.q = dimensionPixelOffset;
        this.p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_titleMarginStart, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_titleMarginEnd, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_titleMarginTop, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_titleMarginBottom, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.s = dimensionPixelOffset5;
        }
        this.o = typedArray.getDimensionPixelSize(androidx.appcompat.j.Toolbar_maxButtonHeight, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(androidx.appcompat.j.Toolbar_contentInsetLeft, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(androidx.appcompat.j.Toolbar_contentInsetRight, 0);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            m2Var.f757e = dimensionPixelSize;
            m2Var.f754a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            m2Var.f758f = dimensionPixelSize2;
            m2Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            m2Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.u = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.v = typedArray.getDimensionPixelOffset(androidx.appcompat.j.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f618f = zVarJ.t(androidx.appcompat.j.Toolbar_collapseIcon);
        this.f619g = typedArray.getText(androidx.appcompat.j.Toolbar_collapseContentDescription);
        CharSequence text = typedArray.getText(androidx.appcompat.j.Toolbar_title);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(androidx.appcompat.j.Toolbar_subtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f622j = getContext();
        setPopupTheme(typedArray.getResourceId(androidx.appcompat.j.Toolbar_popupTheme, 0));
        Drawable drawableT = zVarJ.t(androidx.appcompat.j.Toolbar_navigationIcon);
        if (drawableT != null) {
            setNavigationIcon(drawableT);
        }
        CharSequence text3 = typedArray.getText(androidx.appcompat.j.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableT2 = zVarJ.t(androidx.appcompat.j.Toolbar_logo);
        if (drawableT2 != null) {
            setLogo(drawableT2);
        }
        CharSequence text4 = typedArray.getText(androidx.appcompat.j.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(androidx.appcompat.j.Toolbar_titleTextColor)) {
            setTitleTextColor(zVarJ.o(androidx.appcompat.j.Toolbar_titleTextColor));
        }
        if (typedArray.hasValue(androidx.appcompat.j.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(zVarJ.o(androidx.appcompat.j.Toolbar_subtitleTextColor));
        }
        if (typedArray.hasValue(androidx.appcompat.j.Toolbar_menu)) {
            m(typedArray.getResourceId(androidx.appcompat.j.Toolbar_menu, 0));
        }
        zVarJ.K();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i2 = 0; i2 < menu.size(); i2++) {
            arrayList.add(menu.getItem(i2));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.j(getContext());
    }

    public static z2 h() {
        z2 z2Var = new z2(-2, -2);
        z2Var.b = 0;
        z2Var.f864a = 8388627;
        return z2Var;
    }

    public static z2 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof z2;
        if (z) {
            z2 z2Var = (z2) layoutParams;
            z2 z2Var2 = new z2(z2Var);
            z2Var2.b = 0;
            z2Var2.b = z2Var.b;
            return z2Var2;
        }
        if (z) {
            z2 z2Var3 = new z2((z2) layoutParams);
            z2Var3.b = 0;
            return z2Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            z2 z2Var4 = new z2(layoutParams);
            z2Var4.b = 0;
            return z2Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        z2 z2Var5 = new z2(marginLayoutParams);
        z2Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) z2Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) z2Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) z2Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) z2Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return z2Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i2, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                z2 z2Var = (z2) childAt.getLayoutParams();
                if (z2Var.b == 0 && u(childAt)) {
                    int i4 = z2Var.f864a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i4, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            z2 z2Var2 = (z2) childAt2.getLayoutParams();
            if (z2Var2.b == 0 && u(childAt2)) {
                int i6 = z2Var2.f864a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i6, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // androidx.core.view.m
    public final void addMenuProvider(androidx.core.view.s sVar) {
        androidx.core.view.q qVar = this.G;
        qVar.b.add(sVar);
        qVar.f9987a.run();
    }

    public final void b(View view, boolean z) {
        z2 z2VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            z2VarI = h();
        } else {
            z2VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (z2) layoutParams;
        }
        z2VarI.b = 1;
        if (!z || this.f621i == null) {
            addView(view, z2VarI);
        } else {
            view.setLayoutParams(z2VarI);
            this.E.add(view);
        }
    }

    public final void c() {
        if (this.f620h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, androidx.appcompat.a.toolbarNavigationButtonStyle);
            this.f620h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f618f);
            this.f620h.setContentDescription(this.f619g);
            z2 z2VarH = h();
            z2VarH.f864a = (this.n & 112) | 8388611;
            z2VarH.b = 2;
            this.f620h.setLayoutParams(z2VarH);
            this.f620h.setOnClickListener(new androidx.appcompat.app.c(this, 2));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof z2);
    }

    public final void d() {
        if (this.t == null) {
            m2 m2Var = new m2();
            m2Var.f754a = 0;
            m2Var.b = 0;
            m2Var.f755c = Integer.MIN_VALUE;
            m2Var.f756d = Integer.MIN_VALUE;
            m2Var.f757e = 0;
            m2Var.f758f = 0;
            m2Var.f759g = false;
            m2Var.f760h = false;
            this.t = m2Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f614a;
        if (actionMenuView.p == null) {
            androidx.appcompat.view.menu.n nVar = (androidx.appcompat.view.menu.n) actionMenuView.getMenu();
            if (this.M == null) {
                this.M = new y2(this);
            }
            this.f614a.setExpandedActionViewsExclusive(true);
            nVar.c(this.M, this.f622j);
            w();
        }
    }

    public final void f() {
        if (this.f614a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f614a = actionMenuView;
            actionMenuView.setPopupTheme(this.f623k);
            this.f614a.setOnMenuItemClickListener(this.J);
            ActionMenuView actionMenuView2 = this.f614a;
            androidx.appcompat.app.t0 t0Var = this.N;
            i.c cVar = new i.c(this, 3);
            actionMenuView2.u = t0Var;
            actionMenuView2.v = cVar;
            z2 z2VarH = h();
            z2VarH.f864a = (this.n & 112) | 8388613;
            this.f614a.setLayoutParams(z2VarH);
            b(this.f614a, false);
        }
    }

    public final void g() {
        if (this.f616d == null) {
            this.f616d = new AppCompatImageButton(getContext(), null, androidx.appcompat.a.toolbarNavigationButtonStyle);
            z2 z2VarH = h();
            z2VarH.f864a = (this.n & 112) | 8388611;
            this.f616d.setLayoutParams(z2VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        z2 z2Var = new z2(context, attributeSet);
        z2Var.f864a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.ActionBarLayout);
        z2Var.f864a = typedArrayObtainStyledAttributes.getInt(androidx.appcompat.j.ActionBarLayout_android_layout_gravity, 0);
        typedArrayObtainStyledAttributes.recycle();
        z2Var.b = 0;
        return z2Var;
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f620h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.f620h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        m2 m2Var = this.t;
        if (m2Var != null) {
            return m2Var.f759g ? m2Var.f754a : m2Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i2 = this.v;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        m2 m2Var = this.t;
        if (m2Var != null) {
            return m2Var.f754a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        m2 m2Var = this.t;
        if (m2Var != null) {
            return m2Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        m2 m2Var = this.t;
        if (m2Var != null) {
            return m2Var.f759g ? m2Var.b : m2Var.f754a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i2 = this.u;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.n nVar;
        ActionMenuView actionMenuView = this.f614a;
        return (actionMenuView == null || (nVar = actionMenuView.p) == null || !nVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f617e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f617e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f614a.getMenu();
    }

    public View getNavButtonView() {
        return this.f616d;
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f616d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.f616d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public m getOuterActionMenuPresenter() {
        return this.L;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f614a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f622j;
    }

    public int getPopupTheme() {
        return this.f623k;
    }

    public CharSequence getSubtitle() {
        return this.y;
    }

    public final TextView getSubtitleTextView() {
        return this.f615c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.s;
    }

    public int getTitleMarginEnd() {
        return this.q;
    }

    public int getTitleMarginStart() {
        return this.p;
    }

    public int getTitleMarginTop() {
        return this.r;
    }

    public final TextView getTitleTextView() {
        return this.b;
    }

    public i1 getWrapper() {
        if (this.K == null) {
            this.K = new d3(this, true);
        }
        return this.K;
    }

    public final int j(View view, int i2) {
        z2 z2Var = (z2) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i3 = i2 > 0 ? (measuredHeight - i2) / 2 : 0;
        int i4 = z2Var.f864a & 112;
        if (i4 != 16 && i4 != 48 && i4 != 80) {
            i4 = this.w & 112;
        }
        if (i4 == 48) {
            return getPaddingTop() - i3;
        }
        if (i4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) z2Var).bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) z2Var).topMargin;
        if (iMax < i5) {
            iMax = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) z2Var).bottomMargin;
            if (i6 < i7) {
                iMax = Math.max(0, iMax - (i7 - i6));
            }
        }
        return paddingTop + iMax;
    }

    public final void m(int i2) {
        getMenuInflater().inflate(i2, getMenu());
    }

    public final void n() {
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.G.b.iterator();
        while (it2.hasNext()) {
            ((androidx.fragment.app.s0) ((androidx.core.view.s) it2.next())).f10786a.dispatchCreateOptionsMenu(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.C = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0270  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        z2 z2Var;
        z2 z2Var2;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int paddingTop;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax2;
        int i15;
        int i16;
        int i17;
        int i18;
        ArrayList arrayList;
        int size;
        int iQ2;
        int i19;
        int size2;
        int i20;
        int i21;
        int size3;
        int i22;
        int i23;
        int measuredWidth;
        int i24;
        int i25;
        int i26;
        int size4;
        AppCompatImageView appCompatImageView;
        View view;
        ActionMenuView actionMenuView;
        AppCompatImageButton appCompatImageButton;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i5 - i3) : 0;
        if (u(this.f616d)) {
            AppCompatImageButton appCompatImageButton2 = this.f616d;
            if (z3) {
                iR = r(appCompatImageButton2, i27, iMin2, iArr);
                iQ = paddingLeft;
            } else {
                iQ = q(appCompatImageButton2, paddingLeft, iMin2, iArr);
            }
            if (u(this.f620h)) {
                appCompatImageButton = this.f620h;
                if (z3) {
                    iR = r(appCompatImageButton, iR, iMin2, iArr);
                } else {
                    iQ = q(appCompatImageButton, iQ, iMin2, iArr);
                }
            }
            if (u(this.f614a)) {
                actionMenuView = this.f614a;
                if (z3) {
                    iQ = q(actionMenuView, iQ, iMin2, iArr);
                } else {
                    iR = r(actionMenuView, iR, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i27 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i27 - currentContentInsetRight);
            if (u(this.f621i)) {
                view = this.f621i;
                if (z3) {
                    iMin = r(view, iMin, iMin2, iArr);
                } else {
                    iMax = q(view, iMax, iMin2, iArr);
                }
            }
            if (u(this.f617e)) {
                appCompatImageView = this.f617e;
                if (z3) {
                    iMin = r(appCompatImageView, iMin, iMin2, iArr);
                } else {
                    iMax = q(appCompatImageView, iMax, iMin2, iArr);
                }
            }
            zU = u(this.b);
            zU2 = u(this.f615c);
            if (zU) {
                z2 z2Var3 = (z2) this.b.getLayoutParams();
                measuredHeight = this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) z2Var3).topMargin + ((ViewGroup.MarginLayoutParams) z2Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                z2 z2Var4 = (z2) this.f615c.getLayoutParams();
                measuredHeight = this.f615c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) z2Var4).topMargin + ((ViewGroup.MarginLayoutParams) z2Var4).bottomMargin + measuredHeight;
            }
            if (zU || zU2) {
                if (zU) {
                    appCompatTextView = this.b;
                } else {
                    appCompatTextView = this.f615c;
                }
                if (zU2) {
                    appCompatTextView2 = this.f615c;
                } else {
                    appCompatTextView2 = this.b;
                }
                z2Var = (z2) appCompatTextView.getLayoutParams();
                z2Var2 = (z2) appCompatTextView2.getLayoutParams();
                i6 = measuredHeight;
                z2 = (!zU && this.b.getMeasuredWidth() > 0) || (zU2 && this.f615c.getMeasuredWidth() > 0);
                i7 = this.w & 112;
                i8 = iMax;
                if (i7 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) z2Var).topMargin + this.r;
                } else if (i7 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i6) / 2;
                    i15 = ((ViewGroup.MarginLayoutParams) z2Var).topMargin + this.r;
                    if (iMax2 < i15) {
                        iMax2 = i15;
                    } else {
                        i16 = (((height - paddingBottom) - i6) - iMax2) - paddingTop2;
                        i17 = ((ViewGroup.MarginLayoutParams) z2Var).bottomMargin;
                        i18 = this.s;
                        if (i16 < i17 + i18) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) z2Var2).bottomMargin + i18) - i16));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) z2Var2).bottomMargin) - this.s) - i6;
                }
                if (z3) {
                    if (z2) {
                        i12 = this.p;
                    } else {
                        i12 = 0;
                    }
                    int i28 = i12 - iArr[1];
                    iMin -= Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (zU) {
                        z2 z2Var5 = (z2) this.b.getLayoutParams();
                        int measuredWidth2 = iMin - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i13 = measuredWidth2 - this.q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) z2Var5).bottomMargin;
                    } else {
                        i13 = iMin;
                    }
                    if (zU2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((z2) this.f615c.getLayoutParams())).topMargin;
                        this.f615c.layout(iMin - this.f615c.getMeasuredWidth(), i29, iMin, this.f615c.getMeasuredHeight() + i29);
                        i14 = iMin - this.q;
                    } else {
                        i14 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i13, i14);
                    }
                    iMax = i8;
                } else {
                    if (z2) {
                        i9 = this.p;
                    } else {
                        i9 = 0;
                    }
                    int i30 = i9 - iArr[0];
                    iMax = Math.max(0, i30) + i8;
                    iArr[0] = Math.max(0, -i30);
                    if (zU) {
                        z2 z2Var6 = (z2) this.b.getLayoutParams();
                        int measuredWidth3 = this.b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i10 = measuredWidth3 + this.q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) z2Var6).bottomMargin;
                    } else {
                        i10 = iMax;
                    }
                    if (zU2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((z2) this.f615c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f615c.getMeasuredWidth() + iMax;
                        this.f615c.layout(iMax, i31, measuredWidth4, this.f615c.getMeasuredHeight() + i31);
                        i11 = measuredWidth4 + this.q;
                    } else {
                        i11 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i10, i11);
                    }
                }
            }
            arrayList = this.D;
            a(3, arrayList);
            size = arrayList.size();
            iQ2 = iMax;
            for (i19 = 0; i19 < size; i19++) {
                iQ2 = q((View) arrayList.get(i19), iQ2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i20 = 0; i20 < size2; i20++) {
                iMin = r((View) arrayList.get(i20), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i32 = iArr[0];
            i21 = iArr[1];
            size3 = arrayList.size();
            i22 = i32;
            i23 = 0;
            measuredWidth = 0;
            while (i23 < size3) {
                View view2 = (View) arrayList.get(i23);
                z2 z2Var7 = (z2) view2.getLayoutParams();
                int i33 = i21;
                int i34 = ((ViewGroup.MarginLayoutParams) z2Var7).leftMargin - i22;
                int i35 = ((ViewGroup.MarginLayoutParams) z2Var7).rightMargin - i33;
                int iMax3 = Math.max(0, i34);
                int iMax4 = Math.max(0, i35);
                int iMax5 = Math.max(0, -i34);
                int iMax6 = Math.max(0, -i35);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i23++;
                i22 = iMax5;
                i21 = iMax6;
            }
            i25 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i26 = measuredWidth + i25;
            if (i25 >= iQ2) {
                if (i26 > iMin) {
                    iQ2 = i25 - (i26 - iMin);
                } else {
                    iQ2 = i25;
                }
            }
            size4 = arrayList.size();
            for (i24 = 0; i24 < size4; i24++) {
                iQ2 = q((View) arrayList.get(i24), iQ2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iQ = paddingLeft;
        iR = i27;
        if (u(this.f620h)) {
            appCompatImageButton = this.f620h;
            if (z3) {
                iR = r(appCompatImageButton, iR, iMin2, iArr);
            } else {
                iQ = q(appCompatImageButton, iQ, iMin2, iArr);
            }
        }
        if (u(this.f614a)) {
            actionMenuView = this.f614a;
            if (z3) {
                iQ = q(actionMenuView, iQ, iMin2, iArr);
            } else {
                iR = r(actionMenuView, iR, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i27 - currentContentInsetRight2);
        if (u(this.f621i)) {
            view = this.f621i;
            if (z3) {
                iMin = r(view, iMin, iMin2, iArr);
            } else {
                iMax = q(view, iMax, iMin2, iArr);
            }
        }
        if (u(this.f617e)) {
            appCompatImageView = this.f617e;
            if (z3) {
                iMin = r(appCompatImageView, iMin, iMin2, iArr);
            } else {
                iMax = q(appCompatImageView, iMax, iMin2, iArr);
            }
        }
        zU = u(this.b);
        zU2 = u(this.f615c);
        if (zU) {
            z2 z2Var8 = (z2) this.b.getLayoutParams();
            measuredHeight = this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) z2Var8).topMargin + ((ViewGroup.MarginLayoutParams) z2Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            z2 z2Var9 = (z2) this.f615c.getLayoutParams();
            measuredHeight = this.f615c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) z2Var9).topMargin + ((ViewGroup.MarginLayoutParams) z2Var9).bottomMargin + measuredHeight;
        }
        if (zU) {
            if (zU) {
                appCompatTextView = this.b;
            } else {
                appCompatTextView = this.f615c;
            }
            if (zU2) {
                appCompatTextView2 = this.f615c;
            } else {
                appCompatTextView2 = this.b;
            }
            z2Var = (z2) appCompatTextView.getLayoutParams();
            z2Var2 = (z2) appCompatTextView2.getLayoutParams();
            i6 = measuredHeight;
            if (zU) {
            }
            i7 = this.w & 112;
            i8 = iMax;
            if (i7 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) z2Var).topMargin + this.r;
            } else if (i7 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i6) / 2;
                i15 = ((ViewGroup.MarginLayoutParams) z2Var).topMargin + this.r;
                if (iMax2 < i15) {
                    iMax2 = i15;
                } else {
                    i16 = (((height - paddingBottom) - i6) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) z2Var).bottomMargin;
                    i18 = this.s;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) z2Var2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) z2Var2).bottomMargin) - this.s) - i6;
            }
            if (z3) {
                if (z2) {
                    i12 = this.p;
                } else {
                    i12 = 0;
                }
                int i210 = i12 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zU) {
                    z2 z2Var10 = (z2) this.b.getLayoutParams();
                    int measuredWidth5 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight4 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i13 = measuredWidth5 - this.q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) z2Var10).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zU2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((z2) this.f615c.getLayoutParams())).topMargin;
                    this.f615c.layout(iMin - this.f615c.getMeasuredWidth(), i211, iMin, this.f615c.getMeasuredHeight() + i211);
                    i14 = iMin - this.q;
                } else {
                    i14 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i13, i14);
                }
                iMax = i8;
            } else {
                if (z2) {
                    i9 = this.p;
                } else {
                    i9 = 0;
                }
                int i36 = i9 - iArr[0];
                iMax = Math.max(0, i36) + i8;
                iArr[0] = Math.max(0, -i36);
                if (zU) {
                    z2 z2Var11 = (z2) this.b.getLayoutParams();
                    int measuredWidth6 = this.b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i10 = measuredWidth6 + this.q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) z2Var11).bottomMargin;
                } else {
                    i10 = iMax;
                }
                if (zU2) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((z2) this.f615c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f615c.getMeasuredWidth() + iMax;
                    this.f615c.layout(iMax, i37, measuredWidth7, this.f615c.getMeasuredHeight() + i37);
                    i11 = measuredWidth7 + this.q;
                } else {
                    i11 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i10, i11);
                }
            }
        } else {
            if (zU) {
                appCompatTextView = this.b;
            } else {
                appCompatTextView = this.f615c;
            }
            if (zU2) {
                appCompatTextView2 = this.f615c;
            } else {
                appCompatTextView2 = this.b;
            }
            z2Var = (z2) appCompatTextView.getLayoutParams();
            z2Var2 = (z2) appCompatTextView2.getLayoutParams();
            i6 = measuredHeight;
            if (zU) {
            }
            i7 = this.w & 112;
            i8 = iMax;
            if (i7 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) z2Var).topMargin + this.r;
            } else if (i7 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i6) / 2;
                i15 = ((ViewGroup.MarginLayoutParams) z2Var).topMargin + this.r;
                if (iMax2 < i15) {
                    iMax2 = i15;
                } else {
                    i16 = (((height - paddingBottom) - i6) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) z2Var).bottomMargin;
                    i18 = this.s;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) z2Var2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) z2Var2).bottomMargin) - this.s) - i6;
            }
            if (z3) {
                if (z2) {
                    i12 = this.p;
                } else {
                    i12 = 0;
                }
                int i212 = i12 - iArr[1];
                iMin -= Math.max(0, i212);
                iArr[1] = Math.max(0, -i212);
                if (zU) {
                    z2 z2Var12 = (z2) this.b.getLayoutParams();
                    int measuredWidth8 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight6 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i13 = measuredWidth8 - this.q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) z2Var12).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zU2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((z2) this.f615c.getLayoutParams())).topMargin;
                    this.f615c.layout(iMin - this.f615c.getMeasuredWidth(), i213, iMin, this.f615c.getMeasuredHeight() + i213);
                    i14 = iMin - this.q;
                } else {
                    i14 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i13, i14);
                }
                iMax = i8;
            } else {
                if (z2) {
                    i9 = this.p;
                } else {
                    i9 = 0;
                }
                int i38 = i9 - iArr[0];
                iMax = Math.max(0, i38) + i8;
                iArr[0] = Math.max(0, -i38);
                if (zU) {
                    z2 z2Var13 = (z2) this.b.getLayoutParams();
                    int measuredWidth9 = this.b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i10 = measuredWidth9 + this.q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) z2Var13).bottomMargin;
                } else {
                    i10 = iMax;
                }
                if (zU2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((z2) this.f615c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f615c.getMeasuredWidth() + iMax;
                    this.f615c.layout(iMax, i39, measuredWidth10, this.f615c.getMeasuredHeight() + i39);
                    i11 = measuredWidth10 + this.q;
                } else {
                    i11 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i10, i11);
                }
            }
        }
        arrayList = this.D;
        a(3, arrayList);
        size = arrayList.size();
        iQ2 = iMax;
        while (i19 < size) {
            iQ2 = q((View) arrayList.get(i19), iQ2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i20 < size2) {
            iMin = r((View) arrayList.get(i20), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i310 = iArr[0];
        i21 = iArr[1];
        size3 = arrayList.size();
        i22 = i310;
        i23 = 0;
        measuredWidth = 0;
        while (i23 < size3) {
            View view3 = (View) arrayList.get(i23);
            z2 z2Var14 = (z2) view3.getLayoutParams();
            int i311 = i21;
            int i312 = ((ViewGroup.MarginLayoutParams) z2Var14).leftMargin - i22;
            int i313 = ((ViewGroup.MarginLayoutParams) z2Var14).rightMargin - i311;
            int iMax7 = Math.max(0, i312);
            int iMax8 = Math.max(0, i313);
            int iMax9 = Math.max(0, -i312);
            int iMax10 = Math.max(0, -i313);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i23++;
            i22 = iMax9;
            i21 = iMax10;
        }
        i25 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i26 = measuredWidth + i25;
        if (i25 >= iQ2) {
            if (i26 > iMin) {
                iQ2 = i25 - (i26 - iMin);
            } else {
                iQ2 = i25;
            }
        }
        size4 = arrayList.size();
        while (i24 < size4) {
            iQ2 = q((View) arrayList.get(i24), iQ2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        char c2;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = l3.f739a;
        int i4 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c2 = 0;
        } else {
            c2 = 1;
            objArr = false;
        }
        if (u(this.f616d)) {
            t(this.f616d, i2, 0, i3, this.o);
            iK = k(this.f616d) + this.f616d.getMeasuredWidth();
            iMax = Math.max(0, l(this.f616d) + this.f616d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f616d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f620h)) {
            t(this.f620h, i2, 0, i3, this.o);
            iK = k(this.f620h) + this.f620h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f620h) + this.f620h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f620h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.F;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (u(this.f614a)) {
            t(this.f614a, i2, iMax3, i3, this.o);
            iK2 = k(this.f614a) + this.f614a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f614a) + this.f614a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f614a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c2] = Math.max(0, currentContentInsetEnd - iK2);
        if (u(this.f621i)) {
            iMax5 += s(this.f621i, i2, iMax5, i3, 0, iArr);
            iMax = Math.max(iMax, l(this.f621i) + this.f621i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f621i.getMeasuredState());
        }
        if (u(this.f617e)) {
            iMax5 += s(this.f617e, i2, iMax5, i3, 0, iArr);
            iMax = Math.max(iMax, l(this.f617e) + this.f617e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f617e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((z2) childAt.getLayoutParams()).b == 0 && u(childAt)) {
                iMax5 += s(childAt, i2, iMax5, i3, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i6 = iMax5;
        int i7 = this.r + this.s;
        int i8 = this.p + this.q;
        if (u(this.b)) {
            s(this.b, i2, i6 + i8, i3, i7, iArr);
            int iK3 = k(this.b) + this.b.getMeasuredWidth();
            iL = l(this.b) + this.b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.f615c)) {
            iMax2 = Math.max(iMax2, s(this.f615c, i2, i6 + i8, i3, i7 + iL, iArr));
            iL += l(this.f615c) + this.f615c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f615c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i6 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16);
        if (!this.P) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            View childAt2 = getChildAt(i9);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f10073a);
        ActionMenuView actionMenuView = this.f614a;
        androidx.appcompat.view.menu.n nVar = actionMenuView != null ? actionMenuView.p : null;
        int i2 = savedState.f626c;
        if (i2 != 0 && this.M != null && nVar != null && (menuItemFindItem = nVar.findItem(i2)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f627d) {
            androidx.appcompat.app.y yVar = this.T;
            removeCallbacks(yVar);
            post(yVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        d();
        m2 m2Var = this.t;
        boolean z = i2 == 1;
        if (z == m2Var.f759g) {
            return;
        }
        m2Var.f759g = z;
        if (!m2Var.f760h) {
            m2Var.f754a = m2Var.f757e;
            m2Var.b = m2Var.f758f;
            return;
        }
        if (z) {
            int i3 = m2Var.f756d;
            if (i3 == Integer.MIN_VALUE) {
                i3 = m2Var.f757e;
            }
            m2Var.f754a = i3;
            int i4 = m2Var.f755c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = m2Var.f758f;
            }
            m2Var.b = i4;
            return;
        }
        int i5 = m2Var.f755c;
        if (i5 == Integer.MIN_VALUE) {
            i5 = m2Var.f757e;
        }
        m2Var.f754a = i5;
        int i6 = m2Var.f756d;
        if (i6 == Integer.MIN_VALUE) {
            i6 = m2Var.f758f;
        }
        m2Var.b = i6;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.p pVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        y2 y2Var = this.M;
        if (y2Var != null && (pVar = y2Var.b) != null) {
            savedState.f626c = pVar.f491a;
        }
        savedState.f627d = p();
        return savedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.B = false;
        return true;
    }

    public final boolean p() {
        m mVar;
        ActionMenuView actionMenuView = this.f614a;
        return (actionMenuView == null || (mVar = actionMenuView.t) == null || !mVar.k()) ? false : true;
    }

    public final int q(View view, int i2, int i3, int[] iArr) {
        z2 z2Var = (z2) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) z2Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i4) + i2;
        iArr[0] = Math.max(0, -i4);
        int iJ = j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) z2Var).rightMargin + iMax;
    }

    public final int r(View view, int i2, int i3, int[] iArr) {
        z2 z2Var = (z2) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) z2Var).rightMargin - iArr[1];
        int iMax = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int iJ = j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) z2Var).leftMargin);
    }

    @Override // androidx.core.view.m
    public final void removeMenuProvider(androidx.core.view.s sVar) {
        this.G.b(sVar);
    }

    public final int s(View view, int i2, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + iMax + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.S != z) {
            this.S = z;
            w();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        AppCompatImageButton appCompatImageButton = this.f620h;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f620h.setImageDrawable(drawable);
        } else {
            AppCompatImageButton appCompatImageButton = this.f620h;
            if (appCompatImageButton != null) {
                appCompatImageButton.setImageDrawable(this.f618f);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.P = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.v) {
            this.v = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.u) {
            this.u = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.f617e;
        if (drawable != null) {
            if (appCompatImageView == null) {
                this.f617e = new AppCompatImageView(getContext());
            }
            if (!o(this.f617e)) {
                b(this.f617e, true);
            }
        } else if (appCompatImageView != null && o(appCompatImageView)) {
            removeView(this.f617e);
            this.E.remove(this.f617e);
        }
        AppCompatImageView appCompatImageView2 = this.f617e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f617e == null) {
            this.f617e = new AppCompatImageView(getContext());
        }
        AppCompatImageView appCompatImageView = this.f617e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        AppCompatImageButton appCompatImageButton = this.f616d;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
            in.swiggy.android.discovery.services.b0.Z(this.f616d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f616d)) {
                b(this.f616d, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.f616d;
            if (appCompatImageButton != null && o(appCompatImageButton)) {
                removeView(this.f616d);
                this.E.remove(this.f616d);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.f616d;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f616d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(a3 a3Var) {
        this.I = a3Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f614a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i2) {
        if (this.f623k != i2) {
            this.f623k = i2;
            if (i2 == 0) {
                this.f622j = getContext();
            } else {
                this.f622j = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        AppCompatTextView appCompatTextView = this.f615c;
        if (!zIsEmpty) {
            if (appCompatTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f615c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f615c.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f625m;
                if (i2 != 0) {
                    this.f615c.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f615c.setTextColor(colorStateList);
                }
            }
            if (!o(this.f615c)) {
                b(this.f615c, true);
            }
        } else if (appCompatTextView != null && o(appCompatTextView)) {
            removeView(this.f615c);
            this.E.remove(this.f615c);
        }
        AppCompatTextView appCompatTextView3 = this.f615c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.A = colorStateList;
        AppCompatTextView appCompatTextView = this.f615c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        AppCompatTextView appCompatTextView = this.b;
        if (!zIsEmpty) {
            if (appCompatTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.b = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f624l;
                if (i2 != 0) {
                    this.b.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.z;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!o(this.b)) {
                b(this.b, true);
            }
        } else if (appCompatTextView != null && o(appCompatTextView)) {
            removeView(this.b);
            this.E.remove(this.b);
        }
        AppCompatTextView appCompatTextView3 = this.b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleMarginBottom(int i2) {
        this.s = i2;
        requestLayout();
    }

    public void setTitleMarginEnd(int i2) {
        this.q = i2;
        requestLayout();
    }

    public void setTitleMarginStart(int i2) {
        this.p = i2;
        requestLayout();
    }

    public void setTitleMarginTop(int i2) {
        this.r = i2;
        requestLayout();
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.z = colorStateList;
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public final void t(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean v() {
        m mVar;
        ActionMenuView actionMenuView = this.f614a;
        return (actionMenuView == null || (mVar = actionMenuView.t) == null || !mVar.l()) ? false : true;
    }

    public final void w() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = x2.a(this);
            y2 y2Var = this.M;
            int i2 = 0;
            boolean z = (y2Var == null || y2Var.b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.S) ? false : true;
            if (z && this.R == null) {
                if (this.Q == null) {
                    this.Q = x2.b(new w2(this, i2));
                }
                x2.c(onBackInvokedDispatcherA, this.Q);
                this.R = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.R) == null) {
                return;
            }
            x2.d(onBackInvokedDispatcher, this.Q);
            this.R = null;
        }
    }

    public void setSubtitleTextColor(int i2) {
        setSubtitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setTitleTextColor(int i2) {
        setTitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setCollapseContentDescription(int i2) {
        setCollapseContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setCollapseIcon(int i2) {
        setCollapseIcon(com.bumptech.glide.e.q(getContext(), i2));
    }

    public void setNavigationContentDescription(int i2) {
        setNavigationContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setLogoDescription(int i2) {
        setLogoDescription(getContext().getText(i2));
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setNavigationIcon(int i2) {
        setNavigationIcon(com.bumptech.glide.e.q(getContext(), i2));
    }

    public void setLogo(int i2) {
        setLogo(com.bumptech.glide.e.q(getContext(), i2));
    }

    public void setSubtitle(int i2) {
        setSubtitle(getContext().getText(i2));
    }

    public void setTitle(int i2) {
        setTitle(getContext().getText(i2));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.a.toolbarStyle);
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}

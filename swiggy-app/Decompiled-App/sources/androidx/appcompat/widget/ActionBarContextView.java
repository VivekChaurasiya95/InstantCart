package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f529a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.core.view.f1 f533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f537j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f538k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f539l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f540m;
    public LinearLayout n;
    public TextView o;
    public TextView p;
    public final int q;
    public final int r;
    public boolean s;
    public final int t;

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i2) {
        int resourceId;
        super(context, attributeSet, i2);
        a aVar = new a();
        aVar.f632c = this;
        aVar.b = false;
        this.f529a = aVar;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(androidx.appcompat.a.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.b = context;
        } else {
            this.b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.ActionMode, i2, 0);
        int i3 = androidx.appcompat.j.ActionMode_background;
        setBackground((!typedArrayObtainStyledAttributes.hasValue(i3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i3, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(i3) : com.bumptech.glide.e.q(context, resourceId));
        this.q = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.ActionMode_titleTextStyle, 0);
        this.r = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.ActionMode_subtitleTextStyle, 0);
        this.f532e = typedArrayObtainStyledAttributes.getLayoutDimension(androidx.appcompat.j.ActionMode_height, 0);
        this.t = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.ActionMode_closeItemLayout, androidx.appcompat.g.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), i3);
        return Math.max(0, i2 - view.getMeasuredWidth());
    }

    public static int g(int i2, int i3, int i4, View view, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iA = defpackage.w.a(i4, measuredHeight, 2, i3);
        if (z) {
            view.layout(i2 - measuredWidth, iA, i2, measuredHeight + iA);
        } else {
            view.layout(i2, iA, i2 + measuredWidth, measuredHeight + iA);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final void c(androidx.appcompat.view.b bVar) {
        View view = this.f538k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.t, (ViewGroup) this, false);
            this.f538k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f538k);
        }
        View viewFindViewById = this.f538k.findViewById(androidx.appcompat.f.action_mode_close_button);
        this.f539l = viewFindViewById;
        viewFindViewById.setOnClickListener(new androidx.appcompat.app.c(bVar, 1));
        androidx.appcompat.view.menu.n nVarC = bVar.c();
        m mVar = this.f531d;
        if (mVar != null) {
            mVar.j();
            h hVar = mVar.t;
            if (hVar != null && hVar.b()) {
                hVar.f518i.dismiss();
            }
        }
        m mVar2 = new m(getContext());
        this.f531d = mVar2;
        mVar2.f751l = true;
        mVar2.f752m = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        nVarC.c(this.f531d, this.b);
        m mVar3 = this.f531d;
        androidx.appcompat.view.menu.b0 b0Var = mVar3.f747h;
        if (b0Var == null) {
            androidx.appcompat.view.menu.b0 b0Var2 = (androidx.appcompat.view.menu.b0) mVar3.f743d.inflate(mVar3.f745f, (ViewGroup) this, false);
            mVar3.f747h = b0Var2;
            b0Var2.a(mVar3.f742c);
            mVar3.e();
        }
        androidx.appcompat.view.menu.b0 b0Var3 = mVar3.f747h;
        if (b0Var != b0Var3) {
            ((ActionMenuView) b0Var3).setPresenter(mVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) b0Var3;
        this.f530c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f530c, layoutParams);
    }

    public final void d() {
        if (this.n == null) {
            LayoutInflater.from(getContext()).inflate(androidx.appcompat.g.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.n = linearLayout;
            this.o = (TextView) linearLayout.findViewById(androidx.appcompat.f.action_bar_title);
            this.p = (TextView) this.n.findViewById(androidx.appcompat.f.action_bar_subtitle);
            int i2 = this.q;
            if (i2 != 0) {
                this.o.setTextAppearance(getContext(), i2);
            }
            int i3 = this.r;
            if (i3 != 0) {
                this.p.setTextAppearance(getContext(), i3);
            }
        }
        this.o.setText(this.f536i);
        this.p.setText(this.f537j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f536i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f537j);
        this.p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.n.getParent() == null) {
            addView(this.n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f540m = null;
        this.f530c = null;
        this.f531d = null;
        View view = this.f539l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f533f != null ? this.f529a.f631a : getVisibility();
    }

    public int getContentHeight() {
        return this.f532e;
    }

    public CharSequence getSubtitle() {
        return this.f537j;
    }

    public CharSequence getTitle() {
        return this.f536i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i2) {
        if (i2 != getVisibility()) {
            androidx.core.view.f1 f1Var = this.f533f;
            if (f1Var != null) {
                f1Var.b();
            }
            super.setVisibility(i2);
        }
    }

    public final androidx.core.view.f1 i(int i2, long j2) {
        androidx.core.view.f1 f1Var = this.f533f;
        if (f1Var != null) {
            f1Var.b();
        }
        a aVar = this.f529a;
        if (i2 != 0) {
            androidx.core.view.f1 f1VarC = androidx.core.view.x0.c(this);
            f1VarC.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            f1VarC.c(j2);
            ((ActionBarContextView) aVar.f632c).f533f = f1VarC;
            aVar.f631a = i2;
            f1VarC.e(aVar);
            return f1VarC;
        }
        if (getVisibility() != 0) {
            setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        androidx.core.view.f1 f1VarC2 = androidx.core.view.x0.c(this);
        f1VarC2.a(1.0f);
        f1VarC2.c(j2);
        ((ActionBarContextView) aVar.f632c).f533f = f1VarC2;
        aVar.f631a = i2;
        f1VarC2.e(aVar);
        return f1VarC2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i2;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, androidx.appcompat.j.ActionBar, androidx.appcompat.a.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(androidx.appcompat.j.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        m mVar = this.f531d;
        if (mVar != null) {
            Configuration configuration2 = mVar.b.getResources().getConfiguration();
            int i3 = configuration2.screenWidthDp;
            int i4 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
                i2 = 5;
            } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
                i2 = 4;
            } else {
                i2 = i3 >= 360 ? 3 : 2;
            }
            mVar.p = i2;
            androidx.appcompat.view.menu.n nVar = mVar.f742c;
            if (nVar != null) {
                nVar.q(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f531d;
        if (mVar != null) {
            mVar.j();
            h hVar = this.f531d.t;
            if (hVar == null || !hVar.b()) {
                return;
            }
            hVar.f518i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f535h = false;
        }
        if (!this.f535h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f535h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f535h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2 = l3.f739a;
        boolean z3 = getLayoutDirection() == 1;
        int paddingRight = z3 ? (i4 - i2) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
        View view = this.f538k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f538k.getLayoutParams();
            int i6 = z3 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = z3 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i8 = z3 ? paddingRight - i6 : paddingRight + i6;
            int iG = g(i8, paddingTop, paddingTop2, this.f538k, z3) + i8;
            paddingRight = z3 ? iG - i7 : iG + i7;
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null && this.f540m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(paddingRight, paddingTop, paddingTop2, this.n, z3);
        }
        View view2 = this.f540m;
        if (view2 != null) {
            g(paddingRight, paddingTop, paddingTop2, view2, z3);
        }
        int paddingLeft = z3 ? getPaddingLeft() : (i4 - i2) - getPaddingRight();
        ActionMenuView actionMenuView = this.f530c;
        if (actionMenuView != null) {
            g(paddingLeft, paddingTop, paddingTop2, actionMenuView, !z3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            defpackage.e.f(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i3) == 0) {
            defpackage.e.f(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        int size2 = this.f532e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i3);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f538k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f538k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f530c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f530c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null && this.f540m == null) {
            if (this.s) {
                this.n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.n.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.n.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f540m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = i4 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i4 >= 0) {
                paddingLeft = Math.min(i4, paddingLeft);
            }
            int i6 = layoutParams.height;
            int i7 = i6 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            this.f540m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(iMin, i7));
        }
        if (this.f532e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f534g = false;
        }
        if (!this.f534g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f534g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f534g = false;
        return true;
    }

    public void setContentHeight(int i2) {
        this.f532e = i2;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f540m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f540m = view;
        if (view != null && (linearLayout = this.n) != null) {
            removeView(linearLayout);
            this.n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f537j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f536i = charSequence;
        d();
        androidx.core.view.x0.p(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.s) {
            requestLayout();
        }
        this.s = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.a.actionModeStyle);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}

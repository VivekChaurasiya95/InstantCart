package com.google.android.material.appbar;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.k2;
import androidx.core.view.x0;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f21887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f21888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21890f;

    public j() {
        this.f21887c = new Rect();
        this.f21888d = new Rect();
        this.f21889e = 0;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        AppBarLayout appBarLayoutV;
        k2 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (appBarLayoutV = AppBarLayout.ScrollingViewBehavior.v(coordinatorLayout.i(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (size > 0) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (appBarLayoutV.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.s(i2, i3, View.MeasureSpec.makeMeasureSpec((appBarLayoutV.getTotalScrollRange() + size) - appBarLayoutV.getMeasuredHeight(), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // com.google.android.material.appbar.k
    public final void t(CoordinatorLayout coordinatorLayout, View view, int i2) {
        AppBarLayout appBarLayoutV = AppBarLayout.ScrollingViewBehavior.v(coordinatorLayout.i(view));
        if (appBarLayoutV == null) {
            coordinatorLayout.r(view, i2);
            this.f21889e = 0;
            return;
        }
        androidx.coordinatorlayout.widget.e eVar = (androidx.coordinatorlayout.widget.e) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int bottom = appBarLayoutV.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int bottom2 = ((appBarLayoutV.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
        Rect rect = this.f21887c;
        rect.set(paddingLeft, bottom, width, bottom2);
        k2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i3 = eVar.f9568c;
        if (i3 == 0) {
            i3 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f21888d;
        Gravity.apply(i3, measuredWidth, measuredHeight, rect, rect2, i2);
        int iU = u(appBarLayoutV);
        view.layout(rect2.left, rect2.top - iU, rect2.right, rect2.bottom - iU);
        this.f21889e = rect2.top - appBarLayoutV.getBottom();
    }

    public final int u(View view) {
        int i2;
        if (this.f21890f == 0) {
            return 0;
        }
        boolean z = view instanceof AppBarLayout;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            androidx.coordinatorlayout.widget.b bVar = ((androidx.coordinatorlayout.widget.e) appBarLayout.getLayoutParams()).f9567a;
            int iU = bVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) bVar).u() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iU > downNestedPreScrollRange) && (i2 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f2 = (iU / i2) + 1.0f;
            }
        }
        int i3 = this.f21890f;
        return u.t((int) (f2 * i3), 0, i3);
    }

    public j(int i2) {
        super(0);
        this.f21887c = new Rect();
        this.f21888d = new Rect();
        this.f21889e = 0;
    }
}

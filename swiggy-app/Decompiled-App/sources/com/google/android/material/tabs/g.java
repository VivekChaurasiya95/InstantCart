package com.google.android.material.tabs;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.x0;
import com.google.android.gms.measurement.internal.x;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f22448a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TabLayout f22450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TabLayout tabLayout, Context context) {
        super(context);
        this.f22450d = tabLayout;
        this.b = -1;
        setWillNotDraw(false);
    }

    public final void a() {
        View childAt = getChildAt(this.b);
        TabLayout tabLayout = this.f22450d;
        x xVar = tabLayout.D;
        Drawable drawable = tabLayout.f22441l;
        xVar.getClass();
        RectF rectFO = x.o(tabLayout, childAt);
        drawable.setBounds((int) rectFO.left, drawable.getBounds().top, (int) rectFO.right, drawable.getBounds().bottom);
    }

    public final void b(View view, View view2, float f2) {
        TabLayout tabLayout = this.f22450d;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f22441l;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f22441l.getBounds().bottom);
        } else {
            tabLayout.D.r(tabLayout, view, view2, f2, tabLayout.f22441l);
        }
        WeakHashMap weakHashMap = x0.f10008a;
        postInvalidateOnAnimation();
    }

    public final void c(int i2, int i3, boolean z) {
        View childAt = getChildAt(this.b);
        View childAt2 = getChildAt(i2);
        if (childAt2 == null) {
            a();
            return;
        }
        e eVar = new e(this, childAt, childAt2);
        if (!z) {
            this.f22448a.removeAllUpdateListeners();
            this.f22448a.addUpdateListener(eVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f22448a = valueAnimator;
        valueAnimator.setInterpolator(com.google.android.material.animation.a.b);
        valueAnimator.setDuration(i3);
        valueAnimator.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimator.addUpdateListener(eVar);
        valueAnimator.addListener(new f(this, i2, 0));
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f22450d;
        int iHeight = tabLayout.f22441l.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f22441l.getIntrinsicHeight();
        }
        int i2 = tabLayout.x;
        if (i2 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i2 != 1) {
            height = 0;
            if (i2 != 2) {
                iHeight = i2 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f22441l.getBounds().width() > 0) {
            Rect bounds = tabLayout.f22441l.getBounds();
            tabLayout.f22441l.setBounds(bounds.left, height, bounds.right, iHeight);
            Drawable drawable = tabLayout.f22441l;
            int i3 = tabLayout.f22442m;
            if (i3 != 0) {
                drawable.setTint(i3);
            }
            drawable.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        ValueAnimator valueAnimator = this.f22448a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            a();
        } else {
            c(this.b, -1, false);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f22450d;
        boolean z = true;
        if (tabLayout.v == 1 || tabLayout.y == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) com.facebook.appevents.c.p(getContext(), 16)) * 2)) {
                boolean z2 = false;
                for (int i5 = 0; i5 < childCount; i5++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        layoutParams.width = iMax;
                        layoutParams.weight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z2 = true;
                    }
                }
                z = z2;
            } else {
                tabLayout.v = 0;
                tabLayout.s(false);
            }
            if (z) {
                super.onMeasure(i2, i3);
            }
        }
    }
}

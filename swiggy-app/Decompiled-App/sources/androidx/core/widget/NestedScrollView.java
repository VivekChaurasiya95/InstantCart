package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.text.t2;
import androidx.core.view.ScrollingView;
import androidx.core.view.c0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import androidx.core.view.i0;
import androidx.core.view.o0;
import androidx.core.view.t;
import androidx.core.view.u;
import androidx.core.view.w;
import androidx.core.view.x0;
import androidx.core.view.y0;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class NestedScrollView extends FrameLayout implements w, t, ScrollingView {
    public static final float D = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final f E = new f(0);
    public static final int[] F = {R.attr.fillViewport};
    public float A;
    public h B;
    public final androidx.core.view.h C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10031a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f10033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f10034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f10035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c0 f10036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f10040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VelocityTracker f10042m;
    public boolean n;
    public boolean o;
    public final int p;
    public final int q;
    public final int r;
    public int s;
    public final int[] t;
    public final int[] u;
    public int v;
    public int w;
    public SavedState x;
    public final t2 y;
    public final u z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10043a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return l.r(sb, this.f10043a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f10043a);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f10032c = new Rect();
        this.f10038i = true;
        this.f10039j = false;
        this.f10040k = null;
        this.f10041l = false;
        this.o = true;
        this.s = -1;
        this.t = new int[2];
        this.u = new int[2];
        this.C = new androidx.core.view.h(getContext(), new f.b(this));
        int i3 = Build.VERSION.SDK_INT;
        this.f10034e = i3 >= 31 ? d.a(context, attributeSet) : new EdgeEffect(context);
        this.f10035f = i3 >= 31 ? d.a(context, attributeSet) : new EdgeEffect(context);
        this.f10031a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f10033d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.p = viewConfiguration.getScaledTouchSlop();
        this.q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F, i2, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.y = new t2();
        this.z = new u(this);
        setNestedScrollingEnabled(true);
        x0.o(this, E);
    }

    private c0 getScrollFeedbackProvider() {
        if (this.f10036g == null) {
            this.f10036g = new c0(this);
        }
        return this.f10036g;
    }

    public static boolean l(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && l((View) parent, nestedScrollView);
    }

    public final boolean a(int i2) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i2);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i2 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i2 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i2 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            s(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f10032c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            s(b(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i2);
        }
        if (view != null && view.isFocused() && !m(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            defpackage.e.f("ScrollView can host only one direct child");
        }
    }

    public final int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i2 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i3 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i2 - verticalFadingEdgeLength : i2;
        int i4 = rect.bottom;
        if (i4 > i3 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i3, (childAt.getBottom() + layoutParams.bottomMargin) - i2);
        }
        if (rect.top >= scrollY || i4 >= i3) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i3 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // androidx.core.view.v
    public final void c(View view, View view2, int i2, int i3) {
        t2 t2Var = this.y;
        if (i3 == 1) {
            t2Var.b = i2;
        } else {
            t2Var.f5242a = i2;
        }
        this.z.g(2, i3);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i2;
        int scrollRange;
        int overScrollMode;
        OverScroller overScroller = this.f10033d;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i3 = currY - this.w;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f10034e;
        EdgeEffect edgeEffect2 = this.f10035f;
        if (i3 <= 0 || com.payu.crashlogger.e.w(edgeEffect) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (i3 < 0 && com.payu.crashlogger.e.w(edgeEffect2) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f2 = height;
                iRound = Math.round(com.payu.crashlogger.e.O(edgeEffect2, (i3 * 4.0f) / f2, 0.5f) * (f2 / 4.0f));
                if (iRound != i3) {
                    edgeEffect2.finish();
                }
            }
            int i4 = i3;
            this.w = currY;
            iArr = this.u;
            iArr[1] = 0;
            this.z.c(0, iArr, i4, null, 1);
            i2 = i4 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                g.a(this, Math.abs(overScroller.getCurrVelocity()));
            }
            if (i2 != 0) {
                int scrollY = getScrollY();
                p(i2, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i5 = i2 - scrollY2;
                iArr[1] = 0;
                this.z.d(0, scrollY2, 0, i5, this.t, 1, iArr);
                i2 = i5 - iArr[1];
            }
            if (i2 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i2 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                x(1);
            }
            if (overScroller.isFinished()) {
                x(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(com.payu.crashlogger.e.O(edgeEffect, ((-i3) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i3) {
            edgeEffect.finish();
        }
        i3 -= iRound;
        int i6 = i3;
        this.w = currY;
        iArr = this.u;
        iArr[1] = 0;
        this.z.c(0, iArr, i6, null, 1);
        i2 = i6 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            g.a(this, Math.abs(overScroller.getCurrVelocity()));
        }
        if (i2 != 0) {
            int scrollY3 = getScrollY();
            p(i2, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i7 = i2 - scrollY4;
            iArr[1] = 0;
            this.z.d(0, scrollY4, 0, i7, this.t, 1, iArr);
            i2 = i7 - iArr[1];
        }
        if (i2 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i2 < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (i2 < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
            }
            overScroller.abortAnimation();
            x(1);
        }
        if (overScroller.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            x(1);
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    @Override // androidx.core.view.v
    public final void d(View view, int i2) {
        t2 t2Var = this.y;
        if (i2 == 1) {
            t2Var.b = 0;
        } else {
            t2Var.f5242a = 0;
        }
        x(i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || g(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.z.a(f2, f3, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return this.z.b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.z.c(i2, iArr, i3, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.z.d(i2, i3, i4, i5, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f10034e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f10035f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // androidx.core.view.v
    public final void e(View view, int i2, int i3, int[] iArr, int i4) {
        this.z.c(i2, iArr, i3, null, i4);
    }

    @Override // androidx.core.view.w
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        n(i5, i6, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    public final boolean g(KeyEvent keyEvent) {
        View viewFindFocus;
        View viewFindNextFocus;
        this.f10032c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? i(33) : a(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? i(130) : a(130);
                    }
                    if (keyCode == 62) {
                        q(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return i(33);
                    }
                    if (keyCode == 93) {
                        return i(130);
                    }
                    if (keyCode == 122) {
                        q(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        q(130);
                        return false;
                    }
                }
            } else if (isFocused() && keyEvent.getKeyCode() != 4) {
                viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus == null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
        } else if (isFocused()) {
            viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus == null) {
            }
        }
        return false;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t2 t2Var = this.y;
        return t2Var.b | t2Var.f5242a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.A == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                defpackage.e.f("Expected theme to define listPreferredItemHeight.");
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            this.A = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.A;
    }

    public final void h(int i2) {
        if (getChildCount() > 0) {
            this.f10033d.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.z.g(2, 1);
            this.w = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                g.a(this, Math.abs(this.f10033d.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.z.f(0);
    }

    public final boolean i(int i2) {
        int childCount;
        boolean z = i2 == 130;
        int height = getHeight();
        Rect rect = this.f10032c;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return r(i2, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.z.f10002d;
    }

    @Override // androidx.core.view.v
    public final void j(View view, int i2, int i3, int i4, int i5, int i6) {
        n(i5, i6, null);
    }

    @Override // androidx.core.view.v
    public final boolean k(View view, View view2, int i2, int i3) {
        return (i2 & 2) != 0;
    }

    public final boolean m(View view, int i2, int i3) {
        Rect rect = this.f10032c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i2 >= getScrollY() && rect.top - i2 <= getScrollY() + i3;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(int i2, int i3, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i2);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.z.d(0, scrollY2, 0, i2 - scrollY2, null, i3, iArr);
    }

    public final void o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.s) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.f10037h = (int) motionEvent.getY(i2);
            this.s = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.f10042m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10039j = false;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0299  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        int i2;
        int width;
        boolean z;
        int i3;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z2;
        float yVelocity;
        float f3;
        long j2;
        float f4;
        int i4;
        float fSqrt;
        float f5;
        if (motionEvent.getAction() != 8 || this.f10041l) {
            return false;
        }
        if (in.swiggy.android.feature.egregiouscart.d.Z(motionEvent, 2)) {
            float axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
            i2 = 9;
            f2 = axisValue;
        } else if (in.swiggy.android.feature.egregiouscart.d.Z(motionEvent, 4194304)) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            f2 = axisValue2;
            i2 = 26;
        } else {
            f2 = 0.0f;
            i2 = 0;
            width = 0;
        }
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        s(-((int) (getVerticalScrollFactorCompat() * f2)), i2, motionEvent, width, 1, in.swiggy.android.feature.egregiouscart.d.Z(motionEvent, 8194));
        if (i2 != 0) {
            androidx.core.view.h hVar = this.C;
            NestedScrollView nestedScrollView = (NestedScrollView) hVar.b.f27420a;
            int[] iArr = hVar.f9914h;
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            if (hVar.f9912f == source && hVar.f9913g == deviceId && hVar.f9911e == i2) {
                z2 = false;
                z = true;
                i3 = 0;
            } else {
                Context context = hVar.f9908a;
                z = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int deviceId2 = motionEvent.getDeviceId();
                int source2 = motionEvent.getSource();
                i3 = 0;
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 34) {
                    Method method = y0.f10013a;
                    scaledMinimumFlingVelocity = g0.c(viewConfiguration, deviceId2, i2, source2);
                } else {
                    Method method2 = y0.f10013a;
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device == null || device.getMotionRange(i2, source2) == null) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    } else {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i2 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                            scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                        }
                    }
                }
                iArr[0] = scaledMinimumFlingVelocity;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i5 >= 34) {
                    scaledMaximumFlingVelocity = g0.b(viewConfiguration, deviceId3, i2, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if (device2 == null || device2.getMotionRange(i2, source3) == null) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    } else {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i2 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                            scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                        }
                    }
                }
                iArr[1] = scaledMaximumFlingVelocity;
                hVar.f9912f = source;
                hVar.f9913g = deviceId;
                hVar.f9911e = i2;
                z2 = true;
            }
            int i6 = iArr[i3];
            VelocityTracker velocityTracker = hVar.f9909c;
            if (i6 == Integer.MAX_VALUE) {
                if (velocityTracker == null) {
                    return z;
                }
                velocityTracker.recycle();
                hVar.f9909c = null;
                return z;
            }
            if (velocityTracker == null) {
                hVar.f9909c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = hVar.f9909c;
            Map map = h0.f9915a;
            velocityTracker2.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = h0.f9915a;
                if (!map2.containsKey(velocityTracker2)) {
                    map2.put(velocityTracker2, new i0());
                }
                i0 i0Var = (i0) map2.get(velocityTracker2);
                long[] jArr = i0Var.b;
                long eventTime = motionEvent.getEventTime();
                if (i0Var.f9919d != 0 && eventTime - jArr[i0Var.f9920e] > 40) {
                    i0Var.f9919d = i3;
                    i0Var.f9918c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                int i7 = (i0Var.f9920e + 1) % 20;
                i0Var.f9920e = i7;
                int i8 = i0Var.f9919d;
                if (i8 != 20) {
                    i0Var.f9919d = i8 + 1;
                }
                i0Var.f9917a[i7] = motionEvent.getAxisValue(26);
                jArr[i0Var.f9920e] = eventTime;
            }
            float f6 = Float.MAX_VALUE;
            velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
            i0 i0Var2 = (i0) h0.f9915a.get(velocityTracker2);
            if (i0Var2 != null) {
                float[] fArr = i0Var2.f9917a;
                long[] jArr2 = i0Var2.b;
                int i9 = i0Var2.f9919d;
                if (i9 < 2) {
                    f4 = Float.MAX_VALUE;
                } else {
                    int i10 = i0Var2.f9920e;
                    int i11 = ((i10 + 20) - (i9 - 1)) % 20;
                    long j3 = jArr2[i10];
                    while (true) {
                        j2 = jArr2[i11];
                        long j4 = j3 - j2;
                        f4 = f6;
                        i4 = i0Var2.f9919d;
                        if (j4 <= 100) {
                            break;
                        }
                        i0Var2.f9919d = i4 - 1;
                        i11 = (i11 + 1) % 20;
                        f6 = f4;
                    }
                    if (i4 >= 2) {
                        if (i4 == 2) {
                            int i12 = (i11 + 1) % 20;
                            long j5 = jArr2[i12];
                            if (j2 != j5) {
                                iArr = iArr;
                                fSqrt = fArr[i12] / (j5 - j2);
                            }
                        } else {
                            float f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            int i13 = 0;
                            int i14 = 0;
                            while (true) {
                                if (i13 >= i0Var2.f9919d - 1) {
                                    break;
                                }
                                int i15 = i13 + i11;
                                long j6 = jArr2[i15 % 20];
                                int i16 = (i15 + 1) % 20;
                                if (jArr2[i16] != j6) {
                                    i14++;
                                    float fSqrt2 = (f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -1.0f : 1.0f) * ((float) Math.sqrt(2.0f * Math.abs(f7)));
                                    float f8 = fArr[i16] / (jArr2[i16] - j6);
                                    float fAbs = (Math.abs(f8) * (f8 - fSqrt2)) + f7;
                                    if (i14 == z) {
                                        fAbs *= 0.5f;
                                    }
                                    f7 = fAbs;
                                }
                                i13++;
                                iArr = iArr;
                                z = true;
                            }
                            iArr = iArr;
                            float f9 = f7;
                            fSqrt = ((float) Math.sqrt(Math.abs(f9) * 2.0f)) * (f9 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -1.0f : 1.0f);
                        }
                        f5 = fSqrt * 1000.0f;
                        i0Var2.f9918c = f5;
                        if (f5 < (-Math.abs(f4))) {
                            i0Var2.f9918c = -Math.abs(f4);
                        } else if (i0Var2.f9918c > Math.abs(f4)) {
                            i0Var2.f9918c = Math.abs(f4);
                        }
                    }
                }
                fSqrt = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f5 = fSqrt * 1000.0f;
                i0Var2.f9918c = f5;
                if (f5 < (-Math.abs(f4))) {
                    i0Var2.f9918c = -Math.abs(f4);
                } else if (i0Var2.f9918c > Math.abs(f4)) {
                    i0Var2.f9918c = Math.abs(f4);
                }
            } else {
                iArr = iArr;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = g0.a(velocityTracker2, i2);
            } else if (i2 == 0) {
                yVelocity = velocityTracker2.getXVelocity();
            } else if (i2 == 1) {
                yVelocity = velocityTracker2.getYVelocity();
            } else {
                i0 i0Var3 = (i0) h0.f9915a.get(velocityTracker2);
                yVelocity = (i0Var3 == null || i2 != 26) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : i0Var3.f9918c;
            }
            float f10 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f10);
            if (z2 || (fSignum != Math.signum(hVar.f9910d) && fSignum != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                nestedScrollView.f10033d.abortAnimation();
            }
            if (Math.abs(f10) >= iArr[0]) {
                int i17 = iArr[1];
                float fMax = Math.max(-i17, Math.min(f10, i17));
                if (fMax == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f3 = 0.0f;
                } else {
                    nestedScrollView.f10033d.abortAnimation();
                    nestedScrollView.h((int) fMax);
                    f3 = fMax;
                }
                hVar.f9910d = f3;
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012b  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.f10041l) {
            return true;
        }
        int i2 = action & 255;
        if (i2 == 0) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.f10033d;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y < childAt.getTop() - scrollY || y >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!w(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f10041l = z;
                    velocityTracker = this.f10042m;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f10042m = null;
                    }
                } else {
                    this.f10037h = y;
                    this.s = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f10042m;
                    if (velocityTracker3 == null) {
                        this.f10042m = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f10042m.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!w(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f10041l = z;
                    this.z.g(2, 0);
                }
            } else {
                if (!w(motionEvent)) {
                    z = false;
                }
                this.f10041l = z;
                velocityTracker = this.f10042m;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f10042m = null;
                }
            }
        } else if (i2 == 1) {
            this.f10041l = false;
            this.s = -1;
            velocityTracker2 = this.f10042m;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f10042m = null;
            }
            if (this.f10033d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            x(0);
        } else if (i2 == 2) {
            int i3 = this.s;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i3 + " in onInterceptTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.f10037h) > this.p && (2 & getNestedScrollAxes()) == 0) {
                        this.f10041l = true;
                        this.f10037h = y2;
                        if (this.f10042m == null) {
                            this.f10042m = VelocityTracker.obtain();
                        }
                        this.f10042m.addMovement(motionEvent);
                        this.v = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i2 == 3) {
            this.f10041l = false;
            this.s = -1;
            velocityTracker2 = this.f10042m;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f10042m = null;
            }
            if (this.f10033d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            x(0);
        } else if (i2 == 6) {
            o(motionEvent);
        }
        return this.f10041l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredHeight;
        super.onLayout(z, i2, i3, i4, i5);
        int i6 = 0;
        this.f10038i = false;
        View view = this.f10040k;
        if (view != null && l(view, this)) {
            View view2 = this.f10040k;
            Rect rect = this.f10032c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.f10040k = null;
        if (!this.f10039j) {
            if (this.x != null) {
                scrollTo(getScrollX(), this.x.f10043a);
                this.x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i6 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i6 != scrollY) {
                scrollTo(getScrollX(), i6);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f10039j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.n && View.MeasureSpec.getMode(i3) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, true);
        h((int) f3);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return this.z.b(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        this.z.c(i2, iArr, i3, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        n(i5, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        c(view, view2, i2, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
        super.scrollTo(i2, i3);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (i2 == 2) {
            i2 = 130;
        } else if (i2 == 1) {
            i2 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i2) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i2);
        if (viewFindNextFocus != null && m(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i2, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.x = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10043a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        h hVar = this.B;
        if (hVar != null) {
            hVar.k(this, i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m(viewFindFocus, 0, i5)) {
            return;
        }
        Rect rect = this.f10032c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iB = b(rect);
        if (iB != 0) {
            if (this.o) {
                u(0, iB, false);
            } else {
                scrollBy(0, iB);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return k(view, view2, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        d(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130  */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0144  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fO;
        int iRound;
        int i2;
        int iAbs;
        int i3;
        ViewParent parent2;
        if (this.f10042m == null) {
            this.f10042m = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.v = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f2 = this.v;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        motionEventObtain.offsetLocation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
        u uVar = this.z;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f10034e;
            EdgeEffect edgeEffect2 = this.f10035f;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f10042m;
                velocityTracker.computeCurrentVelocity(1000, this.r);
                int yVelocity = (int) velocityTracker.getYVelocity(this.s);
                if (Math.abs(yVelocity) >= this.q) {
                    if (com.payu.crashlogger.e.w(edgeEffect) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        if (t(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            h(-yVelocity);
                        }
                    } else if (com.payu.crashlogger.e.w(edgeEffect2) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        int i4 = -yVelocity;
                        if (t(edgeEffect2, i4)) {
                            edgeEffect2.onAbsorb(i4);
                        } else {
                            h(i4);
                        }
                    } else {
                        int i5 = -yVelocity;
                        float f4 = i5;
                        if (!uVar.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4)) {
                            dispatchNestedFling(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, true);
                            h(i5);
                        }
                    }
                } else if (this.f10033d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.s = -1;
                this.f10041l = false;
                VelocityTracker velocityTracker2 = this.f10042m;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f10042m = null;
                }
                x(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.s);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.s + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i6 = this.f10037h - y;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i6 / getHeight();
                    if (com.payu.crashlogger.e.w(edgeEffect) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fO = -com.payu.crashlogger.e.O(edgeEffect, -height, x);
                        if (com.payu.crashlogger.e.w(edgeEffect) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            edgeEffect.onRelease();
                        }
                    } else if (com.payu.crashlogger.e.w(edgeEffect2) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fO = com.payu.crashlogger.e.O(edgeEffect2, height, 1.0f - x);
                        if (com.payu.crashlogger.e.w(edgeEffect2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f3 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i2 = i6 - iRound;
                        if (!this.f10041l) {
                            iAbs = Math.abs(i2);
                            i3 = this.p;
                            if (iAbs > i3) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f10041l = true;
                                if (i2 > 0) {
                                    i2 -= i3;
                                } else {
                                    i2 += i3;
                                }
                            }
                        }
                        if (this.f10041l) {
                            int iS = s(i2, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f10037h = y - iS;
                            this.v += iS;
                        }
                    }
                    f3 = fO;
                    iRound = Math.round(f3 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i2 = i6 - iRound;
                    if (!this.f10041l) {
                        iAbs = Math.abs(i2);
                        i3 = this.p;
                        if (iAbs > i3) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f10041l = true;
                            if (i2 > 0) {
                                i2 -= i3;
                            } else {
                                i2 += i3;
                            }
                        }
                    }
                    if (this.f10041l) {
                        int iS2 = s(i2, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f10037h = y - iS2;
                        this.v += iS2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f10041l && getChildCount() > 0) {
                    if (this.f10033d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.s = -1;
                this.f10041l = false;
                VelocityTracker velocityTracker3 = this.f10042m;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f10042m = null;
                }
                x(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f10037h = (int) motionEvent.getY(actionIndex);
                this.s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                o(motionEvent);
                this.f10037h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.s));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f10041l && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.f10033d;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                x(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f10037h = y2;
            this.s = pointerId;
            uVar.g(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f10042m;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final boolean p(int i2, int i3, int i4, int i5) {
        int i6;
        boolean z;
        int i7;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i8 = i4 + i2;
        if (i3 <= 0 && i3 >= 0) {
            i6 = i3;
            z = false;
        } else {
            i6 = 0;
            z = true;
        }
        if (i8 <= i5) {
            if (i8 < 0) {
                i7 = 0;
            } else {
                i7 = i8;
                z2 = false;
            }
            if (z2 && !this.z.f(1)) {
                this.f10033d.springBack(i6, i7, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i6, i7);
            return !z || z2;
        }
        i7 = i5;
        z2 = true;
        if (z2) {
            this.f10033d.springBack(i6, i7, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i6, i7);
        if (z) {
        }
    }

    public final void q(int i2) {
        boolean z = i2 == 130;
        int height = getHeight();
        Rect rect = this.f10032c;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i3 = rect.top;
        int i4 = height + i3;
        rect.bottom = i4;
        r(i2, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean r(int i2, int i3, int i4) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = height + scrollY;
        boolean z2 = i2 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = focusables.get(i6);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i3 < bottom && top < i4) {
                boolean z4 = i3 < top && bottom < i4;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4 && z5) {
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else if (z5) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i3 < scrollY || i4 > i5) {
            s(z2 ? i3 - scrollY : i4 - i5, -1, null, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i2);
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f10038i) {
            this.f10040k = view2;
        } else {
            Rect rect = this.f10032c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        boolean z2 = iB != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iB);
                return z2;
            }
            u(0, iB, false);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.f10042m) != null) {
            velocityTracker.recycle();
            this.f10042m = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f10038i = true;
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    public final int s(int i2, int i3, MotionEvent motionEvent, int i4, int i5, boolean z) {
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        u uVar = this.z;
        if (i5 == 1) {
            uVar.g(2, i5);
        }
        boolean zC = this.z.c(0, this.u, i2, this.t, i5);
        int[] iArr = this.t;
        int[] iArr2 = this.u;
        if (zC) {
            i6 = i2 - iArr2[1];
            i7 = iArr[1];
        } else {
            i6 = i2;
            i7 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z4 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z5 = p(i6, 0, scrollY, scrollRange) && !uVar.f(i5);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f9889a.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i3, scrollY2);
        }
        iArr2[1] = 0;
        this.z.d(0, scrollY2, 0, i6 - scrollY2, this.t, i5, iArr2);
        int i8 = i7 + iArr[1];
        int i9 = i6 - iArr2[1];
        int i10 = scrollY + i9;
        EdgeEffect edgeEffect = this.f10035f;
        EdgeEffect edgeEffect2 = this.f10034e;
        if (i10 >= 0) {
            if (i10 > scrollRange && z4) {
                com.payu.crashlogger.e.O(edgeEffect, i9 / getHeight(), 1.0f - (i4 / getWidth()));
                if (motionEvent != null) {
                    z2 = false;
                    getScrollFeedbackProvider().f9889a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i3, false);
                } else {
                    z2 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z3 = z2;
            } else {
                z3 = z5;
            }
            if (z3 && i5 == 0 && (velocityTracker = this.f10042m) != null) {
                velocityTracker.clear();
            }
            if (i5 == 1) {
                x(i5);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i8;
        }
        if (z4) {
            com.payu.crashlogger.e.O(edgeEffect2, (-i9) / getHeight(), i4 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().f9889a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i3, true);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z2 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z3 = z2;
        } else {
            postInvalidateOnAnimation();
            z3 = z2;
        }
        if (z3) {
            velocityTracker.clear();
        }
        if (i5 == 1) {
            x(i5);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i8;
    }

    @Override // android.view.View
    public final void scrollTo(int i2, int i3) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i2 < 0) {
                i2 = 0;
            } else if (width + i2 > width2) {
                i2 = width2 - width;
            }
            if (height >= height2 || i3 < 0) {
                i3 = 0;
            } else if (height + i3 > height2) {
                i3 = height2 - height;
            }
            if (i2 == getScrollX() && i3 == getScrollY()) {
                return;
            }
            super.scrollTo(i2, i3);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.n) {
            this.n = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        u uVar = this.z;
        if (uVar.f10002d) {
            ViewGroup viewGroup = uVar.f10001c;
            WeakHashMap weakHashMap = x0.f10008a;
            o0.o(viewGroup);
        }
        uVar.f10002d = z;
    }

    public void setOnScrollChangeListener(h hVar) {
        this.B = hVar;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.o = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i2) {
        return this.z.g(i2, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        x(0);
    }

    public final boolean t(EdgeEffect edgeEffect, int i2) {
        if (i2 > 0) {
            return true;
        }
        float fW = com.payu.crashlogger.e.w(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i2) * 0.35f;
        float f2 = this.f10031a * 0.015f;
        double dLog = Math.log(fAbs / f2);
        double d2 = D;
        return ((float) (Math.exp((d2 / (d2 - 1.0d)) * dLog) * ((double) f2))) < fW;
    }

    public final void u(int i2, int i3, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i3 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f10033d.startScroll(getScrollX(), scrollY, 0, iMax, AnalyticsEvent.EVENT_TYPE_LIMIT);
            if (z) {
                this.z.g(2, 1);
            } else {
                x(1);
            }
            this.w = getScrollY();
            postInvalidateOnAnimation();
        } else {
            OverScroller overScroller = this.f10033d;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                x(1);
            }
            scrollBy(i2, i3);
        }
        this.b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void v(int i2) {
        u(0 - getScrollX(), i2 - getScrollY(), false);
    }

    public final boolean w(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.f10034e;
        if (com.payu.crashlogger.e.w(edgeEffect) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.payu.crashlogger.e.O(edgeEffect, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f10035f;
        if (com.payu.crashlogger.e.w(edgeEffect2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return z;
        }
        com.payu.crashlogger.e.O(edgeEffect2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void x(int i2) {
        this.z.h(i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        if (getChildCount() <= 0) {
            super.addView(view, i2);
        } else {
            defpackage.e.f("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            defpackage.e.f("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i2, layoutParams);
        } else {
            defpackage.e.f("ScrollView can host only one direct child");
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.core.a.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }
}

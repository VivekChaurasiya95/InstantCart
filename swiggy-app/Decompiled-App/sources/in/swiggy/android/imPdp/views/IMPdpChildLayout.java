package in.swiggy.android.imPdp.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.u;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mxn_common.utils.SwiggyLinearLayoutManager;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class IMPdpChildLayout extends ConstraintLayout implements androidx.coordinatorlayout.widget.a {
    public static final /* synthetic */ int x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f52975a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f52976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f52977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f52978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f52980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f52981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f52982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f52983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f52984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f52985l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f52986m;
    public ValueAnimator n;
    public ValueAnimator o;
    public ValueAnimator p;
    public u q;
    public b r;
    public boolean s;
    public int t;
    public final int u;
    public final Lazy v;
    public final Lazy w;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/imPdp/views/IMPdpChildLayout$IMPdpLayoutBehavior;", "Landroidx/coordinatorlayout/widget/b;", "Lin/swiggy/android/imPdp/views/IMPdpChildLayout;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class IMPdpLayoutBehavior extends androidx.coordinatorlayout.widget.b {
        public IMPdpLayoutBehavior(@NotNull Context context, AttributeSet attributeSet) {
            context.getClass();
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return IMPdpChildLayout.s(view2);
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr, int i4) {
            int i5;
            int i6;
            IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) view;
            view2.getClass();
            iArr.getClass();
            if (IMPdpChildLayout.s(view2)) {
                if (!iMPdpChildLayout.getOpenWithAnimation()) {
                    iMPdpChildLayout.q(i3, IMPdpChildLayout.u(view2));
                    return;
                }
                iMPdpChildLayout.f52982i = true;
                int iU = IMPdpChildLayout.u(view2);
                if (i3 > 0 && (i6 = iMPdpChildLayout.f52978e) < 100) {
                    iMPdpChildLayout.f52978e = kotlin.jvm.internal.u.t(iU, i6, 100);
                    iMPdpChildLayout.x();
                } else if (i3 < 0 && (i5 = iMPdpChildLayout.f52978e) > 0 && iU < 100) {
                    iMPdpChildLayout.f52978e = kotlin.jvm.internal.u.t(iU, 0, i5);
                    iMPdpChildLayout.x();
                }
                iMPdpChildLayout.q(i3, iU);
                if (i3 > 0) {
                    iMPdpChildLayout.f52981h = false;
                }
                if (iMPdpChildLayout.f52978e == 0 && iMPdpChildLayout.f52981h) {
                    iMPdpChildLayout.f52980g += i3;
                } else {
                    iMPdpChildLayout.f52980g = 0;
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            view2.getClass();
            view3.getClass();
            ((IMPdpChildLayout) view).setTouchIntercepted(false);
            return (i2 & 2) != 0 && IMPdpChildLayout.s(view3);
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i2) {
            IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) view;
            view2.getClass();
            if (IMPdpChildLayout.s(view2) && iMPdpChildLayout.getOpenWithAnimation()) {
                iMPdpChildLayout.f52982i = false;
                iMPdpChildLayout.postDelayed(new b(iMPdpChildLayout, 0), 80L);
                if (iMPdpChildLayout.getTouchIntercepted()) {
                    return;
                }
                iMPdpChildLayout.m();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpChildLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        final int i3 = 1;
        this.f52983j = true;
        this.s = true;
        this.u = getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_84dp);
        final int i4 = 0;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.views.c
            public final /* synthetic */ IMPdpChildLayout b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int dimensionPixelSize;
                int i5 = i4;
                IMPdpChildLayout iMPdpChildLayout = this.b;
                switch (i5) {
                    case 0:
                        int i6 = IMPdpChildLayout.x;
                        dimensionPixelSize = iMPdpChildLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp);
                        break;
                    default:
                        int i7 = IMPdpChildLayout.x;
                        dimensionPixelSize = iMPdpChildLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_90dp);
                        break;
                }
                return Float.valueOf(dimensionPixelSize * 1.0f);
            }
        });
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.views.c
            public final /* synthetic */ IMPdpChildLayout b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int dimensionPixelSize;
                int i5 = i3;
                IMPdpChildLayout iMPdpChildLayout = this.b;
                switch (i5) {
                    case 0:
                        int i6 = IMPdpChildLayout.x;
                        dimensionPixelSize = iMPdpChildLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp);
                        break;
                    default:
                        int i7 = IMPdpChildLayout.x;
                        dimensionPixelSize = iMPdpChildLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_90dp);
                        break;
                }
                return Float.valueOf(dimensionPixelSize * 1.0f);
            }
        });
    }

    private final float getItemBottomMargin() {
        return ((Number) this.w.getF87262a()).floatValue();
    }

    private final float getTranslationValue() {
        return ((Number) this.v.getF87262a()).floatValue();
    }

    public static void l(IMPdpChildLayout iMPdpChildLayout, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
        View view = iMPdpChildLayout.b;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (int) (iMPdpChildLayout.getItemBottomMargin() + fFloatValue);
                view.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = iMPdpChildLayout.f52976c;
        if (view2 != null) {
            view2.setTranslationY(-fFloatValue);
        }
        View view3 = iMPdpChildLayout.f52977d;
        if (view3 != null) {
            view3.setTranslationY(-fFloatValue);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public static void o(IMPdpChildLayout iMPdpChildLayout) {
        int i2;
        View view = iMPdpChildLayout.b;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                i2 = marginLayoutParams.bottomMargin;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = iMPdpChildLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (i2 > (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) {
            ValueAnimator valueAnimator = iMPdpChildLayout.o;
            if (valueAnimator != null) {
                valueAnimator.pause();
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = iMPdpChildLayout.n;
            if (valueAnimator2 != null) {
                valueAnimator2.pause();
                valueAnimator2.removeAllUpdateListeners();
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(new float[]{iMPdpChildLayout.getTranslationValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 2));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new d(iMPdpChildLayout, 1));
            valueAnimatorOfFloat.addListener(new f(0));
            iMPdpChildLayout.o = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public static boolean s(View view) {
        if (view instanceof NestedScrollView) {
            return true;
        }
        return (view instanceof RecyclerView) && ((RecyclerView) view).getId() == in.swiggy.android.imPdp.m.remaining_recycler_view;
    }

    public static int u(View view) {
        view.getClass();
        if (view instanceof NestedScrollView) {
            return ((NestedScrollView) view).getScrollY();
        }
        RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
        if (recyclerView == null || recyclerView.getId() != in.swiggy.android.imPdp.m.remaining_recycler_view) {
            return 100;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iB1 = linearLayoutManager.b1();
            View viewC = linearLayoutManager.C(0);
            int top = viewC != null ? viewC.getTop() : 0;
            if (iB1 != -1) {
                if (iB1 > 0) {
                    return 800;
                }
                return -(top <= 0 ? top : 0);
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 2 && this.f52983j && Math.abs(motionEvent.getX() - this.f52985l) > Math.abs(motionEvent.getY() - this.f52986m)) {
            View view = this.b;
            RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
            if (recyclerView != null) {
                recyclerView.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NotNull
    public androidx.coordinatorlayout.widget.b getBehavior() {
        Context context = getContext();
        context.getClass();
        return new IMPdpLayoutBehavior(context, null);
    }

    public final boolean getOpenWithAnimation() {
        return this.s;
    }

    public final int getPeekHorizontalPadding() {
        return this.t;
    }

    public final boolean getTouchIntercepted() {
        return this.f52984k;
    }

    public final void m() {
        e eVar;
        if (this.f52982i || this.f52980g >= -80 || !this.f52981h || (eVar = this.f52975a) == null) {
            return;
        }
        ((IMPdpFragment) ((in.swiggy.android.dls.titleBar.delegate.f) eVar).b).D1();
    }

    public final void n(boolean z) {
        View view = this.b;
        RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
        d1 layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        SwiggyLinearLayoutManager swiggyLinearLayoutManager = layoutManager instanceof SwiggyLinearLayoutManager ? (SwiggyLinearLayoutManager) layoutManager : null;
        if (swiggyLinearLayoutManager != null) {
            swiggyLinearLayoutManager.F = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f52975a = null;
        u uVar = this.q;
        if (uVar != null) {
            View view = this.b;
            RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
            if (recyclerView != null) {
                recyclerView.p0(uVar);
            }
            this.q = null;
        }
        b bVar = this.r;
        if (bVar != null) {
            removeCallbacks(bVar);
            this.r = null;
        }
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            this.p = null;
        }
        ValueAnimator valueAnimator2 = this.n;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.cancel();
            this.n = null;
        }
        this.b = null;
        this.f52976c = null;
        this.f52977d = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f52985l = motionEvent.getX();
            this.f52986m = motionEvent.getY();
            this.f52980g = 0;
            this.f52984k = true;
            if (this.s) {
                this.f52981h = this.f52978e == 0 && this.f52983j;
            }
        } else if (numValueOf != null && numValueOf.intValue() == 1 && this.s) {
            m();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final int p(String str) {
        try {
            return getResources().getIdentifier(str, "id", getContext().getPackageName());
        } catch (Exception e2) {
            w.l("IMPdpChildLayout", e2);
            return 0;
        }
    }

    public final void q(int i2, int i3) {
        int i4;
        int i5;
        if (i2 > 0 && (i5 = this.f52979f) < 800) {
            this.f52979f = kotlin.jvm.internal.u.t(i3, i5, 800);
        } else if (i2 < 0 && (i4 = this.f52979f) > 0 && i3 < 800) {
            this.f52979f = kotlin.jvm.internal.u.t(i3, 0, i4);
        }
        e eVar = this.f52975a;
        if (eVar != null) {
            ((in.swiggy.android.dls.titleBar.delegate.f) eVar).i(this.f52979f);
        }
    }

    public final boolean r(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            float f2 = iArr[0];
            float f3 = iArr[1];
            float width = view.getWidth() + f2;
            float height = view.getHeight() + f3;
            int[] iArr2 = new int[2];
            getLocationInWindow(iArr2);
            float f4 = this.f52985l + iArr2[0];
            float f5 = this.f52986m + iArr2[1];
            return f2 <= f4 && f4 <= width && f3 <= f5 && f5 <= height;
        } catch (Exception unused) {
        }
    }

    public final void setMotionListener(@NotNull e eVar) {
        eVar.getClass();
        this.f52975a = eVar;
        if (this.b != null || getChildCount() < 3) {
            return;
        }
        this.b = getChildAt(0);
        this.f52976c = getChildAt(1);
        this.f52977d = getChildAt(2);
        u uVar = new u(this, 14);
        this.q = uVar;
        View view = this.b;
        RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
        if (recyclerView != null) {
            recyclerView.l(uVar);
        }
    }

    public final void setOpenWithAnimation(boolean z) {
        this.s = z;
    }

    public final void setPeekHorizontalPadding(int i2) {
        this.t = i2;
    }

    public final void setTouchIntercepted(boolean z) {
        this.f52984k = z;
    }

    public final void t(int i2, int i3, h hVar) {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        long jMax = Math.max(140L, ((long) Math.abs(i3 - i2)) * 2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        this.p = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new d(this, 0));
        }
        ValueAnimator valueAnimator2 = this.p;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener(new in.swiggy.android.clusterwidget.b(6, hVar, hVar));
        }
        ValueAnimator valueAnimator3 = this.p;
        if (valueAnimator3 != null) {
            valueAnimator3.setInterpolator(new in.swiggy.android.commons.utils.interpolator.a());
        }
        ValueAnimator valueAnimator4 = this.p;
        if (valueAnimator4 != null) {
            valueAnimator4.setDuration(jMax);
        }
        ValueAnimator valueAnimator5 = this.p;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    public final void v(int i2) {
        int iT = kotlin.jvm.internal.u.t(i2, 0, 800);
        this.f52979f = iT;
        e eVar = this.f52975a;
        if (eVar != null) {
            ((in.swiggy.android.dls.titleBar.delegate.f) eVar).i(iT);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    public final void w(int i2, int i3) {
        boolean z;
        View view = this.f52976c;
        float translationY = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if ((view != null ? view.getTranslationY() : 0.0f) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            z = false;
        } else {
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null ? valueAnimator.isRunning() : false) {
                z = false;
            } else {
                z = true;
            }
        }
        if (i2 != i3) {
            ValueAnimator valueAnimator2 = this.n;
            if ((valueAnimator2 != null && valueAnimator2.isRunning()) || z || i3 <= 0) {
                return;
            }
            ValueAnimator valueAnimator3 = this.o;
            if (valueAnimator3 != null) {
                valueAnimator3.pause();
                valueAnimator3.removeAllUpdateListeners();
                valueAnimator3.cancel();
            }
            ValueAnimator valueAnimator4 = this.n;
            if (valueAnimator4 != null) {
                valueAnimator4.pause();
                valueAnimator4.removeAllUpdateListeners();
                valueAnimator4.cancel();
            }
            View view2 = this.f52976c;
            if (view2 != null) {
                translationY = view2.getTranslationY();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(new float[]{translationY, getTranslationValue()}, 2));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new d(this, 1));
            this.n = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x() {
        int i2;
        float f2 = (100.0f - this.f52978e) / 100.0f;
        int i3 = (int) (f2 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i4 = this.u;
        int i5 = (int) (f2 * i4);
        View view = this.b;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = i5;
            view.setLayoutParams(marginLayoutParams);
        }
        int i6 = this.t;
        if (i6 > 0) {
            View view2 = this.b;
            RecyclerView recyclerView = view2 instanceof RecyclerView ? (RecyclerView) view2 : null;
            if (recyclerView != null && recyclerView.getPaddingStart() != (i2 = (int) (((100.0f - this.f52978e) / 100.0f) * i6))) {
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : -1;
                recyclerView.setPaddingRelative(i2, recyclerView.getPaddingTop(), i2, recyclerView.getPaddingBottom());
                if (iY0 != -1 && linearLayoutManager != null) {
                    linearLayoutManager.t1(iY0, 0);
                }
            }
        }
        float fAbs = ((Math.abs(this.f52978e) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) / 100.0f) * (i4 + 20);
        View view3 = this.f52976c;
        if (view3 != null) {
            view3.setTranslationY(fAbs);
        }
        View view4 = this.f52977d;
        if (view4 != null) {
            view4.setTranslationY(fAbs);
        }
        e eVar = this.f52975a;
        if (eVar != null) {
            int i7 = this.f52978e;
            IMPdpFragment iMPdpFragment = (IMPdpFragment) ((in.swiggy.android.dls.titleBar.delegate.f) eVar).b;
            in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1();
            hVar.S.f(i7 == 0);
            T t = hVar.f52867e.get(hVar.f52872j);
            t.getClass();
            in.swiggy.android.imPdp.viewmodels.u uVar = (in.swiggy.android.imPdp.viewmodels.u) t;
            float f3 = i7;
            boolean z = uVar.f52943l;
            if (!z) {
                float f4 = (100.0f - f3) / 100.0f;
                float f5 = uVar.I3;
                uVar.J3.f(((1.0f - f4) * (1.0f - f5)) + f5);
                uVar.K3.f((int) (f4 * ((Number) uVar.U4.getF87262a()).intValue()));
                int i8 = (int) f3;
                uVar.L3.f(i8 == 0);
                uVar.M3 = i8 == 100;
                if (i8 == 0) {
                    uVar.V4 = false;
                    uVar.f4().f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.g.f54035a));
                } else if (i8 == 100) {
                    uVar.V4 = false;
                    uVar.f4().f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.e.f54033a));
                } else if (!uVar.V4) {
                    uVar.f4().f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.f.f54034a));
                    uVar.V4 = true;
                }
                uVar.H3.f((uVar.c4 > uVar.b4 || uVar.M3 || z) ? false : true);
            }
            hVar.o4();
            IMPdpFragment.A1(iMPdpFragment, i7 == 100);
        }
        if (this.f52978e == 100) {
            this.f52983j = false;
            n(false);
        } else {
            if (!this.f52983j) {
                n(true);
            }
            this.f52983j = true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMPdpChildLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMPdpChildLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ IMPdpChildLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}

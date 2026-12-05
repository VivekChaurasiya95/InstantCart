package in.swiggy.android.widget.instamart.item.component.carousel;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.e1;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.dls.im.componentkit.e;
import in.swiggy.dls.im.componentkit.items.d0;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.f0;
import in.swiggy.dls.im.componentkit.items.g1;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.j;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class ListingMediaPagerView extends FrameLayout {
    public static final in.swiggy.android.mxn_common.helpers.b K = new in.swiggy.android.mxn_common.helpers.b(23);
    public ValueAnimator A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final in.swiggy.android.imOverlay.ui.b F;
    public final int G;
    public final float H;
    public final int I;
    public final int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f73910a;
    public Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f73911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f73912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f73913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f73914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f73917i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f73918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f73919k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f73920l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f73921m;
    public View n;
    public Drawable o;
    public List p;
    public GradientDrawable.Orientation q;
    public float r;
    public int s;
    public boolean t;
    public boolean u;
    public int v;
    public float w;
    public float x;
    public float y;
    public VelocityTracker z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListingMediaPagerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f73912d = EmptyList.f87280a;
        this.v = -1;
        this.F = new in.swiggy.android.imOverlay.ui.b(this, 29);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.G = scaledTouchSlop;
        float f2 = scaledTouchSlop * 0.5f;
        this.H = f2 < 4.0f ? 4.0f : f2;
        this.I = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.J = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        setClipChildren(true);
        setClipToPadding(true);
        setNestedScrollingEnabled(false);
        setClickable(true);
        setImportantForAccessibility(4);
    }

    public final void a(float f2, Function0 function0) {
        f();
        float f3 = this.r;
        if (Math.abs(f3 - f2) < 0.5f) {
            this.r = f2;
            b();
            function0.invoke();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f2);
        valueAnimatorOfFloat.setDuration(180L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new b(this, 0));
        valueAnimatorOfFloat.addListener(new e1(10, this, function0));
        valueAnimatorOfFloat.start();
        this.A = valueAnimatorOfFloat;
    }

    public final void b() {
        float fQ = q();
        c cVar = this.f73920l;
        if (cVar != null) {
            ((View) cVar.b).setTranslationX(this.r);
        }
        c cVar2 = this.f73921m;
        if (cVar2 == null) {
            return;
        }
        ((View) cVar2.b).setTranslationX(((cVar2.f73925a - this.s) * fQ) + this.r);
    }

    public final void c(c cVar) {
        View view = (View) cVar.b;
        if (view.getParent() == this) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        addView(view);
    }

    public final void d(MotionEvent motionEvent) {
        this.v = motionEvent.getPointerId(0);
        this.w = motionEvent.getX(0);
        this.x = motionEvent.getY(0);
        this.y = this.w;
        this.t = true;
        this.u = false;
        this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = this.f73919k;
        VelocityTracker velocityTrackerO = o();
        velocityTrackerO.clear();
        velocityTrackerO.addMovement(motionEvent);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.B = true;
    }

    public final boolean e(float f2, float f3) {
        if (!this.B) {
            return false;
        }
        float f4 = f2 - this.w;
        return Math.abs(f4) > this.H && Math.abs(f4) >= Math.abs(f3 - this.x);
    }

    public final void f() {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        this.A = null;
        setLayerType(0, null);
    }

    public final void g() {
        i();
        f();
        h();
        s();
        c cVar = this.f73920l;
        if (cVar != null) {
            r(cVar);
        }
        this.f73920l = null;
        this.n = null;
        this.f73912d = EmptyList.f87280a;
        this.f73913e = null;
        this.f73914f = null;
        this.f73919k = 0;
        this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = null;
        this.p = null;
        this.q = null;
        setVisibility(8);
    }

    public final Function1<z, Unit> getOnItemVisibilityHandle() {
        return this.f73910a;
    }

    public final Function0<Unit> getOnPageClick() {
        return this.b;
    }

    public final Function1<Integer, Unit> getOnSettledIndexChanged() {
        return this.f73911c;
    }

    public final void h() {
        removeCallbacks(this.F);
        this.C = false;
        c cVar = this.f73920l;
        if (cVar != null) {
            cVar.d();
        }
        c cVar2 = this.f73921m;
        if (cVar2 != null) {
            cVar2.d();
        }
        Function1 function1 = this.f73910a;
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    public final void i() {
        j1 j1Var;
        j1 j1Var2;
        this.D = false;
        c cVar = this.f73920l;
        in.swiggy.dls.im.componentkit.items.e1 e1Var = in.swiggy.dls.im.componentkit.items.e1.f83824a;
        g1 g1Var = g1.f83840a;
        if (cVar != null && (j1Var2 = (j1) cVar.f73930g) != null && Intrinsics.e(j1Var2.f83861i, g1Var)) {
            j1Var2.f83861i = e1Var;
            j1Var2.f83862j = false;
            j1Var2.f83865m = false;
        }
        c cVar2 = this.f73921m;
        if (cVar2 == null || (j1Var = (j1) cVar2.f73930g) == null || !Intrinsics.e(j1Var.f83861i, g1Var)) {
            return;
        }
        j1Var.f83861i = e1Var;
        j1Var.f83862j = false;
        j1Var.f83865m = false;
    }

    public final void j() {
        ViewParent parent;
        if (this.B && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        this.t = false;
        this.u = false;
        this.B = false;
        this.v = -1;
        VelocityTracker velocityTracker = this.z;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.z = null;
    }

    public final void k(int i2) {
        g gVar;
        f0 f0Var;
        h hVar = this.f73913e;
        if (hVar == null || (gVar = this.f73914f) == null || (f0Var = (f0) CollectionsKt.W(i2, this.f73912d)) == null) {
            return;
        }
        c cVar = this.f73920l;
        if (cVar == null) {
            View viewInflate = this.n;
            if (viewInflate != null) {
                this.n = null;
            } else {
                viewInflate = LayoutInflater.from(getContext()).inflate(e.im_ck_product_media_item, (ViewGroup) this, false);
                viewInflate.getClass();
            }
            cVar = new c(viewInflate);
            this.f73920l = cVar;
        }
        c(cVar);
        int iQ = q();
        if (iQ < 1) {
            iQ = 1;
        }
        cVar.a(iQ, t());
        cVar.b(i2, f0Var, hVar, gVar, this.f73915g, this.f73916h, this.f73912d.size() <= 1 ? this.b : null, this.o);
        ((View) cVar.b).setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void l(float f2) {
        int i2;
        g gVar;
        f0 f0Var;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.f73912d.size() <= 1) {
            s();
            return;
        }
        int i3 = this.s;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = i3 + 1;
            int i4 = a0.i(this.f73912d);
            if (i2 > i4) {
                i2 = i4;
            }
        } else {
            i2 = i3 - 1;
            if (i2 < 0) {
                i2 = 0;
            }
        }
        int i5 = i2;
        if (i5 == this.s) {
            s();
            return;
        }
        c cVar = this.f73921m;
        if (cVar == null || cVar.f73925a != i5) {
            s();
            View viewInflate = this.n;
            if (viewInflate != null) {
                this.n = null;
            } else {
                viewInflate = LayoutInflater.from(getContext()).inflate(e.im_ck_product_media_item, (ViewGroup) this, false);
                viewInflate.getClass();
            }
            c cVar2 = new c(viewInflate);
            h hVar = this.f73913e;
            if (hVar != null && (gVar = this.f73914f) != null && (f0Var = (f0) CollectionsKt.W(i5, this.f73912d)) != null) {
                int iQ = q();
                if (iQ < 1) {
                    iQ = 1;
                }
                cVar2.a(iQ, t());
                cVar2.b(i5, f0Var, hVar, gVar, this.f73915g, this.f73916h, this.f73912d.size() <= 1 ? this.b : null, this.o);
            }
            c(cVar2);
            this.f73921m = cVar2;
        }
    }

    public final void m(int i2) {
        this.u = false;
        this.t = false;
        this.v = -1;
        setLayerType(0, null);
        int i3 = a0.i(this.f73912d);
        if (i3 < 0) {
            i3 = 0;
        }
        int iD = r.d(i2, 0, i3);
        if (iD != this.s) {
            c cVar = this.f73921m;
            if (cVar == null || cVar.f73925a != iD) {
                s();
                k(iD);
            } else {
                c cVar2 = this.f73920l;
                this.f73920l = cVar;
                this.f73921m = null;
                if (cVar2 != null) {
                    r(cVar2);
                }
            }
            this.f73919k = iD;
            this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            c cVar3 = this.f73920l;
            if (cVar3 != null) {
                ((View) cVar3.b).setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            Function1 function1 = this.f73911c;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(this.f73919k));
            }
        } else {
            s();
            this.f73919k = this.s;
            this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            c cVar4 = this.f73920l;
            if (cVar4 != null) {
                ((View) cVar4.b).setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        u();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f A[PHI: r9
  0x003f: PHI (r9v13 int) = (r9v10 int), (r9v12 int), (r9v15 int) binds: [B:37:0x006b, B:27:0x0053, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    public final void n(float f2) {
        int i2;
        int iQ = q();
        int i3 = this.s;
        if (iQ > 0) {
            int i4 = i3 - 1;
            if (i4 < 0) {
                i4 = 0;
            }
            i3++;
            int i5 = a0.i(this.f73912d);
            if (i3 > i5) {
                i3 = i5;
            }
            float fAbs = Math.abs(f2);
            int i6 = this.I;
            float f3 = i6;
            if (fAbs <= f3 || Math.abs(this.r) >= iQ / 2.0f) {
                float f4 = this.r;
                if (f4 <= (-iQ) / 2.0f) {
                    i2 = this.s + 1;
                    if (i2 <= i3) {
                        i3 = i2;
                    }
                } else {
                    float f5 = iQ / 2.0f;
                    int i7 = this.s;
                    if (f4 >= f5) {
                        i3 = i7 - 1;
                        if (i3 < i4) {
                            i3 = i4;
                        }
                    } else if (f2 < (-i6)) {
                        i2 = i7 + 1;
                        if (i2 <= i3) {
                            i3 = i2;
                        }
                    } else if (f2 > f3) {
                        i3 = i7 - 1;
                        if (i3 < i4) {
                            i3 = i4;
                        }
                    } else {
                        i3 = i7;
                    }
                }
            } else {
                int i8 = this.s;
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i2 = i8 + 1;
                    if (i2 <= i3) {
                        i3 = i2;
                    }
                } else {
                    i3 = i8 - 1;
                    if (i3 < i4) {
                        i3 = i4;
                    }
                }
            }
        }
        int i9 = this.s;
        if (i3 != i9) {
            l(i3 > i9 ? -1.0f : 1.0f);
        }
        a((this.s - i3) * iQ, new a(this, i3, 0));
    }

    public final VelocityTracker o() {
        VelocityTracker velocityTracker = this.z;
        if (velocityTracker != null) {
            return velocityTracker;
        }
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        this.z = velocityTrackerObtain;
        velocityTrackerObtain.getClass();
        return velocityTrackerObtain;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C) {
            postOnAnimation(this.F);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i();
        f();
        s();
        this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.u = false;
        this.t = false;
        this.v = -1;
        c cVar = this.f73920l;
        if (cVar != null) {
            ((View) cVar.b).setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        VelocityTracker velocityTracker = this.z;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.z = null;
        setLayerType(0, null);
        removeCallbacks(this.F);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        motionEvent.getClass();
        if (this.f73912d.size() > 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    j();
                } else if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        j();
                    } else if (actionMasked == 6) {
                        p(motionEvent);
                    }
                } else {
                    if (!this.t || (iFindPointerIndex = motionEvent.findPointerIndex(this.v)) < 0) {
                        return false;
                    }
                    o().addMovement(motionEvent);
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    w(x, y);
                    if (e(x, y)) {
                        this.u = true;
                        this.y = x;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        this.B = true;
                        h();
                        setLayerType(2, null);
                        return true;
                    }
                }
                return this.u;
            }
            f();
            d(motionEvent);
            b();
        }
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0 || this.f73912d.isEmpty()) {
            return;
        }
        int iQ = q();
        if (iQ < 1) {
            iQ = 1;
        }
        int iT = t();
        c cVar = this.f73920l;
        if (cVar != null) {
            cVar.a(iQ, iT);
        }
        c cVar2 = this.f73921m;
        if (cVar2 != null) {
            cVar2.a(iQ, iT);
        }
        b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int iIntValue;
        Function0 function0;
        motionEvent.getClass();
        int i2 = 1;
        if (this.f73912d.size() <= 1) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            f();
            d(motionEvent);
            b();
            return true;
        }
        int i3 = this.J;
        float f2 = this.H;
        float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.v);
                if (iFindPointerIndex >= 0) {
                    o().addMovement(motionEvent);
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    w(x, y);
                    if (!this.u && e(x, y)) {
                        this.u = true;
                        this.y = x;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        this.B = true;
                        h();
                        setLayerType(2, null);
                    }
                    if (this.u) {
                        float f3 = x - this.y;
                        this.y = x;
                        float f4 = this.r + f3;
                        float fQ = q();
                        if (fQ > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            int i4 = this.s;
                            int i5 = i4 - 1;
                            iIntValue = i5 >= 0 ? i5 : 0;
                            int i6 = i4 + 1;
                            int i7 = a0.i(this.f73912d);
                            if (i6 > i7) {
                                i6 = i7;
                            }
                            int i8 = this.s;
                            fC = r.c(f4, (i8 - i6) * fQ, (i8 - iIntValue) * fQ);
                        }
                        this.r = fC;
                        l(fC);
                        b();
                    }
                }
            } else {
                if (actionMasked == 3) {
                    if (this.u || Math.abs(this.r) > f2) {
                        VelocityTracker velocityTracker = this.z;
                        if (velocityTracker != null) {
                            velocityTracker.computeCurrentVelocity(1000, i3);
                        }
                        if (velocityTracker != null) {
                            fC = velocityTracker.getXVelocity();
                        }
                        n(fC);
                    }
                    j();
                    return true;
                }
                if (actionMasked == 6) {
                    p(motionEvent);
                    return true;
                }
            }
            return true;
        }
        o().addMovement(motionEvent);
        VelocityTracker velocityTracker2 = this.z;
        if (velocityTracker2 != null) {
            velocityTracker2.computeCurrentVelocity(1000, i3);
        }
        float xVelocity = velocityTracker2 != null ? velocityTracker2.getXVelocity() : 0.0f;
        float yVelocity = velocityTracker2 != null ? velocityTracker2.getYVelocity() : 0.0f;
        if (this.u) {
            n(xVelocity);
        } else if (this.t && Math.abs(xVelocity) > this.I && Math.abs(xVelocity) > Math.abs(yVelocity) * 1.25f) {
            int iQ = q();
            if (iQ > 0) {
                int i9 = this.s;
                int i10 = i9 - 1;
                iIntValue = i10 >= 0 ? i10 : 0;
                int i11 = i9 + 1;
                int i12 = a0.i(this.f73912d);
                if (i11 > i12) {
                    i11 = i12;
                }
                int i13 = this.s;
                if (xVelocity < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    int i14 = i13 + 1;
                    if (i14 <= i11) {
                        i11 = i14;
                    }
                } else if (xVelocity > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    int i15 = i13 - 1;
                    if (i15 >= iIntValue) {
                        iIntValue = i15;
                    }
                    i11 = iIntValue;
                } else {
                    i11 = i13;
                }
                if (i11 != i13) {
                    if (i11 > i13) {
                        f2 = -f2;
                    }
                    this.r = f2;
                    if (i11 != i13) {
                        l(i11 > i13 ? -1.0f : 1.0f);
                    }
                    this.u = true;
                    a((this.s - i11) * iQ, new a(this, i11, i2));
                }
            }
        } else if (this.t) {
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.v);
            Integer numValueOf = iFindPointerIndex2 >= 0 ? Integer.valueOf(iFindPointerIndex2) : null;
            iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            float fAbs = Math.abs(motionEvent.getX(iIntValue) - this.w);
            float fAbs2 = Math.abs(motionEvent.getY(iIntValue) - this.x);
            float f5 = this.G;
            if (fAbs <= f5 && fAbs2 <= f5 && (function0 = this.b) != null) {
                function0.invoke();
            }
        }
        j();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        in.swiggy.android.imOverlay.ui.b bVar = this.F;
        removeCallbacks(bVar);
        if (z && this.C) {
            postOnAnimation(bVar);
        }
    }

    public final void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) != this.v) {
            return;
        }
        int i2 = actionIndex == 0 ? 1 : 0;
        if (i2 >= motionEvent.getPointerCount()) {
            this.v = -1;
            return;
        }
        this.v = motionEvent.getPointerId(i2);
        float x = motionEvent.getX(i2);
        this.y = x;
        this.w = x;
        this.x = motionEvent.getY(i2);
    }

    public final int q() {
        int i2 = this.f73917i;
        if (i2 > 0) {
            return i2;
        }
        if (getWidth() > 0) {
            return getWidth();
        }
        if (getMeasuredWidth() > 0) {
            return getMeasuredWidth();
        }
        return 0;
    }

    public final void r(c cVar) {
        cVar.d();
        cVar.f73929f = null;
        cVar.f73925a = -1;
        View view = (View) cVar.b;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setOnClickListener(null);
        view.setClickable(false);
        if (this.n == null) {
            this.n = view;
        }
    }

    public final void s() {
        c cVar = this.f73921m;
        if (cVar != null) {
            r(cVar);
        }
        this.f73921m = null;
    }

    public final void setOnItemVisibilityHandle(Function1<? super z, Unit> function1) {
        this.f73910a = function1;
    }

    public final void setOnPageClick(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setOnSettledIndexChanged(Function1<? super Integer, Unit> function1) {
        this.f73911c = function1;
    }

    public final void setPlaybackPausedForOverlay(boolean z) {
        this.E = z;
        c cVar = this.f73920l;
        if (cVar != null) {
            j1 j1Var = (j1) cVar.f73930g;
            if (z) {
                if (j1Var != null) {
                    j1Var.e();
                }
            } else if (j1Var != null) {
                j1Var.f83864l = false;
                j1Var.h();
            }
        }
    }

    public final int t() {
        int i2 = this.f73918j;
        if (i2 > 0) {
            return i2;
        }
        if (getHeight() > 0) {
            return getHeight();
        }
        if (getMeasuredHeight() > 0) {
            return getMeasuredHeight();
        }
        return 1;
    }

    public final void u() {
        in.swiggy.android.imOverlay.ui.b bVar = this.F;
        removeCallbacks(bVar);
        boolean z = CollectionsKt.W(this.f73919k, this.f73912d) instanceof e0;
        this.C = z;
        if (!z) {
            h();
            return;
        }
        c cVar = this.f73921m;
        if (cVar != null) {
            cVar.d();
        }
        if (isAttachedToWindow() && isShown()) {
            postOnAnimation(bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01a9  */
    public final boolean v(List list, h hVar, g gVar, int i2, int i3, int i4, int i5, List list2, GradientDrawable.Orientation orientation) {
        Drawable colorDrawable;
        list.getClass();
        hVar.getClass();
        gVar.getClass();
        if (!list.isEmpty() && this.f73917i == i2 && this.f73918j == i3 && this.f73915g == i4 && this.f73916h == i5 && this.q == orientation && Intrinsics.e(this.p, list2)) {
            List list3 = this.f73912d;
            if (list3.size() == list.size()) {
                Iterable iterableH = a0.h(list3);
                if (!(iterableH instanceof Collection) || !((Collection) iterableH).isEmpty()) {
                    Iterator it = iterableH.iterator();
                    while (true) {
                        if (((j) it).f87490c) {
                            int iNextInt = ((k0) it).nextInt();
                            f0 f0Var = (f0) list3.get(iNextInt);
                            f0 f0Var2 = (f0) list.get(iNextInt);
                            if ((f0Var instanceof d0) && (f0Var2 instanceof d0)) {
                                d0 d0Var = (d0) f0Var;
                                d0 d0Var2 = (d0) f0Var2;
                                if (!Intrinsics.e(d0Var.f83802a, d0Var2.f83802a) || !Intrinsics.e(d0Var.b, d0Var2.b) || !Intrinsics.e(d0Var.f83803c, d0Var2.f83803c)) {
                                }
                            } else if ((f0Var instanceof e0) && (f0Var2 instanceof e0)) {
                                e0 e0Var = (e0) f0Var;
                                e0 e0Var2 = (e0) f0Var2;
                                if (!Intrinsics.e(e0Var.f83818d, e0Var2.f83818d) || e0Var.f83819e != e0Var2.f83819e || e0Var.f83820f != e0Var2.f83820f) {
                                }
                            }
                        }
                    }
                }
                f();
                s();
                this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                this.u = false;
                this.t = false;
                this.v = -1;
                c cVar = this.f73920l;
                if (cVar != null) {
                    ((View) cVar.b).setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                setLayerType(0, null);
                u();
                return false;
            }
        }
        f();
        h();
        s();
        this.f73913e = hVar;
        this.f73914f = gVar;
        this.f73917i = i2;
        this.f73918j = i3;
        this.f73915g = i4;
        this.f73916h = i5;
        this.f73912d = list;
        List listE0 = list2 != null ? CollectionsKt.E0(list2) : null;
        this.p = listE0;
        this.q = orientation;
        List list4 = listE0;
        if (list4 == null || list4.isEmpty() || orientation == null) {
            colorDrawable = null;
        } else {
            try {
                List list5 = listE0;
                ArrayList arrayList = new ArrayList(b0.q(list5, 10));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(in.swiggy.android.widget.grid.rxcards.view.di.b.Z((String) it2.next(), 0)));
                }
                int[] iArrD0 = CollectionsKt.D0(arrayList);
                Drawable drawable = this.o;
                if (iArrD0.length == 1) {
                    int iW = x.w(iArrD0);
                    ColorDrawable colorDrawable2 = drawable instanceof ColorDrawable ? (ColorDrawable) drawable : null;
                    if (colorDrawable2 != null) {
                        colorDrawable2.setColor(iW);
                        colorDrawable = colorDrawable2;
                    } else {
                        colorDrawable = new ColorDrawable(iW);
                    }
                } else if (iArrD0.length >= 2) {
                    GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
                    Drawable drawableMutate = gradientDrawable != null ? gradientDrawable.mutate() : null;
                    GradientDrawable gradientDrawable2 = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                    if (gradientDrawable2 == null) {
                        gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                    }
                    gradientDrawable2.setColors(iArrD0);
                    gradientDrawable2.setOrientation(orientation);
                    gradientDrawable2.setAlpha(51);
                    colorDrawable = gradientDrawable2;
                } else {
                    colorDrawable = null;
                }
            } catch (Exception unused) {
            }
        }
        this.o = colorDrawable;
        this.f73919k = 0;
        this.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.u = false;
        this.t = false;
        this.v = -1;
        if (!list.isEmpty()) {
            setVisibility(0);
            k(0);
            b();
            u();
            return true;
        }
        c cVar2 = this.f73920l;
        if (cVar2 != null) {
            r(cVar2);
        }
        this.f73920l = null;
        setVisibility(8);
        return true;
    }

    public final void w(float f2, float f3) {
        float fAbs = Math.abs(f2 - this.w);
        float fAbs2 = Math.abs(f3 - this.x);
        float f4 = this.G;
        if (fAbs >= f4 || fAbs2 >= f4) {
            boolean z = this.B;
            if (fAbs2 <= fAbs) {
                if (z) {
                    return;
                }
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.B = true;
                return;
            }
            if (!z || this.u) {
                return;
            }
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            this.B = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListingMediaPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListingMediaPagerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ListingMediaPagerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}

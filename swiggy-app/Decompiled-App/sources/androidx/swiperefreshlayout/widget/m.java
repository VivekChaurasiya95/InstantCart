package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import androidx.compose.foundation.text.t2;
import androidx.core.view.o0;
import androidx.core.view.t;
import androidx.core.view.u;
import androidx.core.view.x0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class m extends ViewGroup implements t {
    public static final int[] J = {R.attr.enabled};
    public g A;
    public h B;
    public h C;
    public boolean D;
    public int E;
    public boolean F;
    public final f G;
    public final j H;
    public final j I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f12055a;
    public l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t2 f12060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f12061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f12062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f12063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12066m;
    public float n;
    public float o;
    public boolean p;
    public int q;
    public final DecelerateInterpolator r;
    public final a s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public final e y;
    public g z;

    public m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12056c = false;
        this.f12058e = -1.0f;
        this.f12062i = new int[2];
        this.f12063j = new int[2];
        this.q = -1;
        this.t = -1;
        this.G = new f(this, 0);
        this.H = new j(this, 0);
        this.I = new j(this, 1);
        this.f12057d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f12065l = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.r = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.E = (int) (displayMetrics.density * 40.0f);
        a aVar = new a(getContext());
        float f2 = aVar.getContext().getResources().getDisplayMetrics().density;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = x0.f10008a;
        o0.k(aVar, f2 * 4.0f);
        shapeDrawable.getPaint().setColor(-328966);
        aVar.setBackground(shapeDrawable);
        this.s = aVar;
        e eVar = new e(getContext());
        this.y = eVar;
        eVar.c(1);
        this.s.setImageDrawable(this.y);
        this.s.setVisibility(8);
        addView(this.s);
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.w = i2;
        this.f12058e = i2;
        this.f12060g = new t2();
        this.f12061h = new u(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.E;
        this.f12066m = i3;
        this.v = i3;
        e(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, J);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setColorViewAlpha(int i2) {
        this.s.getBackground().setAlpha(i2);
        this.y.setAlpha(i2);
    }

    public boolean a() {
        View view = this.f12055a;
        return view instanceof ListView ? in.swiggy.android.listingkit.e.p((ListView) view) : view.canScrollVertically(-1);
    }

    public final void b() {
        if (this.f12055a == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.s)) {
                    this.f12055a = childAt;
                    return;
                }
            }
        }
    }

    public final void c(float f2) {
        if (f2 > this.f12058e) {
            g(true, true);
            return;
        }
        this.f12056c = false;
        e eVar = this.y;
        d dVar = eVar.f12043a;
        dVar.f12031e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar.f12032f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        eVar.invalidateSelf();
        i iVar = new i(this, 0);
        this.u = this.f12066m;
        j jVar = this.I;
        jVar.reset();
        jVar.setDuration(200L);
        jVar.setInterpolator(this.r);
        a aVar = this.s;
        aVar.f12025a = iVar;
        aVar.clearAnimation();
        aVar.startAnimation(jVar);
        d dVar2 = eVar.f12043a;
        if (dVar2.n) {
            dVar2.n = false;
        }
        eVar.invalidateSelf();
    }

    public final void d(float f2) {
        float f3;
        h hVar;
        h hVar2;
        e eVar = this.y;
        d dVar = eVar.f12043a;
        if (!dVar.n) {
            dVar.n = true;
        }
        eVar.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f2 / this.f12058e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f2) - this.f12058e;
        int i2 = this.x;
        if (i2 > 0) {
            f3 = i2;
        } else {
            boolean z = this.F;
            int i3 = this.w;
            if (z) {
                i3 -= this.v;
            }
            f3 = i3;
        }
        double dMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.min(fAbs, f3 * 2.0f) / f3) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i4 = this.v + ((int) ((f3 * fMin) + (f3 * fPow * 2.0f)));
        a aVar = this.s;
        if (aVar.getVisibility() != 0) {
            aVar.setVisibility(0);
        }
        aVar.setScaleX(1.0f);
        aVar.setScaleY(1.0f);
        if (f2 < this.f12058e) {
            if (eVar.f12043a.t > 76 && ((hVar2 = this.B) == null || !hVar2.hasStarted() || hVar2.hasEnded())) {
                h hVar3 = new h(this, eVar.f12043a.t, 76);
                hVar3.setDuration(300L);
                aVar.f12025a = null;
                aVar.clearAnimation();
                aVar.startAnimation(hVar3);
                this.B = hVar3;
            }
        } else if (eVar.f12043a.t < 255 && ((hVar = this.C) == null || !hVar.hasStarted() || hVar.hasEnded())) {
            h hVar4 = new h(this, eVar.f12043a.t, 255);
            hVar4.setDuration(300L);
            aVar.f12025a = null;
            aVar.clearAnimation();
            aVar.startAnimation(hVar4);
            this.C = hVar4;
        }
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        d dVar2 = eVar.f12043a;
        dVar2.f12031e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dVar2.f12032f = fMin2;
        eVar.invalidateSelf();
        float fMin3 = Math.min(1.0f, fMax);
        d dVar3 = eVar.f12043a;
        if (fMin3 != dVar3.p) {
            dVar3.p = fMin3;
        }
        eVar.invalidateSelf();
        eVar.f12043a.f12033g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        eVar.invalidateSelf();
        setTargetOffsetTopAndBottom(i4 - this.f12066m);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.f12061h.a(f2, f3, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return this.f12061h.b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.f12061h.c(i2, iArr, i3, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.f12061h.d(i2, i3, i4, i5, iArr, 0, null);
    }

    public final void e(float f2) {
        int i2 = this.u;
        setTargetOffsetTopAndBottom((i2 + ((int) ((this.v - i2) * f2))) - this.s.getTop());
    }

    public final void f() {
        this.s.clearAnimation();
        this.y.stop();
        this.s.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.v - this.f12066m);
        this.f12066m = this.s.getTop();
    }

    public final void g(boolean z, boolean z2) {
        if (this.f12056c != z) {
            this.D = z2;
            b();
            this.f12056c = z;
            a aVar = this.s;
            f fVar = this.G;
            if (!z) {
                g gVar = new g(this, 1);
                this.A = gVar;
                gVar.setDuration(150L);
                aVar.f12025a = fVar;
                aVar.clearAnimation();
                aVar.startAnimation(this.A);
                return;
            }
            this.u = this.f12066m;
            j jVar = this.H;
            jVar.reset();
            jVar.setDuration(200L);
            jVar.setInterpolator(this.r);
            if (fVar != null) {
                aVar.f12025a = fVar;
            }
            aVar.clearAnimation();
            aVar.startAnimation(jVar);
        }
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.t;
        if (i4 < 0) {
            return i3;
        }
        if (i3 == i2 - 1) {
            return i4;
        }
        return i3 >= i4 ? i3 + 1 : i3;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t2 t2Var = this.f12060g;
        return t2Var.b | t2Var.f5242a;
    }

    public int getProgressCircleDiameter() {
        return this.E;
    }

    public int getProgressViewEndOffset() {
        return this.w;
    }

    public int getProgressViewStartOffset() {
        return this.v;
    }

    public final void h(float f2) {
        float f3 = this.o;
        float f4 = f2 - f3;
        float f5 = this.f12057d;
        if (f4 <= f5 || this.p) {
            return;
        }
        this.n = f3 + f5;
        this.p = true;
        this.y.setAlpha(76);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f12061h.f(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f12061h.f10002d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.f12056c && !this.f12064k) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.p = false;
                    this.q = -1;
                } else if (actionMasked == 2) {
                    int i2 = this.q;
                    if (i2 == -1) {
                        Log.e("m", "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                    if (iFindPointerIndex >= 0) {
                        h(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.p = false;
                    this.q = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.q) {
                        this.q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.p;
            }
            setTargetOffsetTopAndBottom(this.v - this.s.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.q = pointerId;
            this.p = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.o = motionEvent.getY(iFindPointerIndex2);
                return this.p;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f12055a == null) {
            b();
        }
        View view = this.f12055a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.s.getMeasuredWidth();
        int measuredHeight2 = this.s.getMeasuredHeight();
        int i6 = measuredWidth / 2;
        int i7 = measuredWidth2 / 2;
        int i8 = this.f12066m;
        this.s.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f12055a == null) {
            b();
        }
        View view = this.f12055a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.s.measure(View.MeasureSpec.makeMeasureSpec(this.E, 1073741824), View.MeasureSpec.makeMeasureSpec(this.E, 1073741824));
        this.t = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.s) {
                this.t = i4;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return this.f12061h.a(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return this.f12061h.b(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f2 = this.f12059f;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f3 = i3;
                if (f3 > f2) {
                    iArr[1] = i3 - ((int) f2);
                    this.f12059f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    this.f12059f = f2 - f3;
                    iArr[1] = i3;
                }
                d(this.f12059f);
            }
        }
        if (this.F && i3 > 0 && this.f12059f == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && Math.abs(i3 - iArr[1]) > 0) {
            this.s.setVisibility(8);
        }
        int i4 = i2 - iArr[0];
        int i5 = i3 - iArr[1];
        int[] iArr2 = this.f12062i;
        if (dispatchNestedPreScroll(i4, i5, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        dispatchNestedScroll(i2, i3, i4, i5, this.f12063j);
        int i6 = i5 + this.f12063j[1];
        if (i6 >= 0 || a()) {
            return;
        }
        float fAbs = this.f12059f + Math.abs(i6);
        this.f12059f = fAbs;
        d(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        this.f12060g.f5242a = i2;
        startNestedScroll(i2 & 2);
        this.f12059f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12064k = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return (!isEnabled() || this.f12056c || (i2 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f12060g.f5242a = 0;
        this.f12064k = false;
        float f2 = this.f12059f;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            c(f2);
            this.f12059f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.f12056c && !this.f12064k) {
            if (actionMasked == 0) {
                this.q = motionEvent.getPointerId(0);
                this.p = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.q);
                if (iFindPointerIndex < 0) {
                    Log.e("m", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.p) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.n) * 0.5f;
                    this.p = false;
                    c(y);
                }
                this.q = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.q);
                if (iFindPointerIndex2 < 0) {
                    Log.e("m", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                h(y2);
                if (this.p) {
                    float f2 = (y2 - this.n) * 0.5f;
                    if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        d(f2);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.q) {
                            this.q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    Log.e("m", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.q = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        View view = this.f12055a;
        if (view != null) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (!o0.h(view)) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f2) {
        this.s.setScaleX(f2);
        this.s.setScaleY(f2);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        b();
        e eVar = this.y;
        d dVar = eVar.f12043a;
        dVar.f12035i = iArr;
        dVar.a(0);
        dVar.a(0);
        eVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = context.getColor(iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.f12058e = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        f();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        u uVar = this.f12061h;
        if (uVar.f10002d) {
            ViewGroup viewGroup = uVar.f10001c;
            WeakHashMap weakHashMap = x0.f10008a;
            o0.o(viewGroup);
        }
        uVar.f10002d = z;
    }

    public void setOnChildScrollUpCallback(k kVar) {
    }

    public void setOnRefreshListener(l lVar) {
        this.b = lVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(int i2) {
        this.s.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(int i2) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i2));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f12056c == z) {
            g(z, false);
            return;
        }
        this.f12056c = z;
        boolean z2 = this.F;
        int i2 = this.w;
        if (!z2) {
            i2 += this.v;
        }
        setTargetOffsetTopAndBottom(i2 - this.f12066m);
        this.D = false;
        a aVar = this.s;
        aVar.setVisibility(0);
        this.y.setAlpha(255);
        g gVar = new g(this, 0);
        this.z = gVar;
        gVar.setDuration(this.f12065l);
        f fVar = this.G;
        if (fVar != null) {
            aVar.f12025a = fVar;
        }
        aVar.clearAnimation();
        aVar.startAnimation(this.z);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i2 == 0) {
                this.E = (int) (displayMetrics.density * 56.0f);
            } else {
                this.E = (int) (displayMetrics.density * 40.0f);
            }
            this.s.setImageDrawable(null);
            this.y.c(i2);
            this.s.setImageDrawable(this.y);
        }
    }

    public void setSlingshotDistance(int i2) {
        this.x = i2;
    }

    public void setTargetOffsetTopAndBottom(int i2) {
        a aVar = this.s;
        aVar.bringToFront();
        WeakHashMap weakHashMap = x0.f10008a;
        aVar.offsetTopAndBottom(i2);
        this.f12066m = aVar.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i2) {
        return this.f12061h.g(i2, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f12061h.h(0);
    }
}

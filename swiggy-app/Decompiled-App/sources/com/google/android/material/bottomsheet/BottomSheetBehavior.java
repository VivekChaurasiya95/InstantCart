package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.t0;
import androidx.appcompat.widget.s0;
import androidx.compose.foundation.gestures.k0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.m0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w;
import com.google.android.material.internal.m;
import com.google.android.material.j;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.i;
import com.google.android.material.shape.o;
import com.google.common.util.concurrent.h;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class BottomSheetBehavior<V extends View> extends androidx.coordinatorlayout.widget.b {
    public static final int X = k.Widget_Design_BottomSheet_Modal;
    public int A;
    public final float B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public androidx.customview.widget.e G;
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public WeakReference N;
    public WeakReference O;
    public final ArrayList P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public boolean T;
    public HashMap U;
    public int V;
    public final a W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21934a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f21941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f21945m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public int q;
    public int r;
    public o s;
    public boolean t;
    public d u;
    public final ValueAnimator v;
    public final int w;
    public int x;
    public int y;
    public float z;

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        int i2;
        this.f21934a = 0;
        this.b = true;
        this.f21942j = -1;
        this.u = null;
        this.z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList();
        this.V = -1;
        this.W = new a(this);
        this.f21939g = context.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.BottomSheetBehavior_Layout);
        this.f21940h = typedArrayObtainStyledAttributes.hasValue(l.BottomSheetBehavior_Layout_shapeAppearance);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(l.BottomSheetBehavior_Layout_backgroundTint);
        if (zHasValue) {
            v(context, attributeSet, zHasValue, com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.BottomSheetBehavior_Layout_backgroundTint));
        } else {
            v(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.v.addUpdateListener(new w(this, 3));
        this.B = typedArrayObtainStyledAttributes.getDimension(l.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(l.BottomSheetBehavior_Layout_android_maxWidth)) {
            this.f21942j = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.BottomSheetBehavior_Layout_android_maxWidth, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(l.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue == null || (i2 = typedValuePeekValue.data) != -1) {
            I(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        } else {
            I(i2);
        }
        H(typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_hideable, false));
        this.f21944l = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false);
        F(typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        this.D = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_skipCollapsed, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_behavior_draggable, true);
        this.f21934a = typedArrayObtainStyledAttributes.getInt(l.BottomSheetBehavior_Layout_behavior_saveFlags, 0);
        G(typedArrayObtainStyledAttributes.getFloat(l.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(l.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(l.BottomSheetBehavior_Layout_behavior_expandedOffset, 0);
            if (dimensionPixelOffset < 0) {
                com.google.gson.internal.c.t("offset must be greater than or equal to 0");
                throw null;
            }
            this.w = dimensionPixelOffset;
        } else {
            int i3 = typedValuePeekValue2.data;
            if (i3 < 0) {
                com.google.gson.internal.c.t("offset must be greater than or equal to 0");
                throw null;
            }
            this.w = i3;
        }
        this.f21945m = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.n = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.o = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(l.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f21935c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View x(View view) {
        WeakHashMap weakHashMap = x0.f10008a;
        if (o0.h(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewX = x(viewGroup.getChildAt(i2));
            if (viewX != null) {
                return viewX;
            }
        }
        return null;
    }

    public static BottomSheetBehavior y(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof androidx.coordinatorlayout.widget.e)) {
            com.google.gson.internal.c.t("The view is not a child of CoordinatorLayout");
            return null;
        }
        androidx.coordinatorlayout.widget.b bVar = ((androidx.coordinatorlayout.widget.e) layoutParams).f9567a;
        if (bVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bVar;
        }
        com.google.gson.internal.c.t("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public final int A() {
        if (this.f21937e) {
            return -1;
        }
        return this.f21936d;
    }

    public final int B() {
        return this.F;
    }

    public final boolean C() {
        return this.C;
    }

    public final void D(b bVar) {
        LogInstrumentation.w("BottomSheetBehavior", "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        ArrayList arrayList = this.P;
        arrayList.clear();
        if (bVar != null) {
            arrayList.add(bVar);
        }
    }

    public final void E(boolean z) {
        this.E = z;
    }

    public final void F(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.N != null) {
            t();
        }
        M((this.b && this.F == 6) ? 3 : this.F);
        R();
    }

    public final void G(float f2) {
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 >= 1.0f) {
            com.google.gson.internal.c.t("ratio must be a float value between 0 and 1");
            return;
        }
        this.z = f2;
        if (this.N != null) {
            this.y = (int) ((1.0f - f2) * this.M);
        }
    }

    public final void H(boolean z) {
        if (this.C != z) {
            this.C = z;
            if (!z && this.F == 5) {
                L(4);
            }
            R();
        }
    }

    public void I(int i2) {
        J(i2, false);
    }

    public final void J(int i2, boolean z) {
        boolean z2 = this.f21937e;
        if (i2 == -1) {
            if (z2) {
                return;
            } else {
                this.f21937e = true;
            }
        } else {
            if (!z2 && this.f21936d == i2) {
                return;
            }
            this.f21937e = false;
            this.f21936d = Math.max(0, i2);
        }
        U(z);
    }

    public final void K() {
        this.D = true;
    }

    public final void L(int i2) {
        if (i2 == this.F) {
            return;
        }
        if (this.N != null) {
            O(i2);
            return;
        }
        if (i2 == 4 || i2 == 3 || i2 == 6 || (this.C && i2 == 5)) {
            this.F = i2;
        }
    }

    public final void M(int i2) {
        View view;
        if (this.F == i2) {
            return;
        }
        this.F = i2;
        WeakReference weakReference = this.N;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i3 = 0;
        if (i2 == 3) {
            T(true);
        } else if (i2 == 6 || i2 == 5 || i2 == 4) {
            T(false);
        }
        S(i2);
        while (true) {
            ArrayList arrayList = this.P;
            if (i3 >= arrayList.size()) {
                R();
                return;
            } else {
                ((b) arrayList.get(i3)).onStateChanged(view, i2);
                i3++;
            }
        }
    }

    public final void N(View view, int i2) {
        int iZ;
        int i3;
        if (i2 == 4) {
            iZ = this.A;
        } else if (i2 == 6) {
            iZ = this.y;
            if (this.b && iZ <= (i3 = this.x)) {
                i2 = 3;
                iZ = i3;
            }
        } else if (i2 == 3) {
            iZ = z();
        } else {
            if (!this.C || i2 != 5) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Illegal state argument: "));
                return;
            }
            iZ = this.M;
        }
        Q(i2, iZ, view, false);
    }

    public final void O(int i2) {
        View view = (View) this.N.get();
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (view.isAttachedToWindow()) {
                view.post(new s0(this, view, i2));
                return;
            }
        }
        N(view, i2);
    }

    public final boolean P(View view, float f2) {
        if (this.D) {
            return true;
        }
        if (view.getTop() < this.A) {
            return false;
        }
        return Math.abs(((f2 * 0.1f) + ((float) view.getTop())) - ((float) this.A)) / ((float) u()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r4 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        M(2);
        S(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r2.u != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        r2.u = new com.google.android.material.bottomsheet.d(r2, r5, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        r4 = r2.u;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r4.b != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r4.f21953c = r3;
        r3 = androidx.core.view.x0.f10008a;
        r5.postOnAnimation(r4);
        r2.u.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        r4.f21953c = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r0.o(r5.getLeft(), r4) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(int i2, int i3, View view, boolean z) {
        androidx.customview.widget.e eVar = this.G;
        if (eVar != null) {
            if (!z) {
                int left = view.getLeft();
                eVar.r = view;
                eVar.f10091c = -1;
                boolean zH = eVar.h(left, i3, 0, 0);
                if (!zH && eVar.f10090a == 0 && eVar.r != null) {
                    eVar.r = null;
                }
            }
        }
        M(i2);
    }

    public final void R() {
        View view;
        WeakReference weakReference = this.N;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        x0.l(view, 524288);
        x0.i(view, 0);
        x0.l(view, 262144);
        x0.i(view, 0);
        x0.l(view, 1048576);
        x0.i(view, 0);
        int i2 = this.V;
        if (i2 != -1) {
            x0.l(view, i2);
            x0.i(view, 0);
        }
        int i3 = 8;
        int i4 = 6;
        if (!this.b && this.F != 6) {
            this.V = x0.a(view, view.getResources().getString(j.bottomsheet_action_expand_halfway), new k0(this, i4, i3));
        }
        if (this.C) {
            int i5 = 5;
            if (this.F != 5) {
                x0.m(view, androidx.core.view.accessibility.b.f9877m, null, new k0(this, i5, i3));
            }
        }
        int i6 = this.F;
        int i7 = 4;
        int i8 = 3;
        if (i6 == 3) {
            x0.m(view, androidx.core.view.accessibility.b.f9876l, null, new k0(this, this.b ? 4 : 6, i3));
            return;
        }
        if (i6 == 4) {
            x0.m(view, androidx.core.view.accessibility.b.f9875k, null, new k0(this, this.b ? 3 : 6, i3));
        } else {
            if (i6 != 6) {
                return;
            }
            x0.m(view, androidx.core.view.accessibility.b.f9876l, null, new k0(this, i7, i3));
            x0.m(view, androidx.core.view.accessibility.b.f9875k, null, new k0(this, i8, i3));
        }
    }

    public final void S(int i2) {
        ValueAnimator valueAnimator;
        if (i2 == 2) {
            return;
        }
        boolean z = i2 == 3;
        if (this.t != z) {
            this.t = z;
            if (this.f21941i == null || (valueAnimator = this.v) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            }
            float f2 = z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f;
            valueAnimator.setFloatValues(1.0f - f2, f2);
            valueAnimator.start();
        }
    }

    public final void T(boolean z) {
        WeakReference weakReference = this.N;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.U != null) {
                    return;
                } else {
                    this.U = new HashMap(childCount);
                }
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if (childAt != this.N.get() && z) {
                    this.U.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.U = null;
        }
    }

    public final void U(boolean z) {
        View view;
        if (this.N != null) {
            t();
            if (this.F != 4 || (view = (View) this.N.get()) == null) {
                return;
            }
            if (z) {
                O(this.F);
            } else {
                view.requestLayout();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final void c(androidx.coordinatorlayout.widget.e eVar) {
        this.N = null;
        this.G = null;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final void f() {
        this.N = null;
        this.G = null;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        androidx.customview.widget.e eVar;
        if (!view.isShown() || !this.E) {
            this.H = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.S = (int) motionEvent.getY();
            if (this.F != 2) {
                WeakReference weakReference = this.O;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.p(view2, x, this.S)) {
                    this.R = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.T = true;
                }
            }
            this.H = this.R == -1 && !coordinatorLayout.p(view, x, this.S);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.T = false;
            this.R = -1;
            if (this.H) {
                this.H = false;
                return false;
            }
        }
        if (this.H || (eVar = this.G) == null || !eVar.p(motionEvent)) {
            WeakReference weakReference2 = this.O;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.H || this.F == 1 || coordinatorLayout.p(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.G == null || Math.abs(this.S - motionEvent.getY()) <= this.G.b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
        i iVar;
        WeakHashMap weakHashMap = x0.f10008a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i3 = 0;
        if (this.N == null) {
            this.f21938f = coordinatorLayout.getResources().getDimensionPixelSize(com.google.android.material.d.design_bottom_sheet_peek_height_min);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.f21944l || this.f21937e) ? false : true;
            if (this.f21945m || this.n || this.o || z) {
                t0 t0Var = new t0(this, z);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                com.google.android.exoplayer2.audio.d dVar = new com.google.android.exoplayer2.audio.d();
                dVar.f16956a = paddingStart;
                dVar.b = paddingEnd;
                dVar.f16957c = paddingBottom;
                o0.m(view, new in.swiggy.android.widget.compact.item.v2.compose.factory.j(9, t0Var, dVar));
                if (view.isAttachedToWindow()) {
                    m0.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new m(i3));
                }
            }
            this.N = new WeakReference(view);
            if (this.f21940h && (iVar = this.f21941i) != null) {
                view.setBackground(iVar);
            }
            i iVar2 = this.f21941i;
            if (iVar2 != null) {
                float fE = this.B;
                if (fE == -1.0f) {
                    fE = o0.e(view);
                }
                iVar2.k(fE);
                boolean z2 = this.F == 3;
                this.t = z2;
                this.f21941i.m(z2 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
            }
            R();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            int measuredWidth = view.getMeasuredWidth();
            int i4 = this.f21942j;
            if (measuredWidth > i4 && i4 != -1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.f21942j;
                view.post(new h(20, view, layoutParams));
            }
        }
        if (this.G == null) {
            this.G = new androidx.customview.widget.e(coordinatorLayout.getContext(), coordinatorLayout, this.W);
        }
        int top = view.getTop();
        coordinatorLayout.r(view, i2);
        this.L = coordinatorLayout.getWidth();
        this.M = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.K = height;
        int i5 = this.M;
        int i6 = i5 - height;
        int i7 = this.r;
        if (i6 < i7) {
            if (this.p) {
                this.K = i5;
            } else {
                this.K = i5 - i7;
            }
        }
        this.x = Math.max(0, i5 - this.K);
        this.y = (int) ((1.0f - this.z) * this.M);
        t();
        int i8 = this.F;
        if (i8 == 3) {
            view.offsetTopAndBottom(z());
        } else if (i8 == 6) {
            view.offsetTopAndBottom(this.y);
        } else if (this.C && i8 == 5) {
            view.offsetTopAndBottom(this.M);
        } else if (i8 == 4) {
            view.offsetTopAndBottom(this.A);
        } else if (i8 == 1 || i8 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        this.O = new WeakReference(x(view));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, float f2, float f3) {
        WeakReference weakReference = this.O;
        return (weakReference == null || view2 != weakReference.get() || this.F == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 1) {
            return;
        }
        WeakReference weakReference = this.O;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i5 = top - i3;
        if (i3 > 0) {
            if (i5 < z()) {
                int iZ = top - z();
                iArr[1] = iZ;
                int i6 = -iZ;
                WeakHashMap weakHashMap = x0.f10008a;
                view.offsetTopAndBottom(i6);
                M(3);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i3;
                WeakHashMap weakHashMap2 = x0.f10008a;
                view.offsetTopAndBottom(-i3);
                M(1);
            }
        } else if (i3 < 0 && !view2.canScrollVertically(-1)) {
            int i7 = this.A;
            if (i5 > i7 && !this.C) {
                int i8 = top - i7;
                iArr[1] = i8;
                int i9 = -i8;
                WeakHashMap weakHashMap3 = x0.f10008a;
                view.offsetTopAndBottom(i9);
                M(4);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i3;
                WeakHashMap weakHashMap4 = x0.f10008a;
                view.offsetTopAndBottom(-i3);
                M(1);
            }
        }
        w(view.getTop());
        this.I = i3;
        this.J = true;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final void n(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i2 = this.f21934a;
        if (i2 != 0) {
            if (i2 == -1 || (i2 & 1) == 1) {
                this.f21936d = savedState.f21947d;
            }
            if (i2 == -1 || (i2 & 2) == 2) {
                this.b = savedState.f21948e;
            }
            if (i2 == -1 || (i2 & 4) == 4) {
                this.C = savedState.f21949f;
            }
            if (i2 == -1 || (i2 & 8) == 8) {
                this.D = savedState.f21950g;
            }
        }
        int i3 = savedState.f21946c;
        if (i3 == 1 || i3 == 2) {
            this.F = 4;
        } else {
            this.F = i3;
        }
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final Parcelable o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // androidx.coordinatorlayout.widget.b
    public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
        this.I = 0;
        this.J = false;
        return (i2 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2  */
    @Override // androidx.coordinatorlayout.widget.b
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i2) {
        int top;
        int iZ;
        int top2;
        int i3;
        float yVelocity;
        int i4 = 3;
        if (view.getTop() == z()) {
            M(3);
            return;
        }
        WeakReference weakReference = this.O;
        if (weakReference != null && view2 == weakReference.get() && this.J) {
            if (this.I > 0) {
                if (this.b) {
                    iZ = this.x;
                } else {
                    int top3 = view.getTop();
                    int i5 = this.y;
                    if (top3 > i5) {
                        i4 = 6;
                        iZ = i5;
                    } else {
                        iZ = z();
                    }
                }
            } else if (this.C) {
                VelocityTracker velocityTracker = this.Q;
                if (velocityTracker == null) {
                    yVelocity = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f21935c);
                    yVelocity = this.Q.getYVelocity(this.R);
                }
                if (P(view, yVelocity)) {
                    iZ = this.M;
                    i4 = 5;
                } else if (this.I == 0) {
                    top2 = view.getTop();
                    if (this.b) {
                        i3 = this.y;
                        if (top2 < i3) {
                            if (top2 < Math.abs(top2 - this.A)) {
                                iZ = z();
                            } else {
                                iZ = this.y;
                            }
                        } else if (Math.abs(top2 - i3) < Math.abs(top2 - this.A)) {
                            iZ = this.y;
                        } else {
                            iZ = this.A;
                            i4 = 4;
                        }
                        i4 = 6;
                    } else if (Math.abs(top2 - this.x) < Math.abs(top2 - this.A)) {
                        iZ = this.x;
                    } else {
                        iZ = this.A;
                        i4 = 4;
                    }
                } else {
                    if (this.b) {
                        iZ = this.A;
                    } else {
                        top = view.getTop();
                        if (Math.abs(top - this.y) < Math.abs(top - this.A)) {
                            iZ = this.y;
                            i4 = 6;
                        } else {
                            iZ = this.A;
                        }
                    }
                    i4 = 4;
                }
            } else if (this.I == 0) {
                top2 = view.getTop();
                if (this.b) {
                    i3 = this.y;
                    if (top2 < i3) {
                        if (top2 < Math.abs(top2 - this.A)) {
                            iZ = z();
                        } else {
                            iZ = this.y;
                        }
                    } else if (Math.abs(top2 - i3) < Math.abs(top2 - this.A)) {
                        iZ = this.y;
                    } else {
                        iZ = this.A;
                        i4 = 4;
                    }
                    i4 = 6;
                } else if (Math.abs(top2 - this.x) < Math.abs(top2 - this.A)) {
                    iZ = this.x;
                } else {
                    iZ = this.A;
                    i4 = 4;
                }
            } else {
                if (this.b) {
                    iZ = this.A;
                } else {
                    top = view.getTop();
                    if (Math.abs(top - this.y) < Math.abs(top - this.A)) {
                        iZ = this.y;
                        i4 = 6;
                    } else {
                        iZ = this.A;
                    }
                }
                i4 = 4;
            }
            Q(i4, iZ, view, false);
            this.J = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.b
    public boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.F == 1 && actionMasked == 0) {
            return true;
        }
        androidx.customview.widget.e eVar = this.G;
        if (eVar != null) {
            eVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (this.G != null && actionMasked == 2 && !this.H) {
            float fAbs = Math.abs(this.S - motionEvent.getY());
            androidx.customview.widget.e eVar2 = this.G;
            if (fAbs > eVar2.b) {
                eVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.H;
    }

    public final void s(b bVar) {
        ArrayList arrayList = this.P;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    public final void t() {
        int iU = u();
        boolean z = this.b;
        int i2 = this.M;
        if (z) {
            this.A = Math.max(i2 - iU, this.x);
        } else {
            this.A = i2 - iU;
        }
    }

    public final int u() {
        int iMin;
        int i2;
        int i3;
        if (this.f21937e) {
            iMin = Math.min(Math.max(this.f21938f, this.M - ((this.L * 9) / 16)), this.K);
            i2 = this.q;
        } else {
            if (!this.f21944l && !this.f21945m && (i3 = this.f21943k) > 0) {
                return Math.max(this.f21936d, i3 + this.f21939g);
            }
            iMin = this.f21936d;
            i2 = this.q;
        }
        return iMin + i2;
    }

    public final void v(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.f21940h) {
            this.s = o.b(context, attributeSet, com.google.android.material.b.bottomSheetStyle, X).a();
            i iVar = new i(this.s);
            this.f21941i = iVar;
            iVar.i(context);
            if (z && colorStateList != null) {
                this.f21941i.l(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.f21941i.setTint(typedValue.data);
        }
    }

    public final void w(int i2) {
        float f2;
        float fZ;
        View view = (View) this.N.get();
        if (view != null) {
            ArrayList arrayList = this.P;
            if (arrayList.isEmpty()) {
                return;
            }
            int i3 = this.A;
            if (i2 > i3 || i3 == z()) {
                int i4 = this.A;
                f2 = i4 - i2;
                fZ = this.M - i4;
            } else {
                int i5 = this.A;
                f2 = i5 - i2;
                fZ = i5 - z();
            }
            float f3 = f2 / fZ;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((b) arrayList.get(i6)).onSlide(view, f3);
            }
        }
    }

    public final int z() {
        if (this.b) {
            return this.x;
        }
        return Math.max(this.w, this.p ? 0 : this.r);
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21946c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21947d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21948e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21949f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f21950g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21946c = parcel.readInt();
            this.f21947d = parcel.readInt();
            this.f21948e = parcel.readInt() == 1;
            this.f21949f = parcel.readInt() == 1;
            this.f21950g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f21946c);
            parcel.writeInt(this.f21947d);
            parcel.writeInt(this.f21948e ? 1 : 0);
            parcel.writeInt(this.f21949f ? 1 : 0);
            parcel.writeInt(this.f21950g ? 1 : 0);
        }

        public SavedState(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f21946c = bottomSheetBehavior.F;
            this.f21947d = bottomSheetBehavior.f21936d;
            this.f21948e = bottomSheetBehavior.b;
            this.f21949f = bottomSheetBehavior.C;
            this.f21950g = bottomSheetBehavior.D;
        }
    }

    public BottomSheetBehavior() {
        this.f21934a = 0;
        this.b = true;
        this.f21942j = -1;
        this.u = null;
        this.z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList();
        this.V = -1;
        this.W = new a(this);
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4, int[] iArr) {
    }
}

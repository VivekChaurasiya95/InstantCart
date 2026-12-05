package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.collection.p0;
import androidx.compose.foundation.text.t2;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.o1;
import androidx.compose.ui.node.p1;
import androidx.compose.ui.node.q1;
import androidx.compose.ui.node.t;
import androidx.compose.ui.platform.c3;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.q;
import androidx.compose.ui.s;
import androidx.compose.ui.semantics.r;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.w;
import androidx.core.view.x;
import androidx.core.view.x0;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ViewGroup implements w, androidx.compose.runtime.k, p1, x {
    public static final Function1 A = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.input.nestedscroll.b f8776a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f8777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f8778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f8780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function0 f8781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f8782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f8783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.unit.d f8784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function1 f8785k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LifecycleOwner f8786l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.savedstate.h f8787m;
    public final int[] n;
    public long o;
    public k2 p;
    public Function1 q;
    public final Function0 r;
    public final Function0 s;
    public Function1 t;
    public final int[] u;
    public int v;
    public int w;
    public final t2 x;
    public boolean y;
    public final f0 z;

    public c(Context context, androidx.compose.runtime.q qVar, int i2, androidx.compose.ui.input.nestedscroll.b bVar, View view, o1 o1Var) {
        super(context);
        this.f8776a = bVar;
        this.b = view;
        this.f8777c = o1Var;
        if (qVar != null) {
            p0 p0Var = c3.f8011a;
            setTag(s.androidx_compose_ui_view_composition_context, qVar);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        x0.q(this, new a(0, this));
        o0.m(this, this);
        this.f8778d = AndroidViewHolder$update$1.b;
        this.f8780f = AndroidViewHolder$reset$1.b;
        this.f8781g = AndroidViewHolder$release$1.b;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        this.f8782h = nVar;
        this.f8784j = com.bumptech.glide.d.a();
        this.n = new int[2];
        this.o = 0L;
        this.r = new AndroidViewHolder$runUpdate$1(this);
        this.s = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runInvalidate$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.b.getLayoutNode().C();
                return Unit.f87273a;
            }
        };
        this.u = new int[2];
        this.v = Integer.MIN_VALUE;
        this.w = Integer.MIN_VALUE;
        this.x = new t2();
        final f0 f0Var = new f0(3);
        f0Var.p = this;
        final q qVarThen = j1.b(androidx.compose.ui.draw.h.a(y.h(r.b(androidx.compose.ui.input.nestedscroll.d.a(nVar, e.f8788a, bVar), true, AndroidViewHolder$layoutNode$1$coreModifier$1.b), this), new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.graphics.y yVarK = ((androidx.compose.ui.graphics.drawscope.d) obj).x0().k();
                c cVar = this.b;
                if (cVar.getView().getVisibility() != 8) {
                    cVar.y = true;
                    o1 o1Var2 = f0Var.o;
                    u uVar = o1Var2 instanceof u ? (u) o1Var2 : null;
                    if (uVar != null) {
                        Canvas canvasA = androidx.compose.ui.graphics.d.a(yVarK);
                        uVar.getAndroidViewsHandler$ui().getClass();
                        this.draw(canvasA);
                    }
                    cVar.y = false;
                }
                return Unit.f87273a;
            }
        }), new Function1<c0, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WindowInsets windowInsetsG;
                f0 f0Var2 = f0Var;
                c cVar = this.b;
                e.a(cVar, f0Var2);
                ((u) cVar.f8777c).H = true;
                int[] iArr = cVar.n;
                int i3 = iArr[0];
                int i4 = iArr[1];
                cVar.getView().getLocationOnScreen(iArr);
                long j2 = cVar.o;
                long jG = ((c0) obj).g();
                cVar.o = jG;
                k2 k2Var = cVar.p;
                if (k2Var != null && ((i3 != iArr[0] || i4 != iArr[1] || !androidx.compose.ui.unit.m.b(j2, jG)) && (windowInsetsG = cVar.m(k2Var).g()) != null)) {
                    cVar.getView().dispatchApplyWindowInsets(windowInsetsG);
                }
                return Unit.f87273a;
            }
        }).then(new h(new AndroidViewHolder$layoutNode$1$coreModifier$4(this)));
        f0Var.g0(this.f8782h.then(qVarThen));
        this.f8783i = new Function1<q, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                f0Var.g0(((q) obj).then(qVarThen));
                return Unit.f87273a;
            }
        };
        f0Var.c0(this.f8784j);
        this.f8785k = new Function1<androidx.compose.ui.unit.d, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                f0Var.c0((androidx.compose.ui.unit.d) obj);
                return Unit.f87273a;
            }
        };
        f0Var.N = new Function1<o1, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                o1 o1Var2 = (o1) obj;
                u uVar = o1Var2 instanceof u ? (u) o1Var2 : null;
                c cVar = this.b;
                if (uVar != null) {
                    HashMap<c, f0> holderToLayoutNode = uVar.getAndroidViewsHandler$ui().getHolderToLayoutNode();
                    f0 f0Var2 = f0Var;
                    holderToLayoutNode.put(cVar, f0Var2);
                    uVar.getAndroidViewsHandler$ui().addView(cVar);
                    uVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(f0Var2, cVar);
                    cVar.setImportantForAccessibility(1);
                    x0.o(cVar, new androidx.compose.ui.platform.q(uVar, f0Var2, uVar));
                }
                if (cVar.getView().getParent() != cVar) {
                    cVar.addView(cVar.getView());
                }
                return Unit.f87273a;
            }
        };
        f0Var.O = new Function1<o1, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                o1 o1Var2 = (o1) obj;
                u uVar = o1Var2 instanceof u ? (u) o1Var2 : null;
                c cVar = this.b;
                if (uVar != null) {
                    uVar.getAndroidViewsHandler$ui().removeViewInLayout(cVar);
                    kotlin.jvm.internal.u.k(uVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(uVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(cVar));
                    cVar.setImportantForAccessibility(0);
                }
                cVar.removeAllViewsInLayout();
                return Unit.f87273a;
            }
        };
        f0Var.f0(new b(this, f0Var));
        this.z = f0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q1 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            androidx.compose.ui.internal.a.c("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f8777c.getSnapshotObserver();
    }

    public static final int i(c cVar, int i2, int i3, int i4) {
        if (i4 >= 0 || i2 == i3) {
            return View.MeasureSpec.makeMeasureSpec(kotlin.ranges.r.d(i4, i2, i3), 1073741824);
        }
        if (i4 != -2 || i3 == Integer.MAX_VALUE) {
            return (i4 != -1 || i3 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public static androidx.core.graphics.c l(androidx.core.graphics.c cVar, int i2, int i3, int i4, int i5) {
        int i6 = cVar.f9751a - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = cVar.b - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = cVar.f9752c - i4;
        if (i8 < 0) {
            i8 = 0;
        }
        int i9 = cVar.f9753d - i5;
        return androidx.core.graphics.c.c(i6, i7, i8, i9 >= 0 ? i9 : 0);
    }

    @Override // androidx.compose.runtime.k
    public final void a() {
        this.f8780f.invoke();
        removeAllViewsInLayout();
    }

    @Override // androidx.compose.runtime.k
    public final void b() {
        View view = this.b;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f8780f.invoke();
        }
    }

    @Override // androidx.compose.ui.node.p1
    public final boolean b0() {
        return isAttachedToWindow();
    }

    @Override // androidx.core.view.v
    public final void c(View view, View view2, int i2, int i3) {
        t2 t2Var = this.x;
        if (i3 == 1) {
            t2Var.b = i2;
        } else {
            t2Var.f5242a = i2;
        }
    }

    @Override // androidx.core.view.v
    public final void d(View view, int i2) {
        t2 t2Var = this.x;
        if (i2 == 1) {
            t2Var.b = 0;
        } else {
            t2Var.f5242a = 0;
        }
    }

    @Override // androidx.core.view.v
    public final void e(View view, int i2, int i3, int[] iArr, int i4) {
        if (this.b.isNestedScrollingEnabled()) {
            float fB = e.b(i2);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(e.b(i3))) & 4294967295L) | (((long) Float.floatToRawIntBits(fB)) << 32);
            int iD = e.d(i4);
            androidx.compose.ui.input.nestedscroll.e eVar = this.f8776a.f7489a;
            androidx.compose.ui.input.nestedscroll.e eVarB1 = eVar != null ? eVar.b1() : null;
            long jC = eVarB1 != null ? eVarB1.C(iD, jFloatToRawIntBits) : 0L;
            iArr[0] = com.google.common.util.concurrent.c.l(Float.intBitsToFloat((int) (jC >> 32)));
            iArr[1] = com.google.common.util.concurrent.c.l(Float.intBitsToFloat((int) (jC & 4294967295L)));
        }
    }

    @Override // androidx.core.view.w
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.b.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(e.b(i2))) << 32) | (((long) Float.floatToRawIntBits(e.b(i3))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(e.b(i4))) << 32) | (((long) Float.floatToRawIntBits(e.b(i5))) & 4294967295L);
            int iD = e.d(i6);
            androidx.compose.ui.input.nestedscroll.e eVar = this.f8776a.f7489a;
            androidx.compose.ui.input.nestedscroll.e eVarB1 = eVar != null ? eVar.b1() : null;
            long jR = eVarB1 != null ? eVarB1.R(iD, jFloatToRawIntBits, jFloatToRawIntBits2) : 0L;
            iArr[0] = com.google.common.util.concurrent.c.l(Float.intBitsToFloat((int) (jR >> 32)));
            iArr[1] = com.google.common.util.concurrent.c.l(Float.intBitsToFloat((int) (jR & 4294967295L)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.u;
        getLocationInWindow(iArr);
        int i2 = iArr[0];
        region.op(i2, iArr[1], getWidth() + i2, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @NotNull
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    @NotNull
    public final androidx.compose.ui.unit.d getDensity() {
        return this.f8784j;
    }

    public final View getInteropView() {
        return this.b;
    }

    @NotNull
    public final f0 getLayoutNode() {
        return this.z;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.f8786l;
    }

    @NotNull
    public final q getModifier() {
        return this.f8782h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t2 t2Var = this.x;
        return t2Var.b | t2Var.f5242a;
    }

    public final Function1<androidx.compose.ui.unit.d, Unit> getOnDensityChanged$ui() {
        return this.f8785k;
    }

    public final Function1<q, Unit> getOnModifierChanged$ui() {
        return this.f8783i;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.t;
    }

    @NotNull
    public final Function0<Unit> getRelease() {
        return this.f8781g;
    }

    @NotNull
    public final Function0<Unit> getReset() {
        return this.f8780f;
    }

    public final androidx.savedstate.h getSavedStateRegistryOwner() {
        return this.f8787m;
    }

    @NotNull
    public final Function0<Unit> getUpdate() {
        return this.f8778d;
    }

    @NotNull
    public final View getView() {
        return this.b;
    }

    @Override // androidx.core.view.x
    public final k2 h(View view, k2 k2Var) {
        this.p = new k2(k2Var);
        return m(k2Var);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.y) {
            this.z.C();
            return null;
        }
        this.b.postOnAnimation(new androidx.compose.foundation.text.contextmenu.internal.c(1, this.s));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.b.isNestedScrollingEnabled();
    }

    @Override // androidx.core.view.v
    public final void j(View view, int i2, int i3, int i4, int i5, int i6) {
        if (this.b.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(e.b(i2))) << 32) | (((long) Float.floatToRawIntBits(e.b(i3))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(e.b(i4))) << 32) | (((long) Float.floatToRawIntBits(e.b(i5))) & 4294967295L);
            int iD = e.d(i6);
            androidx.compose.ui.input.nestedscroll.e eVar = this.f8776a.f7489a;
            androidx.compose.ui.input.nestedscroll.e eVarB1 = eVar != null ? eVar.b1() : null;
            if (eVarB1 != null) {
                eVarB1.R(iD, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
        }
    }

    @Override // androidx.core.view.v
    public final boolean k(View view, View view2, int i2, int i3) {
        return ((i2 & 2) == 0 && (i2 & 1) == 0) ? false : true;
    }

    public final k2 m(k2 k2Var) {
        h2 h2Var = k2Var.f9964a;
        androidx.core.graphics.c cVarG = h2Var.g(-1);
        androidx.core.graphics.c cVar = androidx.core.graphics.c.f9750e;
        if (!cVarG.equals(cVar) || !h2Var.h(-9).equals(cVar) || h2Var.f() != null) {
            t tVar = (t) this.z.G.f7780d;
            if (tVar.X.n) {
                long jT = com.facebook.appevents.c.T(tVar.e0(0L));
                int i2 = (int) (jT >> 32);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = (int) (jT & 4294967295L);
                if (i3 < 0) {
                    i3 = 0;
                }
                long jG = com.facebook.internal.x.O(tVar).g();
                int i4 = (int) (jG >> 32);
                int i5 = (int) (jG & 4294967295L);
                long j2 = tVar.f7712c;
                long jT2 = com.facebook.appevents.c.T(tVar.e0((((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L)));
                int i6 = i4 - ((int) (jT2 >> 32));
                if (i6 < 0) {
                    i6 = 0;
                }
                int i7 = i5 - ((int) (4294967295L & jT2));
                int i8 = i7 >= 0 ? i7 : 0;
                if (i2 != 0 || i3 != 0 || i6 != 0 || i8 != 0) {
                    return k2Var.f9964a.n(i2, i3, i6, i8);
                }
            }
        }
        return k2Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((AndroidViewHolder$runUpdate$1) this.r).invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.y) {
            this.z.C();
        } else {
            this.b.postOnAnimation(new androidx.compose.foundation.text.contextmenu.internal.c(1, this.s));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().f7864a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.b.layout(0, 0, i4 - i2, i5 - i3);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        View view = this.b;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i2, i3);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.v = i2;
        this.w = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        if (!this.b.isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.n.w(this.f8776a.c(), null, null, new AndroidViewHolder$onNestedFling$1(z, this, com.facebook.appevents.codeless.i.k(e.c(f2), e.c(f3)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        if (!this.b.isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.n.w(this.f8776a.c(), null, null, new AndroidViewHolder$onNestedPreFling$1(this, com.facebook.appevents.codeless.i.k(e.c(f2), e.c(f3)), null), 3);
        return false;
    }

    @Override // androidx.compose.runtime.k
    public final void onRelease() {
        this.f8781g.invoke();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Function1 function1 = this.q;
        if (function1 == null) {
            return true;
        }
        function1.invoke(rect != null ? new androidx.compose.ui.geometry.c(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Function1 function1 = this.t;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(@NotNull androidx.compose.ui.unit.d dVar) {
        if (dVar != this.f8784j) {
            this.f8784j = dVar;
            Function1 function1 = this.f8785k;
            if (function1 != null) {
                function1.invoke(dVar);
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != this.f8786l) {
            this.f8786l = lifecycleOwner;
            ViewTreeLifecycleOwner.set(this, lifecycleOwner);
        }
    }

    public final void setModifier(@NotNull q qVar) {
        if (qVar != this.f8782h) {
            this.f8782h = qVar;
            Function1 function1 = this.f8783i;
            if (function1 != null) {
                function1.invoke(qVar);
            }
        }
    }

    public final void setOnDensityChanged$ui(Function1<? super androidx.compose.ui.unit.d, Unit> function1) {
        this.f8785k = function1;
    }

    public final void setOnModifierChanged$ui(Function1<? super q, Unit> function1) {
        this.f8783i = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(Function1<? super Boolean, Unit> function1) {
        this.t = function1;
    }

    public final void setRelease(@NotNull Function0<Unit> function0) {
        this.f8781g = function0;
    }

    public final void setReset(@NotNull Function0<Unit> function0) {
        this.f8780f = function0;
    }

    public final void setSavedStateRegistryOwner(androidx.savedstate.h hVar) {
        if (hVar != this.f8787m) {
            this.f8787m = hVar;
            setTag(androidx.savedstate.a.view_tree_saved_state_registry_owner, hVar);
        }
    }

    public final void setUpdate(@NotNull Function0<Unit> function0) {
        this.f8778d = function0;
        this.f8779e = true;
        ((AndroidViewHolder$runUpdate$1) this.r).invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}

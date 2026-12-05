package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Recomposer$State;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f7985a;
    public IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d3 f7986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.runtime.q f7987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g1 f7988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f7989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7992i;

    public a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        final l2 l2Var = new l2(this, 0);
        addOnAttachStateChangeListener(l2Var);
        final k2 k2Var = new k2(this);
        androidx.customview.poolingcontainer.a.b(this).f10072a.add(k2Var);
        this.f7989f = new Function0<Unit>() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                l2 l2Var2 = l2Var;
                a aVar = this.b;
                aVar.removeOnAttachStateChangeListener(l2Var2);
                androidx.customview.poolingcontainer.a.b(aVar).f10072a.remove(k2Var);
                return Unit.f87273a;
            }
        };
    }

    public static /* synthetic */ void getComposeViewContext$ui$annotations() {
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(androidx.compose.runtime.q qVar) {
        if (this.f7987d != qVar) {
            this.f7987d = qVar;
            if (qVar != null) {
                this.f7985a = null;
            }
            d3 d3Var = this.f7986c;
            if (d3Var != null) {
                d3Var.dispose();
                this.f7986c = null;
                if (isAttachedToWindow()) {
                    f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.b != iBinder) {
            this.b = iBinder;
            this.f7985a = null;
        }
    }

    public abstract void a(androidx.compose.runtime.m mVar, int i2);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i2, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.f7988e == null) {
                u uVar = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof u) {
                        uVar = (u) childAt;
                    }
                }
                if (uVar != null) {
                    uVar.setComposeViewContext(l(h1.b(this), uVar.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                f();
            }
        }
    }

    public final void c() {
        if (this.f7991h) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void d() {
        g1 g1Var;
        View view;
        if (this.f7987d == null && !isAttachedToWindow() && ((g1Var = this.f7988e) == null || (view = g1Var.f8041a) == null || !view.isAttachedToWindow())) {
            defpackage.e.f("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        } else {
            f();
        }
    }

    public final void e() {
        View childAt = getChildAt(0);
        u uVar = childAt instanceof u ? (u) childAt : null;
        if (uVar != null && uVar.q2) {
            uVar.getComposeViewContext().b();
            uVar.q2 = false;
        }
        d3 d3Var = this.f7986c;
        if (d3Var != null) {
            d3Var.dispose();
        }
        this.f7986c = null;
        requestLayout();
    }

    public final void f() {
        if (this.f7986c == null) {
            try {
                this.f7991h = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    g1 g1VarJ = this.f7988e;
                    if (g1VarJ == null) {
                        g1VarJ = j();
                    }
                    this.f7986c = g3.a(this, g1VarJ, new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Number) obj2).intValue();
                            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                            if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                this.b.a(i0Var, 0);
                            } else {
                                i0Var.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, true, 1003123809));
                    Trace.endSection();
                    this.f7991h = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f7991h = false;
                throw th2;
            }
        }
    }

    public void g(boolean z, int i2, int i3, int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i4 - i2) - getPaddingRight(), (i5 - i3) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m8getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(androidx.compose.ui.s.auto_clear_focus_behavior_tag);
        x0 x0Var = tag instanceof x0 ? (x0) tag : null;
        if (x0Var != null) {
            return x0Var.b();
        }
        return 1;
    }

    public final g1 getComposeViewContext$ui() {
        return this.f7988e;
    }

    public final boolean getHasComposition() {
        return this.f7986c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f7990g;
    }

    public void i(int i2, int i3) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i2, i3);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i2)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i3)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f7992i || super.isTransitionGroup();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final g1 j() {
        g1 composeViewContext;
        ViewModelStoreOwner viewModelStoreOwner;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            u uVar = childAt instanceof u ? (u) childAt : null;
            if (uVar != null) {
                composeViewContext = uVar.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        }
        View viewB = h1.b(this);
        g1 g1VarC = h1.c(viewB);
        if (g1VarC != null) {
            return l(viewB, g1VarC);
        }
        androidx.compose.runtime.q qVarK = k();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(viewB);
        if (lifecycleOwner == null) {
            lifecycleOwner = composeViewContext != null ? composeViewContext.f8042c : null;
            if (lifecycleOwner == null) {
                defpackage.e.f("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        androidx.savedstate.h hVarX = com.google.android.gms.dynamite.f.X(viewB);
        if (hVarX == null) {
            hVarX = composeViewContext != null ? composeViewContext.f8043d : null;
            if (hVarX == null) {
                defpackage.e.f("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        androidx.savedstate.h hVar = hVarX;
        ViewModelStoreOwner viewModelStoreOwner2 = ViewTreeViewModelStoreOwner.get(viewB);
        if (viewModelStoreOwner2 == null) {
            viewModelStoreOwner = composeViewContext != null ? composeViewContext.f8044e : null;
        } else {
            viewModelStoreOwner = viewModelStoreOwner2;
        }
        g1 g1Var = new g1(h1.c(h1.b(viewB)), viewB, qVarK, lifecycleOwner2, hVar, viewModelStoreOwner);
        viewB.setTag(androidx.compose.ui.s.androidx_compose_ui_view_compose_view_context, new WeakReference(g1Var));
        return g1Var;
    }

    public final androidx.compose.runtime.q k() {
        androidx.compose.runtime.d2 d2Var;
        CoroutineContext coroutineContext;
        androidx.compose.runtime.p1 p1Var;
        int i2;
        androidx.compose.runtime.q qVarA = this.f7987d;
        if (qVarA == null) {
            qVarA = c3.a(this);
            if (qVarA == null) {
                Object parent = getParent();
                while (qVarA == null && (parent instanceof View)) {
                    View view = (View) parent;
                    qVarA = c3.a(view);
                    parent = com.google.android.play.core.appupdate.b.i0(view);
                }
            }
            if (qVarA != null) {
                androidx.compose.runtime.q qVar = (!(qVarA instanceof androidx.compose.runtime.d2) || ((Recomposer$State) ((androidx.compose.runtime.d2) qVarA).u.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0) ? qVarA : null;
                if (qVar != null) {
                    this.f7985a = new WeakReference(qVar);
                }
            } else {
                qVarA = null;
            }
            if (qVarA == null) {
                WeakReference weakReference = this.f7985a;
                if (weakReference == null || (qVarA = (androidx.compose.runtime.q) weakReference.get()) == null || ((qVarA instanceof androidx.compose.runtime.d2) && ((Recomposer$State) ((androidx.compose.runtime.d2) qVarA).u.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0)) {
                    qVarA = null;
                }
                if (qVarA == null) {
                    if (!isAttachedToWindow()) {
                        androidx.compose.ui.internal.a.c("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object objI0 = com.google.android.play.core.appupdate.b.i0(this);
                    View view2 = this;
                    while (objI0 instanceof View) {
                        View view3 = (View) objI0;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        objI0 = view3.getParent();
                    }
                    androidx.compose.runtime.q qVarA2 = c3.a(view2);
                    if (qVarA2 == null) {
                        ((x2) y2.f8176a.get()).getClass();
                        CoroutineContext coroutineContext2 = EmptyCoroutineContext.f87364a;
                        kotlin.coroutines.e eVar = kotlin.coroutines.f.i1;
                        coroutineContext2.getClass();
                        eVar.getClass();
                        Lazy lazy = m0.f8084k;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            coroutineContext = (CoroutineContext) m0.f8084k.getF87262a();
                        } else {
                            coroutineContext = (CoroutineContext) m0.f8085l.get();
                            if (coroutineContext == null) {
                                defpackage.e.f("no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        CoroutineContext coroutineContextPlus = coroutineContext.plus(coroutineContext2);
                        androidx.compose.runtime.x0 x0Var = (androidx.compose.runtime.x0) coroutineContextPlus.get(androidx.compose.runtime.w0.b);
                        if (x0Var != null) {
                            p1Var = new androidx.compose.runtime.p1(x0Var);
                            androidx.compose.runtime.t0 t0Var = p1Var.b;
                            synchronized (t0Var.b) {
                                t0Var.f6798a = false;
                            }
                        } else {
                            p1Var = null;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        CoroutineContext a2Var = (androidx.compose.ui.r) coroutineContextPlus.get(androidx.compose.ui.b.p);
                        if (a2Var == null) {
                            a2Var = new a2(view2.getContext().getApplicationContext());
                            ref$ObjectRef.f87429a = a2Var;
                        }
                        if (p1Var != null) {
                            coroutineContext2 = p1Var;
                        }
                        CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(coroutineContext2).plus(a2Var);
                        d2Var = new androidx.compose.runtime.d2(coroutineContextPlus2);
                        synchronized (d2Var.f6430c) {
                            i2 = 1;
                            d2Var.t = true;
                        }
                        androidx.concurrent.futures.q qVarA3 = kotlinx.coroutines.n.a(coroutineContextPlus2);
                        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view2);
                        Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                        if (lifecycle == null) {
                            androidx.compose.ui.internal.a.d("ViewTreeLifecycleOwner not found from " + view2);
                            androidx.work.impl.model.p.e();
                            return null;
                        }
                        view2.addOnAttachStateChangeListener(new m2(i2, view2, d2Var));
                        lifecycle.addObserver(new a3(qVarA3, p1Var, d2Var, ref$ObjectRef));
                        view2.setTag(androidx.compose.ui.s.androidx_compose_ui_view_composition_context, d2Var);
                        kotlinx.coroutines.b1 b1Var = kotlinx.coroutines.b1.f87717a;
                        Handler handler = view2.getHandler();
                        int i3 = kotlinx.coroutines.android.e.f87715a;
                        view2.addOnAttachStateChangeListener(new l2(kotlinx.coroutines.n.w(b1Var, new kotlinx.coroutines.android.d(handler, "windowRecomposer cleanup", false).f87714d, null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(d2Var, view2, null), 2), i2));
                    } else {
                        if (!(qVarA2 instanceof androidx.compose.runtime.d2)) {
                            defpackage.e.f("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        d2Var = (androidx.compose.runtime.d2) qVarA2;
                    }
                    androidx.compose.runtime.d2 d2Var2 = ((Recomposer$State) d2Var.u.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0 ? d2Var : null;
                    if (d2Var2 != null) {
                        this.f7985a = new WeakReference(d2Var2);
                    }
                    return d2Var;
                }
            }
        }
        return qVarA;
    }

    public final g1 l(View view, g1 g1Var) {
        androidx.compose.runtime.q qVarK = k();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
        ViewModelStoreOwner viewModelStoreOwner = ViewTreeViewModelStoreOwner.get(view);
        androidx.savedstate.h hVarX = com.google.android.gms.dynamite.f.X(view);
        androidx.compose.runtime.q qVar = g1Var.b;
        androidx.savedstate.h hVar = g1Var.f8043d;
        LifecycleOwner lifecycleOwner2 = g1Var.f8042c;
        if (qVarK == qVar && lifecycleOwner == lifecycleOwner2 && viewModelStoreOwner == g1Var.f8044e && hVarX == hVar) {
            return g1Var;
        }
        if (qVarK.k() != g1Var.b.k()) {
            e();
        }
        if (lifecycleOwner == null) {
            lifecycleOwner = lifecycleOwner2;
        }
        g1 g1Var2 = new g1(g1Var, view, qVarK, lifecycleOwner, hVarX == null ? hVar : hVarX, viewModelStoreOwner);
        view.setTag(androidx.compose.ui.s.androidx_compose_ui_view_compose_view_context, new WeakReference(g1Var2));
        return g1Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.collection.p0 p0Var = c3.f8011a;
        Object objI0 = com.google.android.play.core.appupdate.b.i0(this);
        View view = this;
        while (objI0 instanceof View) {
            View view2 = (View) objI0;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objI0 = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new defpackage.i(this, 1));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        g(z, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        f();
        i(i2, i3);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i2);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m9setAutoClearFocusBehavior17tfJxM(int i2) {
        setTag(androidx.compose.ui.s.auto_clear_focus_behavior_tag, x0.a(i2));
    }

    public final void setComposeViewContext$ui(g1 g1Var) {
        if (this.f7988e != g1Var) {
            if (g1Var == null) {
                e();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                u uVar = childAt instanceof u ? (u) childAt : null;
                if (uVar != null) {
                    if (uVar.getCoroutineContext() != g1Var.b.k()) {
                        e();
                    }
                    uVar.setComposeViewContext(g1Var);
                }
            }
            this.f7988e = g1Var;
        }
    }

    public final void setParentCompositionContext(androidx.compose.runtime.q qVar) {
        setParentContext(qVar);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.f7990g = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((androidx.compose.ui.node.o1) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.f7992i = true;
    }

    public final void setViewCompositionStrategy(@NotNull o2 o2Var) {
        Function0 function0 = this.f7989f;
        if (function0 != null) {
            function0.invoke();
        }
        this.f7989f = o2Var.a(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        c();
        super.addView(view, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z) {
        c();
        return super.addViewInLayout(view, i2, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        c();
        super.addView(view, i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i2, layoutParams);
    }

    public /* synthetic */ a(Context context) {
        this(context, null, 0);
    }
}

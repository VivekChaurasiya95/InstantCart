package androidx.compose.ui.window;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.activity.f0;
import androidx.appcompat.app.e0;
import androidx.camera.camera2.internal.t1;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends androidx.compose.ui.platform.a {
    public static final Function1 D = null;
    public final h1 A;
    public boolean B;
    public final int[] C;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f8855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f8856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f8857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f8858m;
    public final boolean n;
    public final t o;
    public final WindowManager p;
    public final WindowManager.LayoutParams q;
    public u r;
    public LayoutDirection s;
    public final h1 t;
    public final h1 u;
    public androidx.compose.ui.unit.l v;
    public final a0 w;
    public final Rect x;
    public final androidx.compose.runtime.snapshots.v y;
    public e0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Function0 function0, v vVar, String str, View view, androidx.compose.ui.unit.d dVar, u uVar, UUID uuid, boolean z) {
        super(view.getContext());
        int i2 = Build.VERSION.SDK_INT;
        t sVar = i2 >= 30 ? new s() : i2 >= 29 ? new r() : new t();
        this.f8855j = function0;
        this.f8856k = vVar;
        this.f8857l = str;
        this.f8858m = view;
        this.n = z;
        this.o = sVar;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.p = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        v vVar2 = this.f8856k;
        boolean zC = f.c(view);
        boolean z2 = vVar2.b;
        int i3 = vVar2.f8859a;
        if (z2 && zC) {
            i3 |= 8192;
        } else if (z2 && !zC) {
            i3 &= -8193;
        }
        layoutParams.flags = i3;
        layoutParams.type = this.f8856k.f8864g;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(androidx.compose.ui.t.default_popup_window_title));
        this.q = layoutParams;
        this.r = uVar;
        this.s = LayoutDirection.Ltr;
        this.t = androidx.compose.runtime.t.p(null);
        this.u = androidx.compose.runtime.t.p(null);
        this.w = androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: androidx.compose.ui.window.PopupLayout$canCalculatePosition$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                q qVar = this.b;
                c0 parentLayoutCoordinates = qVar.getParentLayoutCoordinates();
                if (parentLayoutCoordinates == null || !parentLayoutCoordinates.f()) {
                    parentLayoutCoordinates = null;
                }
                return Boolean.valueOf((parentLayoutCoordinates == null || qVar.m14getPopupContentSizebOM6tXw() == null) ? false : true);
            }
        });
        this.x = new Rect();
        this.y = new androidx.compose.runtime.snapshots.v(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.ui.window.PopupLayout$snapshotStateObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function1 = (Function0) obj;
                q qVar = this.b;
                Handler handler = qVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function1.invoke();
                } else {
                    Handler handler2 = qVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new androidx.compose.foundation.text.contextmenu.internal.c(3, function1));
                    }
                }
                return Unit.f87273a;
            }
        });
        setId(R.id.content);
        ViewTreeLifecycleOwner.set(this, ViewTreeLifecycleOwner.get(view));
        ViewTreeViewModelStoreOwner.set(this, ViewTreeViewModelStoreOwner.get(view));
        setTag(androidx.savedstate.a.view_tree_saved_state_registry_owner, com.google.android.gms.dynamite.f.X(view));
        setTag(androidx.compose.ui.s.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(dVar.v0(8.0f));
        setOutlineProvider(new androidx.compose.ui.graphics.layer.k(2));
        this.A = androidx.compose.runtime.t.p(k.f8837a);
        this.C = new int[2];
    }

    private final Function2<androidx.compose.runtime.m, Integer, Unit> getContent() {
        return (Function2) ((w2) this.A).getValue();
    }

    private final androidx.compose.ui.unit.l getDisplayBounds() {
        int i2 = this.f8856k.f8859a & 512;
        View view = this.f8858m;
        Rect rect = this.x;
        t tVar = this.o;
        if (i2 == 0) {
            tVar.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            tVar.a(rect, view);
        }
        return new androidx.compose.ui.unit.l(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c0 getParentLayoutCoordinates() {
        return (c0) ((w2) this.u).getValue();
    }

    private final void setContent(Function2<? super androidx.compose.runtime.m, ? super Integer, Unit> function2) {
        ((w2) this.A).setValue(function2);
    }

    private final void setParentLayoutCoordinates(c0 c0Var) {
        ((w2) this.u).setValue(c0Var);
    }

    @Override // androidx.compose.ui.platform.a
    public final void a(androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-857613600);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            getContent().invoke(i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2) { // from class: androidx.compose.ui.window.PopupLayout$Content$4
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(1);
                    this.b.a((androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f8856k.f8860c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0 function0 = this.f8855j;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.compose.ui.platform.a
    public final void g(boolean z, int i2, int i3, int i4, int i5) {
        View childAt;
        super.g(z, i2, i3, i4, i5);
        if (this.f8856k.f8863f || (childAt = getChildAt(0)) == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.q;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.o.getClass();
        this.p.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.w.getValue()).booleanValue();
    }

    @NotNull
    public final WindowManager.LayoutParams getParams$ui() {
        return this.q;
    }

    @NotNull
    public final LayoutDirection getParentLayoutDirection() {
        return this.s;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final androidx.compose.ui.unit.m m14getPopupContentSizebOM6tXw() {
        return (androidx.compose.ui.unit.m) ((w2) this.t).getValue();
    }

    @NotNull
    public final u getPositionProvider() {
        return this.r;
    }

    @Override // androidx.compose.ui.platform.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.B;
    }

    @NotNull
    public androidx.compose.ui.platform.a getSubCompositionView() {
        return this;
    }

    @NotNull
    public final String getTestTag() {
        return this.f8857l;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // androidx.compose.ui.platform.a
    public final void i(int i2, int i3) {
        if (this.f8856k.f8863f) {
            super.i(i2, i3);
        } else {
            androidx.compose.ui.unit.l displayBounds = getDisplayBounds();
            super.i(View.MeasureSpec.makeMeasureSpec(displayBounds.f8735c - displayBounds.f8734a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.a(), Integer.MIN_VALUE));
        }
    }

    public final void n(androidx.compose.runtime.q qVar, Function2 function2) {
        setParentCompositionContext(qVar);
        setContent(function2);
        this.B = true;
    }

    public final void o(Function0 function0, v vVar, String str, LayoutDirection layoutDirection) {
        this.f8855j = function0;
        this.f8857l = str;
        if (!Intrinsics.e(this.f8856k, vVar)) {
            boolean z = vVar.f8863f;
            WindowManager.LayoutParams layoutParams = this.q;
            if (z && !this.f8856k.f8863f) {
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
            this.f8856k = vVar;
            boolean zC = f.c(this.f8858m);
            boolean z2 = vVar.b;
            int i2 = vVar.f8859a;
            if (z2 && zC) {
                i2 |= 8192;
            } else if (z2 && !zC) {
                i2 &= -8193;
            }
            layoutParams.flags = i2;
            this.o.getClass();
            this.p.updateViewLayout(this, layoutParams);
        }
        int i3 = p.f8854a[layoutDirection.ordinal()];
        int i4 = 1;
        if (i3 == 1) {
            i4 = 0;
        } else if (i3 != 2) {
            androidx.work.impl.model.p.j();
            return;
        }
        super.setLayoutDirection(i4);
    }

    @Override // androidx.compose.ui.platform.a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y.e();
        if (!this.f8856k.f8860c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.z == null) {
            this.z = new e0(this.f8855j, 2);
        }
        t1.g(this, this.z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.compose.runtime.snapshots.v vVar = this.y;
        f0 f0Var = vVar.f6784h;
        if (f0Var != null) {
            f0Var.d();
        }
        vVar.a();
        if (Build.VERSION.SDK_INT >= 33) {
            t1.h(this, this.z);
        }
        this.z = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f8856k.f8861d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getX() >= getWidth() || motionEvent.getY() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getY() >= getHeight())) {
            Function0 function0 = this.f8855j;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        Function0 function1 = this.f8855j;
        if (function1 != null) {
            function1.invoke();
        }
        return true;
    }

    public final void p() {
        c0 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.f()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jG = parentLayoutCoordinates.g();
            long jQ = this.n ? parentLayoutCoordinates.Q(0L) : parentLayoutCoordinates.C(0L);
            long jRound = (((long) Math.round(Float.intBitsToFloat((int) (jQ >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jQ & 4294967295L)))) & 4294967295L);
            int i2 = (int) (jRound >> 32);
            int i3 = (int) (jRound & 4294967295L);
            androidx.compose.ui.unit.l lVar = new androidx.compose.ui.unit.l(i2, i3, ((int) (jG >> 32)) + i2, ((int) (jG & 4294967295L)) + i3);
            if (lVar.equals(this.v)) {
                return;
            }
            this.v = lVar;
            r();
        }
    }

    public final void q(c0 c0Var) {
        setParentLayoutCoordinates(c0Var);
        p();
    }

    public final void r() {
        androidx.compose.ui.unit.m mVarM14getPopupContentSizebOM6tXw;
        final androidx.compose.ui.unit.l lVar = this.v;
        if (lVar == null || (mVarM14getPopupContentSizebOM6tXw = m14getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j2 = mVarM14getPopupContentSizebOM6tXw.f8737a;
        androidx.compose.ui.unit.l displayBounds = getDisplayBounds();
        final long jA = (((long) displayBounds.a()) & 4294967295L) | (((long) (displayBounds.f8735c - displayBounds.f8734a)) << 32);
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.f87428a = 0L;
        this.y.d(new Function0<Unit>() { // from class: androidx.compose.ui.window.PopupLayout$updatePosition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                q qVar = this;
                ref$LongRef.f87428a = qVar.getPositionProvider().a(lVar, jA, qVar.getParentLayoutDirection(), j2);
                return Unit.f87273a;
            }
        }, this, PopupLayout$Companion$onCommitAffectingPopupPosition$1.b);
        long j3 = ref$LongRef.f87428a;
        WindowManager.LayoutParams layoutParams = this.q;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        boolean z = this.f8856k.f8862e;
        t tVar = this.o;
        if (z) {
            tVar.b(this, (int) (jA >> 32), (int) (jA & 4294967295L));
        }
        tVar.getClass();
        this.p.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
    }

    public final void setParentLayoutDirection(@NotNull LayoutDirection layoutDirection) {
        this.s = layoutDirection;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m15setPopupContentSizefhxjrPA(androidx.compose.ui.unit.m mVar) {
        ((w2) this.t).setValue(mVar);
    }

    public final void setPositionProvider(@NotNull u uVar) {
        this.r = uVar;
    }

    public final void setTestTag(@NotNull String str) {
        this.f8857l = str;
    }
}

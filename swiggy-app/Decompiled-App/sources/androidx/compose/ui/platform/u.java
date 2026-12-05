package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.FocusOwner$dispatchKeyEvent$1;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.Invalidation;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.newrelic.agent.android.logging.MessageValidator;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u extends ViewGroup implements androidx.compose.ui.node.o1, androidx.compose.ui.focus.f0, androidx.compose.ui.node.v1, androidx.compose.ui.input.pointer.e, DefaultLifecycleObserver, androidx.compose.ui.node.m1, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, androidx.compose.ui.focus.i {
    public static Class u2;
    public static Method v2;
    public static Method w2;
    public static final androidx.collection.l0 x2 = new androidx.collection.l0();
    public static m y2;
    public static Method z2;
    public androidx.compose.ui.contentcapture.d A;
    public final float[] A0;
    public Function1 A1;
    public final h B;
    public final androidx.compose.ui.graphics.h C;
    public final float[] C0;
    public androidx.compose.ui.text.input.c0 C1;
    public final androidx.compose.ui.autofill.n D;
    public final androidx.collection.l0 E;
    public androidx.collection.l0 F;
    public boolean G;
    public boolean H;
    public final androidx.compose.ui.input.pointer.g I;
    public final androidx.compose.ui.graphics.layer.a J;
    public final androidx.compose.runtime.h1 K;
    public final androidx.compose.runtime.a0 L;
    public final androidx.compose.ui.autofill.a M;
    public final androidx.compose.ui.autofill.c N;
    public boolean O;
    public final j P;
    public final i Q;
    public final androidx.compose.ui.node.q1 R;
    public boolean S;
    public s0 T;
    public androidx.compose.ui.text.input.z T1;
    public androidx.compose.ui.unit.b U;
    public final AtomicReference U1;
    public boolean V;
    public j1 V1;
    public final androidx.compose.ui.node.t0 W;
    public final androidx.compose.ui.text.font.g W1;
    public final androidx.compose.runtime.h1 X1;
    public final androidx.compose.runtime.h1 Y1;
    public final androidx.compose.ui.hapticfeedback.a Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f8135a;
    public final androidx.compose.ui.input.c a2;
    public long b;
    public final androidx.compose.ui.modifier.c b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8136c;
    public long c0;
    public final float[] c1;
    public final j0 c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.input.indirect.a f8137d;
    public MotionEvent d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.node.h0 f8138e;
    public long e1;
    public long e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x1 f8139f;
    public final androidx.work.impl.model.m f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y1 f8140g;
    public boolean g1;
    public final androidx.collection.l0 g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.runtime.retain.d f8141h;
    public float h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.collections.r f8142i;
    public float i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f8143j;
    public final s j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f8144k;
    public final k k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f8145l;
    public boolean l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.ui.focus.m f8146m;
    public final q1 m2;
    public CoroutineContext n;
    public final Function0 n2;
    public final androidx.compose.ui.draganddrop.b o;
    public final y0 o2;
    public final v1 p;
    public final int[] p0;
    public long p1;
    public boolean p2;
    public final androidx.compose.runtime.h1 q;
    public boolean q2;
    public final androidx.compose.runtime.a0 r;
    public final androidx.compose.ui.scrollcapture.d r2;
    public final androidx.compose.ui.graphics.z s;
    public View s2;
    public final q0 t;
    public final r t2;
    public final androidx.compose.ui.layout.v u;
    public final androidx.compose.ui.node.f0 v;
    public final androidx.collection.b0 w;
    public final androidx.compose.ui.spatial.b x;
    public final androidx.compose.runtime.h1 x1;
    public final androidx.compose.ui.semantics.v y;
    public final androidx.compose.runtime.a0 y1;
    public final y z;

    public u(Context context, g1 g1Var) {
        androidx.compose.ui.autofill.c cVar;
        LayoutDirection layoutDirection;
        super(context);
        this.f8135a = androidx.compose.runtime.t.p(g1Var);
        this.b = 9205357640488583168L;
        int i2 = 1;
        this.f8136c = true;
        this.f8138e = g1Var.r;
        this.f8141h = androidx.compose.runtime.retain.a.f6645a;
        this.f8142i = new kotlin.collections.r();
        this.f8143j = new k(this, 0);
        this.f8144k = androidx.compose.runtime.t.o(com.bumptech.glide.e.a(context), androidx.compose.runtime.w0.f6821d);
        this.f8146m = new androidx.compose.ui.focus.m(this, this);
        this.n = g1Var.b.k();
        this.o = new androidx.compose.ui.draganddrop.b();
        this.p = new v1();
        this.q = androidx.compose.runtime.t.p(Boolean.FALSE);
        this.r = androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$derivedIsAttached$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Boolean bool = (Boolean) ((androidx.compose.runtime.w2) this.b.q).getValue();
                bool.getClass();
                return bool;
            }
        });
        this.s = g1Var.t;
        this.t = g1Var.q;
        this.u = new androidx.compose.ui.layout.v();
        androidx.compose.ui.node.f0 f0Var = new androidx.compose.ui.node.f0(3);
        f0Var.f0(androidx.compose.ui.layout.w1.b);
        f0Var.c0(getDensity());
        f0Var.h0(getViewConfiguration());
        f0Var.g0(new t(this).then(((androidx.compose.ui.focus.m) getFocusOwner()).f6966e).then(getDragAndDropManager().f6916c));
        this.v = f0Var;
        androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
        this.w = new androidx.collection.b0();
        m13getLayoutNodes();
        this.x = new androidx.compose.ui.spatial.b(this);
        this.y = new androidx.compose.ui.semantics.v(getRoot(), new androidx.compose.ui.semantics.g(), m13getLayoutNodes());
        y yVar = new y(this);
        this.z = yVar;
        this.A = new androidx.compose.ui.contentcapture.d(this, new AndroidComposeView$contentCaptureManager$1(0, this, h0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1));
        this.B = g1Var.f8049j;
        this.C = new androidx.compose.ui.graphics.h(this);
        this.D = new androidx.compose.ui.autofill.n();
        this.E = new androidx.collection.l0();
        this.I = new androidx.compose.ui.input.pointer.g();
        androidx.compose.ui.node.f0 root = getRoot();
        androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a();
        aVar.b = root;
        aVar.f7129c = new androidx.compose.ui.input.pointer.c((androidx.compose.ui.node.t) root.G.f7780d);
        aVar.f7130d = new androidx.appcompat.app.w(4);
        aVar.f7131e = new androidx.compose.ui.node.r();
        this.J = aVar;
        this.K = androidx.compose.runtime.t.p(new Configuration(context.getResources().getConfiguration()));
        this.L = androidx.compose.runtime.t.h(new Function0<androidx.compose.ui.text.intl.b>() { // from class: androidx.compose.ui.platform.AndroidComposeView$localeList$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.core.os.i iVarZ = com.facebook.appevents.f.z(this.b.getConfiguration());
                if (iVarZ.f9805a.f9806a.isEmpty()) {
                    iVarZ = new androidx.core.os.i(new androidx.core.os.j(LocaleList.getDefault()));
                }
                int iC = iVarZ.c();
                ArrayList arrayList = new ArrayList(iC);
                for (int i3 = 0; i3 < iC; i3++) {
                    Locale localeB = iVarZ.b(i3);
                    localeB.getClass();
                    arrayList.add(new androidx.compose.ui.text.intl.a(localeB));
                }
                return new androidx.compose.ui.text.intl.b(arrayList);
            }
        });
        this.M = f() ? new androidx.compose.ui.autofill.a(this, getAutofillTree()) : null;
        if (f()) {
            AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
            if (autofillManager == null) {
                throw androidx.camera.camera2.internal.l.A("Autofill service could not be located.");
            }
            cVar = new androidx.compose.ui.autofill.c(new androidx.compose.ui.autofill.t(autofillManager), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        } else {
            cVar = null;
        }
        this.N = cVar;
        this.P = g1Var.f8051l;
        this.Q = g1Var.f8052m;
        this.R = new androidx.compose.ui.node.q1(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function0 = (Function0) obj;
                u uVar = this.b;
                uVar.getUncaughtExceptionHandler$ui();
                Handler handler = uVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = uVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new l(1, function0));
                    }
                }
                return Unit.f87273a;
            }
        });
        this.W = new androidx.compose.ui.node.t0(getRoot());
        this.c0 = 9223372034707292159L;
        this.p0 = new int[]{0, 0};
        float[] fArrA = androidx.compose.ui.graphics.n0.a();
        this.A0 = fArrA;
        this.C0 = androidx.compose.ui.graphics.n0.a();
        this.c1 = androidx.compose.ui.graphics.n0.a();
        this.e1 = -1L;
        this.p1 = 9187343241974906880L;
        this.x1 = androidx.compose.runtime.t.p(null);
        this.y1 = androidx.compose.runtime.t.h(new Function0<p>() { // from class: androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.b.get_viewTreeOwners();
                return null;
            }
        });
        this.U1 = new AtomicReference(null);
        this.W1 = g1Var.n;
        this.X1 = g1Var.o;
        int layoutDirection2 = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = androidx.compose.ui.focus.g.f6956a;
        if (layoutDirection2 != 0) {
            layoutDirection = layoutDirection2 != 1 ? null : LayoutDirection.Rtl;
        } else {
            layoutDirection = LayoutDirection.Ltr;
        }
        this.Y1 = androidx.compose.runtime.t.p(layoutDirection == null ? LayoutDirection.Ltr : layoutDirection);
        this.Z1 = g1Var.p;
        this.a2 = new androidx.compose.ui.input.c(isInTouchMode() ? 1 : 2);
        androidx.compose.ui.modifier.c cVar2 = new androidx.compose.ui.modifier.c();
        new androidx.compose.runtime.collection.c(new androidx.compose.ui.node.c[16]);
        new androidx.compose.runtime.collection.c(new androidx.compose.ui.modifier.b[16]);
        new androidx.compose.runtime.collection.c(new androidx.compose.ui.node.f0[16]);
        new androidx.compose.runtime.collection.c(new androidx.compose.ui.modifier.b[16]);
        this.b2 = cVar2;
        final j0 j0Var = new j0();
        new androidx.appcompat.widget.v(new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f87273a;
            }
        });
        TextToolbarStatus textToolbarStatus = TextToolbarStatus.Shown;
        this.c2 = j0Var;
        this.f2 = new androidx.work.impl.model.m(2);
        this.g2 = new androidx.collection.l0();
        this.j2 = new s(this);
        this.k2 = new k(this, i2);
        this.m2 = new q1(context, new AndroidComposeView$indirectPointerNavigationGestureDetector$1(this));
        this.n2 = new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int actionMasked;
                u uVar = this.b;
                MotionEvent motionEvent = uVar.d2;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    uVar.e2 = SystemClock.uptimeMillis();
                    uVar.post(uVar.j2);
                }
                return Unit.f87273a;
            }
        };
        int i3 = Build.VERSION.SDK_INT;
        this.o2 = i3 < 29 ? new in.swiggy.android.widget.compact.item.compose.factory.j(fArrA) : new z0();
        addOnAttachStateChangeListener(this.A);
        setWillNotDraw(false);
        setFocusable(true);
        if (i3 >= 26) {
            g0.f8040a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        androidx.core.view.x0.o(this, yVar);
        setOnDragListener(getDragAndDropManager());
        getRoot().d(this);
        if (i3 >= 29) {
            b0.f8002a.a(this);
        }
        if (o()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(androidx.compose.ui.s.hide_in_inspector_tag, Boolean.TRUE);
            this.f8145l = view;
            addView(view, -1);
        }
        this.r2 = i3 >= 31 ? new androidx.compose.ui.scrollcapture.d() : null;
        this.t2 = new r(this);
    }

    public static final void b(u uVar, int i2, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        y yVar = uVar.z;
        if (Intrinsics.e(str, yVar.A)) {
            int iD2 = yVar.y.d(i2);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!Intrinsics.e(str, yVar.B) || (iD = yVar.z.d(i2)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    public static boolean f() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void g(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof u) {
                ((u) childAt).x();
            } else if (childAt instanceof ViewGroup) {
                g((ViewGroup) childAt);
            }
        }
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @kotlin.d
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    private final androidx.compose.ui.text.input.c0 getLegacyTextInputServiceAndroid() {
        androidx.compose.ui.text.input.c0 c0Var = this.C1;
        if (c0Var != null) {
            return c0Var;
        }
        androidx.compose.ui.text.input.c0 c0Var2 = new androidx.compose.ui.text.input.c0(getView(), this);
        this.C1 = c0Var2;
        return c0Var2;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m10getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    private final g1 get_composeViewContext() {
        return (g1) ((androidx.compose.runtime.w2) this.f8135a).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p get_viewTreeOwners() {
        androidx.activity.a.z(((androidx.compose.runtime.w2) this.x1).getValue());
        return null;
    }

    public static long h(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            kotlin.u uVar = kotlin.v.b;
            return size;
        }
        if (mode == 0) {
            kotlin.u uVar2 = kotlin.v.b;
            return 2147483647L;
        }
        if (mode != 1073741824) {
            kotlinx.io.a.z();
            return 0L;
        }
        long j2 = size;
        kotlin.u uVar3 = kotlin.v.b;
        return j2 | (j2 << 32);
    }

    public static View j(View view, int i2) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (Intrinsics.e(declaredMethod.invoke(view, null), Integer.valueOf(i2))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewJ = j(viewGroup.getChildAt(i3), i2);
                    if (viewJ != null) {
                        return viewJ;
                    }
                }
            }
        }
        return null;
    }

    public static void m(androidx.compose.ui.node.f0 f0Var) {
        f0Var.D();
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            m((androidx.compose.ui.node.f0) objArr[i3]);
        }
    }

    public static boolean o() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean p(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 1; i2 < pointerCount; i2++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i2)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i2)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !b2.f8003a.a(motionEvent, i2));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        ((androidx.compose.runtime.w2) this.q).setValue(Boolean.valueOf(z));
    }

    private void setDensity(androidx.compose.ui.unit.d dVar) {
        ((androidx.compose.runtime.w2) this.f8144k).setValue(dVar);
    }

    private void setFontFamilyResolver(androidx.compose.ui.text.font.h hVar) {
        this.X1.setValue(hVar);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        ((androidx.compose.runtime.w2) this.Y1).setValue(layoutDirection);
    }

    private final void set_composeViewContext(g1 g1Var) {
        ((androidx.compose.runtime.w2) this.f8135a).setValue(g1Var);
    }

    private final void set_viewTreeOwners(p pVar) {
        ((androidx.compose.runtime.w2) this.x1).setValue(pVar);
    }

    public final void A(androidx.compose.ui.node.f0 f0Var, boolean z, boolean z3) {
        androidx.compose.ui.node.j0 j0Var = f0Var.H;
        androidx.compose.ui.node.t0 t0Var = this.W;
        if (!z) {
            t0Var.getClass();
            int i2 = androidx.compose.ui.node.s0.f7875a[j0Var.f7821d.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                return;
            }
            if (i2 != 5) {
                androidx.work.impl.model.p.j();
                return;
            }
            androidx.compose.ui.node.f0 f0VarV = f0Var.v();
            boolean z4 = f0VarV == null || f0VarV.I();
            if (!z3) {
                if (f0Var.q()) {
                    return;
                }
                if (f0Var.p() && f0Var.I() == z4 && f0Var.I() == j0Var.p.u) {
                    return;
                }
            }
            androidx.compose.ui.node.v0 v0Var = j0Var.p;
            v0Var.w = true;
            v0Var.x = true;
            if (!f0Var.R && v0Var.u && z4) {
                if ((f0VarV == null || !f0VarV.p()) && (f0VarV == null || !f0VarV.q())) {
                    t0Var.b.a(f0Var, Invalidation.Placement);
                }
                if (t0Var.f7879d) {
                    return;
                }
                F(null);
                return;
            }
            return;
        }
        androidx.compose.ui.node.m mVar = t0Var.b;
        int i3 = androidx.compose.ui.node.s0.f7875a[j0Var.f7821d.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    return;
                }
                if (i3 != 4 && i3 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
            }
            if ((j0Var.f7822e || j0Var.f7823f) && !z3) {
                return;
            }
            j0Var.f7823f = true;
            j0Var.f7824g = true;
            androidx.compose.ui.node.v0 v0Var2 = j0Var.p;
            v0Var2.w = true;
            v0Var2.x = true;
            if (f0Var.R) {
                return;
            }
            androidx.compose.ui.node.f0 f0VarV2 = f0Var.v();
            if (Intrinsics.e(f0Var.J(), Boolean.TRUE) && ((f0VarV2 == null || !f0VarV2.H.f7822e) && (f0VarV2 == null || !f0VarV2.H.f7823f))) {
                mVar.a(f0Var, Invalidation.LookaheadPlacement);
            } else if (f0Var.I() && ((f0VarV2 == null || !f0VarV2.p()) && (f0VarV2 == null || !f0VarV2.q()))) {
                mVar.a(f0Var, Invalidation.Placement);
            }
            if (t0Var.f7879d) {
                return;
            }
            F(null);
        }
    }

    public final void B() {
        y yVar = this.z;
        yVar.u = true;
        Handler handler = yVar.f8161a.getHandler();
        if (yVar.m() && !yVar.F && handler != null) {
            yVar.F = true;
            handler.post(yVar.H);
        }
        androidx.compose.ui.contentcapture.d dVar = this.A;
        dVar.f6902g = true;
        Handler handler2 = dVar.f6897a.getHandler();
        if (!dVar.e() || dVar.f6908m || handler2 == null) {
            return;
        }
        dVar.f6908m = true;
        handler2.post(dVar.n);
    }

    public final void C() {
        if (this.g1) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.e1) {
            this.e1 = jCurrentAnimationTimeMillis;
            y0 y0Var = this.o2;
            float[] fArr = this.C0;
            y0Var.a(this, fArr);
            m1.i(fArr, this.c1);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.p0;
            view.getLocationOnScreen(iArr);
            float f2 = iArr[0];
            float f3 = iArr[1];
            view.getLocationInWindow(iArr);
            this.p1 = (((long) Float.floatToRawIntBits(f2 - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f3 - iArr[1])) & 4294967295L);
        }
    }

    public final void D(MotionEvent motionEvent) {
        this.e1 = AnimationUtils.currentAnimationTimeMillis();
        y0 y0Var = this.o2;
        float[] fArr = this.C0;
        y0Var.a(this, fArr);
        m1.i(fArr, this.c1);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jB = androidx.compose.ui.graphics.n0.b((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.p1 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean E() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void F(androidx.compose.ui.node.f0 f0Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (f0Var != null) {
            while (f0Var != null && f0Var.r() == LayoutNode$UsageByParent.InMeasureBlock) {
                if (!this.V) {
                    androidx.compose.ui.node.f0 f0VarV = f0Var.v();
                    if (f0VarV == null) {
                        break;
                    }
                    long j2 = ((androidx.compose.ui.node.t) f0VarV.G.f7780d).f7713d;
                    if (androidx.compose.ui.unit.b.g(j2) && androidx.compose.ui.unit.b.f(j2)) {
                        break;
                    }
                }
                f0Var = f0Var.v();
            }
            if (f0Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long G(long j2) {
        C();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (this.p1 >> 32));
        return androidx.compose.ui.graphics.n0.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat((int) (this.p1 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.c1);
    }

    public final int H(MotionEvent motionEvent) {
        Object obj;
        if (this.p2) {
            this.p2 = false;
            v1 v1Var = getComposeViewContext().s;
            int metaState = motionEvent.getMetaState();
            v1Var.getClass();
            androidx.compose.runtime.h1 h1Var = w2.f8158a;
            ((androidx.compose.runtime.w2) h2.b()).setValue(new androidx.compose.ui.input.pointer.z(metaState));
        }
        androidx.compose.ui.input.pointer.g gVar = this.I;
        in.swiggy.android.mndutils.n nVarC = gVar.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        androidx.compose.ui.graphics.layer.a aVar = this.J;
        if (nVarC == null) {
            if (!aVar.f7128a) {
                ((androidx.collection.u) ((androidx.appcompat.app.w) aVar.f7130d).f330a).a();
                ((androidx.compose.ui.input.pointer.c) aVar.f7129c).c();
            }
            return in.swiggy.android.menupage.fragment.g.b(false, false, false);
        }
        List listR = nVarC.r();
        int size = listR.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i2 = size - 1;
            obj = listR.get(size);
            if (((androidx.compose.ui.input.pointer.s) obj).a() && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i2 < 0) {
                obj = null;
                break;
            }
            size = i2;
        }
        androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
        if (sVar != null) {
            this.b = sVar.f();
        }
        int iC = aVar.c(nVarC, this, q(motionEvent));
        nVarC.O();
        if ((actionMasked != 0 && actionMasked != 5) || (iC & 1) != 0) {
            return iC;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        gVar.f7522c.delete(pointerId);
        gVar.b.delete(pointerId);
        return iC;
    }

    public final void I(MotionEvent motionEvent, int i2, long j2, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i2 != 9 && i2 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((actionIndex < 0 || i5 < actionIndex) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            float f2 = pointerCoords.x;
            long jT = t((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jT >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jT & 4294967295L));
            i5++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j2 : motionEvent.getDownTime(), j2, i2, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        in.swiggy.android.mndutils.n nVarC = this.I.c(motionEventObtain, this);
        nVarC.getClass();
        this.J.c(nVarC, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final CoroutineSingletons J(Function2 function2, ContinuationImpl continuationImpl) {
        AndroidComposeView$textInputSession$1 androidComposeView$textInputSession$1;
        if (continuationImpl instanceof AndroidComposeView$textInputSession$1) {
            androidComposeView$textInputSession$1 = (AndroidComposeView$textInputSession$1) continuationImpl;
            int i2 = androidComposeView$textInputSession$1.f7926c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidComposeView$textInputSession$1.f7926c = i2 - Integer.MIN_VALUE;
            } else {
                androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuationImpl);
            }
        } else {
            androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuationImpl);
        }
        Object obj = androidComposeView$textInputSession$1.f7925a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = androidComposeView$textInputSession$1.f7926c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            Function1<kotlinx.coroutines.d0, i0> function1 = new Function1<kotlinx.coroutines.d0, i0>() { // from class: androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    u uVar = this.b;
                    return new i0(uVar, uVar.getTextInputService(), (kotlinx.coroutines.d0) obj2);
                }
            };
            androidComposeView$textInputSession$1.f7926c = 1;
            if (androidx.compose.ui.w.a(this.U1, function1, function2, androidComposeView$textInputSession$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }

    public final void K(Configuration configuration) {
        androidx.compose.runtime.h1 h1Var;
        Configuration configuration2 = getConfiguration();
        if (Intrinsics.e(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(com.bumptech.glide.e.a(getContext()));
        }
        Function1 function1 = h0.f8055a;
        if ((configuration2.diff(configuration) & (-1342235264)) == 0 || (h1Var = this.p.b) == null) {
            return;
        }
        ((androidx.compose.runtime.w2) h1Var).setValue(com.google.android.play.core.splitinstall.o.w(this));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void L() {
        boolean z;
        int i2;
        int[] iArr = this.p0;
        getLocationOnScreen(iArr);
        long j2 = this.c0;
        int i3 = (int) (j2 >> 32);
        int i4 = (int) (j2 & 4294967295L);
        int i5 = iArr[0];
        if (i3 == i5 && i4 == iArr[1] && this.e1 >= 0) {
            z = false;
        } else {
            this.c0 = (4294967295L & ((long) iArr[1])) | (((long) i5) << 32);
            if (i3 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE) {
                z = false;
            } else {
                androidx.compose.runtime.collection.c cVarZ = getRoot().z();
                Object[] objArr = cVarZ.f6310a;
                int i6 = cVarZ.f6311c;
                for (int i7 = 0; i7 < i6; i7++) {
                    ((androidx.compose.ui.node.f0) objArr[i7]).H.p.P0();
                }
                z = true;
            }
        }
        C();
        View rootView = this.s2;
        if (rootView == null) {
            rootView = getRootView();
            this.s2 = rootView;
        }
        androidx.compose.ui.spatial.b rectManager = getRectManager();
        long j3 = this.c0;
        long jT = com.facebook.appevents.c.T(this.p1);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.C0;
        if (fArr.length < 16) {
            i2 = 0;
        } else {
            i2 = (((fArr[0] == 1.0f && fArr[1] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[2] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[4] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[5] == 1.0f && fArr[6] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[8] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[9] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[10] == 1.0f) ? 1 : 0) << 1) | ((fArr[12] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[13] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[14] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[15] == 1.0f) ? 1 : 0);
        }
        androidx.compose.ui.spatial.e eVar = rectManager.f8273c;
        if ((i2 & 2) != 0) {
            fArr = null;
        }
        rectManager.f8276f = eVar.b(j3, jT, fArr, width, height) || rectManager.f8276f;
        this.W.b(z);
        getRectManager().a();
    }

    public final void M(float f2) {
        if (o()) {
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (Float.isNaN(this.h2) || f2 > this.h2) {
                    this.h2 = f2;
                    return;
                }
                return;
            }
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (Float.isNaN(this.i2) || f2 < this.i2) {
                    this.i2 = f2;
                }
            }
        }
    }

    @Override // androidx.compose.ui.focus.i
    public final void a(androidx.compose.ui.focus.z zVar, androidx.compose.ui.focus.z zVar2) {
        androidx.compose.ui.node.c1 c1Var;
        boolean z;
        androidx.compose.ui.node.c1 c1Var2;
        boolean z3;
        if (zVar != null) {
            androidx.compose.ui.focus.z zVar3 = zVar;
            if (!zVar3.f7911a.n) {
                androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.p pVar = zVar3.f7911a;
            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVar);
            androidx.collection.q0 q0Var = null;
            ArrayList arrayList = null;
            while (f0VarJ != null) {
                if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 2097152) != 0) {
                    while (pVar != null) {
                        if ((pVar.f7912c & 2097152) != 0) {
                            androidx.compose.ui.p pVarC = pVar;
                            androidx.compose.runtime.collection.c cVar = null;
                            while (pVarC != null) {
                                if (pVarC instanceof androidx.compose.ui.input.indirect.c) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(pVarC);
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (z3 && (pVarC.f7912c & 2097152) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i2 = 0;
                                    for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                        if ((pVar2.f7912c & 2097152) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                pVarC = pVar2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar.b(pVar2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                pVarC = androidx.compose.ui.node.k.c(cVar);
                            }
                        }
                        pVar = pVar.f7914e;
                    }
                }
                f0VarJ = f0VarJ.v();
                pVar = (f0VarJ == null || (c1Var2 = f0VarJ.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var2.f7782f;
            }
            if (arrayList == null) {
                return;
            }
            if (zVar2 != null) {
                if (!zVar2.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.p pVar3 = zVar2.f7911a;
                androidx.compose.ui.node.f0 f0VarJ2 = androidx.compose.ui.node.k.j(zVar2);
                androidx.collection.q0 q0Var2 = null;
                while (f0VarJ2 != null) {
                    if ((((androidx.compose.ui.p) f0VarJ2.G.f7783g).f7913d & 2097152) != 0) {
                        while (pVar3 != null) {
                            if ((pVar3.f7912c & 2097152) != 0) {
                                androidx.compose.ui.p pVarC2 = pVar3;
                                androidx.compose.runtime.collection.c cVar2 = null;
                                while (pVarC2 != null) {
                                    if (pVarC2 instanceof androidx.compose.ui.input.indirect.c) {
                                        if (q0Var2 == null) {
                                            androidx.collection.q0 q0Var3 = androidx.collection.x0.f2207a;
                                            q0Var2 = new androidx.collection.q0();
                                        }
                                        q0Var2.a(pVarC2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (pVarC2.f7912c & 2097152) != 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                        int i3 = 0;
                                        for (androidx.compose.ui.p pVar4 = ((androidx.compose.ui.node.j) pVarC2).p; pVar4 != null; pVar4 = pVar4.f7915f) {
                                            if ((pVar4.f7912c & 2097152) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    pVarC2 = pVar4;
                                                } else {
                                                    if (cVar2 == null) {
                                                        cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC2 != null) {
                                                        cVar2.b(pVarC2);
                                                        pVarC2 = null;
                                                    }
                                                    cVar2.b(pVar4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    pVarC2 = androidx.compose.ui.node.k.c(cVar2);
                                }
                            }
                            pVar3 = pVar3.f7914e;
                        }
                    }
                    f0VarJ2 = f0VarJ2.v();
                    pVar3 = (f0VarJ2 == null || (c1Var = f0VarJ2.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var.f7782f;
                }
                q0Var = q0Var2;
            }
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                androidx.compose.ui.input.indirect.c cVar3 = (androidx.compose.ui.input.indirect.c) arrayList.get(i4);
                if (!(q0Var != null ? q0Var.c(cVar3) : false)) {
                    cVar3.w0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i2, int i3) {
        androidx.compose.ui.focus.z zVar = ((androidx.compose.ui.focus.m) getFocusOwner()).f6964c;
        if (!zVar.n) {
            return;
        }
        if (!zVar.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
        androidx.compose.ui.p pVar = zVar.f7911a;
        androidx.compose.ui.p pVar2 = pVar.f7915f;
        if (pVar2 == null) {
            androidx.compose.ui.node.k.a(cVar, pVar);
        } else {
            cVar.b(pVar2);
        }
        while (true) {
            int i4 = cVar.f6311c;
            if (i4 == 0) {
                return;
            }
            androidx.compose.ui.p pVar3 = (androidx.compose.ui.p) cVar.k(i4 - 1);
            if ((pVar3.f7913d & 1024) != 0) {
                for (androidx.compose.ui.p pVar4 = pVar3; pVar4 != null && pVar4.n; pVar4 = pVar4.f7915f) {
                    if ((pVar4.f7912c & 1024) != 0) {
                        androidx.compose.ui.p pVarC = pVar4;
                        androidx.compose.runtime.collection.c cVar2 = null;
                        while (pVarC != null) {
                            int i5 = 0;
                            if (pVarC instanceof androidx.compose.ui.focus.z) {
                                androidx.compose.ui.focus.z zVar2 = (androidx.compose.ui.focus.z) pVarC;
                                if (zVar2.n && zVar2.c1().f6971a) {
                                    super.addFocusables(arrayList, i2, i3);
                                    androidx.compose.ui.focus.z zVar3 = ((androidx.compose.ui.focus.m) getFocusOwner()).f6964c;
                                    if (zVar3.n) {
                                        if (!zVar3.f7911a.n) {
                                            androidx.compose.ui.internal.a.c("visitSubtreeIf called on an unattached node");
                                        }
                                        androidx.compose.runtime.collection.c cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                        androidx.compose.ui.p pVar5 = zVar3.f7911a;
                                        androidx.compose.ui.p pVar6 = pVar5.f7915f;
                                        if (pVar6 == null) {
                                            androidx.compose.ui.node.k.a(cVar3, pVar5);
                                        } else {
                                            cVar3.b(pVar6);
                                        }
                                        while (true) {
                                            int i6 = cVar3.f6311c;
                                            if (i6 == 0) {
                                                break;
                                            }
                                            androidx.compose.ui.p pVar7 = (androidx.compose.ui.p) cVar3.k(i6 - 1);
                                            if ((pVar7.f7913d & 1024) != 0) {
                                                for (androidx.compose.ui.p pVar8 = pVar7; pVar8 != null && pVar8.n; pVar8 = pVar8.f7915f) {
                                                    if ((pVar8.f7912c & 1024) != 0) {
                                                        androidx.compose.ui.p pVarC2 = pVar8;
                                                        androidx.compose.runtime.collection.c cVar4 = null;
                                                        while (pVarC2 != null) {
                                                            if (pVarC2 instanceof androidx.compose.ui.focus.z) {
                                                                androidx.compose.ui.focus.z zVar4 = (androidx.compose.ui.focus.z) pVarC2;
                                                                if (zVar4.n) {
                                                                    androidx.compose.ui.focus.p pVarC1 = zVar4.c1();
                                                                    if (zVar4.n && !zVar4.o && pVarC1.f6971a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((pVarC2.f7912c & 1024) != 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                                                int i7 = 0;
                                                                for (androidx.compose.ui.p pVar9 = ((androidx.compose.ui.node.j) pVarC2).p; pVar9 != null; pVar9 = pVar9.f7915f) {
                                                                    if ((pVar9.f7912c & 1024) != 0) {
                                                                        i7++;
                                                                        if (i7 == 1) {
                                                                            pVarC2 = pVar9;
                                                                        } else {
                                                                            if (cVar4 == null) {
                                                                                cVar4 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                                            }
                                                                            if (pVarC2 != null) {
                                                                                cVar4.b(pVarC2);
                                                                                pVarC2 = null;
                                                                            }
                                                                            cVar4.b(pVar9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i7 == 1) {
                                                                }
                                                            }
                                                            pVarC2 = androidx.compose.ui.node.k.c(cVar4);
                                                        }
                                                    }
                                                }
                                            }
                                            androidx.compose.ui.node.k.a(cVar3, pVar7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                for (androidx.compose.ui.p pVar10 = ((androidx.compose.ui.node.j) pVarC).p; pVar10 != null; pVar10 = pVar10.f7915f) {
                                    if ((pVar10.f7912c & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarC = pVar10;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar2.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar2.b(pVar10);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar2);
                        }
                    }
                }
            }
            androidx.compose.ui.node.k.a(cVar, pVar3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i2, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        if (f()) {
            androidx.compose.ui.autofill.c cVar = this.N;
            if (cVar != null) {
                cVar.b(sparseArray);
            }
            androidx.compose.ui.autofill.a aVar = this.M;
            if (aVar != null) {
                androidx.compose.ui.autofill.d.a(aVar, sparseArray);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.z.d(this.b, i2, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.z.d(this.b, i2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        androidx.collection.l0 l0Var = this.E;
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        u(true);
        androidx.compose.runtime.snapshots.m.j().m();
        this.G = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            androidx.compose.ui.graphics.z zVar = this.s;
            androidx.compose.ui.graphics.c cVar = zVar.f7448a;
            Canvas canvas2 = cVar.f7024a;
            cVar.f7024a = canvas;
            getRoot().i(cVar, null);
            zVar.f7448a.f7024a = canvas2;
            if (l0Var.i()) {
                int i2 = l0Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((o1) ((androidx.compose.ui.node.n1) l0Var.f(i3))).g();
                }
            }
            int i4 = t2.f8134a;
            l0Var.d();
            this.G = false;
            Trace.endSection();
            androidx.collection.l0 l0Var2 = this.F;
            if (l0Var2 != null) {
                l0Var.b(l0Var2);
                l0Var2.d();
            }
            if (o()) {
                w0.a(this, this.h2);
                View view = this.f8145l;
                if (view != null) {
                    w0.a(view, this.i2);
                    if (!Float.isNaN(this.i2)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.h2 = Float.NaN;
                this.i2 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:212:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:214:0x02db  */
    /* JADX WARN: Code duplicated, block: B:215:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:218:0x0319  */
    /* JADX WARN: Code duplicated, block: B:219:0x031c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0326  */
    /* JADX WARN: Code duplicated, block: B:224:0x032f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x0331  */
    /* JADX WARN: Code duplicated, block: B:228:0x0351  */
    /* JADX WARN: Code duplicated, block: B:230:0x035c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0363  */
    /* JADX WARN: Code duplicated, block: B:233:0x036e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0372  */
    /* JADX WARN: Code duplicated, block: B:237:0x0381  */
    /* JADX WARN: Code duplicated, block: B:241:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:242:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:375:0x0585  */
    /* JADX WARN: Code duplicated, block: B:382:0x0594  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX WARN: Type inference failed for: r6v71 */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(final MotionEvent motionEvent) {
        int i2;
        boolean z;
        int pointerCount;
        ArrayList arrayList;
        int i3;
        androidx.compose.ui.input.indirect.a aVar;
        String str;
        int iR;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar;
        int pointerId;
        int iIndexOfKey;
        long jValueAt;
        long jFloatToRawIntBits;
        boolean z3;
        androidx.compose.ui.input.pointer.f fVar;
        long j2;
        long eventTime;
        long jD;
        boolean zC;
        androidx.compose.ui.input.indirect.c cVar;
        androidx.compose.ui.node.c1 c1Var;
        boolean z4;
        ?? C;
        androidx.compose.ui.node.c1 c1Var2;
        androidx.compose.ui.input.indirect.c cVar2;
        boolean z5;
        int size;
        int size2;
        androidx.compose.ui.node.c1 c1Var3;
        boolean z6;
        Object obj;
        androidx.compose.ui.node.c1 c1Var4;
        int action;
        boolean z7;
        o oVar;
        int size3;
        androidx.compose.ui.node.c1 c1Var5;
        boolean z8;
        androidx.compose.ui.p pVarC;
        androidx.compose.ui.node.c1 c1Var6;
        if (this.l2) {
            k kVar = this.k2;
            removeCallbacks(kVar);
            if (motionEvent.getActionMasked() == 8) {
                this.l2 = false;
            } else {
                kVar.run();
            }
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        String str2 = "visitAncestors called on an unattached node";
        if (motionEvent.getActionMasked() == 8) {
            if (!motionEvent.isFromSource(4194304)) {
                return (l(motionEvent) & 4) != 0;
            }
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            motionEvent.getAxisValue(26);
            Context context = getContext();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 26) {
                Method method = androidx.core.view.y0.f10013a;
                androidx.compose.ui.platform.coreshims.b.c(viewConfiguration);
            } else {
                androidx.core.view.y0.a(viewConfiguration, context);
            }
            Context context2 = getContext();
            if (i4 >= 26) {
                androidx.compose.ui.platform.coreshims.b.b(viewConfiguration);
            } else {
                androidx.core.view.y0.a(viewConfiguration, context2);
            }
            motionEvent.getEventTime();
            motionEvent.getDeviceId();
            androidx.compose.ui.focus.j focusOwner = getFocusOwner();
            Function0<Boolean> function0 = new Function0<Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$handleRotaryEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(super/*android.view.View*/.dispatchGenericMotionEvent(motionEvent));
                }
            };
            androidx.compose.ui.focus.m mVar = (androidx.compose.ui.focus.m) focusOwner;
            if (mVar.f6965d.f6961e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
                return false;
            }
            androidx.compose.ui.focus.z zVarA = androidx.compose.ui.focus.t.a(mVar.f6964c);
            if (zVarA != null) {
                if (!zVarA.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.p pVar = zVarA.f7911a;
                androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVarA);
                loop0: while (true) {
                    if (f0VarJ == null) {
                        pVarC = null;
                        break;
                    }
                    if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 16384) != 0) {
                        while (pVar != null) {
                            if ((pVar.f7912c & 16384) != 0) {
                                pVarC = pVar;
                                androidx.compose.runtime.collection.c cVar3 = null;
                                while (pVarC != null) {
                                    if (pVarC instanceof o) {
                                        break loop0;
                                    }
                                    if ((pVarC.f7912c & 16384) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                        int i5 = 0;
                                        for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                            if ((pVar2.f7912c & 16384) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    pVarC = pVar2;
                                                } else {
                                                    if (cVar3 == null) {
                                                        cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC != null) {
                                                        cVar3.b(pVarC);
                                                        pVarC = null;
                                                    }
                                                    cVar3.b(pVar2);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    pVarC = androidx.compose.ui.node.k.c(cVar3);
                                }
                            }
                            pVar = pVar.f7914e;
                        }
                    }
                    f0VarJ = f0VarJ.v();
                    pVar = (f0VarJ == null || (c1Var6 = f0VarJ.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var6.f7782f;
                }
                oVar = (o) pVarC;
            } else {
                oVar = null;
            }
            if (oVar != null) {
                o oVar2 = oVar;
                if (!oVar2.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.p pVar3 = oVar2.f7911a.f7914e;
                androidx.compose.ui.node.f0 f0VarJ2 = androidx.compose.ui.node.k.j(oVar);
                ArrayList arrayList2 = null;
                while (f0VarJ2 != null) {
                    if ((((androidx.compose.ui.p) f0VarJ2.G.f7783g).f7913d & 16384) != 0) {
                        while (pVar3 != null) {
                            if ((pVar3.f7912c & 16384) != 0) {
                                androidx.compose.ui.p pVarC2 = pVar3;
                                androidx.compose.runtime.collection.c cVar4 = null;
                                while (pVarC2 != null) {
                                    if (pVarC2 instanceof o) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(pVarC2);
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    if (z8 && (pVarC2.f7912c & 16384) != 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                        int i6 = 0;
                                        for (androidx.compose.ui.p pVar4 = ((androidx.compose.ui.node.j) pVarC2).p; pVar4 != null; pVar4 = pVar4.f7915f) {
                                            if ((pVar4.f7912c & 16384) != 0) {
                                                i6++;
                                                if (i6 == 1) {
                                                    pVarC2 = pVar4;
                                                } else {
                                                    if (cVar4 == null) {
                                                        cVar4 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC2 != null) {
                                                        cVar4.b(pVarC2);
                                                        pVarC2 = null;
                                                    }
                                                    cVar4.b(pVar4);
                                                }
                                            }
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    pVarC2 = androidx.compose.ui.node.k.c(cVar4);
                                }
                            }
                            pVar3 = pVar3.f7914e;
                        }
                    }
                    f0VarJ2 = f0VarJ2.v();
                    pVar3 = (f0VarJ2 == null || (c1Var5 = f0VarJ2.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var5.f7782f;
                }
                if (arrayList2 != null && (size3 = arrayList2.size() - 1) >= 0) {
                    while (true) {
                        int i7 = size3 - 1;
                        ((o) arrayList2.get(size3)).getClass();
                        if (i7 < 0) {
                            break;
                        }
                        size3 = i7;
                    }
                }
                androidx.compose.ui.p pVarC3 = oVar2.f7911a;
                androidx.compose.runtime.collection.c cVar5 = null;
                while (pVarC3 != null) {
                    if (pVarC3 instanceof o) {
                    } else if ((pVarC3.f7912c & 16384) != 0 && (pVarC3 instanceof androidx.compose.ui.node.j)) {
                        int i8 = 0;
                        for (androidx.compose.ui.p pVar5 = ((androidx.compose.ui.node.j) pVarC3).p; pVar5 != null; pVar5 = pVar5.f7915f) {
                            if ((pVar5.f7912c & 16384) != 0) {
                                i8++;
                                if (i8 == 1) {
                                    pVarC3 = pVar5;
                                } else {
                                    if (cVar5 == null) {
                                        cVar5 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                    }
                                    if (pVarC3 != null) {
                                        cVar5.b(pVarC3);
                                        pVarC3 = null;
                                    }
                                    cVar5.b(pVar5);
                                }
                            }
                        }
                        if (i8 == 1) {
                        }
                    }
                    pVarC3 = androidx.compose.ui.node.k.c(cVar5);
                }
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    androidx.compose.ui.p pVarC4 = oVar2.f7911a;
                    androidx.compose.runtime.collection.c cVar6 = null;
                    while (pVarC4 != null) {
                        if (pVarC4 instanceof o) {
                        } else if ((pVarC4.f7912c & 16384) != 0 && (pVarC4 instanceof androidx.compose.ui.node.j)) {
                            int i9 = 0;
                            for (androidx.compose.ui.p pVar6 = ((androidx.compose.ui.node.j) pVarC4).p; pVar6 != null; pVar6 = pVar6.f7915f) {
                                if ((pVar6.f7912c & 16384) != 0) {
                                    i9++;
                                    if (i9 == 1) {
                                        pVarC4 = pVar6;
                                    } else {
                                        if (cVar6 == null) {
                                            cVar6 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                        }
                                        if (pVarC4 != null) {
                                            cVar6.b(pVarC4);
                                            pVarC4 = null;
                                        }
                                        cVar6.b(pVar6);
                                    }
                                }
                            }
                            if (i9 == 1) {
                            }
                        }
                        pVarC4 = androidx.compose.ui.node.k.c(cVar6);
                    }
                    if (arrayList2 != null) {
                        int size4 = arrayList2.size();
                        for (int i10 = 0; i10 < size4; i10++) {
                            ((o) arrayList2.get(i10)).getClass();
                        }
                    }
                }
            }
        }
        if (!motionEvent.isFromSource(2097152)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        androidx.compose.ui.input.indirect.a aVar2 = this.f8137d;
        androidx.compose.ui.input.pointer.g gVar = this.I;
        androidx.collection.u uVar = gVar.f7524e;
        SparseLongArray sparseLongArray = gVar.b;
        int actionMasked = motionEvent.getActionMasked();
        gVar.b(motionEvent);
        if (actionMasked == 3) {
            sparseLongArray.clear();
            gVar.f7522c.clear();
            i2 = 2097152;
            str = "visitAncestors called on an unattached node";
            jVar = null;
        } else {
            gVar.a(motionEvent);
            int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
            if (actionMasked == 0 || actionMasked == 2) {
                i2 = 2097152;
            } else {
                i2 = 2097152;
                z = actionMasked == 5;
                pointerCount = motionEvent.getPointerCount();
                arrayList = new ArrayList(pointerCount);
                i3 = 0;
                while (i3 < pointerCount) {
                    pointerId = motionEvent.getPointerId(i3);
                    iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
                    if (iIndexOfKey >= 0) {
                        jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                    } else {
                        jValueAt = gVar.f7521a;
                        gVar.f7521a = jValueAt + 1;
                        sparseLongArray.put(pointerId, jValueAt);
                    }
                    androidx.compose.ui.input.pointer.g gVar2 = gVar;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY(i3))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i3))) << 32);
                    if (i3 != actionIndex) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fVar = (androidx.compose.ui.input.pointer.f) uVar.b(jValueAt);
                    if (i3 == actionIndex) {
                        uVar.g(jValueAt);
                    } else {
                        if (z != 0) {
                            j2 = jValueAt;
                            uVar.f(j2, androidx.compose.ui.input.pointer.f.a(androidx.compose.ui.input.pointer.f.b(motionEvent.getEventTime(), jFloatToRawIntBits)));
                        }
                        long eventTime2 = motionEvent.getEventTime();
                        float pressure = motionEvent.getPressure(i3);
                        if (fVar != null) {
                            eventTime = androidx.compose.ui.input.pointer.f.e(fVar.f());
                        } else {
                            eventTime = motionEvent.getEventTime();
                        }
                        long j3 = eventTime;
                        if (fVar != null) {
                            jD = androidx.compose.ui.input.pointer.f.d(fVar.f());
                        } else {
                            jD = jFloatToRawIntBits;
                        }
                        if (fVar != null) {
                            zC = androidx.compose.ui.input.pointer.f.c(fVar.f());
                        } else {
                            zC = false;
                        }
                        arrayList.add(new androidx.compose.ui.input.indirect.b(j2, eventTime2, jFloatToRawIntBits, z3, pressure, j3, jD, zC));
                        i3++;
                        arrayList = arrayList;
                        str2 = str2;
                        gVar = gVar2;
                        aVar2 = aVar2;
                        z = z;
                    }
                    j2 = jValueAt;
                    long eventTime3 = motionEvent.getEventTime();
                    float pressure2 = motionEvent.getPressure(i3);
                    if (fVar != null) {
                        eventTime = androidx.compose.ui.input.pointer.f.e(fVar.f());
                    } else {
                        eventTime = motionEvent.getEventTime();
                    }
                    long j4 = eventTime;
                    if (fVar != null) {
                        jD = androidx.compose.ui.input.pointer.f.d(fVar.f());
                    } else {
                        jD = jFloatToRawIntBits;
                    }
                    if (fVar != null) {
                        zC = androidx.compose.ui.input.pointer.f.c(fVar.f());
                    } else {
                        zC = false;
                    }
                    arrayList.add(new androidx.compose.ui.input.indirect.b(j2, eventTime3, jFloatToRawIntBits, z3, pressure2, j4, jD, zC));
                    i3++;
                    arrayList = arrayList;
                    str2 = str2;
                    gVar = gVar2;
                    aVar2 = aVar2;
                    z = z;
                }
                aVar = aVar2;
                str = str2;
                ArrayList arrayList3 = arrayList;
                gVar.e(motionEvent);
                if (aVar != null) {
                    iR = aVar.f7455a;
                } else {
                    iR = in.swiggy.android.dovoucher.di.a.r(motionEvent);
                }
                jVar = new androidx.compose.foundation.lazy.staggeredgrid.j(arrayList3, iR, motionEvent);
            }
            pointerCount = motionEvent.getPointerCount();
            arrayList = new ArrayList(pointerCount);
            i3 = 0;
            while (i3 < pointerCount) {
                pointerId = motionEvent.getPointerId(i3);
                iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
                if (iIndexOfKey >= 0) {
                    jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                } else {
                    jValueAt = gVar.f7521a;
                    gVar.f7521a = jValueAt + 1;
                    sparseLongArray.put(pointerId, jValueAt);
                }
                androidx.compose.ui.input.pointer.g gVar3 = gVar;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY(i3))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i3))) << 32);
                if (i3 != actionIndex) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fVar = (androidx.compose.ui.input.pointer.f) uVar.b(jValueAt);
                if (i3 == actionIndex) {
                    uVar.g(jValueAt);
                } else {
                    if (z != 0) {
                        j2 = jValueAt;
                        uVar.f(j2, androidx.compose.ui.input.pointer.f.a(androidx.compose.ui.input.pointer.f.b(motionEvent.getEventTime(), jFloatToRawIntBits)));
                    }
                    long eventTime4 = motionEvent.getEventTime();
                    float pressure3 = motionEvent.getPressure(i3);
                    if (fVar != null) {
                        eventTime = androidx.compose.ui.input.pointer.f.e(fVar.f());
                    } else {
                        eventTime = motionEvent.getEventTime();
                    }
                    long j5 = eventTime;
                    if (fVar != null) {
                        jD = androidx.compose.ui.input.pointer.f.d(fVar.f());
                    } else {
                        jD = jFloatToRawIntBits;
                    }
                    if (fVar != null) {
                        zC = androidx.compose.ui.input.pointer.f.c(fVar.f());
                    } else {
                        zC = false;
                    }
                    arrayList.add(new androidx.compose.ui.input.indirect.b(j2, eventTime4, jFloatToRawIntBits, z3, pressure3, j5, jD, zC));
                    i3++;
                    arrayList = arrayList;
                    str2 = str2;
                    gVar = gVar3;
                    aVar2 = aVar2;
                    z = z;
                }
                j2 = jValueAt;
                long eventTime5 = motionEvent.getEventTime();
                float pressure4 = motionEvent.getPressure(i3);
                if (fVar != null) {
                    eventTime = androidx.compose.ui.input.pointer.f.e(fVar.f());
                } else {
                    eventTime = motionEvent.getEventTime();
                }
                long j6 = eventTime;
                if (fVar != null) {
                    jD = androidx.compose.ui.input.pointer.f.d(fVar.f());
                } else {
                    jD = jFloatToRawIntBits;
                }
                if (fVar != null) {
                    zC = androidx.compose.ui.input.pointer.f.c(fVar.f());
                } else {
                    zC = false;
                }
                arrayList.add(new androidx.compose.ui.input.indirect.b(j2, eventTime5, jFloatToRawIntBits, z3, pressure4, j6, jD, zC));
                i3++;
                arrayList = arrayList;
                str2 = str2;
                gVar = gVar3;
                aVar2 = aVar2;
                z = z;
            }
            aVar = aVar2;
            str = str2;
            ArrayList arrayList4 = arrayList;
            gVar.e(motionEvent);
            if (aVar != null) {
                iR = aVar.f7455a;
            } else {
                iR = in.swiggy.android.dovoucher.di.a.r(motionEvent);
            }
            jVar = new androidx.compose.foundation.lazy.staggeredgrid.j(arrayList4, iR, motionEvent);
        }
        q1 q1Var = this.m2;
        if (jVar == null) {
            androidx.compose.ui.focus.z zVarI = ((androidx.compose.ui.focus.m) getFocusOwner()).i();
            if (zVarI != null) {
                if (!zVarI.f7911a.n) {
                    androidx.compose.ui.internal.a.c(str);
                }
                androidx.compose.ui.p pVar7 = zVarI.f7911a;
                androidx.compose.ui.node.f0 f0VarJ3 = androidx.compose.ui.node.k.j(zVarI);
                loop26: while (true) {
                    if (f0VarJ3 == null) {
                        C = 0;
                        break;
                    }
                    if ((((androidx.compose.ui.p) f0VarJ3.G.f7783g).f7913d & i2) != 0) {
                        while (pVar7 != null) {
                            if ((pVar7.f7912c & i2) != 0) {
                                C = pVar7;
                                ?? r5 = 0;
                                while (C != 0) {
                                    if (C instanceof androidx.compose.ui.input.indirect.c) {
                                        break loop26;
                                    }
                                    if ((C.f7912c & i2) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                                        androidx.compose.ui.p pVar8 = ((androidx.compose.ui.node.j) C).p;
                                        ?? cVar7 = r5;
                                        ?? r6 = C;
                                        int i11 = 0;
                                        while (pVar8 != null) {
                                            if ((pVar8.f7912c & i2) != 0) {
                                                i11++;
                                                cVar7 = cVar7;
                                                if (i11 == 1) {
                                                    r6 = pVar8;
                                                } else {
                                                    if (cVar7 == 0) {
                                                        cVar7 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (r6 != 0) {
                                                        cVar7.b(r6);
                                                        r6 = 0;
                                                    }
                                                    cVar7.b(pVar8);
                                                }
                                            }
                                            pVar8 = pVar8.f7915f;
                                            r6 = r6;
                                            cVar7 = cVar7;
                                        }
                                        if (i11 == 1) {
                                            C = r6;
                                            r5 = cVar7;
                                        } else {
                                            r5 = cVar7;
                                        }
                                    }
                                    C = androidx.compose.ui.node.k.c(r5);
                                }
                            }
                            pVar7 = pVar7.f7914e;
                        }
                    }
                    f0VarJ3 = f0VarJ3.v();
                    pVar7 = (f0VarJ3 == null || (c1Var2 = f0VarJ3.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var2.f7782f;
                }
                cVar = (androidx.compose.ui.input.indirect.c) C;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                androidx.compose.ui.p pVar9 = (androidx.compose.ui.p) cVar;
                if (!pVar9.f7911a.n) {
                    androidx.compose.ui.internal.a.c(str);
                }
                androidx.compose.ui.p pVar10 = pVar9.f7911a.f7914e;
                androidx.compose.ui.node.f0 f0VarJ4 = androidx.compose.ui.node.k.j(cVar);
                ArrayList arrayList5 = null;
                while (f0VarJ4 != null) {
                    if ((((androidx.compose.ui.p) f0VarJ4.G.f7783g).f7913d & i2) != 0) {
                        while (pVar10 != null) {
                            if ((pVar10.f7912c & i2) != 0) {
                                androidx.compose.ui.p pVarC5 = pVar10;
                                androidx.compose.runtime.collection.c cVar8 = null;
                                while (pVarC5 != null) {
                                    if (pVarC5 instanceof androidx.compose.ui.input.indirect.c) {
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList();
                                        }
                                        arrayList5.add(pVarC5);
                                        arrayList5 = arrayList5;
                                        z4 = false;
                                    } else {
                                        arrayList5 = arrayList5;
                                        z4 = true;
                                    }
                                    if (z4 && (pVarC5.f7912c & i2) != 0 && (pVarC5 instanceof androidx.compose.ui.node.j)) {
                                        androidx.compose.runtime.collection.c cVar9 = cVar8;
                                        androidx.compose.ui.p pVar11 = pVarC5;
                                        int i12 = 0;
                                        for (androidx.compose.ui.p pVar12 = ((androidx.compose.ui.node.j) pVarC5).p; pVar12 != null; pVar12 = pVar12.f7915f) {
                                            if ((pVar12.f7912c & i2) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    pVar11 = pVar12;
                                                } else {
                                                    if (cVar9 == null) {
                                                        cVar9 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVar11 != null) {
                                                        cVar9.b(pVar11);
                                                        pVar11 = null;
                                                    }
                                                    cVar9.b(pVar12);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                            pVarC5 = pVar11;
                                            cVar8 = cVar9;
                                        } else {
                                            cVar8 = cVar9;
                                            pVarC5 = androidx.compose.ui.node.k.c(cVar8);
                                        }
                                    } else {
                                        pVarC5 = androidx.compose.ui.node.k.c(cVar8);
                                    }
                                }
                            }
                            pVar10 = pVar10.f7914e;
                        }
                    }
                    f0VarJ4 = f0VarJ4.v();
                    pVar10 = (f0VarJ4 == null || (c1Var = f0VarJ4.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var.f7782f;
                }
                cVar.w0();
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    for (int i13 = 0; i13 < size5; i13++) {
                        ((androidx.compose.ui.input.indirect.c) arrayList5.get(i13)).w0();
                    }
                }
            }
            q1Var.b = 0;
            q1Var.f8123c = true;
            return true;
        }
        androidx.compose.ui.focus.m mVar2 = (androidx.compose.ui.focus.m) getFocusOwner();
        if (!mVar2.f6965d.f6961e) {
            androidx.compose.ui.focus.z zVarI2 = mVar2.i();
            if (zVarI2 != null) {
                if (!zVarI2.f7911a.n) {
                    androidx.compose.ui.internal.a.c(str);
                }
                androidx.compose.ui.p pVar13 = zVarI2.f7911a;
                androidx.compose.ui.node.f0 f0VarJ5 = androidx.compose.ui.node.k.j(zVarI2);
                loop14: while (true) {
                    if (f0VarJ5 == null) {
                        obj = null;
                        break;
                    }
                    if ((((androidx.compose.ui.p) f0VarJ5.G.f7783g).f7913d & i2) != 0) {
                        while (pVar13 != null) {
                            if ((pVar13.f7912c & i2) != 0) {
                                androidx.compose.ui.p pVarC6 = pVar13;
                                androidx.compose.runtime.collection.c cVar10 = null;
                                while (pVarC6 != null) {
                                    if (pVarC6 instanceof androidx.compose.ui.input.indirect.c) {
                                        obj = pVarC6;
                                        break loop14;
                                    }
                                    if ((pVarC6.f7912c & i2) != 0 && (pVarC6 instanceof androidx.compose.ui.node.j)) {
                                        int i14 = 0;
                                        androidx.compose.runtime.collection.c cVar11 = cVar10;
                                        androidx.compose.ui.p pVar14 = pVarC6;
                                        for (androidx.compose.ui.p pVar15 = ((androidx.compose.ui.node.j) pVarC6).p; pVar15 != null; pVar15 = pVar15.f7915f) {
                                            if ((pVar15.f7912c & i2) != 0) {
                                                i14++;
                                                if (i14 == 1) {
                                                    pVar14 = pVar15;
                                                } else {
                                                    if (cVar11 == null) {
                                                        cVar11 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVar14 != null) {
                                                        cVar11.b(pVar14);
                                                        pVar14 = null;
                                                    }
                                                    cVar11.b(pVar15);
                                                }
                                            }
                                        }
                                        if (i14 == 1) {
                                            pVarC6 = pVar14;
                                            cVar10 = cVar11;
                                        } else {
                                            cVar10 = cVar11;
                                        }
                                    }
                                    pVarC6 = androidx.compose.ui.node.k.c(cVar10);
                                }
                            }
                            pVar13 = pVar13.f7914e;
                        }
                    }
                    f0VarJ5 = f0VarJ5.v();
                    pVar13 = (f0VarJ5 == null || (c1Var4 = f0VarJ5.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var4.f7782f;
                }
                cVar2 = (androidx.compose.ui.input.indirect.c) obj;
            } else {
                cVar2 = null;
            }
            if (cVar2 != null) {
                androidx.compose.ui.p pVar16 = (androidx.compose.ui.p) cVar2;
                if (!pVar16.f7911a.n) {
                    androidx.compose.ui.internal.a.c(str);
                }
                androidx.compose.ui.p pVar17 = pVar16.f7911a.f7914e;
                androidx.compose.ui.node.f0 f0VarJ6 = androidx.compose.ui.node.k.j(cVar2);
                ArrayList arrayList6 = null;
                while (f0VarJ6 != null) {
                    if ((((androidx.compose.ui.p) f0VarJ6.G.f7783g).f7913d & i2) != 0) {
                        while (pVar17 != null) {
                            if ((pVar17.f7912c & i2) != 0) {
                                androidx.compose.ui.p pVarC7 = pVar17;
                                androidx.compose.runtime.collection.c cVar12 = null;
                                while (pVarC7 != null) {
                                    if (pVarC7 instanceof androidx.compose.ui.input.indirect.c) {
                                        if (arrayList6 == null) {
                                            arrayList6 = new ArrayList();
                                        }
                                        arrayList6.add(pVarC7);
                                        z6 = false;
                                    } else {
                                        z6 = true;
                                    }
                                    if (z6 && (pVarC7.f7912c & i2) != 0 && (pVarC7 instanceof androidx.compose.ui.node.j)) {
                                        int i15 = 0;
                                        for (androidx.compose.ui.p pVar18 = ((androidx.compose.ui.node.j) pVarC7).p; pVar18 != null; pVar18 = pVar18.f7915f) {
                                            if ((pVar18.f7912c & i2) != 0) {
                                                i15++;
                                                if (i15 == 1) {
                                                    pVarC7 = pVar18;
                                                } else {
                                                    if (cVar12 == null) {
                                                        cVar12 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC7 != null) {
                                                        cVar12.b(pVarC7);
                                                        pVarC7 = null;
                                                    }
                                                    cVar12.b(pVar18);
                                                }
                                            }
                                        }
                                        if (i15 == 1) {
                                        }
                                    }
                                    pVarC7 = androidx.compose.ui.node.k.c(cVar12);
                                }
                            }
                            pVar17 = pVar17.f7914e;
                        }
                    }
                    f0VarJ6 = f0VarJ6.v();
                    pVar17 = (f0VarJ6 == null || (c1Var3 = f0VarJ6.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var3.f7782f;
                }
                if (arrayList6 != null && (size2 = arrayList6.size() - 1) >= 0) {
                    while (true) {
                        int i16 = size2 - 1;
                        ((androidx.compose.ui.input.indirect.c) arrayList6.get(size2)).F0(jVar, PointerEventPass.Initial);
                        if (i16 < 0) {
                            break;
                        }
                        size2 = i16;
                    }
                }
                cVar2.F0(jVar, PointerEventPass.Initial);
                cVar2.F0(jVar, PointerEventPass.Main);
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    for (int i17 = 0; i17 < size6; i17++) {
                        ((androidx.compose.ui.input.indirect.c) arrayList6.get(i17)).F0(jVar, PointerEventPass.Main);
                    }
                }
                if (arrayList6 != null && (size = arrayList6.size() - 1) >= 0) {
                    while (true) {
                        int i18 = size - 1;
                        ((androidx.compose.ui.input.indirect.c) arrayList6.get(size)).F0(jVar, PointerEventPass.Final);
                        if (i18 < 0) {
                            break;
                        }
                        size = i18;
                    }
                }
                cVar2.F0(jVar, PointerEventPass.Final);
            }
            List listR = jVar.r();
            int size7 = listR.size();
            int i19 = 0;
            while (true) {
                if (i19 < size7) {
                    if (((androidx.compose.ui.input.indirect.b) ((ArrayList) listR).get(i19)).e()) {
                        z5 = true;
                        break;
                    }
                    i19++;
                }
            }
            q1Var.getClass();
            MotionEvent motionEventN = in.swiggy.android.dovoucher.di.a.n(jVar);
            action = motionEventN.getAction();
            if (action != 0) {
                z7 = true;
                if ((action != 1 || action == 2) && z5) {
                    q1Var.b = 0;
                    q1Var.f8123c = true;
                }
            } else {
                z7 = true;
                q1Var.b = jVar.w();
                q1Var.f8123c = false;
            }
            q1Var.f8124d.onTouchEvent(motionEventN);
            return z7;
        }
        System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
        z5 = false;
        q1Var.getClass();
        MotionEvent motionEventN2 = in.swiggy.android.dovoucher.di.a.n(jVar);
        action = motionEventN2.getAction();
        if (action != 0) {
            z7 = true;
            if (action != 1) {
                q1Var.b = 0;
                q1Var.f8123c = true;
            } else {
                q1Var.b = 0;
                q1Var.f8123c = true;
            }
        } else {
            z7 = true;
            q1Var.b = jVar.w();
            q1Var.f8123c = false;
        }
        q1Var.f8124d.onTouchEvent(motionEventN2);
        return z7;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x015b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i2;
        boolean z = this.l2;
        k kVar = this.k2;
        if (z) {
            removeCallbacks(kVar);
            kVar.run();
        }
        if (!p(motionEvent) && isAttachedToWindow()) {
            y yVar = this.z;
            u uVar = yVar.f8161a;
            AccessibilityManager accessibilityManager = yVar.f8163d;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    uVar.u(true);
                    androidx.compose.ui.node.r rVar = new androidx.compose.ui.node.r();
                    androidx.compose.ui.node.f0 root = uVar.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
                    androidx.compose.ui.node.b0 b0Var = androidx.compose.ui.node.f0.S;
                    androidx.compose.ui.node.c1 c1Var = root.G;
                    androidx.compose.ui.node.g1 g1Var = (androidx.compose.ui.node.g1) c1Var.f7781e;
                    Function1 function1 = androidx.compose.ui.node.g1.Q;
                    ((androidx.compose.ui.node.g1) c1Var.f7781e).m1(androidx.compose.ui.node.g1.W, g1Var.e1(jFloatToRawIntBits, true), rVar, 1, true);
                    androidx.collection.l0 l0Var = rVar.f7871a;
                    int i3 = l0Var.b - 1;
                    while (true) {
                        if (-1 < i3) {
                            Object objF = l0Var.f(i3);
                            objF.getClass();
                            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j((androidx.compose.ui.p) objF);
                            if (uVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(f0VarJ) == null) {
                                if (f0VarJ.G.X(8)) {
                                    int iR = yVar.r(f0VarJ.b);
                                    androidx.compose.ui.semantics.t tVarC = com.bumptech.glide.e.c(f0VarJ, false);
                                    if (androidx.compose.ui.semantics.o.g(tVarC)) {
                                        if (!tVarC.k().f8241a.c(androidx.compose.ui.semantics.w.B)) {
                                            i2 = iR;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i3--;
                            }
                        }
                        i2 = Integer.MIN_VALUE;
                        break;
                    }
                    uVar.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i4 = yVar.b;
                    if (i4 != i2) {
                        yVar.b = i2;
                        y.v(yVar, i2, 128, null, 12);
                        y.v(yVar, i4, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i5 = yVar.b;
                    if (i5 == Integer.MIN_VALUE) {
                        uVar.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i5 != Integer.MIN_VALUE) {
                        yVar.b = Integer.MIN_VALUE;
                        y.v(yVar, Integer.MIN_VALUE, 128, null, 12);
                        y.v(yVar, i5, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && q(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.d2;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.d2 = MotionEvent.obtainNoHistory(motionEvent);
                        this.l2 = true;
                        postDelayed(kVar, 8L);
                        return false;
                    }
                } else if ((l(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (r(motionEvent)) {
                if ((l(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(final KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((androidx.compose.ui.focus.m) getFocusOwner()).g(keyEvent, new Function0<Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$dispatchKeyEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent(keyEvent));
                }
            });
        }
        v1 v1Var = getComposeViewContext().s;
        int metaState = keyEvent.getMetaState();
        v1Var.getClass();
        androidx.compose.runtime.h1 h1Var = w2.f8158a;
        ((androidx.compose.runtime.w2) h2.b()).setValue(new androidx.compose.ui.input.pointer.z(metaState));
        return ((androidx.compose.ui.focus.m) getFocusOwner()).g(keyEvent, FocusOwner$dispatchKeyEvent$1.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        androidx.compose.ui.node.c1 c1Var;
        if (isFocused()) {
            androidx.compose.ui.focus.m mVar = (androidx.compose.ui.focus.m) getFocusOwner();
            if (mVar.f6965d.f6961e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                androidx.compose.ui.focus.z zVarA = androidx.compose.ui.focus.t.a(mVar.f6964c);
                if (zVarA != null) {
                    if (!zVarA.f7911a.n) {
                        androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                    }
                    androidx.compose.ui.p pVar = zVarA.f7911a;
                    androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVarA);
                    while (f0VarJ != null) {
                        if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 131072) != 0) {
                            while (pVar != null) {
                                if ((pVar.f7912c & 131072) != 0) {
                                    androidx.compose.ui.p pVarC = pVar;
                                    androidx.compose.runtime.collection.c cVar = null;
                                    while (pVarC != null) {
                                        if ((pVarC.f7912c & 131072) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                            int i2 = 0;
                                            for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                                if ((pVar2.f7912c & 131072) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
                                                        pVarC = pVar2;
                                                    } else {
                                                        if (cVar == null) {
                                                            cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                        }
                                                        if (pVarC != null) {
                                                            cVar.b(pVarC);
                                                            pVarC = null;
                                                        }
                                                        cVar.b(pVar2);
                                                    }
                                                }
                                            }
                                            if (i2 == 1) {
                                            }
                                        }
                                        pVarC = androidx.compose.ui.node.k.c(cVar);
                                    }
                                }
                                pVar = pVar.f7914e;
                            }
                        }
                        f0VarJ = f0VarJ.v();
                        pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (androidx.compose.ui.node.y1) c1Var.f7782f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            a0.f7993a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object objA;
        androidx.compose.ui.focus.z zVarI;
        if (this.l2) {
            k kVar = this.k2;
            removeCallbacks(kVar);
            MotionEvent motionEvent2 = this.d2;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.l2 = false;
            } else {
                kVar.run();
            }
        }
        if (!p(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || r(motionEvent))) {
            int iL = l(motionEvent);
            if ((iL & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z3 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z3) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (objA = view.getTag(androidx.compose.ui.s.auto_clear_focus_behavior_tag)) == null) {
                    objA = x0.a(1);
                }
                if (objA.equals(x0.a(1)) && (zVarI = ((androidx.compose.ui.focus.m) getFocusOwner()).i()) != null) {
                    androidx.compose.ui.node.g1 g1VarI = androidx.compose.ui.node.k.i(zVarI);
                    if (!com.facebook.internal.x.O(g1VarI).G(g1VarI, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        ((androidx.compose.ui.focus.m) getFocusOwner()).c(false);
                    }
                }
            }
            if ((iL & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i2) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return j(this, i2);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i2));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i2) {
        androidx.compose.ui.geometry.c cVarA;
        if (view == null || this.W.f7878c) {
            return super.focusSearch(view, i2);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i2);
        if (viewFindNextFocus == null || !h0.a(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            androidx.compose.ui.focus.z zVarA = androidx.compose.ui.focus.t.a(((androidx.compose.ui.focus.m) getFocusOwner()).f6964c);
            cVarA = zVarA != null ? androidx.compose.ui.focus.t.b(zVarA) : null;
            if (cVarA == null) {
                cVarA = androidx.compose.ui.focus.g.a(view, this);
            }
        } else {
            cVarA = androidx.compose.ui.focus.g.a(view, this);
        }
        androidx.compose.ui.focus.e eVarD = androidx.compose.ui.focus.g.d(i2);
        int i3 = eVarD != null ? eVarD.f6955a : 6;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (((androidx.compose.ui.focus.m) getFocusOwner()).h(i3, cVarA, new Function1<androidx.compose.ui.focus.z, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$focusSearch$searchResult$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ref$ObjectRef.f87429a = (androidx.compose.ui.focus.z) obj;
                return Boolean.TRUE;
            }
        }) == null) {
            return view;
        }
        if (ref$ObjectRef.f87429a == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i2);
            }
        } else if (viewFindNextFocus == null || androidx.compose.ui.focus.h0.g(i3) || androidx.compose.ui.focus.h0.h(androidx.compose.ui.focus.t.b((androidx.compose.ui.focus.z) ref$ObjectRef.f87429a), androidx.compose.ui.focus.g.a(viewFindNextFocus, this), cVarA, i3)) {
            return this;
        }
        return viewFindNextFocus;
    }

    @NotNull
    public final s0 getAndroidViewsHandler$ui() {
        if (this.T == null) {
            s0 s0Var = new s0(getContext());
            this.T = s0Var;
            addView(s0Var, -1);
            requestLayout();
        }
        s0 s0Var2 = this.T;
        s0Var2.getClass();
        return s0Var2;
    }

    @Override // androidx.compose.ui.node.o1
    public androidx.compose.ui.autofill.h getAutofill() {
        return this.M;
    }

    @Override // androidx.compose.ui.node.o1
    public androidx.compose.ui.autofill.m getAutofillManager() {
        return this.N;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.autofill.n getAutofillTree() {
        return this.D;
    }

    @NotNull
    public final g1 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.q2;
    }

    @NotNull
    public final Configuration getConfiguration() {
        return (Configuration) ((androidx.compose.runtime.w2) this.K).getValue();
    }

    @NotNull
    public final androidx.compose.ui.contentcapture.d getContentCaptureManager$ui() {
        return this.A;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.n;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.unit.d getDensity() {
        return (androidx.compose.ui.unit.d) ((androidx.compose.runtime.w2) this.f8144k).getValue();
    }

    @Override // androidx.compose.ui.focus.f0
    public androidx.compose.ui.geometry.c getEmbeddedViewFocusRect() {
        if (isFocused()) {
            androidx.compose.ui.focus.z zVarA = androidx.compose.ui.focus.t.a(((androidx.compose.ui.focus.m) getFocusOwner()).f6964c);
            if (zVarA != null) {
                return androidx.compose.ui.focus.t.b(zVarA);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return androidx.compose.ui.focus.g.a(viewFindFocus, this);
        }
        return null;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.focus.j getFocusOwner() {
        return this.f8146m;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        androidx.compose.ui.geometry.c embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f6993a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.f6994c);
            rect.bottom = Math.round(embeddedViewFocusRect.f6995d);
            return;
        }
        if (Intrinsics.e(((androidx.compose.ui.focus.m) getFocusOwner()).h(6, null, AndroidComposeView$getFocusedRect$1.b), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.text.font.h getFontFamilyResolver() {
        return (androidx.compose.ui.text.font.h) this.X1.getValue();
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.text.font.g getFontLoader() {
        return this.W1;
    }

    public final x1 getFrameEndScheduler$ui() {
        return this.f8139f;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.graphics.g0 getGraphicsContext() {
        return this.C;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.hapticfeedback.a getHapticFeedBack() {
        return this.Z1;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.W.b.c() || !this.f8142i.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.input.b getInputModeManager() {
        return this.a2;
    }

    @NotNull
    public final androidx.compose.ui.layout.v getInsetsListener() {
        return this.u;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.e1;
    }

    @Override // android.view.View, android.view.ViewParent, androidx.compose.ui.node.o1
    @NotNull
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) ((androidx.compose.runtime.w2) this.Y1).getValue();
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.text.intl.b getLocaleList() {
        return (androidx.compose.ui.text.intl.b) this.L.getValue();
    }

    public long getMeasureIteration() {
        androidx.compose.ui.node.t0 t0Var = this.W;
        if (!t0Var.f7878c) {
            androidx.compose.ui.internal.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return t0Var.f7882g;
    }

    @NotNull
    public androidx.compose.ui.modifier.c getModifierLocalManager() {
        return this.b2;
    }

    @Override // androidx.compose.ui.node.o1
    public u getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.layout.s1 getPlacementScope() {
        Function1 function1 = androidx.compose.ui.layout.u1.f7721a;
        return new androidx.compose.ui.layout.u0(this, 1);
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.input.pointer.o getPointerIconService() {
        return this.t2;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final androidx.compose.ui.input.indirect.a m11getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.f8137d;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.spatial.b getRectManager() {
        return this.x;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.runtime.retain.d getRetainedValuesStore() {
        return this.f8141h;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.node.f0 getRoot() {
        return this.v;
    }

    @NotNull
    public androidx.compose.ui.node.v1 getRootForTest() {
        return this;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        androidx.compose.ui.scrollcapture.d dVar;
        if (Build.VERSION.SDK_INT < 31 || (dVar = this.r2) == null) {
            return false;
        }
        return ((Boolean) ((androidx.compose.runtime.w2) dVar.f8210a).getValue()).booleanValue();
    }

    @Override // androidx.compose.ui.node.o1, androidx.compose.ui.node.v1
    @NotNull
    public androidx.compose.ui.semantics.v getSemanticsOwner() {
        return this.y;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.node.h0 getSharedDrawScope() {
        return this.f8138e;
    }

    @Override // androidx.compose.ui.node.o1
    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? v0.f8149a.a(this) : this.S;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.node.q1 getSnapshotObserver() {
        return this.R;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public f2 getSoftwareKeyboardController() {
        j1 j1Var = this.V1;
        if (j1Var != null) {
            return j1Var;
        }
        j1 j1Var2 = new j1(getTextInputService());
        this.V1 = j1Var2;
        return j1Var2;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.text.input.z getTextInputService() {
        androidx.compose.ui.text.input.z zVar = this.T1;
        if (zVar != null) {
            return zVar;
        }
        Function1 function1 = h0.f8055a;
        androidx.compose.ui.text.input.z zVar2 = new androidx.compose.ui.text.input.z(getLegacyTextInputServiceAndroid());
        this.T1 = zVar2;
        return zVar2;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public j2 getTextToolbar() {
        return this.c2;
    }

    public final androidx.compose.ui.node.u1 getUncaughtExceptionHandler$ui() {
        return null;
    }

    @NotNull
    public View getView() {
        return this;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public r2 getViewConfiguration() {
        return this.t;
    }

    public final p getViewTreeOwners() {
        androidx.activity.a.z(this.y1.getValue());
        return null;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public v2 getWindowInfo() {
        return getComposeViewContext().s;
    }

    public final androidx.compose.ui.autofill.c get_autofillManager$ui() {
        return this.N;
    }

    public final androidx.compose.ui.node.n1 i(Function2 function2, Function0 function0, androidx.compose.ui.graphics.layer.b bVar) {
        androidx.compose.runtime.collection.c cVar;
        Reference referencePoll;
        Object obj;
        if (bVar != null) {
            return new o1(bVar, null, this, function2, function0);
        }
        do {
            androidx.work.impl.model.m mVar = this.f2;
            ReferenceQueue referenceQueue = (ReferenceQueue) mVar.b;
            cVar = (androidx.compose.runtime.collection.c) mVar.f12634a;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                cVar.j(referencePoll);
            }
        } while (referencePoll != null);
        do {
            int i2 = cVar.f6311c;
            if (i2 == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) cVar.k(i2 - 1)).get();
        } while (obj == null);
        androidx.compose.ui.node.n1 n1Var = (androidx.compose.ui.node.n1) obj;
        if (n1Var == null) {
            return new o1(getGraphicsContext().a(), getGraphicsContext(), this, function2, function0);
        }
        o1 o1Var = (o1) n1Var;
        androidx.compose.ui.graphics.g0 g0Var = o1Var.b;
        if (g0Var == null) {
            throw androidx.camera.camera2.internal.l.A("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!o1Var.f8103a.s) {
            androidx.compose.ui.internal.a.a("layer should have been released before reuse");
        }
        o1Var.f8103a = g0Var.a();
        o1Var.f8108g = false;
        o1Var.f8105d = function2;
        o1Var.f8106e = function0;
        o1Var.q = false;
        o1Var.r = false;
        o1Var.s = true;
        androidx.compose.ui.graphics.n0.d(o1Var.f8109h);
        float[] fArr = o1Var.f8110i;
        if (fArr != null) {
            androidx.compose.ui.graphics.n0.d(fArr);
        }
        o1Var.o = androidx.compose.ui.graphics.f1.b;
        o1Var.t = false;
        o1Var.f8107f = 9223372034707292159L;
        o1Var.p = null;
        o1Var.n = 0;
        return n1Var;
    }

    public final void k(androidx.compose.ui.node.f0 f0Var, boolean z) {
        this.W.g(f0Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    public final int l(MotionEvent motionEvent) {
        int actionMasked;
        MotionEvent motionEvent2;
        u uVar;
        removeCallbacks(this.j2);
        try {
            D(motionEvent);
            this.g1 = true;
            u(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.d2;
                boolean z = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                androidx.compose.ui.graphics.layer.a aVar = this.J;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!aVar.f7128a) {
                                ((androidx.collection.u) ((androidx.appcompat.app.w) aVar.f7130d).f330a).a();
                                ((androidx.compose.ui.input.pointer.c) aVar.f7129c).c();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z) {
                            motionEvent2 = motionEvent3;
                        } else {
                            I(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z3 = motionEvent.getToolType(0) == 3;
                if (z || !z3 || actionMasked2 == 3 || actionMasked2 == 9 || !q(motionEvent)) {
                    uVar = this;
                } else {
                    uVar = this;
                    uVar.I(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = uVar.d2;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = uVar.d2;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    androidx.compose.ui.input.pointer.g gVar = uVar.I;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            gVar.f7522c.delete(pointerId);
                            gVar.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = uVar.d2;
                        float x = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = uVar.d2;
                        boolean z4 = (x == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = uVar.d2;
                        boolean z5 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z4 || z5) {
                            if (pointerId >= 0) {
                                gVar.f7522c.delete(pointerId);
                                gVar.b.delete(pointerId);
                            }
                            androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) aVar.f7129c;
                            if (cVar.f7512d) {
                                cVar.f7512d = true;
                            } else {
                                cVar.f7515g.f7544a.g();
                            }
                        }
                    }
                }
                uVar.d2 = MotionEvent.obtainNoHistory(motionEvent);
                int iH = H(motionEvent);
                Trace.endSection();
                uVar.g1 = false;
                return iH;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.g1 = false;
            throw th3;
        }
    }

    public final void n(androidx.compose.ui.node.f0 f0Var) {
        this.W.r(f0Var, false);
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            n((androidx.compose.ui.node.f0) objArr[i3]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.compose.runtime.retain.d dVar;
        Object obj;
        androidx.compose.ui.autofill.a aVar;
        super.onAttachedToWindow();
        setAttached(true);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            setShowLayoutBounds(m1.h());
        }
        this.u.onViewAttachedToWindow(this);
        int i3 = 0;
        if (i2 > 28) {
            if (y2 == null) {
                m mVar = new m(i3);
                y2 = mVar;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (u2 == null) {
                        u2 = Class.forName("android.os.SystemProperties");
                    }
                    if (w2 == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = u2;
                        w2 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    }
                    Method method = w2;
                    if (method != null) {
                        method.invoke(null, mVar);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            androidx.collection.l0 l0Var = x2;
            synchronized (l0Var) {
                l0Var.a(this);
            }
        }
        if (!this.q2) {
            getComposeViewContext().c();
        }
        this.q2 = false;
        n(getRoot());
        m(getRoot());
        getSnapshotObserver().f7864a.e();
        if (f() && (aVar = this.M) != null) {
            androidx.compose.ui.autofill.l.f6871a.a(aVar);
        }
        LifecycleOwner lifecycleOwner = getComposeViewContext().f8042c;
        ViewModelStoreOwner viewModelStoreOwner = getComposeViewContext().f8044e;
        x1 x1Var = this.f8139f;
        if (lifecycleOwner == null || viewModelStoreOwner == null || x1Var == null) {
            dVar = null;
        } else {
            z1 z1Var = (z1) ViewModelProvider.Companion.create$default(ViewModelProvider.INSTANCE, viewModelStoreOwner.get$viewModelStore(), new ViewModelProvider.NewInstanceFactory(), (CreationExtras) null, 4, (Object) null).get(kotlin.jvm.internal.q.a(z1.class));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            androidx.collection.b0 b0Var = z1Var.f8179a;
            Object objB = b0Var.b(id);
            if (objB == null) {
                objB = new androidx.collection.l0(1);
                b0Var.i(id, objB);
            }
            androidx.collection.l0 l0Var2 = (androidx.collection.l0) objB;
            Object[] objArr = l0Var2.f2162a;
            int i4 = l0Var2.b;
            while (true) {
                if (i3 >= i4) {
                    obj = null;
                    break;
                }
                obj = objArr[i3];
                if (!((y1) obj).f8174c) {
                    break;
                } else {
                    i3++;
                }
            }
            y1 y1Var = (y1) obj;
            if (y1Var == null) {
                y1Var = new y1();
                l0Var2.a(y1Var);
            }
            y1Var.f8174c = true;
            this.f8140g = y1Var;
            dVar = y1Var.b;
        }
        if (dVar == null) {
            dVar = androidx.compose.runtime.retain.a.f6645a;
        }
        this.f8141h = dVar;
        Function1 function1 = this.A1;
        if (function1 != null) {
            function1.invoke(getComposeViewContext());
            this.A1 = null;
        }
        Lifecycle lifecycle = getComposeViewContext().f8042c.getLifecycle();
        lifecycle.addObserver(this);
        lifecycle.addObserver(this.A);
        ((androidx.compose.runtime.w2) this.a2.f7454a).setValue(new androidx.compose.ui.input.a(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            e0.f8033a.b(this);
        }
        androidx.compose.ui.autofill.c cVar = this.N;
        if (cVar != null) {
            ((androidx.compose.ui.focus.m) getFocusOwner()).f6968g.a(cVar);
            getSemanticsOwner().f8254d.a(cVar);
        }
        ((androidx.compose.ui.focus.m) getFocusOwner()).f6968g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        androidx.compose.ui.v vVar = (androidx.compose.ui.v) this.U1.get();
        i0 i0Var = (i0) (vVar != null ? vVar.b : null);
        if (i0Var == null) {
            return getLegacyTextInputServiceAndroid().f8492d;
        }
        androidx.compose.ui.v vVar2 = (androidx.compose.ui.v) i0Var.f8059d.get();
        s1 s1Var = (s1) (vVar2 != null ? vVar2.b : null);
        return s1Var != null && (s1Var.f8132e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        K(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection oVar;
        int i2;
        androidx.compose.ui.v vVar = (androidx.compose.ui.v) this.U1.get();
        i0 i0Var = (i0) (vVar != null ? vVar.b : null);
        if (i0Var == null) {
            androidx.compose.ui.text.input.c0 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
            if (legacyTextInputServiceAndroid.f8492d) {
                androidx.compose.ui.text.input.j jVar = legacyTextInputServiceAndroid.f8496h;
                androidx.compose.ui.text.input.y yVar = legacyTextInputServiceAndroid.f8495g;
                int i3 = jVar.f8518e;
                boolean z = jVar.f8515a;
                if (i3 == 1) {
                    i2 = z ? 6 : 0;
                } else if (i3 == 0) {
                    i2 = 1;
                } else if (i3 == 2) {
                    i2 = 2;
                } else if (i3 == 6) {
                    i2 = 5;
                } else if (i3 == 5) {
                    i2 = 7;
                } else if (i3 == 3) {
                    i2 = 3;
                } else if (i3 == 4) {
                    i2 = 4;
                } else {
                    if (i3 != 7) {
                        defpackage.e.f("invalid ImeAction");
                        return null;
                    }
                }
                editorInfo.imeOptions = i2;
                int i4 = jVar.f8517d;
                if (i4 == 1) {
                    editorInfo.inputType = 1;
                } else if (i4 == 2) {
                    editorInfo.inputType = 1;
                    editorInfo.imeOptions = Integer.MIN_VALUE | i2;
                } else if (i4 == 3) {
                    editorInfo.inputType = 2;
                } else if (i4 == 4) {
                    editorInfo.inputType = 3;
                } else if (i4 == 5) {
                    editorInfo.inputType = 17;
                } else if (i4 == 6) {
                    editorInfo.inputType = 33;
                } else if (i4 == 7) {
                    editorInfo.inputType = 129;
                } else if (i4 == 8) {
                    editorInfo.inputType = 18;
                } else {
                    if (i4 != 9) {
                        defpackage.e.f("Invalid Keyboard Type");
                        return null;
                    }
                    editorInfo.inputType = 8194;
                }
                if (!z) {
                    int i5 = editorInfo.inputType;
                    if ((i5 & 1) == 1) {
                        editorInfo.inputType = i5 | 131072;
                        if (i3 == 1) {
                            editorInfo.imeOptions |= 1073741824;
                        }
                    }
                }
                int i6 = editorInfo.inputType;
                if ((i6 & 1) == 1) {
                    int i7 = jVar.b;
                    if (i7 == 1) {
                        editorInfo.inputType = i6 | 4096;
                    } else if (i7 == 2) {
                        editorInfo.inputType = i6 | 8192;
                    } else if (i7 == 3) {
                        editorInfo.inputType = i6 | 16384;
                    }
                    if (jVar.f8516c) {
                        editorInfo.inputType |= MessageValidator.MAX_MESSAGE_LEN;
                    }
                }
                long j2 = yVar.b;
                int i8 = androidx.compose.ui.text.a1.f8308c;
                editorInfo.initialSelStart = (int) (j2 >> 32);
                editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
                androidx.core.view.inputmethod.b.c(editorInfo, yVar.f8540a.b);
                editorInfo.imeOptions |= 33554432;
                if (androidx.emoji2.text.i.d()) {
                    androidx.emoji2.text.i.a().i(editorInfo);
                }
                androidx.compose.ui.text.input.u uVar = new androidx.compose.ui.text.input.u(legacyTextInputServiceAndroid.f8495g, new f.b(legacyTextInputServiceAndroid), legacyTextInputServiceAndroid.f8496h.f8516c);
                legacyTextInputServiceAndroid.f8497i.add(new WeakReference(uVar));
                return uVar;
            }
        } else {
            androidx.compose.ui.v vVar2 = (androidx.compose.ui.v) i0Var.f8059d.get();
            final s1 s1Var = (s1) (vVar2 != null ? vVar2.b : null);
            if (s1Var != null) {
                synchronized (s1Var.f8130c) {
                    if (s1Var.f8132e) {
                        return null;
                    }
                    androidx.compose.foundation.text.input.internal.u uVarA = s1Var.f8129a.a(editorInfo);
                    Function1<androidx.compose.ui.text.input.n, Unit> function1 = new Function1<androidx.compose.ui.text.input.n, Unit>() { // from class: androidx.compose.ui.platform.InputMethodSession$createInputConnection$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.text.input.n nVar = (androidx.compose.ui.text.input.n) obj;
                            androidx.compose.foundation.text.input.internal.u uVar2 = nVar.b;
                            if (uVar2 != null) {
                                uVar2.closeConnection();
                                nVar.b = null;
                            }
                            s1 s1Var2 = s1Var;
                            androidx.compose.runtime.collection.c cVar = s1Var2.f8131d;
                            Object[] objArr = cVar.f6310a;
                            int i9 = cVar.f6311c;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= i9) {
                                    i10 = -1;
                                    break;
                                }
                                if (Intrinsics.e((androidx.compose.ui.node.e2) objArr[i10], nVar)) {
                                    break;
                                }
                                i10++;
                            }
                            if (i10 >= 0) {
                                cVar.k(i10);
                            }
                            if (cVar.f6311c == 0) {
                                ((AndroidPlatformTextInputSession$startInputMethod$2.AnonymousClass1) s1Var2.b).invoke();
                            }
                            return Unit.f87273a;
                        }
                    };
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 34) {
                        oVar = new androidx.compose.ui.text.input.p(uVarA, function1);
                    } else {
                        oVar = i9 >= 25 ? new androidx.compose.ui.text.input.o(uVarA, function1) : new androidx.compose.ui.text.input.n(uVarA, function1);
                    }
                    s1Var.f8131d.b(new androidx.compose.ui.node.e2(oVar));
                    return oVar;
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        androidx.compose.ui.contentcapture.d dVar = this.A;
        dVar.getClass();
        androidx.compose.ui.contentcapture.b.g(dVar, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        androidx.compose.ui.autofill.a aVar;
        super.onDetachedFromWindow();
        setAttached(false);
        this.u.onViewDetachedFromWindow(this);
        View view = this.f8145l;
        if (o() && view != null) {
            removeView(view);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 28) {
            androidx.collection.l0 l0Var = x2;
            synchronized (l0Var) {
                l0Var.j(this);
            }
        }
        getComposeViewContext().b();
        androidx.compose.runtime.snapshots.v vVar = getSnapshotObserver().f7864a;
        androidx.activity.f0 f0Var = vVar.f6784h;
        if (f0Var != null) {
            f0Var.d();
        }
        vVar.a();
        Lifecycle lifecycle = getComposeViewContext().f8042c.getLifecycle();
        lifecycle.removeObserver(this.A);
        lifecycle.removeObserver(this);
        if (f() && (aVar = this.M) != null) {
            androidx.compose.ui.autofill.l.f6871a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        y1 y1Var = this.f8140g;
        if (y1Var != null) {
            y1Var.f8174c = false;
        }
        this.f8140g = null;
        if (i2 >= 31) {
            e0.f8033a.a(this);
        }
        androidx.compose.ui.autofill.c cVar = this.N;
        if (cVar != null) {
            getSemanticsOwner().f8254d.j(cVar);
            ((androidx.compose.ui.focus.m) getFocusOwner()).f6968g.j(cVar);
        }
        androidx.compose.ui.spatial.b rectManager = getRectManager();
        rectManager.f8276f = rectManager.f8273c.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        androidx.compose.ui.spatial.b rectManager2 = getRectManager();
        l lVar = rectManager2.f8278h;
        if (lVar != null) {
            rectManager2.f8272a.removeCallbacks(lVar);
            rectManager2.f8278h = null;
        }
        ((androidx.compose.ui.focus.m) getFocusOwner()).f6968g.j(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (z || hasFocus()) {
            return;
        }
        androidx.compose.ui.focus.m mVar = (androidx.compose.ui.focus.m) getFocusOwner();
        androidx.compose.ui.focus.c.a(mVar.f6964c, true);
        if (mVar.i() != null) {
            androidx.compose.ui.focus.z zVarI = mVar.i();
            mVar.l(null);
            if (zVarI != null) {
                zVarI.b1(FocusStateImpl.Active, FocusStateImpl.Inactive);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.e1 = 0L;
        L();
        int i2 = Build.VERSION.SDK_INT;
        if (32 > i2 || i2 >= 34) {
            return;
        }
        K(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.e1 = 0L;
            this.W.l(this.n2);
            this.U = null;
            L();
            if (this.T != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i4 - i2, i5 - i3);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        androidx.compose.ui.node.t0 t0Var = this.W;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            long jH = h(i2);
            kotlin.u uVar = kotlin.v.b;
            long jH2 = h(i3);
            long jQ = com.facebook.appevents.f.q((int) (jH >>> 32), (int) (jH & 4294967295L), (int) (jH2 >>> 32), (int) (4294967295L & jH2));
            androidx.compose.ui.unit.b bVar = this.U;
            if (bVar == null) {
                this.U = new androidx.compose.ui.unit.b(jQ);
                this.V = false;
            } else if (!androidx.compose.ui.unit.b.c(bVar.f8722a, jQ)) {
                this.V = true;
            }
            t0Var.s(jQ);
            t0Var.n();
            setMeasuredDimension(getRoot().H.p.f7711a, getRoot().H.p.b);
            if (this.T != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().H.p.f7711a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().H.p.b, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        if (!f() || viewStructure == null) {
            return;
        }
        androidx.compose.ui.autofill.c cVar = this.N;
        if (cVar != null) {
            androidx.compose.ui.node.f0 f0Var = cVar.b.f8252a;
            AutofillId autofillId = cVar.f6866g;
            String str = cVar.f6864e;
            androidx.compose.ui.spatial.b bVar = cVar.f6863d;
            androidx.compose.ui.autofill.u.a(viewStructure, f0Var, autofillId, str, bVar);
            Object[] objArr = androidx.collection.u0.f2201a;
            androidx.collection.l0 l0Var = new androidx.collection.l0(2);
            l0Var.a(f0Var);
            l0Var.a(viewStructure);
            while (l0Var.i()) {
                Object objK = l0Var.k(l0Var.b - 1);
                objK.getClass();
                ViewStructure viewStructure2 = (ViewStructure) objK;
                Object objK2 = l0Var.k(l0Var.b - 1);
                objK2.getClass();
                List listN = ((androidx.compose.ui.node.f0) objK2).n();
                int size = listN.size();
                for (int i3 = 0; i3 < size; i3++) {
                    androidx.compose.ui.node.f0 f0Var2 = (androidx.compose.ui.node.f0) ((androidx.compose.runtime.collection.b) listN).get(i3);
                    if (!f0Var2.R && f0Var2.H() && f0Var2.I()) {
                        androidx.compose.ui.semantics.n nVarX = f0Var2.x();
                        if (nVarX != null) {
                            androidx.collection.p0 p0Var = nVarX.f8241a;
                            if (p0Var.b(androidx.compose.ui.semantics.m.f8234g) || p0Var.b(androidx.compose.ui.semantics.m.f8235h) || p0Var.b(androidx.compose.ui.semantics.w.r) || p0Var.b(androidx.compose.ui.semantics.w.s)) {
                                ViewStructure viewStructureD = androidx.compose.ui.autofill.i.d(viewStructure2, androidx.compose.ui.autofill.i.a(viewStructure2));
                                androidx.compose.ui.autofill.u.a(viewStructureD, f0Var2, cVar.f6866g, str, bVar);
                                l0Var.a(f0Var2);
                                l0Var.a(viewStructureD);
                            } else {
                                l0Var.a(f0Var2);
                                l0Var.a(viewStructure2);
                            }
                        } else {
                            l0Var.a(f0Var2);
                            l0Var.a(viewStructure2);
                        }
                    }
                }
            }
        }
        androidx.compose.ui.autofill.a aVar = this.M;
        if (aVar != null) {
            androidx.compose.ui.autofill.d.b(aVar, viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i2) {
        androidx.compose.ui.input.pointer.n nVar;
        int toolType = motionEvent.getToolType(i2);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (nVar = ((r) getPointerIconService()).f8125a) == null) ? super.onResolvePointerIcon(motionEvent, i2) : f0.b(getContext(), nVar);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        androidx.compose.runtime.h hVarV;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(m1.h());
        }
        final y1 y1Var = this.f8140g;
        if (y1Var != null) {
            x1 x1Var = this.f8139f;
            x1Var.getClass();
            w1 w1Var = y1Var.f8173a;
            androidx.compose.runtime.retain.c cVar = w1Var.f8157a;
            if (!cVar.f6647a || cVar.f6648c) {
                return;
            }
            try {
                hVarV = ((f3) x1Var).f8039a.v(new Function0<Unit>() { // from class: androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$RetainedValuesStoreEntry$stopRetainingExitedValues$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        androidx.compose.runtime.retain.c cVar2 = y1Var.f8173a.f8157a;
                        if (!cVar2.b) {
                            if (cVar2.f6648c) {
                                androidx.compose.runtime.retain.impl.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                            }
                            cVar2.a();
                            cVar2.f6648c = true;
                        }
                        return Unit.f87273a;
                    }
                });
            } catch (CancellationException unused) {
                androidx.compose.runtime.retain.c cVar2 = w1Var.f8157a;
                if (!cVar2.b) {
                    if (cVar2.f6648c) {
                        androidx.compose.runtime.retain.impl.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    cVar2.a();
                    cVar2.f6648c = true;
                }
                hVarV = null;
            }
            androidx.compose.runtime.h hVar = y1Var.f8175d;
            if (hVar != null) {
                hVar.cancel();
            }
            y1Var.f8175d = hVarV;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        LayoutDirection layoutDirection;
        if (this.f8136c) {
            int[] iArr = androidx.compose.ui.focus.g.f6956a;
            if (i2 != 0) {
                layoutDirection = i2 != 1 ? null : LayoutDirection.Rtl;
            } else {
                layoutDirection = LayoutDirection.Ltr;
            }
            if (layoutDirection == null) {
                layoutDirection = LayoutDirection.Ltr;
            }
            setLayoutDirection(layoutDirection);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        androidx.compose.ui.scrollcapture.d dVar;
        if (Build.VERSION.SDK_INT < 31 || (dVar = this.r2) == null) {
            return;
        }
        dVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        L();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        y1 y1Var = this.f8140g;
        if (y1Var != null) {
            androidx.compose.runtime.retain.c cVar = y1Var.f8173a.f8157a;
            if (cVar.f6647a && !cVar.f6648c) {
                androidx.compose.runtime.h hVar = y1Var.f8175d;
                if (hVar != null) {
                    hVar.cancel();
                }
                y1Var.f8175d = null;
                return;
            }
            if (cVar.b) {
                return;
            }
            if (!cVar.f6648c) {
                androidx.compose.runtime.retain.impl.a.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!cVar.f6649d.i()) {
                androidx.compose.runtime.retain.impl.a.a("Attempted to start retaining exited values with pending exited values");
            }
            cVar.f6648c = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        ((androidx.compose.runtime.w2) this.a2.f7454a).setValue(new androidx.compose.ui.input.a(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        androidx.compose.ui.contentcapture.d dVar = this.A;
        dVar.getClass();
        androidx.compose.ui.contentcapture.b.h(dVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zH;
        this.p2 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zH = m1.h())) {
            return;
        }
        setShowLayoutBounds(zH);
        m(getRoot());
    }

    public final boolean q(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= x && x <= ((float) getWidth()) && in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= y && y <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.d2) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i2, Rect rect) {
        if (isFocused()) {
            return true;
        }
        androidx.compose.ui.focus.e eVarD = androidx.compose.ui.focus.g.d(i2);
        final int i3 = eVarD != null ? eVarD.f6955a : 7;
        Boolean boolH = ((androidx.compose.ui.focus.m) getFocusOwner()).h(i3, rect != null ? new androidx.compose.ui.geometry.c(rect.left, rect.top, rect.right, rect.bottom) : null, new Function1<androidx.compose.ui.focus.z, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$requestFocusBypassUnfocusableComposeView$requestFocusWithPrevRect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((androidx.compose.ui.focus.z) obj).h1(i3));
            }
        });
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolH, bool)) {
            return true;
        }
        if (Intrinsics.e(((androidx.compose.ui.focus.m) getFocusOwner()).h(i3, null, new Function1<androidx.compose.ui.focus.z, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$requestFocusBypassUnfocusableComposeView$requestFocusWithoutPrevRect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((androidx.compose.ui.focus.z) obj).h1(i3));
            }
        }), bool)) {
            return true;
        }
        if (hasFocus() && androidx.compose.ui.focus.h0.g(i3)) {
            return ((androidx.compose.ui.focus.m) getFocusOwner()).k(i3);
        }
        return false;
    }

    public final void s(float[] fArr) {
        C();
        androidx.compose.ui.graphics.n0.e(fArr, this.C0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.p1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.p1 & 4294967295L));
        Function1 function1 = h0.f8055a;
        float[] fArr2 = this.A0;
        androidx.compose.ui.graphics.n0.d(fArr2);
        androidx.compose.ui.graphics.n0.f(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        h0.c(fArr, fArr2);
    }

    public void setAccessibilityEventBatchIntervalMillis(long j2) {
        this.z.f8164e = j2;
    }

    public final void setComposeViewContext(@NotNull g1 g1Var) {
        if (getCoroutineContext() != g1Var.b.k() && !((androidx.compose.runtime.collection.b) getRoot().n()).isEmpty()) {
            androidx.compose.ui.internal.a.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            g1 g1Var2 = get_composeViewContext();
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            if (g1Var != g1Var2) {
                if (isAttachedToWindow()) {
                    g1Var2.b();
                    g1Var.c();
                }
                set_composeViewContext(g1Var);
                setCoroutineContext(g1Var.b.k());
            }
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.q2 = z;
    }

    public final void setConfiguration(@NotNull Configuration configuration) {
        ((androidx.compose.runtime.w2) this.K).setValue(configuration);
    }

    public final void setContentCaptureManager$ui(@NotNull androidx.compose.ui.contentcapture.d dVar) {
        this.A = dVar;
    }

    public void setCoroutineContext(@NotNull CoroutineContext coroutineContext) {
        this.n = coroutineContext;
    }

    public final void setFrameEndScheduler$ui(x1 x1Var) {
        this.f8139f = x1Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j2) {
        this.e1 = j2;
    }

    public final void setOnReadyForComposition(@NotNull Function1<? super g1, Unit> function1) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.q2) {
            function1.invoke(getComposeViewContext());
        } else {
            this.A1 = function1;
        }
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m12setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(androidx.compose.ui.input.indirect.a aVar) {
        this.f8137d = aVar;
    }

    @Override // androidx.compose.ui.node.o1
    public void setShowLayoutBounds(boolean z) {
        this.S = z;
    }

    public void setUncaughtExceptionHandler(androidx.compose.ui.node.u1 u1Var) {
        this.W.getClass();
    }

    public final void setUncaughtExceptionHandler$ui(androidx.compose.ui.node.u1 u1Var) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final long t(long j2) {
        C();
        long jB = androidx.compose.ui.graphics.n0.b(j2, this.C0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.p1 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.p1 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void u(boolean z) {
        Function0 function0;
        androidx.compose.ui.node.t0 t0Var = this.W;
        if (t0Var.b.c() || ((androidx.compose.runtime.collection.c) t0Var.f7880e.b).f6311c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    function0 = this.n2;
                } finally {
                    Trace.endSection();
                }
            } else {
                function0 = null;
            }
            if (t0Var.l(function0)) {
                requestLayout();
            }
            t0Var.b(false);
            getRectManager().a();
            if (this.H) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.H = false;
            }
        }
    }

    public final void v(androidx.compose.ui.node.f0 f0Var, long j2) {
        androidx.compose.ui.node.t0 t0Var = this.W;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            t0Var.m(f0Var, j2);
            if (!t0Var.b.c()) {
                t0Var.b(false);
                getRectManager().a();
                if (this.H) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.H = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean w(int i2) {
        if (i2 != 7 && i2 != 8) {
            Integer numC = androidx.compose.ui.focus.g.c(i2);
            if (numC == null) {
                throw androidx.camera.camera2.internal.l.A("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            androidx.compose.ui.focus.z zVarI = ((androidx.compose.ui.focus.m) getFocusOwner()).i();
            if (zVarI == null) {
                defpackage.e.f("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numC2 = androidx.compose.ui.focus.g.c(i2);
            if (numC2 == null) {
                throw androidx.camera.camera2.internal.l.A("Invalid focus direction");
            }
            int iIntValue2 = numC2.intValue();
            androidx.compose.ui.viewinterop.c cVar = androidx.compose.ui.node.k.j(zVarI).p;
            View interopView = cVar != null ? cVar.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !h0.a(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return androidx.compose.ui.focus.g.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    public final void x() {
        androidx.compose.ui.autofill.c cVar;
        if (this.O) {
            getSnapshotObserver().a();
            this.O = false;
        }
        s0 s0Var = this.T;
        if (s0Var != null) {
            g(s0Var);
        }
        if (f() && (cVar = this.N) != null) {
            androidx.collection.c0 c0Var = cVar.f6867h;
            if (c0Var.f2108d == 0 && cVar.f6868i) {
                cVar.f6861a.a();
                cVar.f6868i = false;
            }
            if (c0Var.f2108d != 0) {
                cVar.f6868i = true;
            }
        }
        while (true) {
            androidx.collection.l0 l0Var = this.g2;
            if (!l0Var.i() || l0Var.f(0) == null) {
                return;
            }
            int i2 = l0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                Function0 function0 = (Function0) l0Var.f(i3);
                l0Var.n(i3, null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            l0Var.l(0, i2);
        }
    }

    public final void y(androidx.compose.ui.node.f0 f0Var) {
        y yVar = this.z;
        yVar.u = true;
        if (yVar.m()) {
            yVar.n(f0Var);
        }
        androidx.compose.ui.contentcapture.d dVar = this.A;
        dVar.f6902g = true;
        if (dVar.e()) {
            dVar.f6903h.g(Unit.f87273a);
        }
    }

    public final void z(androidx.compose.ui.node.f0 f0Var, boolean z, boolean z3, boolean z4) {
        androidx.compose.ui.node.f0 f0VarV;
        androidx.compose.ui.node.f0 f0VarV2;
        androidx.compose.ui.node.t0 t0Var = this.W;
        if (!z) {
            if (t0Var.r(f0Var, z3) && z4) {
                F(f0Var);
                return;
            }
            return;
        }
        androidx.compose.ui.node.m mVar = t0Var.b;
        androidx.compose.ui.node.f0 f0Var2 = f0Var.f7809i;
        androidx.compose.ui.node.j0 j0Var = f0Var.H;
        if (f0Var2 == null) {
            androidx.compose.ui.internal.a.c("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i2 = androidx.compose.ui.node.s0.f7875a[j0Var.f7821d.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                t0Var.f7883h.b(new androidx.compose.ui.node.r0(f0Var, true, z3));
                return;
            }
            if (i2 != 5) {
                androidx.work.impl.model.p.j();
                return;
            }
            if (!j0Var.f7822e || z3) {
                j0Var.f7822e = true;
                j0Var.p.v = true;
                if (f0Var.R) {
                    return;
                }
                if ((Intrinsics.e(f0Var.J(), Boolean.TRUE) || androidx.compose.ui.node.t0.i(f0Var)) && ((f0VarV = f0Var.v()) == null || !f0VarV.H.f7822e)) {
                    mVar.a(f0Var, Invalidation.LookaheadMeasurement);
                } else if ((f0Var.I() || androidx.compose.ui.node.t0.j(f0Var)) && ((f0VarV2 = f0Var.v()) == null || !f0VarV2.q())) {
                    mVar.a(f0Var, Invalidation.Measurement);
                }
                if (t0Var.f7879d || !z4) {
                    return;
                }
                F(f0Var);
            }
        }
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public h getAccessibilityManager() {
        return this.B;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public i getClipboard() {
        return this.Q;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public j getClipboardManager() {
        return this.P;
    }

    @Override // androidx.compose.ui.node.o1
    @NotNull
    public androidx.compose.ui.draganddrop.b getDragAndDropManager() {
        return this.o;
    }

    @NotNull
    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public androidx.collection.b0 m13getLayoutNodes() {
        return this.w;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i2;
        layoutParamsGenerateDefaultLayoutParams.height = i3;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i2, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}

package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.ScrollingView;
import androidx.customview.view.AbsSavedState;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.apache.commons.io.FilenameUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, androidx.core.view.t {
    public static final int[] h2 = {R.attr.nestedScrollingEnabled};
    public static final float i2 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean j2 = true;
    public static final boolean k2 = true;
    public static final boolean l2 = true;
    public static final Class[] m2;
    public static final r0 n2;
    public static final t1 o2;
    public boolean A;
    public final float A0;
    public boolean A1;
    public final AccessibilityManager B;
    public ArrayList C;
    public boolean C0;
    public boolean C1;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public z0 H;
    public EdgeEffect I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public a1 M;
    public int N;
    public int O;
    public VelocityTracker P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public final t0 T1;
    public int U;
    public boolean U1;
    public g1 V;
    public y1 V1;
    public final int W;
    public final int[] W1;
    public androidx.core.view.u X1;
    public final int[] Y1;
    public final int[] Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11347a;
    public final int[] a2;
    public final n1 b;
    public final ArrayList b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l1 f11348c;
    public final int c0;
    public final v1 c1;
    public final q0 c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SavedState f11349d;
    public boolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.node.w1 f11350e;
    public a0 e1;
    public int e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.impl.model.z f11351f;
    public int f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.impl.model.m f11352g;
    public final androidx.compose.runtime.composer.gapbuffer.changelist.m0 g1;
    public final s0 g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f11354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f11355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f11356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f11357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v0 f11358m;
    public d1 n;
    public final ArrayList o;
    public final ArrayList p;
    public final float p0;
    public final s1 p1;
    public final ArrayList q;
    public h1 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public i1 x1;
    public boolean y;
    public ArrayList y1;
    public int z;

    static {
        Class cls = Integer.TYPE;
        m2 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        n2 = new r0();
        o2 = new t1();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i3) {
        float fA;
        TypedArray typedArray;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i3);
        this.b = new n1(this);
        this.f11348c = new l1(this);
        this.f11352g = new androidx.work.impl.model.m(4);
        this.f11354i = new q0(this, 0);
        this.f11355j = new Rect();
        this.f11356k = new Rect();
        this.f11357l = new RectF();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.v = 0;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        this.H = o2;
        this.M = new m();
        this.N = 0;
        this.O = -1;
        this.p0 = Float.MIN_VALUE;
        this.A0 = Float.MIN_VALUE;
        int i4 = 1;
        this.C0 = true;
        this.c1 = new v1(this);
        this.g1 = l2 ? new androidx.compose.runtime.composer.gapbuffer.changelist.m0() : null;
        s1 s1Var = new s1();
        s1Var.f11550a = -1;
        s1Var.b = 0;
        s1Var.f11551c = 0;
        s1Var.f11552d = 1;
        s1Var.f11553e = 0;
        s1Var.f11554f = false;
        s1Var.f11555g = false;
        s1Var.f11556h = false;
        s1Var.f11557i = false;
        s1Var.f11558j = false;
        s1Var.f11559k = false;
        this.p1 = s1Var;
        this.A1 = false;
        this.C1 = false;
        t0 t0Var = new t0(this);
        this.T1 = t0Var;
        this.U1 = false;
        this.W1 = new int[2];
        this.Y1 = new int[2];
        this.Z1 = new int[2];
        this.a2 = new int[2];
        this.b2 = new ArrayList();
        this.c2 = new q0(this, i4);
        this.e2 = 0;
        this.f2 = 0;
        this.g2 = new s0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.U = viewConfiguration.getScaledTouchSlop();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            Method method = androidx.core.view.y0.f10013a;
            fA = androidx.compose.ui.platform.coreshims.b.b(viewConfiguration);
        } else {
            fA = androidx.core.view.y0.a(viewConfiguration, context);
        }
        this.p0 = fA;
        this.A0 = i5 >= 26 ? androidx.compose.ui.platform.coreshims.b.c(viewConfiguration) : androidx.core.view.y0.a(viewConfiguration, context);
        this.W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11347a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.M.f11380a = t0Var;
        this.f11350e = new androidx.compose.ui.node.w1(new s0(this));
        this.f11351f = new androidx.work.impl.model.z(new t0(this));
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        if ((i5 >= 26 ? androidx.core.view.r0.a(this) : 0) == 0 && i5 >= 26) {
            androidx.core.view.r0.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new y1(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.recyclerview.c.RecyclerView, i3, 0);
        androidx.core.view.x0.n(this, context, androidx.recyclerview.c.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i3);
        String string = typedArrayObtainStyledAttributes.getString(androidx.recyclerview.c.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(androidx.recyclerview.c.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f11353h = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.c.RecyclerView_android_clipToPadding, true);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.c.RecyclerView_fastScrollEnabled, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.c.RecyclerView_fastScrollVerticalThumbDrawable);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.c.RecyclerView_fastScrollVerticalTrackDrawable);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.c.RecyclerView_fastScrollHorizontalThumbDrawable);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.c.RecyclerView_fastScrollHorizontalTrackDrawable);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                com.google.gson.internal.c.t("Trying to set fast scroller without both required drawables.".concat(F()));
                throw null;
            }
            Resources resources = getContext().getResources();
            typedArray = typedArrayObtainStyledAttributes;
            new x(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(androidx.recyclerview.b.fastscroll_default_thickness), resources.getDimensionPixelSize(androidx.recyclerview.b.fastscroll_minimum_range), resources.getDimensionPixelOffset(androidx.recyclerview.b.fastscroll_margin));
        } else {
            typedArray = typedArrayObtainStyledAttributes;
        }
        typedArray.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(CLConstants.DOT_SALT_DELIMETER)) {
                    strTrim = RecyclerView.class.getPackage().getName() + FilenameUtils.EXTENSION_SEPARATOR + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(d1.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(m2);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i3), 0};
                    } catch (NoSuchMethodException e2) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e3) {
                            e3.initCause(e2);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e3);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((d1) constructor.newInstance(objArr));
                } catch (ClassCastException e4) {
                    androidx.core.view.d2.e(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e4);
                    throw null;
                } catch (ClassNotFoundException e5) {
                    androidx.core.view.d2.e(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e5);
                    throw null;
                } catch (IllegalAccessException e6) {
                    androidx.core.view.d2.e(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e6);
                    throw null;
                } catch (InstantiationException e7) {
                    androidx.core.view.d2.e(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                } catch (InvocationTargetException e8) {
                    androidx.core.view.d2.e(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e8);
                    throw null;
                }
            }
        }
        int[] iArr = h2;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        androidx.core.view.x0.n(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i3);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(androidx.customview.poolingcontainer.a.b, Boolean.TRUE);
    }

    public static RecyclerView K(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            RecyclerView recyclerViewK = K(viewGroup.getChildAt(i3));
            if (recyclerViewK != null) {
                return recyclerViewK;
            }
        }
        return null;
    }

    public static int Q(View view) {
        w1 w1VarS = S(view);
        if (w1VarS != null) {
            return w1VarS.o();
        }
        return -1;
    }

    public static w1 S(View view) {
        if (view == null) {
            return null;
        }
        return ((e1) view.getLayoutParams()).f11439a;
    }

    public static void T(Rect rect, View view) {
        e1 e1Var = (e1) view.getLayoutParams();
        Rect rect2 = e1Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) e1Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin);
    }

    private androidx.core.view.u getScrollingChildHelper() {
        if (this.X1 == null) {
            this.X1 = new androidx.core.view.u(this);
        }
        return this.X1;
    }

    public static void n(w1 w1Var) {
        WeakReference weakReference = w1Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == w1Var.f11577a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            w1Var.b = null;
        }
    }

    public static int r(int i3, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i4) {
        if (i3 > 0 && edgeEffect != null && com.payu.crashlogger.e.w(edgeEffect) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            int iRound = Math.round(com.payu.crashlogger.e.O(edgeEffect, ((-i3) * 4.0f) / i4, 0.5f) * ((-i4) / 4.0f));
            if (iRound != i3) {
                edgeEffect.finish();
            }
            return i3 - iRound;
        }
        if (i3 >= 0 || edgeEffect2 == null || com.payu.crashlogger.e.w(edgeEffect2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return i3;
        }
        float f2 = i4;
        int iRound2 = Math.round(com.payu.crashlogger.e.O(edgeEffect2, (i3 * 4.0f) / f2, 0.5f) * (f2 / 4.0f));
        if (iRound2 != i3) {
            edgeEffect2.finish();
        }
        return i3 - iRound2;
    }

    public final void A(int i3, int i4) {
        this.G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i3, scrollY - i4);
        i1 i1Var = this.x1;
        if (i1Var != null) {
            i1Var.d(this, i3, i4);
        }
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((i1) this.y1.get(size)).d(this, i3, i4);
            }
        }
        this.G--;
    }

    public final void A0(boolean z) {
        if (this.v < 1) {
            this.v = 1;
        }
        if (!z && !this.x) {
            this.w = false;
        }
        if (this.v == 1) {
            if (z && this.w && !this.x && this.n != null && this.f11358m != null) {
                v();
            }
            if (!this.x) {
                this.w = false;
            }
        }
        this.v--;
    }

    public final void B() {
        if (this.L != null) {
            return;
        }
        ((t1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.f11353h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void B0(int i3) {
        getScrollingChildHelper().h(i3);
    }

    public final void C() {
        if (this.I != null) {
            return;
        }
        ((t1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.I = edgeEffect;
        if (this.f11353h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void C0() {
        r1 r1Var;
        setScrollState(0);
        v1 v1Var = this.c1;
        v1Var.f11575g.removeCallbacks(v1Var);
        v1Var.f11571c.abortAnimation();
        d1 d1Var = this.n;
        if (d1Var == null || (r1Var = d1Var.f11422e) == null) {
            return;
        }
        r1Var.m();
    }

    public final void D() {
        if (this.K != null) {
            return;
        }
        ((t1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.f11353h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void E() {
        if (this.J != null) {
            return;
        }
        ((t1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.f11353h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String F() {
        return " " + super.toString() + ", adapter:" + this.f11358m + ", layout:" + this.n + ", context:" + getContext();
    }

    public final void G(s1 s1Var) {
        if (getScrollState() != 2) {
            s1Var.getClass();
            return;
        }
        OverScroller overScroller = this.c1.f11571c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        s1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View H(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean I(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            h1 h1Var = (h1) arrayList.get(i3);
            if (h1Var.b(this, motionEvent) && action != 3) {
                this.r = h1Var;
                return true;
            }
        }
        return false;
    }

    public final void J(int[] iArr) {
        androidx.work.impl.model.z zVar = this.f11351f;
        int iN = zVar.n();
        if (iN == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < iN; i5++) {
            w1 w1VarS = S(zVar.l(i5));
            if (!w1VarS.N()) {
                int iS = w1VarS.s();
                if (iS < i3) {
                    i3 = iS;
                }
                if (iS > i4) {
                    i4 = iS;
                }
            }
        }
        iArr[0] = i3;
        iArr[1] = i4;
    }

    public final w1 L(int i3) {
        w1 w1Var = null;
        if (this.D) {
            return null;
        }
        androidx.work.impl.model.z zVar = this.f11351f;
        int iC = zVar.C();
        for (int i4 = 0; i4 < iC; i4++) {
            w1 w1VarS = S(zVar.B(i4));
            if (w1VarS != null && !w1VarS.z() && O(w1VarS) == i3) {
                if (!((ArrayList) zVar.f12686d).contains(w1VarS.f11577a)) {
                    return w1VarS;
                }
                w1Var = w1VarS;
            }
        }
        return w1Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    public final w1 M(int i3, boolean z) {
        androidx.work.impl.model.z zVar = this.f11351f;
        int iC = zVar.C();
        w1 w1Var = null;
        for (int i4 = 0; i4 < iC; i4++) {
            w1 w1VarS = S(zVar.B(i4));
            if (w1VarS != null && !w1VarS.z()) {
                if (z) {
                    if (w1VarS.f11578c != i3) {
                        continue;
                    } else {
                        if (((ArrayList) zVar.f12686d).contains(w1VarS.f11577a)) {
                            return w1VarS;
                        }
                        w1Var = w1VarS;
                    }
                } else if (w1VarS.s() != i3) {
                    continue;
                } else {
                    if (((ArrayList) zVar.f12686d).contains(w1VarS.f11577a)) {
                        return w1VarS;
                    }
                    w1Var = w1VarS;
                }
            }
        }
        return w1Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public boolean N(int i3, int i4) {
        int iMax;
        int i5;
        d1 d1Var = this.n;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (!this.x) {
            int iP = d1Var.p();
            boolean zQ = this.n.q();
            int i6 = this.W;
            if (iP == 0 || Math.abs(i3) < i6) {
                i3 = 0;
            }
            if (!zQ || Math.abs(i4) < i6) {
                i4 = 0;
            }
            if (i3 != 0 || i4 != 0) {
                if (i3 == 0) {
                    iMax = 0;
                } else {
                    EdgeEffect edgeEffect = this.I;
                    if (edgeEffect == null || com.payu.crashlogger.e.w(edgeEffect) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        EdgeEffect edgeEffect2 = this.K;
                        if (edgeEffect2 == null || com.payu.crashlogger.e.w(edgeEffect2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            iMax = 0;
                        } else if (v0(this.K, i3, getWidth())) {
                            this.K.onAbsorb(i3);
                            i3 = 0;
                        }
                    } else {
                        int i7 = -i3;
                        if (v0(this.I, i7, getWidth())) {
                            this.I.onAbsorb(i7);
                            i3 = 0;
                        }
                    }
                    iMax = i3;
                    i3 = 0;
                }
                if (i4 == 0) {
                    i5 = i4;
                    i4 = 0;
                } else {
                    EdgeEffect edgeEffect3 = this.J;
                    if (edgeEffect3 == null || com.payu.crashlogger.e.w(edgeEffect3) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        EdgeEffect edgeEffect4 = this.L;
                        if (edgeEffect4 == null || com.payu.crashlogger.e.w(edgeEffect4) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            i5 = i4;
                            i4 = 0;
                        } else if (v0(this.L, i4, getHeight())) {
                            this.L.onAbsorb(i4);
                            i4 = 0;
                        }
                    } else {
                        int i8 = -i4;
                        if (v0(this.J, i8, getHeight())) {
                            this.J.onAbsorb(i8);
                            i4 = 0;
                        }
                    }
                    i5 = 0;
                }
                v1 v1Var = this.c1;
                int i9 = this.c0;
                if (iMax != 0 || i4 != 0) {
                    int i10 = -i9;
                    iMax = Math.max(i10, Math.min(iMax, i9));
                    i4 = Math.max(i10, Math.min(i4, i9));
                    v1Var.a(iMax, i4);
                }
                if (i3 != 0 || i5 != 0) {
                    float f2 = i3;
                    float f3 = i5;
                    if (!dispatchNestedPreFling(f2, f3)) {
                        boolean z = iP != 0 || zQ;
                        dispatchNestedFling(f2, f3, z);
                        g1 g1Var = this.V;
                        if (g1Var == null || !g1Var.a(i3, i5)) {
                            if (z) {
                                if (zQ) {
                                    iP = (iP == true ? 1 : 0) | 2;
                                }
                                getScrollingChildHelper().g(iP, 1);
                                int i11 = -i9;
                                v1Var.a(Math.max(i11, Math.min(i3, i9)), Math.max(i11, Math.min(i5, i9)));
                                return true;
                            }
                        }
                        return true;
                    }
                } else if (iMax != 0 || i4 != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int O(w1 w1Var) {
        if (w1Var.u(524) || !w1Var.w()) {
            return -1;
        }
        int i3 = w1Var.f11578c;
        ArrayList arrayList = (ArrayList) this.f11350e.f7905d;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            a aVar = (a) arrayList.get(i4);
            int i5 = aVar.f11372a;
            if (i5 != 1) {
                if (i5 == 2) {
                    int i6 = aVar.b;
                    if (i6 <= i3) {
                        int i7 = aVar.f11374d;
                        if (i6 + i7 > i3) {
                            return -1;
                        }
                        i3 -= i7;
                    } else {
                        continue;
                    }
                } else if (i5 == 8) {
                    int i8 = aVar.b;
                    if (i8 == i3) {
                        i3 = aVar.f11374d;
                    } else {
                        if (i8 < i3) {
                            i3--;
                        }
                        if (aVar.f11374d <= i3) {
                            i3++;
                        }
                    }
                }
            } else if (aVar.b <= i3) {
                i3 += aVar.f11374d;
            }
        }
        return i3;
    }

    public final long P(w1 w1Var) {
        return this.f11358m.b ? w1Var.q() : w1Var.f11578c;
    }

    public final w1 R(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return S(view);
        }
        retrofit2.b.b("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect U(View view) {
        e1 e1Var = (e1) view.getLayoutParams();
        boolean z = e1Var.f11440c;
        Rect rect = e1Var.b;
        if (z) {
            s1 s1Var = this.p1;
            if (!s1Var.f11555g || (!e1Var.b() && !e1Var.e())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.p;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Rect rect2 = this.f11355j;
                    rect2.set(0, 0, 0, 0);
                    ((b1) arrayList.get(i3)).c(rect2, view, this, s1Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                e1Var.f11440c = false;
                return rect;
            }
        }
        return rect;
    }

    public final b1 V(int i3) {
        int itemDecorationCount = getItemDecorationCount();
        if (i3 >= 0 && i3 < itemDecorationCount) {
            return (b1) this.p.get(i3);
        }
        throw new IndexOutOfBoundsException(i3 + " is an invalid index for size " + itemDecorationCount);
    }

    public final boolean W() {
        return !this.u || this.D || this.f11350e.t();
    }

    public final void X() {
        if (this.p.size() == 0) {
            return;
        }
        d1 d1Var = this.n;
        if (d1Var != null) {
            d1Var.n("Cannot invalidate item decorations during a scroll or layout");
        }
        a0();
        requestLayout();
    }

    public final boolean Y() {
        return this.F > 0;
    }

    public final void Z(int i3) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.D0(i3);
        awakenScrollBars();
    }

    public final void a0() {
        androidx.work.impl.model.z zVar = this.f11351f;
        int iC = zVar.C();
        for (int i3 = 0; i3 < iC; i3++) {
            ((e1) zVar.B(i3).getLayoutParams()).f11440c = true;
        }
        ArrayList arrayList = this.f11348c.f11506c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            e1 e1Var = (e1) ((w1) arrayList.get(i4)).f11577a.getLayoutParams();
            if (e1Var != null) {
                e1Var.f11440c = true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i3, int i4) {
        d1 d1Var = this.n;
        if (d1Var != null) {
            d1Var.getClass();
        }
        super.addFocusables(arrayList, i3, i4);
    }

    public final void b0(int i3, int i4, boolean z) {
        int i5 = i3 + i4;
        androidx.work.impl.model.z zVar = this.f11351f;
        int iC = zVar.C();
        for (int i6 = 0; i6 < iC; i6++) {
            w1 w1VarS = S(zVar.B(i6));
            if (w1VarS != null && !w1VarS.N()) {
                int i7 = w1VarS.f11578c;
                s1 s1Var = this.p1;
                if (i7 >= i5) {
                    w1VarS.E(-i4, z);
                    s1Var.f11554f = true;
                } else if (i7 >= i3) {
                    w1VarS.n(i3 - 1, -i4, z);
                    s1Var.f11554f = true;
                }
            }
        }
        l1 l1Var = this.f11348c;
        ArrayList arrayList = l1Var.f11506c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w1 w1Var = (w1) arrayList.get(size);
            if (w1Var != null) {
                int i8 = w1Var.f11578c;
                if (i8 >= i5) {
                    w1Var.E(-i4, z);
                } else if (i8 >= i3) {
                    w1Var.h(8);
                    l1Var.h(size);
                }
            }
        }
        requestLayout();
    }

    public final void c0() {
        this.F++;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e1) && this.n.r((e1) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        d1 d1Var = this.n;
        if (d1Var != null && d1Var.p()) {
            return this.n.v(this.p1);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        d1 d1Var = this.n;
        if (d1Var != null && d1Var.p()) {
            return this.n.w(this.p1);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        d1 d1Var = this.n;
        if (d1Var != null && d1Var.p()) {
            return this.n.x(this.p1);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        d1 d1Var = this.n;
        if (d1Var != null && d1Var.q()) {
            return this.n.y(this.p1);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        d1 d1Var = this.n;
        if (d1Var != null && d1Var.q()) {
            return this.n.z(this.p1);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        d1 d1Var = this.n;
        if (d1Var != null && d1Var.q()) {
            return this.n.A(this.p1);
        }
        return 0;
    }

    public final void d0(boolean z) {
        int i3;
        AccessibilityManager accessibilityManager;
        int i4 = this.F - 1;
        this.F = i4;
        if (i4 < 1) {
            this.F = 0;
            if (z) {
                int i5 = this.z;
                this.z = 0;
                if (i5 != 0 && (accessibilityManager = this.B) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(Barcode.FORMAT_PDF417);
                    in.swiggy.android.feature.home.bookinghud.f.U(accessibilityEventObtain, i5);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.b2;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    w1 w1Var = (w1) arrayList.get(size);
                    if (w1Var.f11577a.getParent() == this && !w1Var.N() && (i3 = w1Var.q) != -1) {
                        View view = w1Var.f11577a;
                        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                        view.setImportantForAccessibility(i3);
                        w1Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return getScrollingChildHelper().a(f2, f3, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i3, iArr, i4, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return getScrollingChildHelper().d(i3, i4, i5, i6, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            ((b1) arrayList.get(i3)).e(canvas, this, this.p1);
        }
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f11353h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            EdgeEffect edgeEffect2 = this.I;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f11353h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.J;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f11353h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.K;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f11353h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.M == null || arrayList.size() <= 0 || !this.M.g()) ? z : true) {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j3) {
        return super.drawChild(canvas, view, j3);
    }

    public final void e0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.O) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.O = motionEvent.getPointerId(i3);
            int x = (int) (motionEvent.getX(i3) + 0.5f);
            this.S = x;
            this.Q = x;
            int y = (int) (motionEvent.getY(i3) + 0.5f);
            this.T = y;
            this.R = y;
        }
    }

    public final void f(w1 w1Var) {
        View view = w1Var.f11577a;
        boolean z = view.getParent() == this;
        this.f11348c.m(R(view));
        boolean zB = w1Var.B();
        androidx.work.impl.model.z zVar = this.f11351f;
        if (zB) {
            zVar.d(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            zVar.c(view, -1, true);
            return;
        }
        int iIndexOfChild = ((t0) zVar.b).f11563a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            com.facebook.appevents.h.g(view, "view is not a child, cannot hide ");
        } else {
            ((f) zVar.f12685c).h(iIndexOfChild);
            zVar.G(view);
        }
    }

    public final void f0() {
        if (this.U1 || !this.s) {
            return;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        postOnAnimation(this.c2);
        this.U1 = true;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0165  */
    /* JADX WARN: Code duplicated, block: B:137:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x018c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i3) {
        View viewF0;
        int i4;
        byte b;
        boolean z;
        this.n.getClass();
        boolean z2 = true;
        boolean z3 = (this.f11358m == null || this.n == null || Y() || this.x) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        s1 s1Var = this.p1;
        l1 l1Var = this.f11348c;
        if (z3 && (i3 == 2 || i3 == 1)) {
            if (this.n.q()) {
                if (focusFinder.findNextFocus(this, view, i3 == 2 ? 130 : 33) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z && this.n.p()) {
                z = focusFinder.findNextFocus(this, view, (this.n.R() == 1) ^ (i3 == 2) ? 66 : 17) == null;
            }
            if (z) {
                s();
                if (H(view) != null) {
                    z0();
                    this.n.f0(view, i3, l1Var, s1Var);
                    A0(false);
                }
                return null;
            }
            viewF0 = focusFinder.findNextFocus(this, view, i3);
            if (viewF0 == null) {
            }
            if (viewF0 != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                return viewF0;
            }
            return super.focusSearch(view, i3);
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i3);
        if (viewFindNextFocus == null && z3) {
            s();
            if (H(view) != null) {
                z0();
                viewF0 = this.n.f0(view, i3, l1Var, s1Var);
                A0(false);
            }
            return null;
        }
        viewF0 = viewFindNextFocus;
        if (viewF0 == null && !viewF0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i3);
            }
            q0(viewF0, null);
            return view;
        }
        if (viewF0 != null || viewF0 == this || viewF0 == view) {
            z2 = false;
        } else if (H(viewF0) == null) {
            z2 = false;
        } else if (view != null && H(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f11355j;
            rect.set(0, 0, width, height);
            int width2 = viewF0.getWidth();
            int height2 = viewF0.getHeight();
            Rect rect2 = this.f11356k;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewF0, rect2);
            int i5 = this.n.R() == 1 ? -1 : 1;
            int i6 = rect.left;
            int i7 = rect2.left;
            if ((i6 < i7 || rect.right <= i7) && rect.right < rect2.right) {
                i4 = 1;
            } else {
                int i8 = rect.right;
                int i9 = rect2.right;
                i4 = ((i8 > i9 || i6 >= i9) && i6 > i7) ? -1 : 0;
            }
            int i10 = rect.top;
            int i11 = rect2.top;
            if ((i10 < i11 || rect.bottom <= i11) && rect.bottom < rect2.bottom) {
                b = 1;
            } else {
                int i12 = rect.bottom;
                int i13 = rect2.bottom;
                b = ((i12 > i13 || i10 >= i13) && i10 > i11) ? (byte) -1 : (byte) 0;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 17) {
                        if (i3 != 33) {
                            if (i3 != 66) {
                                if (i3 != 130) {
                                    androidx.compose.runtime.f.i("Invalid direction: ", i3, F());
                                    return null;
                                }
                                if (b <= 0) {
                                    z2 = false;
                                }
                            } else if (i4 <= 0) {
                                z2 = false;
                            }
                        } else if (b >= 0) {
                            z2 = false;
                        }
                    } else if (i4 >= 0) {
                        z2 = false;
                    }
                } else if (b <= 0 && (b != 0 || i4 * i5 <= 0)) {
                    z2 = false;
                }
            } else if (b >= 0 && (b != 0 || i4 * i5 >= 0)) {
                z2 = false;
            }
        }
        if (z2) {
            return viewF0;
        }
        return super.focusSearch(view, i3);
    }

    public final void g0() {
        boolean z;
        boolean z2 = this.D;
        androidx.compose.ui.node.w1 w1Var = this.f11350e;
        boolean z3 = false;
        if (z2) {
            w1Var.B((ArrayList) w1Var.f7905d);
            w1Var.B((ArrayList) w1Var.f7906e);
            w1Var.b = 0;
            if (this.E) {
                this.n.l0();
            }
        }
        if (this.M != null && this.n.P0()) {
            w1Var.z();
        } else {
            w1Var.m();
        }
        boolean z4 = this.A1 || this.C1;
        boolean z5 = this.u && this.M != null && ((z = this.D) || z4 || this.n.f11423f) && (!z || this.f11358m.b);
        s1 s1Var = this.p1;
        s1Var.f11558j = z5;
        if (z5 && z4 && !this.D && this.M != null && this.n.P0()) {
            z3 = true;
        }
        s1Var.f11559k = z3;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        d1 d1Var = this.n;
        if (d1Var != null) {
            return d1Var.D();
        }
        defpackage.e.f("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        d1 d1Var = this.n;
        if (d1Var != null) {
            return d1Var.E(getContext(), attributeSet);
        }
        defpackage.e.f("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public v0 getAdapter() {
        return this.f11358m;
    }

    @Override // android.view.View
    public int getBaseline() {
        d1 d1Var = this.n;
        if (d1Var == null) {
            return super.getBaseline();
        }
        d1Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i4) {
        return super.getChildDrawingOrder(i3, i4);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f11353h;
    }

    public y1 getCompatAccessibilityDelegate() {
        return this.V1;
    }

    @NonNull
    public z0 getEdgeEffectFactory() {
        return this.H;
    }

    public a1 getItemAnimator() {
        return this.M;
    }

    public int getItemDecorationCount() {
        return this.p.size();
    }

    public d1 getLayoutManager() {
        return this.n;
    }

    public int getMaxFlingVelocity() {
        return this.c0;
    }

    public int getMinFlingVelocity() {
        return this.W;
    }

    public long getNanoTime() {
        if (l2) {
            return System.nanoTime();
        }
        return 0L;
    }

    public g1 getOnFlingListener() {
        return this.V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.C0;
    }

    @NonNull
    public k1 getRecycledViewPool() {
        return this.f11348c.c();
    }

    public int getScrollState() {
        return this.N;
    }

    public final void h(b1 b1Var) {
        d1 d1Var = this.n;
        if (d1Var != null) {
            d1Var.n("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.p;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(b1Var);
        a0();
        requestLayout();
    }

    public final void h0(boolean z) {
        this.E = z | this.E;
        this.D = true;
        androidx.work.impl.model.z zVar = this.f11351f;
        int iC = zVar.C();
        for (int i3 = 0; i3 < iC; i3++) {
            w1 w1VarS = S(zVar.B(i3));
            if (w1VarS != null && !w1VarS.N()) {
                w1VarS.h(6);
            }
        }
        a0();
        l1 l1Var = this.f11348c;
        ArrayList arrayList = l1Var.f11506c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w1 w1Var = (w1) arrayList.get(i4);
            if (w1Var != null) {
                w1Var.h(6);
                w1Var.g(null);
            }
        }
        v0 v0Var = l1Var.f11511h.f11358m;
        if (v0Var == null || !v0Var.b) {
            l1Var.g();
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i0(w1 w1Var, androidx.compose.material.f1 f1Var) {
        w1Var.J(0, 8192);
        boolean z = this.p1.f11556h;
        androidx.work.impl.model.m mVar = this.f11352g;
        if (z && w1Var.C() && !w1Var.z() && !w1Var.N()) {
            ((androidx.collection.u) mVar.b).f(P(w1Var), w1Var);
        }
        androidx.collection.z0 z0Var = (androidx.collection.z0) mVar.f12634a;
        k2 k2VarA = (k2) z0Var.get(w1Var);
        if (k2VarA == null) {
            k2VarA = k2.a();
            z0Var.put(w1Var, k2VarA);
        }
        k2VarA.b = f1Var;
        k2VarA.f11499a |= 4;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.x;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f10002d;
    }

    public final void j(f1 f1Var) {
        if (this.C == null) {
            this.C = new ArrayList();
        }
        this.C.add(f1Var);
    }

    public final int j0(float f2, int i3) {
        float height = f2 / getHeight();
        float width = i3 / getWidth();
        EdgeEffect edgeEffect = this.I;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (edgeEffect == null || com.payu.crashlogger.e.w(edgeEffect) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect2 = this.K;
            if (edgeEffect2 != null && com.payu.crashlogger.e.w(edgeEffect2) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.K;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float fO = com.payu.crashlogger.e.O(edgeEffect3, width, height);
                    if (com.payu.crashlogger.e.w(this.K) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        this.K.onRelease();
                    }
                    f3 = fO;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.I;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f4 = -com.payu.crashlogger.e.O(edgeEffect4, -width, 1.0f - height);
                if (com.payu.crashlogger.e.w(this.I) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    this.I.onRelease();
                }
                f3 = f4;
            }
            invalidate();
        }
        return Math.round(f3 * getWidth());
    }

    public final void k(h1 h1Var) {
        this.q.add(h1Var);
    }

    public final int k0(float f2, int i3) {
        float width = f2 / getWidth();
        float height = i3 / getHeight();
        EdgeEffect edgeEffect = this.J;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (edgeEffect == null || com.payu.crashlogger.e.w(edgeEffect) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect2 = this.L;
            if (edgeEffect2 != null && com.payu.crashlogger.e.w(edgeEffect2) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.L;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float fO = com.payu.crashlogger.e.O(edgeEffect3, height, 1.0f - width);
                    if (com.payu.crashlogger.e.w(this.L) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        this.L.onRelease();
                    }
                    f3 = fO;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.J;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f4 = -com.payu.crashlogger.e.O(edgeEffect4, -height, width);
                if (com.payu.crashlogger.e.w(this.J) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    this.J.onRelease();
                }
                f3 = f4;
            }
            invalidate();
        }
        return Math.round(f3 * getHeight());
    }

    public final void l(i1 i1Var) {
        if (this.y1 == null) {
            this.y1 = new ArrayList();
        }
        this.y1.add(i1Var);
    }

    public final void l0(b1 b1Var) {
        d1 d1Var = this.n;
        if (d1Var != null) {
            d1Var.n("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.p;
        arrayList.remove(b1Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        a0();
        requestLayout();
    }

    public final void m(String str) {
        if (!Y()) {
            if (this.G > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(F()));
            }
        } else if (str == null) {
            defpackage.e.f("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(F()));
        } else {
            defpackage.e.f(str);
        }
    }

    public final void m0(int i3) {
        int itemDecorationCount = getItemDecorationCount();
        if (i3 >= 0 && i3 < itemDecorationCount) {
            l0(V(i3));
            return;
        }
        throw new IndexOutOfBoundsException(i3 + " is an invalid index for size " + itemDecorationCount);
    }

    public final void n0(f1 f1Var) {
        ArrayList arrayList = this.C;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(f1Var);
    }

    public final void o() {
        androidx.work.impl.model.z zVar = this.f11351f;
        int iC = zVar.C();
        for (int i3 = 0; i3 < iC; i3++) {
            w1 w1VarS = S(zVar.B(i3));
            if (!w1VarS.N()) {
                w1VarS.i();
            }
        }
        l1 l1Var = this.f11348c;
        ArrayList arrayList = l1Var.f11505a;
        ArrayList arrayList2 = l1Var.f11506c;
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((w1) arrayList2.get(i4)).i();
        }
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((w1) arrayList.get(i5)).i();
        }
        ArrayList arrayList3 = l1Var.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i6 = 0; i6 < size3; i6++) {
                ((w1) l1Var.b.get(i6)).i();
            }
        }
    }

    public final void o0(h1 h1Var) {
        this.q.remove(h1Var);
        if (this.r == h1Var) {
            this.r = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.F = 0;
        this.s = true;
        this.u = this.u && !isLayoutRequested();
        this.f11348c.e();
        d1 d1Var = this.n;
        if (d1Var != null) {
            d1Var.f11424g = true;
            d1Var.d0(this);
        }
        this.U1 = false;
        if (l2) {
            ThreadLocal threadLocal = a0.f11375e;
            a0 a0Var = (a0) threadLocal.get();
            this.e1 = a0Var;
            if (a0Var == null) {
                a0 a0Var2 = new a0();
                a0Var2.f11377a = new ArrayList();
                a0Var2.f11379d = new ArrayList();
                this.e1 = a0Var2;
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                a0 a0Var3 = this.e1;
                a0Var3.f11378c = (long) (1.0E9f / refreshRate);
                threadLocal.set(a0Var3);
            }
            this.e1.f11377a.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        a0 a0Var;
        super.onDetachedFromWindow();
        a1 a1Var = this.M;
        if (a1Var != null) {
            a1Var.f();
        }
        C0();
        this.s = false;
        d1 d1Var = this.n;
        if (d1Var != null) {
            d1Var.f11424g = false;
            d1Var.e0(this);
        }
        this.b2.clear();
        removeCallbacks(this.c2);
        this.f11352g.getClass();
        while (k2.f11498d.acquire() != null) {
        }
        l1 l1Var = this.f11348c;
        ArrayList arrayList = l1Var.f11506c;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            androidx.customview.poolingcontainer.a.a(((w1) arrayList.get(i3)).f11577a);
        }
        l1Var.f(l1Var.f11511h.f11358m, false);
        int i4 = androidx.customview.poolingcontainer.a.f10071a;
        Iterator it = new androidx.core.view.a1(this).iterator();
        while (true) {
            androidx.core.view.b1 b1Var = (androidx.core.view.b1) it;
            if (!b1Var.hasNext()) {
                break;
            }
            ArrayList arrayList2 = androidx.customview.poolingcontainer.a.b((View) b1Var.next()).f10072a;
            for (int i5 = kotlin.collections.a0.i(arrayList2); -1 < i5; i5--) {
                ((androidx.compose.ui.platform.k2) arrayList2.get(i5)).f8078a.e();
            }
        }
        if (!l2 || (a0Var = this.e1) == null) {
            return;
        }
        a0Var.f11377a.remove(this);
        this.e1 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((b1) arrayList.get(i3)).d(canvas, this, this.p1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.n != null && !this.x && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.n.q() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.n.p() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.n.q()) {
                    f2 = -axisValue2;
                } else if (this.n.p()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f2 = 0.0f;
                axisValue = 0.0f;
            }
            if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || axisValue != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int i3 = (int) (axisValue * this.p0);
                int i4 = (int) (f2 * this.A0);
                d1 d1Var = this.n;
                if (d1Var == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return false;
                }
                if (!this.x) {
                    int[] iArr = this.a2;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zP = d1Var.p();
                    boolean zQ = this.n.q();
                    int i5 = zQ ? (zP ? 1 : 0) | 2 : zP ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int iJ0 = i3 - j0(y, i3);
                    int iK0 = i4 - k0(x, i4);
                    getScrollingChildHelper().g(i5, 1);
                    if (y(zP ? iJ0 : 0, this.a2, zQ ? iK0 : 0, this.Y1, 1)) {
                        iJ0 -= iArr[0];
                        iK0 -= iArr[1];
                    }
                    s0(zP ? iJ0 : 0, zQ ? iK0 : 0, motionEvent, 1);
                    a0 a0Var = this.e1;
                    if (a0Var != null && (iJ0 != 0 || iK0 != 0)) {
                        a0Var.a(this, iJ0, iK0);
                    }
                    B0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.x) {
            this.r = null;
            if (I(motionEvent)) {
                r0();
                setScrollState(0);
                return true;
            }
            d1 d1Var = this.n;
            if (d1Var != null) {
                boolean zP = d1Var.p();
                boolean zQ = this.n.q();
                if (this.P == null) {
                    this.P = VelocityTracker.obtain();
                }
                this.P.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.y) {
                        this.y = false;
                    }
                    this.O = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.S = x;
                    this.Q = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.T = y;
                    this.R = y;
                    EdgeEffect edgeEffect = this.I;
                    if (edgeEffect == null || com.payu.crashlogger.e.w(edgeEffect) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        com.payu.crashlogger.e.O(this.I, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.K;
                    boolean z3 = z;
                    if (edgeEffect2 != null) {
                        z3 = z;
                        if (com.payu.crashlogger.e.w(edgeEffect2) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            z3 = z;
                            if (!canScrollHorizontally(1)) {
                                com.payu.crashlogger.e.O(this.K, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, motionEvent.getY() / getHeight());
                                z3 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.J;
                    boolean z4 = z3;
                    if (edgeEffect3 != null) {
                        z4 = z3;
                        if (com.payu.crashlogger.e.w(edgeEffect3) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            z4 = z3;
                            if (!canScrollVertically(-1)) {
                                com.payu.crashlogger.e.O(this.J, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, motionEvent.getX() / getWidth());
                                z4 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.L;
                    boolean z5 = z4;
                    if (edgeEffect4 != null) {
                        z5 = z4;
                        if (com.payu.crashlogger.e.w(edgeEffect4) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            z5 = z4;
                            if (!canScrollVertically(1)) {
                                com.payu.crashlogger.e.O(this.L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f - (motionEvent.getX() / getWidth()));
                                z5 = true;
                            }
                        }
                    }
                    if (z5 || this.N == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        B0(1);
                    }
                    int[] iArr = this.Z1;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i3 = zP;
                    if (zQ) {
                        i3 = (zP ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i3, 0);
                } else if (actionMasked == 1) {
                    this.P.clear();
                    B0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.O + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.N != 1) {
                        int i4 = x2 - this.Q;
                        int i5 = y2 - this.R;
                        if (!zP || Math.abs(i4) <= this.U) {
                            z2 = false;
                        } else {
                            this.S = x2;
                            z2 = true;
                        }
                        if (zQ && Math.abs(i5) > this.U) {
                            this.T = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    r0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.O = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.S = x3;
                    this.Q = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.T = y3;
                    this.R = y3;
                } else if (actionMasked == 6) {
                    e0(motionEvent);
                }
                if (this.N == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i3, int i4, int i5, int i6) {
        androidx.core.os.l.a("RV OnLayout");
        v();
        androidx.core.os.l.b();
        this.u = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        d1 d1Var = this.n;
        if (d1Var == null) {
            t(i3, i4);
            return;
        }
        boolean zW = d1Var.W();
        boolean z = false;
        s1 s1Var = this.p1;
        if (zW) {
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            this.n.b.t(i3, i4);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.d2 = z;
            if (z || this.f11358m == null) {
                return;
            }
            if (s1Var.f11552d == 1) {
                w();
            }
            this.n.G0(i3, i4);
            s1Var.f11557i = true;
            x();
            this.n.I0(i3, i4);
            if (this.n.L0()) {
                this.n.G0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                s1Var.f11557i = true;
                x();
                this.n.I0(i3, i4);
            }
            this.e2 = getMeasuredWidth();
            this.f2 = getMeasuredHeight();
            return;
        }
        if (this.t) {
            this.n.b.t(i3, i4);
            return;
        }
        if (this.A) {
            z0();
            c0();
            g0();
            d0(true);
            if (s1Var.f11559k) {
                s1Var.f11555g = true;
            } else {
                this.f11350e.m();
                s1Var.f11555g = false;
            }
            this.A = false;
            A0(false);
        } else if (s1Var.f11559k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        v0 v0Var = this.f11358m;
        if (v0Var != null) {
            s1Var.f11553e = v0Var.e();
        } else {
            s1Var.f11553e = 0;
        }
        z0();
        this.n.b.t(i3, i4);
        A0(false);
        s1Var.f11555g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (Y()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f11349d = savedState;
        super.onRestoreInstanceState(savedState.a());
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f11349d;
        if (savedState2 != null) {
            savedState.b(savedState2);
            return savedState;
        }
        d1 d1Var = this.n;
        if (d1Var != null) {
            savedState.f11359c = d1Var.t0();
            return savedState;
        }
        savedState.f11359c = null;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 == i5 && i4 == i6) {
            return;
        }
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fb A[PHI: r1
  0x00fb: PHI (r1v46 int) = (r1v30 int), (r1v50 int) binds: [B:50:0x00e6, B:55:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zI;
        boolean z;
        if (!this.x && !this.y) {
            h1 h1Var = this.r;
            if (h1Var == null) {
                zI = motionEvent.getAction() == 0 ? false : I(motionEvent);
            } else {
                h1Var.a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.r = null;
                }
                zI = true;
            }
            if (zI) {
                r0();
                setScrollState(0);
                return true;
            }
            d1 d1Var = this.n;
            if (d1Var != null) {
                boolean zP = d1Var.p();
                boolean zQ = this.n.q();
                if (this.P == null) {
                    this.P = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.Z1;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.P.addMovement(motionEventObtain);
                        this.P.computeCurrentVelocity(1000, this.c0);
                        float f2 = zP ? -this.P.getXVelocity(this.O) : 0.0f;
                        float f3 = zQ ? -this.P.getYVelocity(this.O) : 0.0f;
                        if ((f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) || !N((int) f2, (int) f3)) {
                            setScrollState(0);
                        }
                        r0();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.O + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax = this.S - x;
                        int iMax2 = this.T - y;
                        if (this.N != 1) {
                            if (zP) {
                                int i3 = this.U;
                                iMax = iMax > 0 ? Math.max(0, iMax - i3) : Math.min(0, iMax + i3);
                                if (iMax != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            if (zQ) {
                                int i4 = this.U;
                                iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i4) : Math.min(0, iMax2 + i4);
                                if (iMax2 != 0) {
                                    z = true;
                                }
                            }
                            if (z) {
                                setScrollState(1);
                            }
                        }
                        if (this.N == 1) {
                            int[] iArr2 = this.a2;
                            iArr2[0] = 0;
                            iArr2[1] = 0;
                            int iJ0 = iMax - j0(motionEvent.getY(), iMax);
                            int iK0 = iMax2 - k0(motionEvent.getX(), iMax2);
                            boolean zY = y(zP ? iJ0 : 0, this.a2, zQ ? iK0 : 0, this.Y1, 0);
                            int[] iArr3 = this.Y1;
                            if (zY) {
                                iJ0 -= iArr2[0];
                                iK0 -= iArr2[1];
                                iArr[0] = iArr[0] + iArr3[0];
                                iArr[1] = iArr[1] + iArr3[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i5 = iJ0;
                            int i6 = iK0;
                            this.S = x - iArr3[0];
                            this.T = y - iArr3[1];
                            if (s0(zP ? i5 : 0, zQ ? i6 : 0, motionEvent, 0)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            a0 a0Var = this.e1;
                            if (a0Var != null && (i5 != 0 || i6 != 0)) {
                                a0Var.a(this, i5, i6);
                            }
                        }
                    } else if (actionMasked == 3) {
                        r0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.O = motionEvent.getPointerId(actionIndex);
                        int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.S = x2;
                        this.Q = x2;
                        int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.T = y2;
                        this.R = y2;
                    } else if (actionMasked == 6) {
                        e0(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.O = motionEvent.getPointerId(0);
                int x3 = (int) (motionEvent.getX() + 0.5f);
                this.S = x3;
                this.Q = x3;
                int y3 = (int) (motionEvent.getY() + 0.5f);
                this.T = y3;
                this.R = y3;
                int i7 = zP;
                if (zQ) {
                    i7 = (zP ? 1 : 0) | 2;
                }
                getScrollingChildHelper().g(i7, 0);
                this.P.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final void p0(i1 i1Var) {
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            arrayList.remove(i1Var);
        }
    }

    public final void q(int i3, int i4) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.I.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i4 > 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i4 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    public final void q0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f11355j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof e1) {
            e1 e1Var = (e1) layoutParams;
            if (!e1Var.f11440c) {
                Rect rect2 = e1Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.n.A0(this, view, this.f11355j, !this.u, view2 == null);
    }

    public final void r0() {
        VelocityTracker velocityTracker = this.P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        B0(0);
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        w1 w1VarS = S(view);
        if (w1VarS != null) {
            if (w1VarS.B()) {
                w1VarS.l();
            } else if (!w1VarS.N()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(w1VarS);
                com.google.gson.internal.c.o(sb, F());
                return;
            }
        }
        view.clearAnimation();
        u(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        r1 r1Var = this.n.f11422e;
        if ((r1Var == null || !r1Var.d()) && !Y() && view2 != null) {
            q0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.n.A0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((h1) arrayList.get(i3)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.v != 0 || this.x) {
            this.w = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        if (!this.u || this.D) {
            androidx.core.os.l.a("RV FullInvalidate");
            v();
            androidx.core.os.l.b();
            return;
        }
        androidx.compose.ui.node.w1 w1Var = this.f11350e;
        if (w1Var.t()) {
            int i3 = w1Var.b;
            if ((i3 & 4) == 0 || (i3 & 11) != 0) {
                if (w1Var.t()) {
                    androidx.core.os.l.a("RV FullInvalidate");
                    v();
                    androidx.core.os.l.b();
                    return;
                }
                return;
            }
            androidx.core.os.l.a("RV PartialInvalidate");
            z0();
            c0();
            w1Var.z();
            if (!this.w) {
                androidx.work.impl.model.z zVar = this.f11351f;
                int iN = zVar.n();
                for (int i4 = 0; i4 < iN; i4++) {
                    w1 w1VarS = S(zVar.l(i4));
                    if (w1VarS != null && !w1VarS.N() && w1VarS.C()) {
                        v();
                    }
                }
                w1Var.j();
            }
            A0(true);
            d0(true);
            androidx.core.os.l.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7 A[DONT_INVERT, PHI: r7
  0x00f7: PHI (r7v9 boolean) = (r7v7 boolean), (r7v10 boolean) binds: [B:33:0x00de, B:31:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    public final boolean s0(int i3, int i4, MotionEvent motionEvent, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        boolean z;
        s();
        v0 v0Var = this.f11358m;
        int[] iArr = this.a2;
        if (v0Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            t0(i3, i4, iArr);
            i6 = iArr[0];
            i7 = iArr[1];
            i8 = i3 - i6;
            i9 = i4 - i7;
        } else {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if (!this.p.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        z(i6, i7, i8, i9, this.Y1, i5, iArr);
        int i10 = iArr[0];
        int i11 = i8 - i10;
        int i12 = iArr[1];
        int i13 = i9 - i12;
        boolean z2 = (i10 == 0 && i12 == 0) ? false : true;
        int i14 = this.S;
        int[] iArr2 = this.Y1;
        int i15 = iArr2[0];
        this.S = i14 - i15;
        int i16 = this.T;
        int i17 = iArr2[1];
        this.T = i16 - i17;
        int[] iArr3 = this.Z1;
        iArr3[0] = iArr3[0] + i15;
        iArr3[1] = iArr3[1] + i17;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !in.swiggy.android.feature.egregiouscart.d.Z(motionEvent, 8194)) {
                float x = motionEvent.getX();
                float f3 = i11;
                float y = motionEvent.getY();
                float f4 = i13;
                if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    C();
                    f2 = 0.0f;
                    com.payu.crashlogger.e.O(this.I, (-f3) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    f2 = 0.0f;
                    if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        D();
                        com.payu.crashlogger.e.O(this.K, f3 / getWidth(), y / getHeight());
                    } else {
                        z = false;
                    }
                    if (f4 < f2) {
                        E();
                        com.payu.crashlogger.e.O(this.J, (-f4) / getHeight(), x / getWidth());
                    } else if (f4 > f2) {
                        B();
                        com.payu.crashlogger.e.O(this.L, f4 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z || f3 != f2 || f4 != f2) {
                        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (z) {
                        WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = androidx.core.view.x0.f10008a;
                        postInvalidateOnAnimation();
                    }
                }
                z = true;
                if (f4 < f2) {
                    E();
                    com.payu.crashlogger.e.O(this.J, (-f4) / getHeight(), x / getWidth());
                } else if (f4 > f2) {
                    B();
                    com.payu.crashlogger.e.O(this.L, f4 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z) {
                    WeakHashMap weakHashMap4 = androidx.core.view.x0.f10008a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = androidx.core.view.x0.f10008a;
                    postInvalidateOnAnimation();
                }
                z = true;
                if (z) {
                    WeakHashMap weakHashMap6 = androidx.core.view.x0.f10008a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = androidx.core.view.x0.f10008a;
                    postInvalidateOnAnimation();
                }
            }
            q(i3, i4);
        }
        if (i6 != 0 || i7 != 0) {
            A(i6, i7);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i6 == 0 && i7 == 0) ? false : true;
    }

    @Override // android.view.View
    public final void scrollBy(int i3, int i4) {
        d1 d1Var = this.n;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.x) {
            return;
        }
        boolean zP = d1Var.p();
        boolean zQ = this.n.q();
        if (zP || zQ) {
            if (!zP) {
                i3 = 0;
            }
            if (!zQ) {
                i4 = 0;
            }
            s0(i3, i4, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i4) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!Y()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int iS = accessibilityEvent != null ? in.swiggy.android.feature.home.bookinghud.f.s(accessibilityEvent) : 0;
            this.z |= iS != 0 ? iS : 0;
        }
    }

    public void setAccessibilityDelegateCompat(y1 y1Var) {
        this.V1 = y1Var;
        androidx.core.view.x0.o(this, y1Var);
    }

    public void setAdapter(v0 v0Var) {
        setLayoutFrozen(false);
        v0 v0Var2 = this.f11358m;
        n1 n1Var = this.b;
        if (v0Var2 != null) {
            v0Var2.f11568a.unregisterObserver(n1Var);
            this.f11358m.q(this);
        }
        a1 a1Var = this.M;
        if (a1Var != null) {
            a1Var.f();
        }
        d1 d1Var = this.n;
        l1 l1Var = this.f11348c;
        if (d1Var != null) {
            d1Var.x0(l1Var);
            this.n.y0(l1Var);
        }
        l1Var.f11505a.clear();
        l1Var.g();
        androidx.compose.ui.node.w1 w1Var = this.f11350e;
        w1Var.B((ArrayList) w1Var.f7905d);
        w1Var.B((ArrayList) w1Var.f7906e);
        w1Var.b = 0;
        v0 v0Var3 = this.f11358m;
        this.f11358m = v0Var;
        if (v0Var != null) {
            v0Var.v(n1Var);
            v0Var.m(this);
        }
        d1 d1Var2 = this.n;
        if (d1Var2 != null) {
            d1Var2.c0();
        }
        v0 v0Var4 = this.f11358m;
        l1Var.f11505a.clear();
        l1Var.g();
        l1Var.f(v0Var3, true);
        k1 k1VarC = l1Var.c();
        if (v0Var3 != null) {
            k1VarC.b--;
        }
        if (k1VarC.b == 0) {
            k1VarC.a();
        }
        if (v0Var4 != null) {
            k1VarC.b++;
        }
        l1Var.e();
        this.p1.f11554f = true;
        h0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(y0 y0Var) {
        if (y0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f11353h) {
            this.L = null;
            this.J = null;
            this.K = null;
            this.I = null;
        }
        this.f11353h = z;
        super.setClipToPadding(z);
        if (this.u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull z0 z0Var) {
        z0Var.getClass();
        this.H = z0Var;
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    public void setHasFixedSize(boolean z) {
        this.t = z;
    }

    public void setItemAnimator(a1 a1Var) {
        a1 a1Var2 = this.M;
        if (a1Var2 != null) {
            a1Var2.f();
            this.M.f11380a = null;
        }
        this.M = a1Var;
        if (a1Var != null) {
            a1Var.f11380a = this.T1;
        }
    }

    public void setItemViewCacheSize(int i3) {
        l1 l1Var = this.f11348c;
        l1Var.f11508e = i3;
        l1Var.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(d1 d1Var) {
        RecyclerView recyclerView;
        if (d1Var == this.n) {
            return;
        }
        C0();
        d1 d1Var2 = this.n;
        l1 l1Var = this.f11348c;
        if (d1Var2 != null) {
            a1 a1Var = this.M;
            if (a1Var != null) {
                a1Var.f();
            }
            this.n.x0(l1Var);
            this.n.y0(l1Var);
            l1Var.f11505a.clear();
            l1Var.g();
            if (this.s) {
                d1 d1Var3 = this.n;
                d1Var3.f11424g = false;
                d1Var3.e0(this);
            }
            this.n.J0(null);
            this.n = null;
        } else {
            l1Var.f11505a.clear();
            l1Var.g();
        }
        androidx.work.impl.model.z zVar = this.f11351f;
        ((f) zVar.f12685c).g();
        ArrayList arrayList = (ArrayList) zVar.f12686d;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = ((t0) zVar.b).f11563a;
            if (size < 0) {
                break;
            }
            w1 w1VarS = S((View) arrayList.get(size));
            if (w1VarS != null) {
                w1VarS.G(recyclerView);
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.n = d1Var;
        if (d1Var != null) {
            if (d1Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(d1Var);
                retrofit2.b.d(sb, " is already attached to a RecyclerView:", d1Var.b.F());
                return;
            } else {
                d1Var.J0(this);
                if (this.s) {
                    d1 d1Var4 = this.n;
                    d1Var4.f11424g = true;
                    d1Var4.d0(this);
                }
            }
        }
        l1Var.n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            com.google.gson.internal.c.t("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        androidx.core.view.u scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f10002d) {
            ViewGroup viewGroup = scrollingChildHelper.f10001c;
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            androidx.core.view.o0.o(viewGroup);
        }
        scrollingChildHelper.f10002d = z;
    }

    public void setOnFlingListener(g1 g1Var) {
        this.V = g1Var;
    }

    @Deprecated
    public void setOnScrollListener(i1 i1Var) {
        this.x1 = i1Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.C0 = z;
    }

    public void setRecycledViewPool(k1 k1Var) {
        l1 l1Var = this.f11348c;
        RecyclerView recyclerView = l1Var.f11511h;
        l1Var.f(recyclerView.f11358m, false);
        k1 k1Var2 = l1Var.f11510g;
        if (k1Var2 != null) {
            k1Var2.b--;
        }
        l1Var.f11510g = k1Var;
        if (k1Var != null && recyclerView.getAdapter() != null) {
            l1Var.f11510g.b++;
        }
        l1Var.e();
    }

    @Deprecated
    public void setRecyclerListener(m1 m1Var) {
    }

    public void setScrollState(int i3) {
        r1 r1Var;
        if (i3 == this.N) {
            return;
        }
        this.N = i3;
        if (i3 != 2) {
            v1 v1Var = this.c1;
            v1Var.f11575g.removeCallbacks(v1Var);
            v1Var.f11571c.abortAnimation();
            d1 d1Var = this.n;
            if (d1Var != null && (r1Var = d1Var.f11422e) != null) {
                r1Var.m();
            }
        }
        d1 d1Var2 = this.n;
        if (d1Var2 != null) {
            d1Var2.u0(i3);
        }
        i1 i1Var = this.x1;
        if (i1Var != null) {
            i1Var.c(this, i3);
        }
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((i1) this.y1.get(size)).c(this, i3);
            }
        }
    }

    public void setScrollingTouchSlop(int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 != 0) {
            if (i3 == 1) {
                this.U = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
        }
        this.U = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(u1 u1Var) {
        this.f11348c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().g(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.x) {
            m("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                this.x = true;
                this.y = true;
                C0();
                return;
            }
            this.x = false;
            if (this.w && this.n != null && this.f11358m != null) {
                requestLayout();
            }
            this.w = false;
        }
    }

    public final void t(int i3, int i4) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        setMeasuredDimension(d1.s(i3, paddingRight, getMinimumWidth()), d1.s(i4, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(int i3, int i4, int[] iArr) {
        w1 w1Var;
        z0();
        c0();
        androidx.core.os.l.a("RV Scroll");
        s1 s1Var = this.p1;
        G(s1Var);
        l1 l1Var = this.f11348c;
        int iC0 = i3 != 0 ? this.n.C0(i3, l1Var, s1Var) : 0;
        int iE0 = i4 != 0 ? this.n.E0(i4, l1Var, s1Var) : 0;
        androidx.core.os.l.b();
        androidx.work.impl.model.z zVar = this.f11351f;
        int iN = zVar.n();
        for (int i5 = 0; i5 < iN; i5++) {
            View viewL = zVar.l(i5);
            w1 w1VarR = R(viewL);
            if (w1VarR != null && (w1Var = w1VarR.f11584i) != null) {
                View view = w1Var.f11577a;
                int left = viewL.getLeft();
                int top = viewL.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        d0(true);
        A0(false);
        if (iArr != null) {
            iArr[0] = iC0;
            iArr[1] = iE0;
        }
    }

    public final void u(View view) {
        w1 w1VarS = S(view);
        v0 v0Var = this.f11358m;
        if (v0Var != null && w1VarS != null) {
            v0Var.t(w1VarS);
        }
        ArrayList arrayList = this.C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((f1) this.C.get(size)).a(view);
            }
        }
    }

    public final void u0(int i3) {
        if (this.x) {
            return;
        }
        C0();
        d1 d1Var = this.n;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            d1Var.D0(i3);
            awakenScrollBars();
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02af  */
    /* JADX WARN: Code duplicated, block: B:176:0x0384  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:203:0x03de  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:208:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:211:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:214:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:217:0x0402 A[LOOP:4: B:210:0x03ef->B:217:0x0402, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:220:0x040f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0416  */
    /* JADX WARN: Code duplicated, block: B:226:0x0420 A[LOOP:5: B:219:0x040d->B:226:0x0420, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x0423 A[EDGE_INSN: B:227:0x0423->B:228:0x0424 BREAK  A[LOOP:5: B:219:0x040d->B:226:0x0420]] */
    /* JADX WARN: Code duplicated, block: B:229:0x0426  */
    /* JADX WARN: Code duplicated, block: B:257:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0400 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        int i3;
        long j3;
        w1 w1Var;
        View view;
        int i4;
        int iB;
        int i5;
        int iMin;
        w1 w1VarL;
        View view2;
        w1 w1VarL2;
        View view3;
        int i6;
        View viewFindViewById;
        View view4;
        boolean z;
        androidx.collection.z0 z0Var;
        androidx.compose.material.f1 f1Var;
        boolean zK;
        int i7;
        int i8;
        int i9;
        if (this.f11358m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        s1 s1Var = this.p1;
        int i10 = 0;
        s1Var.f11557i = false;
        int i11 = 1;
        Object[] objArr = this.d2 && !(this.e2 == getWidth() && this.f2 == getHeight());
        this.e2 = 0;
        this.f2 = 0;
        this.d2 = false;
        if (s1Var.f11552d == 1) {
            w();
            this.n.F0(this);
            x();
        } else {
            androidx.compose.ui.node.w1 w1Var2 = this.f11350e;
            if ((((ArrayList) w1Var2.f7906e).isEmpty() || ((ArrayList) w1Var2.f7905d).isEmpty()) && !objArr == true && this.n.n == getWidth() && this.n.o == getHeight()) {
                this.n.F0(this);
            } else {
                this.n.F0(this);
                x();
            }
        }
        s1Var.a(4);
        z0();
        c0();
        s1Var.f11552d = 1;
        boolean z2 = s1Var.f11558j;
        androidx.work.impl.model.z zVar = this.f11351f;
        l1 l1Var = this.f11348c;
        androidx.work.impl.model.m mVar = this.f11352g;
        if (z2) {
            int iN = zVar.n() - 1;
            while (iN >= 0) {
                w1 w1VarS = S(zVar.l(iN));
                if (w1VarS.N()) {
                    i8 = i11;
                } else {
                    long jP = P(w1VarS);
                    this.M.getClass();
                    androidx.compose.material.f1 f1Var2 = new androidx.compose.material.f1(i11);
                    f1Var2.b(w1VarS);
                    androidx.collection.u uVar = (androidx.collection.u) mVar.b;
                    i8 = i11;
                    androidx.collection.z0 z0Var2 = (androidx.collection.z0) mVar.f12634a;
                    w1 w1Var3 = (w1) uVar.b(jP);
                    if (w1Var3 == null || w1Var3.N()) {
                        mVar.a(w1VarS, f1Var2);
                    } else {
                        k2 k2Var = (k2) z0Var2.get(w1Var3);
                        int i12 = (k2Var == null || (k2Var.f11499a & 1) == 0) ? i10 : i8;
                        k2 k2Var2 = (k2) z0Var2.get(w1VarS);
                        int i13 = (k2Var2 == null || (k2Var2.f11499a & 1) == 0) ? i10 : i8;
                        if (i12 == 0 || w1Var3 != w1VarS) {
                            androidx.compose.material.f1 f1VarJ = mVar.j(w1Var3, 4);
                            mVar.a(w1VarS, f1Var2);
                            androidx.compose.material.f1 f1VarJ2 = mVar.j(w1VarS, 8);
                            if (f1VarJ == null) {
                                int iN2 = zVar.n();
                                for (int i14 = 0; i14 < iN2; i14++) {
                                    w1 w1VarS2 = S(zVar.l(i14));
                                    if (w1VarS2 != w1VarS && P(w1VarS2) == jP) {
                                        v0 v0Var = this.f11358m;
                                        if (v0Var == null || !v0Var.b) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(w1VarS2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(w1VarS);
                                            androidx.core.view.d2.l(sb, F());
                                            return;
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(w1VarS2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(w1VarS);
                                        androidx.core.view.d2.l(sb2, F());
                                        return;
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + w1Var3 + " cannot be found but it is necessary for " + w1VarS + F());
                            } else {
                                w1Var3.K(false);
                                if (i12 != 0) {
                                    f(w1Var3);
                                }
                                if (w1Var3 != w1VarS) {
                                    if (i13 != 0) {
                                        f(w1VarS);
                                    }
                                    w1Var3.f11583h = w1VarS;
                                    f(w1Var3);
                                    l1Var.m(w1Var3);
                                    w1VarS.K(false);
                                    w1VarS.f11584i = w1Var3;
                                }
                                z1 z1Var = (z1) this.M;
                                z1Var.getClass();
                                int i15 = f1VarJ.b;
                                int i16 = f1VarJ.f5574c;
                                if (w1VarS.N()) {
                                    i9 = f1VarJ.b;
                                } else {
                                    i9 = f1VarJ2.b;
                                    f1VarJ = f1VarJ2;
                                }
                                if (z1Var.j(w1Var3, w1VarS, i15, i16, i9, f1VarJ.f5574c)) {
                                    f0();
                                }
                            }
                        } else {
                            mVar.a(w1VarS, f1Var2);
                        }
                    }
                }
                iN--;
                i11 = i8;
                i10 = 0;
            }
            i3 = i11;
            androidx.collection.z0 z0Var3 = (androidx.collection.z0) mVar.f12634a;
            int i17 = z0Var3.f2218c - 1;
            while (i17 >= 0) {
                w1 w1Var4 = (w1) z0Var3.f(i17);
                k2 k2Var3 = (k2) z0Var3.i(i17);
                int i18 = k2Var3.f11499a;
                int i19 = i18 & 3;
                s0 s0Var = this.g2;
                if (i19 == 3) {
                    RecyclerView recyclerView = s0Var.f11549a;
                    recyclerView.n.z0(w1Var4.f11577a, recyclerView.f11348c);
                } else if ((i18 & 1) != 0) {
                    androidx.compose.material.f1 f1Var3 = k2Var3.b;
                    if (f1Var3 == null) {
                        RecyclerView recyclerView2 = s0Var.f11549a;
                        recyclerView2.n.z0(w1Var4.f11577a, recyclerView2.f11348c);
                    } else {
                        s0Var.f(w1Var4, f1Var3, k2Var3.f11500c);
                    }
                } else if ((i18 & 14) == 14) {
                    s0Var.e(w1Var4, k2Var3.b, k2Var3.f11500c);
                } else {
                    if ((i18 & 12) == 12) {
                        androidx.compose.material.f1 f1Var4 = k2Var3.b;
                        androidx.compose.material.f1 f1Var5 = k2Var3.f11500c;
                        s0Var.getClass();
                        w1Var4.K(false);
                        RecyclerView recyclerView3 = s0Var.f11549a;
                        boolean z3 = recyclerView3.D;
                        a1 a1Var = recyclerView3.M;
                        if (z3) {
                            z1 z1Var2 = (z1) a1Var;
                            z1Var2.getClass();
                            int i20 = f1Var4.b;
                            int i21 = f1Var4.f5574c;
                            if (w1Var4.N()) {
                                i7 = f1Var4.b;
                            } else {
                                i7 = f1Var5.b;
                                f1Var4 = f1Var5;
                            }
                            if (z1Var2.j(w1Var4, w1Var4, i20, i21, i7, f1Var4.f5574c)) {
                                recyclerView3.f0();
                            }
                        } else {
                            z1 z1Var3 = (z1) a1Var;
                            z1Var3.getClass();
                            int i22 = f1Var4.b;
                            int i23 = f1Var5.b;
                            if (i22 == i23) {
                                z0Var = z0Var3;
                                if (f1Var4.f5574c == f1Var5.f5574c) {
                                    z1Var3.c(w1Var4);
                                    zK = false;
                                }
                                if (zK) {
                                    recyclerView3.f0();
                                }
                            } else {
                                z0Var = z0Var3;
                            }
                            zK = z1Var3.k(w1Var4, i22, f1Var4.f5574c, i23, f1Var5.f5574c);
                            if (zK) {
                                recyclerView3.f0();
                            }
                        }
                        f1Var = null;
                    } else {
                        z0Var = z0Var3;
                        if ((i18 & 4) != 0) {
                            f1Var = null;
                            s0Var.f(w1Var4, k2Var3.b, null);
                        } else {
                            f1Var = null;
                            if ((i18 & 8) != 0) {
                                s0Var.e(w1Var4, k2Var3.b, k2Var3.f11500c);
                            }
                        }
                    }
                    k2Var3.f11499a = 0;
                    k2Var3.b = f1Var;
                    k2Var3.f11500c = f1Var;
                    k2.f11498d.a(k2Var3);
                    i17--;
                    z0Var3 = z0Var;
                }
                z0Var = z0Var3;
                f1Var = null;
                k2Var3.f11499a = 0;
                k2Var3.b = f1Var;
                k2Var3.f11500c = f1Var;
                k2.f11498d.a(k2Var3);
                i17--;
                z0Var3 = z0Var;
            }
        } else {
            i3 = 1;
        }
        this.n.y0(l1Var);
        s1Var.b = s1Var.f11553e;
        this.D = false;
        this.E = false;
        s1Var.f11558j = false;
        s1Var.f11559k = false;
        this.n.f11423f = false;
        ArrayList arrayList = l1Var.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        d1 d1Var = this.n;
        if (d1Var.f11428k) {
            d1Var.f11427j = 0;
            d1Var.f11428k = false;
            l1Var.n();
        }
        this.n.r0(s1Var);
        boolean z4 = i3;
        d0(z4);
        A0(false);
        ((androidx.collection.z0) mVar.f12634a).clear();
        ((androidx.collection.u) mVar.b).a();
        int[] iArr = this.W1;
        int i24 = iArr[0];
        int i25 = iArr[z4 ? 1 : 0];
        J(iArr);
        if ((iArr[0] == i24 && iArr[z4 ? 1 : 0] == i25) ? false : true) {
            A(0, 0);
        }
        if (this.C0 && this.f11358m != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j3 = s1Var.f11561m;
                if (j3 == -1) {
                    w1Var = null;
                } else {
                    w1Var = null;
                }
                if (w1Var != null) {
                    view4 = w1Var.f11577a;
                    if (!((ArrayList) zVar.f12686d).contains(view4)) {
                        if (zVar.n() <= 0) {
                            view = null;
                            break;
                        }
                        i4 = s1Var.f11560l;
                        if (i4 == -1) {
                            i4 = 0;
                        }
                        iB = s1Var.b();
                        i5 = i4;
                        while (true) {
                            if (i5 < iB) {
                                w1VarL2 = L(i5);
                                if (w1VarL2 != null) {
                                    view3 = w1VarL2.f11577a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i4) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    w1VarL = L(iMin);
                                    if (w1VarL != null) {
                                        view2 = w1VarL.f11577a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                            break;
                                        }
                                        iMin--;
                                    }
                                }
                                view = null;
                                break;
                            }
                        }
                    } else {
                        if (zVar.n() <= 0) {
                            view = null;
                            break;
                        }
                        i4 = s1Var.f11560l;
                        if (i4 == -1) {
                            i4 = 0;
                        }
                        iB = s1Var.b();
                        i5 = i4;
                        while (true) {
                            if (i5 < iB) {
                                w1VarL2 = L(i5);
                                if (w1VarL2 != null) {
                                    view3 = w1VarL2.f11577a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i4) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    w1VarL = L(iMin);
                                    if (w1VarL != null) {
                                        view2 = w1VarL.f11577a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                            break;
                                        }
                                        iMin--;
                                    }
                                }
                                view = null;
                                break;
                            }
                        }
                    }
                } else {
                    if (zVar.n() <= 0) {
                        view = null;
                        break;
                    }
                    i4 = s1Var.f11560l;
                    if (i4 == -1) {
                        i4 = 0;
                    }
                    iB = s1Var.b();
                    i5 = i4;
                    while (true) {
                        if (i5 < iB) {
                            w1VarL2 = L(i5);
                            if (w1VarL2 != null) {
                                view3 = w1VarL2.f11577a;
                                if (view3.hasFocusable()) {
                                    view = view3;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        iMin = Math.min(iB, i4) - 1;
                        while (true) {
                            if (iMin >= 0) {
                                w1VarL = L(iMin);
                                if (w1VarL != null) {
                                    view2 = w1VarL.f11577a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                        break;
                                    }
                                    iMin--;
                                }
                            }
                            view = null;
                            break;
                        }
                    }
                }
                if (view != null) {
                    i6 = s1Var.n;
                    if (i6 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (((ArrayList) zVar.f12686d).contains(getFocusedChild())) {
                j3 = s1Var.f11561m;
                if (j3 == -1 && (z = this.f11358m.b) && z) {
                    int iC = zVar.C();
                    w1Var = null;
                    for (int i26 = 0; i26 < iC; i26++) {
                        w1 w1VarS3 = S(zVar.B(i26));
                        if (w1VarS3 != null && !w1VarS3.z() && w1VarS3.q() == j3) {
                            if (!((ArrayList) zVar.f12686d).contains(w1VarS3.f11577a)) {
                                w1Var = w1VarS3;
                                break;
                            }
                            w1Var = w1VarS3;
                        }
                    }
                } else {
                    w1Var = null;
                }
                if (w1Var != null) {
                    view4 = w1Var.f11577a;
                    if (!((ArrayList) zVar.f12686d).contains(view4) && view4.hasFocusable()) {
                        view = view4;
                    } else {
                        if (zVar.n() <= 0) {
                            view = null;
                            break;
                        }
                        i4 = s1Var.f11560l;
                        if (i4 == -1) {
                            i4 = 0;
                        }
                        iB = s1Var.b();
                        i5 = i4;
                        while (true) {
                            if (i5 < iB) {
                                w1VarL2 = L(i5);
                                if (w1VarL2 != null) {
                                    view3 = w1VarL2.f11577a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i4) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    w1VarL = L(iMin);
                                    if (w1VarL != null) {
                                        view2 = w1VarL.f11577a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                            break;
                                        }
                                        iMin--;
                                    }
                                }
                                view = null;
                                break;
                            }
                        }
                    }
                } else {
                    if (zVar.n() <= 0) {
                        view = null;
                        break;
                    }
                    i4 = s1Var.f11560l;
                    if (i4 == -1) {
                        i4 = 0;
                    }
                    iB = s1Var.b();
                    i5 = i4;
                    while (true) {
                        if (i5 < iB) {
                            w1VarL2 = L(i5);
                            if (w1VarL2 != null) {
                                view3 = w1VarL2.f11577a;
                                if (view3.hasFocusable()) {
                                    view = view3;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        iMin = Math.min(iB, i4) - 1;
                        while (true) {
                            if (iMin >= 0) {
                                w1VarL = L(iMin);
                                if (w1VarL != null) {
                                    view2 = w1VarL.f11577a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                        break;
                                    }
                                    iMin--;
                                }
                            }
                            view = null;
                            break;
                        }
                    }
                }
                if (view != null) {
                    i6 = s1Var.n;
                    if (i6 != -1 && (viewFindViewById = view.findViewById(i6)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        s1Var.f11561m = -1L;
        s1Var.f11560l = -1;
        s1Var.n = -1;
    }

    public final boolean v0(EdgeEffect edgeEffect, int i3, int i4) {
        if (i3 > 0) {
            return true;
        }
        float fW = com.payu.crashlogger.e.w(edgeEffect) * i4;
        float fAbs = Math.abs(-i3) * 0.35f;
        float f2 = this.f11347a * 0.015f;
        double dLog = Math.log(fAbs / f2);
        double d2 = i2;
        return ((float) (Math.exp((d2 / (d2 - 1.0d)) * dLog) * ((double) f2))) < fW;
    }

    public final void w() {
        k2 k2Var;
        View viewH;
        s1 s1Var = this.p1;
        int i3 = 1;
        s1Var.a(1);
        G(s1Var);
        s1Var.f11557i = false;
        z0();
        androidx.work.impl.model.m mVar = this.f11352g;
        androidx.collection.z0 z0Var = (androidx.collection.z0) mVar.f12634a;
        androidx.collection.z0 z0Var2 = (androidx.collection.z0) mVar.f12634a;
        z0Var.clear();
        androidx.collection.u uVar = (androidx.collection.u) mVar.b;
        uVar.a();
        c0();
        g0();
        w1 w1VarR = null;
        View focusedChild = (this.C0 && hasFocus() && this.f11358m != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewH = H(focusedChild)) != null) {
            w1VarR = R(viewH);
        }
        if (w1VarR == null) {
            s1Var.f11561m = -1L;
            s1Var.f11560l = -1;
            s1Var.n = -1;
        } else {
            s1Var.f11561m = this.f11358m.b ? w1VarR.q() : -1L;
            s1Var.f11560l = this.D ? -1 : w1VarR.z() ? w1VarR.f11579d : w1VarR.o();
            View focusedChild2 = w1VarR.f11577a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            s1Var.n = id;
        }
        s1Var.f11556h = s1Var.f11558j && this.C1;
        this.C1 = false;
        this.A1 = false;
        s1Var.f11555g = s1Var.f11559k;
        s1Var.f11553e = this.f11358m.e();
        J(this.W1);
        boolean z = s1Var.f11558j;
        androidx.work.impl.model.z zVar = this.f11351f;
        if (z) {
            int iN = zVar.n();
            for (int i4 = 0; i4 < iN; i4++) {
                w1 w1VarS = S(zVar.l(i4));
                if (!w1VarS.N() && (!w1VarS.x() || this.f11358m.b)) {
                    a1 a1Var = this.M;
                    a1.a(w1VarS);
                    w1VarS.t();
                    a1Var.getClass();
                    androidx.compose.material.f1 f1Var = new androidx.compose.material.f1(i3);
                    f1Var.b(w1VarS);
                    k2 k2VarA = (k2) z0Var2.get(w1VarS);
                    if (k2VarA == null) {
                        k2VarA = k2.a();
                        z0Var2.put(w1VarS, k2VarA);
                    }
                    k2VarA.b = f1Var;
                    k2VarA.f11499a |= 4;
                    if (s1Var.f11556h && w1VarS.C() && !w1VarS.z() && !w1VarS.N() && !w1VarS.x()) {
                        uVar.f(P(w1VarS), w1VarS);
                    }
                }
            }
        }
        if (s1Var.f11559k) {
            int iC = zVar.C();
            for (int i5 = 0; i5 < iC; i5++) {
                w1 w1VarS2 = S(zVar.B(i5));
                if (!w1VarS2.N()) {
                    w1VarS2.I();
                }
            }
            boolean z2 = s1Var.f11554f;
            s1Var.f11554f = false;
            this.n.q0(this.f11348c, s1Var);
            s1Var.f11554f = z2;
            for (int i6 = 0; i6 < zVar.n(); i6++) {
                w1 w1VarS3 = S(zVar.l(i6));
                if (!w1VarS3.N() && ((k2Var = (k2) z0Var2.get(w1VarS3)) == null || (k2Var.f11499a & 4) == 0)) {
                    a1.a(w1VarS3);
                    boolean zU = w1VarS3.u(8192);
                    a1 a1Var2 = this.M;
                    w1VarS3.t();
                    a1Var2.getClass();
                    androidx.compose.material.f1 f1Var2 = new androidx.compose.material.f1(i3);
                    f1Var2.b(w1VarS3);
                    if (zU) {
                        i0(w1VarS3, f1Var2);
                    } else {
                        k2 k2VarA2 = (k2) z0Var2.get(w1VarS3);
                        if (k2VarA2 == null) {
                            k2VarA2 = k2.a();
                            z0Var2.put(w1VarS3, k2VarA2);
                        }
                        k2VarA2.f11499a |= 2;
                        k2VarA2.b = f1Var2;
                    }
                }
            }
            o();
        } else {
            o();
        }
        d0(true);
        A0(false);
        s1Var.f11552d = 2;
    }

    public final void w0(int i3, int i4, Interpolator interpolator, int i5, boolean z) {
        d1 d1Var = this.n;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.x) {
            return;
        }
        if (!d1Var.p()) {
            i3 = 0;
        }
        if (!this.n.q()) {
            i4 = 0;
        }
        if (i3 == 0 && i4 == 0) {
            return;
        }
        if (i5 != Integer.MIN_VALUE && i5 <= 0) {
            scrollBy(i3, i4);
            return;
        }
        if (z) {
            int i6 = i3 != 0 ? 1 : 0;
            if (i4 != 0) {
                i6 |= 2;
            }
            getScrollingChildHelper().g(i6, 1);
        }
        this.c1.c(i3, i4, i5, interpolator);
    }

    public final void x() {
        z0();
        c0();
        s1 s1Var = this.p1;
        s1Var.a(6);
        this.f11350e.m();
        s1Var.f11553e = this.f11358m.e();
        s1Var.f11551c = 0;
        if (this.f11349d != null) {
            v0 v0Var = this.f11358m;
            v0Var.getClass();
            int i3 = u0.f11565a[v0Var.f11569c.ordinal()];
            if (i3 != 1 && (i3 != 2 || v0Var.e() > 0)) {
                Parcelable parcelable = this.f11349d.f11359c;
                if (parcelable != null) {
                    this.n.s0(parcelable);
                }
                this.f11349d = null;
            }
        }
        s1Var.f11555g = false;
        this.n.q0(this.f11348c, s1Var);
        s1Var.f11554f = false;
        s1Var.f11558j = s1Var.f11558j && this.M != null;
        s1Var.f11552d = 4;
        d0(true);
        A0(false);
    }

    public final void x0(int i3, int i4, in.swiggy.android.commonsui.utils.g gVar) {
        w0(i3, i4, gVar, Integer.MIN_VALUE, false);
    }

    public final boolean y(int i3, int[] iArr, int i4, int[] iArr2, int i5) {
        return getScrollingChildHelper().c(i3, iArr, i4, iArr2, i5);
    }

    public void y0(int i3) {
        if (this.x) {
            return;
        }
        d1 d1Var = this.n;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            d1Var.N0(this, this.p1, i3);
        }
    }

    public final void z(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        getScrollingChildHelper().d(i3, i4, i5, i6, iArr, i7, iArr2);
    }

    public final void z0() {
        int i3 = this.v + 1;
        this.v = i3;
        if (i3 != 1 || this.x) {
            return;
        }
        this.w = false;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new o1();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f11359c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f11359c = parcel.readParcelable(classLoader == null ? d1.class.getClassLoader() : classLoader);
        }

        public final void b(SavedState savedState) {
            this.f11359c = savedState.f11359c;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeParcelable(this.f11359c, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        d1 d1Var = this.n;
        if (d1Var != null) {
            return d1Var.F(layoutParams);
        }
        defpackage.e.f("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.recyclerview.a.recyclerViewStyle);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}

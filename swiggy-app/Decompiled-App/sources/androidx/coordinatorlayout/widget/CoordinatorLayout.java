package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.z0;
import androidx.compose.foundation.text.t2;
import androidx.core.view.k2;
import androidx.core.view.m0;
import androidx.core.view.o0;
import androidx.core.view.v;
import androidx.core.view.w;
import androidx.core.view.x0;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class CoordinatorLayout extends ViewGroup implements v, w {
    public static final String t;
    public static final Class[] u;
    public static final ThreadLocal v;
    public static final androidx.compose.animation.graphics.vector.d w;
    public static final androidx.core.util.d x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9553a;
    public final androidx.appcompat.view.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f9556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f9557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f9560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f9561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f9562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f9563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9564m;
    public k2 n;
    public boolean o;
    public Drawable p;
    public ViewGroup.OnHierarchyChangeListener q;
    public f.b r;
    public final t2 s;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SparseArray f9565c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i2 = parcel.readInt();
            int[] iArr = new int[i2];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f9565c = new SparseArray(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                this.f9565c.append(iArr[i3], parcelableArray[i3]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            SparseArray sparseArray = this.f9565c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = this.f9565c.keyAt(i3);
                parcelableArr[i3] = (Parcelable) this.f9565c.valueAt(i3);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i2);
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        t = r0 != null ? r0.getName() : null;
        w = new androidx.compose.animation.graphics.vector.d(3);
        u = new Class[]{Context.class, AttributeSet.class};
        v = new ThreadLocal();
        x = new androidx.core.util.d(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i2) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i2);
        this.f9553a = new ArrayList();
        this.b = new androidx.appcompat.view.f(5);
        this.f9554c = new ArrayList();
        this.f9555d = new ArrayList();
        this.f9556e = new int[2];
        this.f9557f = new int[2];
        this.s = new t2();
        TypedArray typedArrayObtainStyledAttributes = i2 == 0 ? context.obtainStyledAttributes(attributeSet, androidx.coordinatorlayout.c.CoordinatorLayout, 0, androidx.coordinatorlayout.b.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, androidx.coordinatorlayout.c.CoordinatorLayout, i2, 0);
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i2 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, androidx.coordinatorlayout.c.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, 0, androidx.coordinatorlayout.b.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, androidx.coordinatorlayout.c.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.coordinatorlayout.c.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f9560i = intArray;
            float f2 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i3 = 0; i3 < length; i3++) {
                int[] iArr = coordinatorLayout.f9560i;
                iArr[i3] = (int) (iArr[i3] * f2);
            }
        }
        coordinatorLayout.p = typedArrayObtainStyledAttributes.getDrawable(androidx.coordinatorlayout.c.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        coordinatorLayout.y();
        super.setOnHierarchyChangeListener(new d(coordinatorLayout, 0));
        WeakHashMap weakHashMap = x0.f10008a;
        if (coordinatorLayout.getImportantForAccessibility() == 0) {
            coordinatorLayout.setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) x.acquire();
        return rect == null ? new Rect() : rect;
    }

    public static void m(int i2, Rect rect, Rect rect2, e eVar, int i3, int i4) {
        int iWidth;
        int iHeight;
        int i5 = eVar.f9568c;
        if (i5 == 0) {
            i5 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i2);
        int i6 = eVar.f9569d;
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & 112) == 0) {
            i6 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, i2);
        int i7 = absoluteGravity & 7;
        int i8 = absoluteGravity & 112;
        int i9 = absoluteGravity2 & 7;
        int i10 = absoluteGravity2 & 112;
        if (i9 != 1) {
            iWidth = i9 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i10 != 16) {
            iHeight = i10 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i7 == 1) {
            iWidth -= i3 / 2;
        } else if (i7 != 5) {
            iWidth -= i3;
        }
        if (i8 == 16) {
            iHeight -= i4 / 2;
        } else if (i8 != 80) {
            iHeight -= i4;
        }
        rect2.set(iWidth, iHeight, i3 + iWidth, i4 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e o(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.b) {
            if (view instanceof a) {
                b behavior = ((a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                eVar.b(behavior);
                eVar.b = true;
                return eVar;
            }
            c cVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                cVar = (c) superclass.getAnnotation(c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    eVar.b((b) cVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e2) {
                    Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                }
            }
            eVar.b = true;
        }
        return eVar;
    }

    public static void w(View view, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = eVar.f9574i;
        if (i3 != i2) {
            WeakHashMap weakHashMap = x0.f10008a;
            view.offsetLeftAndRight(i2 - i3);
            eVar.f9574i = i2;
        }
    }

    public static void x(View view, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = eVar.f9575j;
        if (i3 != i2) {
            WeakHashMap weakHashMap = x0.f10008a;
            view.offsetTopAndBottom(i2 - i3);
            eVar.f9575j = i2;
        }
    }

    public final void b(e eVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i2 + iMax, i3 + iMax2);
    }

    @Override // androidx.core.view.v
    public final void c(View view, View view2, int i2, int i3) {
        t2 t2Var = this.s;
        if (i3 == 1) {
            t2Var.b = i2;
        } else {
            t2Var.f5242a = i2;
        }
        this.f9562k = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            ((e) getChildAt(i4).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    @Override // androidx.core.view.v
    public final void d(View view, int i2) {
        t2 t2Var = this.s;
        if (i2 == 1) {
            t2Var.b = 0;
        } else {
            t2Var.f5242a = 0;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i2)) {
                b bVar = eVar.f9567a;
                if (bVar != null) {
                    bVar.q(this, childAt, view, i2);
                }
                if (i2 == 0) {
                    eVar.f9578m = false;
                } else if (i2 == 1) {
                    eVar.n = false;
                }
                eVar.o = false;
            }
        }
        this.f9562k = null;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        b bVar = ((e) view.getLayoutParams()).f9567a;
        if (bVar != null) {
            bVar.getClass();
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // androidx.core.view.v
    public final void e(View view, int i2, int i3, int[] iArr, int i4) {
        b bVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i4) && (bVar = eVar.f9567a) != null) {
                    int[] iArr2 = this.f9556e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.k(this, childAt, view, i2, i3, iArr2, i4);
                    iMax = i2 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i3 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            q(1);
        }
    }

    @Override // androidx.core.view.w
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i6) && (bVar = eVar.f9567a) != null) {
                    int[] iArr2 = this.f9556e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.l(this, childAt, i3, i4, i5, iArr2);
                    iMax = i4 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i5 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            q(1);
        }
    }

    public final void g(View view) {
        List list = (List) ((z0) this.b.f371e).get(view);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            View view2 = (View) list.get(i2);
            b bVar = ((e) view2.getLayoutParams()).f9567a;
            if (bVar != null) {
                bVar.d(this, view2, view);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.f9553a);
    }

    public final k2 getLastWindowInsets() {
        return this.n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t2 t2Var = this.s;
        return t2Var.b | t2Var.f5242a;
    }

    public Drawable getStatusBarBackground() {
        return this.p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            l(rect, view);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList i(View view) {
        z0 z0Var = (z0) this.b.f371e;
        int i2 = z0Var.f2218c;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) z0Var.k(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(z0Var.f(i3));
            }
        }
        ArrayList arrayList3 = this.f9555d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    @Override // androidx.core.view.v
    public final void j(View view, int i2, int i3, int i4, int i5, int i6) {
        f(view, i2, i3, i4, i5, 0, this.f9557f);
    }

    @Override // androidx.core.view.v
    public final boolean k(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                b bVar = eVar.f9567a;
                if (bVar != null) {
                    boolean zP = bVar.p(this, childAt, view, view2, i2, i3);
                    z |= zP;
                    if (i3 == 0) {
                        eVar.f9578m = zP;
                    } else if (i3 == 1) {
                        eVar.n = zP;
                    }
                } else if (i3 == 0) {
                    eVar.f9578m = false;
                } else if (i3 == 1) {
                    eVar.n = false;
                }
            }
        }
        return z;
    }

    public final void l(Rect rect, View view) {
        ThreadLocal threadLocal = h.f9580a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = h.f9580a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        h.a(this, view, matrix);
        ThreadLocal threadLocal3 = h.b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int n(int i2) {
        int[] iArr = this.f9560i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i2);
            return 0;
        }
        if (i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i2 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i2 = 0;
        v(false);
        if (this.f9564m) {
            if (this.f9563l == null) {
                this.f9563l = new f(i2, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f9563l);
        }
        if (this.n == null) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (getFitsSystemWindows()) {
                m0.c(this);
            }
        }
        this.f9559h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.f9564m && this.f9563l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f9563l);
        }
        View view = this.f9562k;
        if (view != null) {
            d(view, 0);
        }
        this.f9559h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.o || this.p == null) {
            return;
        }
        k2 k2Var = this.n;
        int iD = k2Var != null ? k2Var.d() : 0;
        if (iD > 0) {
            this.p.setBounds(0, 0, getWidth(), iD);
            this.p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean zT = t(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zT;
        }
        v(true);
        return zT;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        b bVar;
        WeakHashMap weakHashMap = x0.f10008a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f9553a;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            if (view.getVisibility() != 8 && ((bVar = ((e) view.getLayoutParams()).f9567a) == null || !bVar.h(this, view, layoutDirection))) {
                r(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0167  */
    /* JADX WARN: Code duplicated, block: B:78:0x0186  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        int i6;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        b bVar;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        ArrayList arrayList;
        int i11;
        View view;
        int i12;
        boolean zI;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.u();
        int childCount = coordinatorLayout.getChildCount();
        int i13 = 0;
        int i14 = 0;
        loop0: while (true) {
            if (i14 >= childCount) {
                z = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i14);
            z0 z0Var = (z0) coordinatorLayout.b.f371e;
            int i15 = z0Var.f2218c;
            for (int i16 = 0; i16 < i15; i16++) {
                ArrayList arrayList2 = (ArrayList) z0Var.k(i16);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z = true;
                    break loop0;
                }
            }
            i14++;
        }
        if (z != coordinatorLayout.f9564m) {
            boolean z3 = coordinatorLayout.f9559h;
            if (z) {
                if (z3) {
                    if (coordinatorLayout.f9563l == null) {
                        coordinatorLayout.f9563l = new f(i13, coordinatorLayout);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f9563l);
                }
                coordinatorLayout.f9564m = true;
            } else {
                if (z3 && coordinatorLayout.f9563l != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f9563l);
                }
                coordinatorLayout.f9564m = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = x0.f10008a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z4 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i17 = paddingLeft + paddingRight;
        int i18 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z5 = coordinatorLayout.n != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.f9553a;
        int size3 = arrayList3.size();
        int i19 = 0;
        int iCombineMeasuredStates = 0;
        while (i19 < size3) {
            View view2 = (View) arrayList3.get(i19);
            int i20 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i5 = size3;
                i12 = i19;
                i7 = paddingLeft;
                suggestedMinimumWidth = i20;
                z2 = false;
                i9 = paddingRight;
            } else {
                e eVar = (e) view2.getLayoutParams();
                int i21 = eVar.f9570e;
                if (i21 < 0 || mode == 0) {
                    i4 = suggestedMinimumHeight;
                } else {
                    int iN = coordinatorLayout.n(i21);
                    int i22 = eVar.f9568c;
                    if (i22 == 0) {
                        i22 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i22, layoutDirection) & 7;
                    i4 = suggestedMinimumHeight;
                    if ((absoluteGravity != 3 || z4) && !(absoluteGravity == 5 && z4)) {
                        if ((absoluteGravity == 5 && !z4) || (absoluteGravity == 3 && z4)) {
                            iMax = Math.max(0, iN - paddingLeft);
                        }
                        if (z5 || view2.getFitsSystemWindows()) {
                            iMakeMeasureSpec = i2;
                            iMakeMeasureSpec2 = i3;
                        } else {
                            int iC = coordinatorLayout.n.c() + coordinatorLayout.n.b();
                            int iA = coordinatorLayout.n.a() + coordinatorLayout.n.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        bVar = eVar.f9567a;
                        if (bVar != null) {
                            z2 = false;
                            i7 = paddingLeft;
                            i8 = i20;
                            i9 = paddingRight;
                            i10 = i4;
                            arrayList = arrayList3;
                            int i23 = iMakeMeasureSpec;
                            i12 = i19;
                            int i24 = iMakeMeasureSpec2;
                            zI = bVar.i(this, view2, i23, i6, i24);
                            view = view2;
                            iMakeMeasureSpec = i23;
                            i11 = i24;
                            if (zI) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i8, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                            int iMax3 = Math.max(i10, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            i7 = paddingLeft;
                            i8 = i20;
                            z2 = false;
                            i9 = paddingRight;
                            i10 = i4;
                            arrayList = arrayList3;
                            i11 = iMakeMeasureSpec2;
                            view = view2;
                            i12 = i19;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i6, i11, 0);
                        int iMax4 = Math.max(i8, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax5 = Math.max(i10, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iN);
                    }
                    int i25 = size3;
                    i6 = iMax;
                    i5 = i25;
                    if (z5) {
                        iMakeMeasureSpec = i2;
                        iMakeMeasureSpec2 = i3;
                    } else {
                        iMakeMeasureSpec = i2;
                        iMakeMeasureSpec2 = i3;
                    }
                    bVar = eVar.f9567a;
                    if (bVar != null) {
                        z2 = false;
                        i7 = paddingLeft;
                        i8 = i20;
                        i9 = paddingRight;
                        i10 = i4;
                        arrayList = arrayList3;
                        int i26 = iMakeMeasureSpec;
                        i12 = i19;
                        int i27 = iMakeMeasureSpec2;
                        zI = bVar.i(this, view2, i26, i6, i27);
                        view = view2;
                        iMakeMeasureSpec = i26;
                        i11 = i27;
                        if (zI) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i8, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax7 = Math.max(i10, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        i7 = paddingLeft;
                        i8 = i20;
                        z2 = false;
                        i9 = paddingRight;
                        i10 = i4;
                        arrayList = arrayList3;
                        i11 = iMakeMeasureSpec2;
                        view = view2;
                        i12 = i19;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i6, i11, 0);
                    int iMax8 = Math.max(i8, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax9 = Math.max(i10, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                i5 = size3;
                i6 = 0;
                if (z5) {
                    iMakeMeasureSpec = i2;
                    iMakeMeasureSpec2 = i3;
                } else {
                    iMakeMeasureSpec = i2;
                    iMakeMeasureSpec2 = i3;
                }
                bVar = eVar.f9567a;
                if (bVar != null) {
                    z2 = false;
                    i7 = paddingLeft;
                    i8 = i20;
                    i9 = paddingRight;
                    i10 = i4;
                    arrayList = arrayList3;
                    int i28 = iMakeMeasureSpec;
                    i12 = i19;
                    int i29 = iMakeMeasureSpec2;
                    zI = bVar.i(this, view2, i28, i6, i29);
                    view = view2;
                    iMakeMeasureSpec = i28;
                    i11 = i29;
                    if (zI) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i8, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax11 = Math.max(i10, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    i7 = paddingLeft;
                    i8 = i20;
                    z2 = false;
                    i9 = paddingRight;
                    i10 = i4;
                    arrayList = arrayList3;
                    i11 = iMakeMeasureSpec2;
                    view = view2;
                    i12 = i19;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i6, i11, 0);
                int iMax12 = Math.max(i8, view.getMeasuredWidth() + i17 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                int iMax13 = Math.max(i10, view.getMeasuredHeight() + i18 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i19 = i12 + 1;
            paddingLeft = i7;
            paddingRight = i9;
            size3 = i5;
            arrayList3 = arrayList;
        }
        int i30 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i2, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i3, i30 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0)) {
                    b bVar = eVar.f9567a;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        b bVar;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f4;
        float f5;
        int childCount = getChildCount();
        int i2 = 0;
        boolean zJ = false;
        while (i2 < childCount) {
            View childAt = this.getChildAt(i2);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f4 = f2;
                f5 = f3;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f9567a) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f4 = f2;
                    f5 = f3;
                    zJ |= bVar.j(coordinatorLayout, childAt, view2, f4, f5);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f4 = f2;
                    f5 = f3;
                }
            }
            i2++;
            this = coordinatorLayout;
            view = view2;
            f2 = f4;
            f3 = f5;
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        e(view, i2, i3, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        j(view, i2, i3, i4, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        c(view, view2, i2, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f10073a);
        SparseArray sparseArray = savedState.f9565c;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            b bVar = o(childAt).f9567a;
            if (id != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                bVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            b bVar = ((e) childAt.getLayoutParams()).f9567a;
            if (id != -1 && bVar != null && (parcelableO = bVar.o(childAt)) != null) {
                sparseArray.append(id, parcelableO);
            }
        }
        savedState.f9565c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return k(view, view2, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        d(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zT;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f9561j == null) {
            zT = t(motionEvent, 1);
            if (!zT) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.f9561j == null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zT) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zR;
            }
            v(false);
            return zR;
        }
        zT = false;
        b bVar = ((e) this.f9561j.getLayoutParams()).f9567a;
        if (bVar != null) {
            zR = bVar.r(this, this.f9561j, motionEvent);
        } else {
            zR = false;
        }
        motionEventObtain = null;
        if (this.f9561j == null) {
            zR |= super.onTouchEvent(motionEvent);
        } else if (zT) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        v(false);
        return zR;
    }

    public final boolean p(View view, int i2, int i3) {
        androidx.core.util.d dVar = x;
        Rect rectA = a();
        l(rectA, view);
        try {
            return rectA.contains(i2, i3);
        } finally {
            rectA.setEmpty();
            dVar.a(rectA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    public final void q(int i2) {
        int i3;
        Rect rect;
        int i4;
        ArrayList arrayList;
        boolean zD;
        boolean z;
        boolean z2;
        int width;
        int i5;
        int i6;
        int i7;
        int height;
        int i8;
        int i9;
        int i10;
        e eVar;
        int i11;
        View view;
        b bVar;
        WeakHashMap weakHashMap = x0.f10008a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f9553a;
        int size = arrayList2.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i12 = 0;
        while (true) {
            androidx.core.util.d dVar = x;
            if (i12 >= size) {
                Rect rect2 = rectA3;
                rectA.setEmpty();
                dVar.a(rectA);
                rectA2.setEmpty();
                dVar.a(rectA2);
                rect2.setEmpty();
                dVar.a(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i12);
            e eVar2 = (e) view2.getLayoutParams();
            if (i2 != 0 || view2.getVisibility() != 8) {
                int i13 = 0;
                while (i13 < i12) {
                    if (eVar2.f9577l == ((View) arrayList2.get(i13))) {
                        e eVar3 = (e) view2.getLayoutParams();
                        if (eVar3.f9576k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            e eVar4 = eVar2;
                            Rect rectA6 = a();
                            l(rectA4, eVar3.f9576k);
                            h(view2, rectA5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            eVar = eVar4;
                            i11 = i13;
                            layoutDirection = layoutDirection;
                            view = view3;
                            m(layoutDirection, rectA4, rectA6, eVar3, measuredWidth, measuredHeight);
                            boolean z3 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(eVar3, rectA6, measuredWidth, measuredHeight);
                            int i14 = rectA6.left - rectA5.left;
                            int i15 = rectA6.top - rectA5.top;
                            if (i14 != 0) {
                                WeakHashMap weakHashMap2 = x0.f10008a;
                                view.offsetLeftAndRight(i14);
                            }
                            if (i15 != 0) {
                                WeakHashMap weakHashMap3 = x0.f10008a;
                                view.offsetTopAndBottom(i15);
                            }
                            if (z3 && (bVar = eVar3.f9567a) != null) {
                                bVar.d(this, view, eVar3.f9576k);
                            }
                            rectA4.setEmpty();
                            dVar.a(rectA4);
                            rectA5.setEmpty();
                            dVar.a(rectA5);
                            rectA6.setEmpty();
                            dVar.a(rectA6);
                        } else {
                            eVar = eVar2;
                            i11 = i13;
                            view = view2;
                        }
                    } else {
                        eVar = eVar2;
                        i11 = i13;
                        view = view2;
                    }
                    i13 = i11 + 1;
                    eVar2 = eVar;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i12 = i12;
                    rectA3 = rectA3;
                }
                ArrayList arrayList3 = arrayList2;
                e eVar5 = eVar2;
                int i16 = size;
                Rect rect3 = rectA3;
                i3 = i12;
                View view4 = view2;
                h(view4, rectA2, true);
                if (eVar5.f9572g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar5.f9572g, layoutDirection);
                    int i17 = absoluteGravity & 112;
                    if (i17 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i17 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i18 = absoluteGravity & 7;
                    if (i18 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i18 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (eVar5.f9573h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = x0.f10008a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        e eVar6 = (e) view4.getLayoutParams();
                        b bVar2 = eVar6.f9567a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (bVar2 == null || !bVar2.a(rectA7, view4)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            org.jose4j.jwe.h.i("Rect should be within the child's bounds. Rect:", rectA7.toShortString(), " | Bounds:", rectA8.toShortString());
                            return;
                        }
                        rectA8.setEmpty();
                        dVar.a(rectA8);
                        if (rectA7.isEmpty()) {
                            rectA7.setEmpty();
                            dVar.a(rectA7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar6.f9573h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i9 = (rectA7.top - ((ViewGroup.MarginLayoutParams) eVar6).topMargin) - eVar6.f9575j) >= (i10 = rectA.top)) {
                                z = false;
                            } else {
                                x(view4, i10 - i9);
                                z = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin) + eVar6.f9575j) < (i8 = rectA.bottom)) {
                                x(view4, height - i8);
                                z = true;
                            }
                            if (!z) {
                                x(view4, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i6 = (rectA7.left - ((ViewGroup.MarginLayoutParams) eVar6).leftMargin) - eVar6.f9574i) >= (i7 = rectA.left)) {
                                z2 = false;
                            } else {
                                w(view4, i7 - i6);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) eVar6).rightMargin) + eVar6.f9574i) < (i5 = rectA.right)) {
                                w(view4, width - i5);
                                z2 = true;
                            }
                            if (!z2) {
                                w(view4, 0);
                            }
                            rectA7.setEmpty();
                            dVar.a(rectA7);
                        }
                    }
                }
                if (i2 != 2) {
                    rect = rect3;
                    rect.set(((e) view4.getLayoutParams()).p);
                    if (rect.equals(rectA2)) {
                        arrayList = arrayList3;
                        i4 = i16;
                    } else {
                        ((e) view4.getLayoutParams()).p.set(rectA2);
                    }
                } else {
                    rect = rect3;
                }
                int i19 = i3 + 1;
                i4 = i16;
                while (true) {
                    arrayList = arrayList3;
                    if (i19 >= i4) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i19);
                    e eVar7 = (e) view5.getLayoutParams();
                    b bVar3 = eVar7.f9567a;
                    if (bVar3 != null && bVar3.b(this, view5, view4)) {
                        if (i2 == 0 && eVar7.o) {
                            eVar7.o = false;
                        } else {
                            if (i2 != 2) {
                                zD = bVar3.d(this, view5, view4);
                            } else {
                                bVar3.e(this, view4);
                                zD = true;
                            }
                            if (i2 == 1) {
                                eVar7.o = zD;
                            }
                        }
                    }
                    i19++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i4 = size;
                rect = rectA3;
                i3 = i12;
            }
            i12 = i3 + 1;
            rectA3 = rect;
            size = i4;
            arrayList2 = arrayList;
        }
    }

    public final void r(View view, int i2) {
        int i3;
        e eVar = (e) view.getLayoutParams();
        View view2 = eVar.f9576k;
        if (view2 == null && eVar.f9571f != -1) {
            defpackage.e.f("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
            return;
        }
        androidx.core.util.d dVar = x;
        if (view2 != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            try {
                l(rectA, view2);
                e eVar2 = (e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m(i2, rectA, rectA2, eVar2, measuredWidth, measuredHeight);
                b(eVar2, rectA2, measuredWidth, measuredHeight);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                dVar.a(rectA);
                rectA2.setEmpty();
                dVar.a(rectA2);
            }
        }
        int i4 = eVar.f9570e;
        if (i4 < 0) {
            e eVar3 = (e) view.getLayoutParams();
            Rect rectA3 = a();
            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin);
            if (this.n != null) {
                WeakHashMap weakHashMap = x0.f10008a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA3.left = this.n.b() + rectA3.left;
                    rectA3.top = this.n.d() + rectA3.top;
                    rectA3.right -= this.n.c();
                    rectA3.bottom -= this.n.a();
                }
            }
            Rect rectA4 = a();
            int i5 = eVar3.f9568c;
            if ((i5 & 7) == 0) {
                i5 |= 8388611;
            }
            if ((i5 & 112) == 0) {
                i5 |= 48;
            }
            Gravity.apply(i5, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA3, rectA4, i2);
            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
            rectA3.setEmpty();
            dVar.a(rectA3);
            rectA4.setEmpty();
            dVar.a(rectA4);
            return;
        }
        e eVar4 = (e) view.getLayoutParams();
        int i6 = eVar4.f9568c;
        if (i6 == 0) {
            i6 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, i2);
        int i7 = absoluteGravity & 7;
        int i8 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i2 == 1) {
            i4 = width - i4;
        }
        int iN = n(i4) - measuredWidth2;
        if (i7 == 1) {
            iN += measuredWidth2 / 2;
        } else if (i7 == 5) {
            iN += measuredWidth2;
        }
        if (i8 != 16) {
            i3 = i8 != 80 ? 0 : measuredHeight2;
        } else {
            i3 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar4).leftMargin, Math.min(iN, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        b bVar = ((e) view.getLayoutParams()).f9567a;
        if (bVar == null || !bVar.m(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.f9558g) {
            return;
        }
        v(false);
        this.f9558g = true;
    }

    public final void s(int i2, int i3, int i4, View view) {
        measureChildWithMargins(view, i2, i3, i4, 0);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.p.setState(getDrawableState());
                }
                Drawable drawable3 = this.p;
                WeakHashMap weakHashMap = x0.f10008a;
                androidx.transition.h.R(drawable3, getLayoutDirection());
                this.p.setVisible(getVisibility() == 0, false);
                this.p.setCallback(this);
            }
            WeakHashMap weakHashMap2 = x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i2) {
        setStatusBarBackground(new ColorDrawable(i2));
    }

    public void setStatusBarBackgroundResource(int i2) {
        setStatusBarBackground(i2 != 0 ? getContext().getDrawable(i2) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z = i2 == 0;
        Drawable drawable = this.p;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.p.setVisible(z, false);
    }

    public final boolean t(MotionEvent motionEvent, int i2) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f9554c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        androidx.compose.animation.graphics.vector.d dVar = w;
        if (dVar != null) {
            Collections.sort(arrayList, dVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zG = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = (View) arrayList.get(i4);
            b bVar = ((e) view.getLayoutParams()).f9567a;
            if (zG && actionMasked != 0) {
                if (bVar != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                    }
                    if (i2 == 0) {
                        bVar.g(this, view, motionEventObtain);
                    } else if (i2 == 1) {
                        bVar.r(this, view, motionEventObtain);
                    }
                }
            } else if (!zG && bVar != null) {
                if (i2 == 0) {
                    zG = bVar.g(this, view, motionEvent);
                } else if (i2 == 1) {
                    zG = bVar.r(this, view, motionEvent);
                }
                if (zG) {
                    this.f9561j = view;
                }
            }
        }
        arrayList.clear();
        return zG;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0093
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void u() {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.u():void");
    }

    public final void v(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            b bVar = ((e) childAt.getLayoutParams()).f9567a;
            if (bVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                if (z) {
                    bVar.g(this, childAt, motionEventObtain);
                } else {
                    bVar.r(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ((e) getChildAt(i3).getLayoutParams()).getClass();
        }
        this.f9561j = null;
        this.f9558g = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.p;
    }

    public final void y() {
        WeakHashMap weakHashMap = x0.f10008a;
        if (!getFitsSystemWindows()) {
            o0.m(this, null);
            return;
        }
        if (this.r == null) {
            this.r = new f.b(this);
        }
        o0.m(this, this.r);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.coordinatorlayout.a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }
}

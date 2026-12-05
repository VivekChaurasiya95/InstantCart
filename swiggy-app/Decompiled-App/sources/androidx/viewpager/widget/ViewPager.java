package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.appcompat.app.y;
import androidx.appcompat.widget.a2;
import androidx.camera.camera2.internal.l;
import androidx.core.view.d2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.tabs.TabLayout;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ViewPager extends ViewGroup {
    public static final int[] V = {R.attr.layout_gravity};
    public static final androidx.compose.animation.graphics.vector.d W = new androidx.compose.animation.graphics.vector.d(8);
    public static final androidx.customview.widget.d c0 = new androidx.customview.widget.d(1);
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public VelocityTracker G;
    public int H;
    public int I;
    public int J;
    public int K;
    public EdgeEffect L;
    public EdgeEffect M;
    public boolean N;
    public boolean O;
    public int P;
    public ArrayList Q;
    public f R;
    public ArrayList S;
    public final y T;
    public int U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12230a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f12231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f12232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f12233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Parcelable f12236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Scroller f12237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a2 f12239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f12241m;
    public int n;
    public int o;
    public float p;
    public float q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Parcelable f12243d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f12242c = parcel.readInt();
            this.f12243d = parcel.readParcelable(classLoader);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            return l.r(sb, this.f12242c, "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f12242c);
            parcel.writeParcelable(this.f12243d, i2);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.b = new ArrayList();
        this.f12231c = new c();
        this.f12232d = new Rect();
        this.f12235g = -1;
        this.f12236h = null;
        this.p = -3.4028235E38f;
        this.q = Float.MAX_VALUE;
        this.v = 1;
        this.F = -1;
        this.N = true;
        this.T = new y(this, 14);
        this.U = 0;
        l();
    }

    public static boolean d(int i2, int i3, int i4, View view, boolean z) {
        int i5;
        if (!(view instanceof ViewGroup)) {
            return z ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i6 = i3 + scrollX;
            if (i6 < childAt.getLeft() || i6 >= childAt.getRight() || (i5 = i4 + scrollY) < childAt.getTop() || i5 >= childAt.getBottom() || !d(i2, i6 - childAt.getLeft(), i5 - childAt.getTop(), childAt, true)) {
            }
        }
        if (z || !view.canScrollHorizontally(-i2)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.t != z) {
            this.t = z;
        }
    }

    public final c a(int i2, int i3) {
        c cVar = new c();
        cVar.b = i2;
        cVar.f12245a = this.f12233e.d(this, i2);
        this.f12233e.getClass();
        cVar.f12247d = 1.0f;
        ArrayList arrayList = this.b;
        if (i3 < 0 || i3 >= arrayList.size()) {
            arrayList.add(cVar);
            return cVar;
        }
        arrayList.add(i3, cVar);
        return cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i2, int i3) {
        c cVarI;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (cVarI = i(childAt)) != null && cVarI.b == this.f12234f) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        c cVarI;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (cVarI = i(childAt)) != null && cVarI.b == this.f12234f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        d dVar = (d) layoutParams;
        boolean z = dVar.f12249a | (view.getClass().getAnnotation(b.class) != null);
        dVar.f12249a = z;
        if (!this.s) {
            super.addView(view, i2, layoutParams);
        } else if (z) {
            defpackage.e.f("Cannot add pager decor view during layout");
        } else {
            dVar.f12251d = true;
            addViewInLayout(view, i2, layoutParams);
        }
    }

    public final void b(f fVar) {
        if (this.Q == null) {
            this.Q = new ArrayList();
        }
        this.Q.add(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    public final boolean c(int i2) {
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view ".concat(sb.toString()));
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i2);
        boolean z = true;
        boolean zO = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f12232d;
            if (i2 == 17) {
                int i3 = h(rect, viewFindNextFocus).left;
                int i4 = h(rect, viewFindFocus).left;
                if (viewFindFocus == null || i3 < i4) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                } else {
                    int i5 = this.f12234f;
                    if (i5 > 0) {
                        w(i5 - 1, true);
                    } else {
                        z = false;
                    }
                    zO = z;
                }
            } else if (i2 == 66) {
                zRequestFocus = (viewFindFocus == null || h(rect, viewFindNextFocus).left > h(rect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : o();
            }
            zO = zRequestFocus;
        } else if (i2 == 17 || i2 == 1) {
            int i6 = this.f12234f;
            if (i6 > 0) {
                w(i6 - 1, true);
            } else {
                z = false;
            }
            zO = z;
        } else if (i2 == 66 || i2 == 2) {
            zO = o();
        }
        if (zO) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i2));
        }
        return zO;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        if (this.f12233e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i2 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.p));
        }
        return i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.q));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f12238j = true;
        if (this.f12237i.isFinished() || !this.f12237i.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f12237i.getCurrX();
        int currY = this.f12237i.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!p(currX)) {
                this.f12237i.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = x0.f10008a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zC;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zC = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode == 22) {
                        zC = keyEvent.hasModifiers(2) ? o() : c(66);
                    } else if (keyCode != 61) {
                        zC = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zC = c(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zC = c(1);
                    } else {
                        zC = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    int i2 = this.f12234f;
                    if (i2 > 0) {
                        w(i2 - 1, true);
                        zC = true;
                    } else {
                        zC = false;
                    }
                } else {
                    zC = c(17);
                }
            }
            if (!zC) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        c cVarI;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (cVarI = i(childAt)) != null && cVarI.b == this.f12234f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f12233e) != null && aVar.b() > 1)) {
            if (!this.L.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.p * width);
                this.L.setSize(height, width);
                zDraw = this.L.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.M.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.q + 1.0f)) * width2);
                this.M.setSize(height2, width2);
                zDraw |= this.M.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.L.finish();
            this.M.finish();
        }
        if (zDraw) {
            WeakHashMap weakHashMap = x0.f10008a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f12241m;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e(boolean z) {
        boolean z2 = this.U == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f12237i.isFinished()) {
                this.f12237i.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f12237i.getCurrX();
                int currY = this.f12237i.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        p(currX);
                    }
                }
            }
        }
        this.u = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                break;
            }
            c cVar = (c) arrayList.get(i2);
            if (cVar.f12246c) {
                cVar.f12246c = false;
                z2 = true;
            }
            i2++;
        }
        if (z2) {
            y yVar = this.T;
            if (!z) {
                yVar.run();
            } else {
                WeakHashMap weakHashMap = x0.f10008a;
                postOnAnimation(yVar);
            }
        }
    }

    public final void f() {
        int iB = this.f12233e.b();
        this.f12230a = iB;
        ArrayList arrayList = this.b;
        boolean z = arrayList.size() < (this.v * 2) + 1 && arrayList.size() < iB;
        int iMax = this.f12234f;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < arrayList.size()) {
            c cVar = (c) arrayList.get(i2);
            a aVar = this.f12233e;
            Object obj = cVar.f12245a;
            int iC = aVar.c();
            if (iC != -1) {
                if (iC == -2) {
                    arrayList.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f12233e.getClass();
                        z2 = true;
                    }
                    this.f12233e.a(this, cVar.f12245a);
                    int i3 = this.f12234f;
                    if (i3 == cVar.b) {
                        iMax = Math.max(0, Math.min(i3, iB - 1));
                    }
                } else {
                    int i4 = cVar.b;
                    if (i4 != iC) {
                        if (i4 == this.f12234f) {
                            iMax = iC;
                        }
                        cVar.b = iC;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f12233e.getClass();
        }
        Collections.sort(arrayList, W);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                d dVar = (d) getChildAt(i5).getLayoutParams();
                if (!dVar.f12249a) {
                    dVar.f12250c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            x(iMax, 0, false, true);
            requestLayout();
        }
    }

    public final void g(int i2) {
        f fVar = this.R;
        if (fVar != null) {
            fVar.c(i2);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                f fVar2 = (f) this.Q.get(i3);
                if (fVar2 != null) {
                    fVar2.c(i2);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        d dVar = new d(-1, -1);
        dVar.f12250c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        return dVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        d dVar = new d(context, attributeSet);
        dVar.f12250c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V);
        dVar.b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return dVar;
    }

    public a getAdapter() {
        return this.f12233e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f12234f;
    }

    public int getOffscreenPageLimit() {
        return this.v;
    }

    public int getPageMargin() {
        return this.f12240l;
    }

    public final Rect h(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final c i(View view) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return null;
            }
            c cVar = (c) arrayList.get(i2);
            if (this.f12233e.e(view, cVar.f12245a)) {
                return cVar;
            }
            i2++;
        }
    }

    public final c j() {
        c cVar;
        int i2;
        int clientWidth = getClientWidth();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f3 = clientWidth > 0 ? this.f12240l / clientWidth : 0.0f;
        int i3 = 0;
        boolean z = true;
        c cVar2 = null;
        int i4 = -1;
        float f4 = 0.0f;
        while (true) {
            ArrayList arrayList = this.b;
            if (i3 >= arrayList.size()) {
                break;
            }
            c cVar3 = (c) arrayList.get(i3);
            if (z || cVar3.b == (i2 = i4 + 1)) {
                cVar = cVar3;
            } else {
                float f5 = f2 + f4 + f3;
                c cVar4 = this.f12231c;
                cVar4.f12248e = f5;
                cVar4.b = i2;
                this.f12233e.getClass();
                cVar4.f12247d = 1.0f;
                i3--;
                cVar = cVar4;
            }
            f2 = cVar.f12248e;
            float f6 = cVar.f12247d + f2 + f3;
            if (!z && scrollX < f2) {
                break;
            }
            if (scrollX < f6 || i3 == arrayList.size() - 1) {
                return cVar;
            }
            int i5 = cVar.b;
            float f7 = cVar.f12247d;
            i3++;
            c cVar5 = cVar;
            i4 = i5;
            f4 = f7;
            cVar2 = cVar5;
            z = false;
        }
        return cVar2;
    }

    public final c k(int i2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i3 >= arrayList.size()) {
                return null;
            }
            c cVar = (c) arrayList.get(i3);
            if (cVar.b == i2) {
                return cVar;
            }
            i3++;
        }
    }

    public final void l() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f12237i = new Scroller(context, c0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.A = viewConfiguration.getScaledPagingTouchSlop();
        this.H = (int) (400.0f * f2);
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.L = new EdgeEffect(context);
        this.M = new EdgeEffect(context);
        this.J = (int) (25.0f * f2);
        this.K = (int) (2.0f * f2);
        this.y = (int) (f2 * 16.0f);
        x0.o(this, new e(this, 0));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        o0.m(this, new j(this));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public final void m(int i2, float f2, int i3) {
        int iMax;
        int width;
        int left;
        if (this.P > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.f12249a) {
                    int i5 = dVar.b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = iMax;
                    width = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        f fVar = this.R;
        if (fVar != null) {
            fVar.a(f2, i2);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                f fVar2 = (f) this.Q.get(i7);
                if (fVar2 != null) {
                    fVar2.a(f2, i2);
                }
            }
        }
        this.O = true;
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.F) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.B = motionEvent.getX(i2);
            this.F = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.G;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o() {
        a aVar = this.f12233e;
        if (aVar == null || this.f12234f >= aVar.b() - 1) {
            return false;
        }
        w(this.f12234f + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.T);
        Scroller scroller = this.f12237i;
        if (scroller != null && !scroller.isFinished()) {
            this.f12237i.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        float f2;
        super.onDraw(canvas);
        if (this.f12240l <= 0 || this.f12241m == null) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0 || this.f12233e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f3 = width;
        float f4 = this.f12240l / f3;
        int i3 = 0;
        c cVar = (c) arrayList.get(0);
        float f5 = cVar.f12248e;
        int size = arrayList.size();
        int i4 = cVar.b;
        int i5 = ((c) arrayList.get(size - 1)).b;
        while (i4 < i5) {
            while (true) {
                i2 = cVar.b;
                if (i4 <= i2 || i3 >= size) {
                    break;
                }
                i3++;
                cVar = (c) arrayList.get(i3);
            }
            if (i4 == i2) {
                float f6 = cVar.f12248e;
                float f7 = cVar.f12247d;
                f2 = (f6 + f7) * f3;
                f5 = f6 + f7 + f4;
            } else {
                this.f12233e.getClass();
                f2 = (f5 + 1.0f) * f3;
                f5 = 1.0f + f4 + f5;
            }
            if (this.f12240l + f2 > scrollX) {
                this.f12241m.setBounds(Math.round(f2), this.n, Math.round(this.f12240l + f2), this.o);
                this.f12241m.draw(canvas);
            }
            if (f2 > scrollX + width) {
                return;
            }
            i4++;
            arrayList = arrayList;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            u();
            return false;
        }
        if (action != 0) {
            if (this.w) {
                return true;
            }
            if (this.x) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.D = x;
            this.B = x;
            float y = motionEvent.getY();
            this.E = y;
            this.C = y;
            this.F = motionEvent.getPointerId(0);
            this.x = false;
            this.f12238j = true;
            this.f12237i.computeScrollOffset();
            if (this.U != 2 || Math.abs(this.f12237i.getFinalX() - this.f12237i.getCurrX()) <= this.K) {
                e(false);
                this.w = false;
            } else {
                this.f12237i.abortAnimation();
                this.u = false;
                r();
                this.w = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.F;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f2 = x2 - this.B;
                float fAbs = Math.abs(f2);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.E);
                if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f3 = this.B;
                    if ((f3 >= this.z || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && ((f3 <= getWidth() - this.z || f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && d((int) f2, (int) x2, (int) y2, this, false))) {
                        this.B = x2;
                        this.C = y2;
                        this.x = true;
                        return false;
                    }
                }
                float f4 = this.A;
                if (fAbs > f4 && fAbs * 0.5f > fAbs2) {
                    this.w = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f5 = this.D;
                    float f6 = this.A;
                    this.B = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f5 + f6 : f5 - f6;
                    this.C = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f4) {
                    this.x = true;
                }
                if (this.w && q(x2)) {
                    WeakHashMap weakHashMap = x0.f10008a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            n(motionEvent);
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        return this.w;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        c cVarI;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.f12249a) {
                    int i10 = dVar.b;
                    int i11 = i10 & 7;
                    int i12 = i10 & 112;
                    if (i11 != 1) {
                        if (i11 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i11 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i6 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i12 != 16) {
                            if (i12 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i12 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i13 = paddingLeft + scrollX;
                            childAt.layout(i13, paddingTop, childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + paddingTop);
                            i8++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i14 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i14;
                        int i15 = paddingLeft + scrollX;
                        childAt.layout(i15, paddingTop, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i6 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i16;
                    if (i12 != 16) {
                        if (i12 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i12 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i7 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i17 = paddingLeft + scrollX;
                        childAt.layout(i17, paddingTop, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i7 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i18 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i18;
                    int i19 = paddingLeft + scrollX;
                    childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + paddingTop);
                    i8++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i6 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                d dVar2 = (d) childAt2.getLayoutParams();
                if (!dVar2.f12249a && (cVarI = i(childAt2)) != null) {
                    float f2 = i20;
                    int i22 = ((int) (cVarI.f12248e * f2)) + paddingLeft;
                    if (dVar2.f12251d) {
                        dVar2.f12251d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f2 * dVar2.f12250c), 1073741824), View.MeasureSpec.makeMeasureSpec((i7 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.n = paddingTop;
        this.o = i7 - paddingBottom;
        this.P = i8;
        if (this.N) {
            z2 = false;
            v(this.f12234f, 0, false, false);
        } else {
            z2 = false;
        }
        this.N = z2;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        d dVar;
        d dVar2;
        int i4;
        setMeasuredDimension(View.getDefaultSize(0, i2), View.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.z = Math.min(measuredWidth / 10, this.y);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z = true;
            int i6 = 1073741824;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8 && (dVar2 = (d) childAt.getLayoutParams()) != null && dVar2.f12249a) {
                int i7 = dVar2.b;
                int i8 = i7 & 7;
                int i9 = i7 & 112;
                boolean z2 = i9 == 48 || i9 == 80;
                if (i8 != 3 && i8 != 5) {
                    z = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z2) {
                    i4 = Integer.MIN_VALUE;
                    i10 = 1073741824;
                } else {
                    i4 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i11 = ((ViewGroup.LayoutParams) dVar2).width;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingLeft;
                    }
                    i10 = 1073741824;
                } else {
                    i11 = paddingLeft;
                }
                int i12 = ((ViewGroup.LayoutParams) dVar2).height;
                if (i12 == -2) {
                    i12 = measuredHeight;
                    i6 = i4;
                } else if (i12 == -1) {
                    i12 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i10), View.MeasureSpec.makeMeasureSpec(i12, i6));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.r = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.s = true;
        r();
        this.s = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((dVar = (d) childAt2.getLayoutParams()) == null || !dVar.f12249a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * dVar.f12250c), 1073741824), this.r);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        int i5;
        c cVarI;
        int childCount = getChildCount();
        if ((i2 & 2) != 0) {
            i4 = childCount;
            i3 = 0;
            i5 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
            i5 = -1;
        }
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (cVarI = i(childAt)) != null && cVarI.b == this.f12234f && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i5;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f10073a);
        a aVar = this.f12233e;
        int i2 = savedState.f12242c;
        if (aVar != null) {
            x(i2, 0, false, true);
        } else {
            this.f12235g = i2;
            this.f12236h = savedState.f12243d;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12242c = this.f12234f;
        a aVar = this.f12233e;
        if (aVar != null) {
            aVar.getClass();
            savedState.f12243d = null;
        }
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.f12240l;
            t(i2, i4, i6, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        boolean zU = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f12233e) == null || aVar.b() == 0) {
            return false;
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f12237i.abortAnimation();
            this.u = false;
            r();
            float x = motionEvent.getX();
            this.D = x;
            this.B = x;
            float y = motionEvent.getY();
            this.E = y;
            this.C = y;
            this.F = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.B = motionEvent.getX(actionIndex);
                        this.F = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        n(motionEvent);
                        this.B = motionEvent.getX(motionEvent.findPointerIndex(this.F));
                    }
                } else if (this.w) {
                    v(this.f12234f, 0, true, false);
                    zU = u();
                }
            } else if (!this.w) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.F);
                if (iFindPointerIndex == -1) {
                    zU = u();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.B);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y2 - this.C);
                    if (fAbs > this.A && fAbs > fAbs2) {
                        this.w = true;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        float f2 = this.D;
                        float f3 = x2 - f2;
                        int i2 = this.A;
                        this.B = f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f2 + i2 : f2 - i2;
                        this.C = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.w) {
                        zU = q(motionEvent.getX(motionEvent.findPointerIndex(this.F)));
                    }
                }
            } else if (this.w) {
                zU = q(motionEvent.getX(motionEvent.findPointerIndex(this.F)));
            }
        } else if (this.w) {
            VelocityTracker velocityTracker = this.G;
            velocityTracker.computeCurrentVelocity(1000, this.I);
            int xVelocity = (int) velocityTracker.getXVelocity(this.F);
            this.u = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            c cVarJ = j();
            float f4 = clientWidth;
            float f5 = this.f12240l / f4;
            int iMax = cVarJ.b;
            float f6 = ((scrollX / f4) - cVarJ.f12248e) / (cVarJ.f12247d + f5);
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.F)) - this.D)) <= this.J || Math.abs(xVelocity) <= this.H) {
                iMax += (int) (f6 + (iMax >= this.f12234f ? 0.4f : 0.6f));
            } else if (xVelocity <= 0) {
                iMax++;
            }
            ArrayList arrayList = this.b;
            if (arrayList.size() > 0) {
                iMax = Math.max(((c) arrayList.get(0)).b, Math.min(iMax, ((c) l.g(1, arrayList)).b));
            }
            x(iMax, xVelocity, true, true);
            zU = u();
        }
        if (zU) {
            WeakHashMap weakHashMap = x0.f10008a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    public final boolean p(int i2) {
        if (this.b.size() == 0) {
            if (!this.N) {
                this.O = false;
                m(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                if (!this.O) {
                    defpackage.e.f("onPageScrolled did not call superclass implementation");
                    return false;
                }
            }
            return false;
        }
        c cVarJ = j();
        int clientWidth = getClientWidth();
        int i3 = this.f12240l;
        int i4 = clientWidth + i3;
        float f2 = clientWidth;
        int i5 = cVarJ.b;
        float f3 = ((i2 / f2) - cVarJ.f12248e) / (cVarJ.f12247d + (i3 / f2));
        this.O = false;
        m(i5, f3, (int) (i4 * f3));
        if (this.O) {
            return true;
        }
        defpackage.e.f("onPageScrolled did not call superclass implementation");
        return false;
    }

    public final boolean q(float f2) {
        boolean z;
        boolean z2;
        float f3 = this.B - f2;
        this.B = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.p * clientWidth;
        float f5 = this.q * clientWidth;
        ArrayList arrayList = this.b;
        boolean z3 = false;
        c cVar = (c) arrayList.get(0);
        c cVar2 = (c) l.g(1, arrayList);
        if (cVar.b != 0) {
            f4 = cVar.f12248e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (cVar2.b != this.f12233e.b() - 1) {
            f5 = cVar2.f12248e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f4) {
            if (z) {
                this.L.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z2) {
                this.M.onPull(Math.abs(scrollX - f5) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.B = (scrollX - i2) + this.B;
        scrollTo(i2, getScrollY());
        p(i2);
        return z3;
    }

    public final void r() {
        s(this.f12234f);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.s) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c3 A[PHI: r7 r11 r15
  0x00c3: PHI (r7v15 int) = (r7v14 int), (r7v4 int), (r7v18 int) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r11v26 int) = (r11v1 int), (r11v25 int), (r11v29 int) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r15v6 float) = (r15v4 float), (r15v5 float), (r15v3 float) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0145 A[PHI: r3 r12
  0x0145: PHI (r3v21 float) = (r3v19 float), (r3v20 float), (r3v18 float) binds: [B:96:0x016c, B:93:0x0156, B:86:0x013c] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r12v25 int) = (r12v23 int), (r12v24 int), (r12v22 int) binds: [B:96:0x016c, B:93:0x0156, B:86:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    public final void s(int i2) {
        c cVarK;
        String hexString;
        ArrayList arrayList;
        c cVarA;
        float f2;
        c cVarI;
        c cVarI2;
        int i3;
        int i4;
        c cVar;
        c cVar2;
        c cVar3;
        int i5 = this.f12234f;
        if (i5 != i2) {
            cVarK = k(i5);
            this.f12234f = i2;
        } else {
            cVarK = null;
        }
        if (this.f12233e == null || this.u || getWindowToken() == null) {
            return;
        }
        this.f12233e.getClass();
        int i6 = this.v;
        int iMax = Math.max(0, this.f12234f - i6);
        int iB = this.f12233e.b();
        int iMin = Math.min(iB - 1, this.f12234f + i6);
        if (iB != this.f12230a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            l.B(this.f12230a, iB, ", found: ", " Pager id: ", sb);
            sb.append(hexString);
            sb.append(" Pager class: ");
            sb.append(getClass());
            sb.append(" Problematic adapter: ");
            d2.l(sb, this.f12233e.getClass());
            return;
        }
        int i7 = 0;
        while (true) {
            arrayList = this.b;
            if (i7 < arrayList.size()) {
                cVarA = (c) arrayList.get(i7);
                int i8 = cVarA.b;
                int i9 = this.f12234f;
                if (i8 >= i9) {
                    if (i8 != i9) {
                        break;
                    } else {
                        break;
                    }
                }
                i7++;
            }
            cVarA = null;
            break;
        }
        if (cVarA == null && iB > 0) {
            cVarA = a(this.f12234f, i7);
        }
        if (cVarA != null) {
            int i10 = i7 - 1;
            c cVar4 = i10 >= 0 ? (c) arrayList.get(i10) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : (getPaddingLeft() / clientWidth) + (2.0f - cVarA.f12247d);
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            for (int i11 = this.f12234f - 1; i11 >= 0; i11--) {
                if (f3 < paddingLeft || i11 >= iMax) {
                    if (cVar4 == null || i11 != cVar4.b) {
                        f3 += a(i11, i10 + 1).f12247d;
                        i7++;
                        if (i10 >= 0) {
                            cVar3 = (c) arrayList.get(i10);
                        } else {
                            cVar3 = null;
                        }
                    } else {
                        f3 += cVar4.f12247d;
                        i10--;
                        if (i10 >= 0) {
                            cVar3 = (c) arrayList.get(i10);
                        } else {
                            cVar3 = null;
                        }
                    }
                    cVar4 = cVar3;
                } else {
                    if (cVar4 == null) {
                        break;
                    }
                    if (i11 == cVar4.b && !cVar4.f12246c) {
                        arrayList.remove(i10);
                        this.f12233e.a(this, cVar4.f12245a);
                        i10--;
                        i7--;
                        if (i10 >= 0) {
                            cVar3 = (c) arrayList.get(i10);
                        } else {
                            cVar3 = null;
                        }
                        cVar4 = cVar3;
                    }
                }
            }
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f4 = cVarA.f12247d;
            int i12 = i7 + 1;
            if (f4 < 2.0f) {
                c cVar5 = i12 < arrayList.size() ? (c) arrayList.get(i12) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i13 = i12;
                for (int i14 = this.f12234f + 1; i14 < iB; i14++) {
                    if (f4 >= paddingRight && i14 > iMin) {
                        if (cVar5 == null) {
                            break;
                        }
                        if (i14 == cVar5.b && !cVar5.f12246c) {
                            arrayList.remove(i13);
                            this.f12233e.a(this, cVar5.f12245a);
                            if (i13 < arrayList.size()) {
                                cVar5 = (c) arrayList.get(i13);
                            } else {
                                cVar5 = null;
                            }
                        }
                    } else if (cVar5 == null || i14 != cVar5.b) {
                        c cVarA2 = a(i14, i13);
                        i13++;
                        f4 += cVarA2.f12247d;
                        if (i13 < arrayList.size()) {
                            cVar5 = (c) arrayList.get(i13);
                        } else {
                            cVar5 = null;
                        }
                    } else {
                        f4 += cVar5.f12247d;
                        i13++;
                        if (i13 < arrayList.size()) {
                            cVar5 = (c) arrayList.get(i13);
                        } else {
                            cVar5 = null;
                        }
                    }
                }
            }
            int iB2 = this.f12233e.b();
            int clientWidth2 = getClientWidth();
            float f5 = clientWidth2 > 0 ? this.f12240l / clientWidth2 : 0.0f;
            if (cVarK != null) {
                int i15 = cVarK.b;
                int i16 = cVarA.b;
                if (i15 < i16) {
                    float f6 = cVarK.f12248e + cVarK.f12247d + f5;
                    int i17 = i15 + 1;
                    int i18 = 0;
                    while (i17 <= cVarA.b && i18 < arrayList.size()) {
                        Object obj = arrayList.get(i18);
                        while (true) {
                            cVar2 = (c) obj;
                            if (i17 <= cVar2.b || i18 >= arrayList.size() - 1) {
                                break;
                            }
                            i18++;
                            obj = arrayList.get(i18);
                        }
                        while (i17 < cVar2.b) {
                            this.f12233e.getClass();
                            f6 += 1.0f + f5;
                            i17++;
                        }
                        cVar2.f12248e = f6;
                        f6 += cVar2.f12247d + f5;
                        i17++;
                    }
                } else if (i15 > i16) {
                    int size = arrayList.size() - 1;
                    float f7 = cVarK.f12248e;
                    while (true) {
                        i15--;
                        if (i15 < cVarA.b || size < 0) {
                            break;
                        }
                        Object obj2 = arrayList.get(size);
                        while (true) {
                            cVar = (c) obj2;
                            if (i15 >= cVar.b || size <= 0) {
                                break;
                            }
                            size--;
                            obj2 = arrayList.get(size);
                        }
                        while (i15 > cVar.b) {
                            this.f12233e.getClass();
                            f7 -= 1.0f + f5;
                            i15--;
                        }
                        f7 -= cVar.f12247d + f5;
                        cVar.f12248e = f7;
                    }
                }
            }
            int size2 = arrayList.size();
            float f8 = cVarA.f12248e;
            int i19 = cVarA.b;
            int i20 = i19 - 1;
            this.p = i19 == 0 ? f8 : -3.4028235E38f;
            int i21 = iB2 - 1;
            this.q = i19 == i21 ? (cVarA.f12247d + f8) - 1.0f : Float.MAX_VALUE;
            int i22 = i7 - 1;
            while (i22 >= 0) {
                c cVar6 = (c) arrayList.get(i22);
                while (true) {
                    i4 = cVar6.b;
                    if (i20 <= i4) {
                        break;
                    }
                    i20--;
                    this.f12233e.getClass();
                    f8 -= 1.0f + f5;
                }
                f8 -= cVar6.f12247d + f5;
                cVar6.f12248e = f8;
                if (i4 == 0) {
                    this.p = f8;
                }
                i22--;
                i20--;
            }
            float f9 = cVarA.f12248e + cVarA.f12247d + f5;
            int i23 = cVarA.b;
            while (true) {
                i23++;
                if (i12 >= size2) {
                    break;
                }
                c cVar7 = (c) arrayList.get(i12);
                while (true) {
                    i3 = cVar7.b;
                    if (i23 >= i3) {
                        break;
                    }
                    i23++;
                    this.f12233e.getClass();
                    f9 += 1.0f + f5;
                }
                if (i3 == i21) {
                    this.q = (cVar7.f12247d + f9) - 1.0f;
                }
                cVar7.f12248e = f9;
                f9 += cVar7.f12247d + f5;
                i12++;
            }
            this.f12233e.getClass();
        } else {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        this.f12233e.getClass();
        int childCount = getChildCount();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt = getChildAt(i24);
            d dVar = (d) childAt.getLayoutParams();
            dVar.getClass();
            if (!dVar.f12249a && dVar.f12250c == f2 && (cVarI2 = i(childAt)) != null) {
                dVar.f12250c = cVarI2.f12247d;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == null) {
                cVarI = null;
                break;
            }
            while (true) {
                Object parent = viewFindFocus.getParent();
                if (parent == this) {
                    cVarI = i(viewFindFocus);
                    break;
                } else {
                    if (parent == null || !(parent instanceof View)) {
                        cVarI = null;
                        break;
                    }
                    viewFindFocus = (View) parent;
                }
            }
            if (cVarI == null || cVarI.b != this.f12234f) {
                for (int i25 = 0; i25 < getChildCount(); i25++) {
                    View childAt2 = getChildAt(i25);
                    c cVarI3 = i(childAt2);
                    if (cVarI3 != null && cVarI3.b == this.f12234f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void setAdapter(a aVar) {
        ArrayList arrayList = this.b;
        a aVar2 = this.f12233e;
        if (aVar2 != null) {
            synchronized (aVar2) {
                aVar2.b = null;
            }
            this.f12233e.getClass();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                c cVar = (c) arrayList.get(i2);
                a aVar3 = this.f12233e;
                int i3 = cVar.b;
                aVar3.a(this, cVar.f12245a);
            }
            this.f12233e.getClass();
            arrayList.clear();
            int i4 = 0;
            while (i4 < getChildCount()) {
                if (!((d) getChildAt(i4).getLayoutParams()).f12249a) {
                    removeViewAt(i4);
                    i4--;
                }
                i4++;
            }
            this.f12234f = 0;
            scrollTo(0, 0);
        }
        this.f12233e = aVar;
        this.f12230a = 0;
        if (aVar != null) {
            if (this.f12239k == null) {
                this.f12239k = new a2(this, 1);
            }
            a aVar4 = this.f12233e;
            a2 a2Var = this.f12239k;
            synchronized (aVar4) {
                aVar4.b = a2Var;
            }
            this.u = false;
            boolean z = this.N;
            this.N = true;
            this.f12230a = this.f12233e.b();
            if (this.f12235g >= 0) {
                this.f12233e.getClass();
                x(this.f12235g, 0, false, true);
                this.f12235g = -1;
                this.f12236h = null;
            } else if (z) {
                requestLayout();
            } else {
                r();
            }
        }
        ArrayList arrayList2 = this.S;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.S.size();
        for (int i5 = 0; i5 < size; i5++) {
            com.google.android.material.tabs.b bVar = (com.google.android.material.tabs.b) this.S.get(i5);
            TabLayout tabLayout = bVar.b;
            if (tabLayout.I == this) {
                tabLayout.p(aVar, bVar.f22443a);
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.u = false;
        x(i2, 0, !this.N, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.v) {
            this.v = i2;
            r();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(f fVar) {
        this.R = fVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.f12240l;
        this.f12240l = i2;
        int width = getWidth();
        t(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f12241m = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i2) {
        if (this.U == i2) {
            return;
        }
        this.U = i2;
        f fVar = this.R;
        if (fVar != null) {
            fVar.b(i2);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                f fVar2 = (f) this.Q.get(i3);
                if (fVar2 != null) {
                    fVar2.b(i2);
                }
            }
        }
    }

    public final void t(int i2, int i3, int i4, int i5) {
        if (i3 > 0 && !this.b.isEmpty()) {
            if (!this.f12237i.isFinished()) {
                this.f12237i.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)), getScrollY());
                return;
            }
        }
        c cVarK = k(this.f12234f);
        int iMin = (int) ((cVarK != null ? Math.min(cVarK.f12248e, this.q) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * ((i2 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            e(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public final boolean u() {
        this.F = -1;
        this.w = false;
        this.x = false;
        VelocityTracker velocityTracker = this.G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.G = null;
        }
        this.L.onRelease();
        this.M.onRelease();
        return this.L.isFinished() || this.M.isFinished();
    }

    public final void v(int i2, int i3, boolean z, boolean z2) {
        int iMax;
        int scrollX;
        int iAbs;
        c cVarK = k(i2);
        if (cVarK != null) {
            iMax = (int) (Math.max(this.p, Math.min(cVarK.f12248e, this.q)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z) {
            if (z2) {
                g(i2);
            }
            e(false);
            scrollTo(iMax, 0);
            p(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.f12237i;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                boolean z3 = this.f12238j;
                Scroller scroller2 = this.f12237i;
                scrollX = z3 ? scroller2.getCurrX() : scroller2.getStartX();
                this.f12237i.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i4 = scrollX;
            int scrollY = getScrollY();
            int i5 = iMax - i4;
            int i6 = 0 - scrollY;
            if (i5 == 0 && i6 == 0) {
                e(false);
                r();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i7 = clientWidth / 2;
                float f2 = clientWidth;
                float f3 = i7;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i5) * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
                int iAbs2 = Math.abs(i3);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.f12233e.getClass();
                    iAbs = (int) (((Math.abs(i5) / ((f2 * 1.0f) + this.f12240l)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.f12238j = false;
                this.f12237i.startScroll(i4, scrollY, i5, i6, iMin);
                WeakHashMap weakHashMap = x0.f10008a;
                postInvalidateOnAnimation();
            }
        }
        if (z2) {
            g(i2);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f12241m;
    }

    public final void w(int i2, boolean z) {
        this.u = false;
        x(i2, 0, z, false);
    }

    public final void x(int i2, int i3, boolean z, boolean z2) {
        a aVar = this.f12233e;
        if (aVar == null || aVar.b() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.b;
        if (!z2 && this.f12234f == i2 && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= this.f12233e.b()) {
            i2 = this.f12233e.b() - 1;
        }
        int i4 = this.v;
        int i5 = this.f12234f;
        if (i2 > i5 + i4 || i2 < i5 - i4) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((c) arrayList.get(i6)).f12246c = true;
            }
        }
        boolean z3 = this.f12234f != i2;
        if (!this.N) {
            s(i2);
            v(i2, i3, z, z3);
        } else {
            this.f12234f = i2;
            if (z3) {
                g(i2);
            }
            requestLayout();
        }
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(getContext().getDrawable(i2));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList();
        this.f12231c = new c();
        this.f12232d = new Rect();
        this.f12235g = -1;
        this.f12236h = null;
        this.p = -3.4028235E38f;
        this.q = Float.MAX_VALUE;
        this.v = 1;
        this.F = -1;
        this.N = true;
        this.T = new y(this, 14);
        this.U = 0;
        l();
    }
}

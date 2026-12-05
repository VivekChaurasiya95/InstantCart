package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.y;
import androidx.collection.u;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.v0;
import androidx.work.impl.model.o;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f12276a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f12277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f12280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f12281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f12283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f12284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l f12285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f12286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f12287m;
    public b n;
    public c o;
    public a1 p;
    public boolean q;
    public boolean r;
    public int s;
    public o t;

    /* JADX INFO: loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new n();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12288a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f12289c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f12288a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.f12289c, i2);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f12276a = new Rect();
        this.b = new Rect();
        this.f12277c = new g();
        this.f12279e = false;
        this.f12280f = new f(this, 0);
        this.f12282h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        d(context, null);
    }

    public final boolean a() {
        b bVar = this.n;
        e eVar = bVar.b;
        if (eVar.f12305f == 1) {
            return false;
        }
        bVar.f12296g = 0;
        bVar.f12295f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        bVar.f12297h = SystemClock.uptimeMillis();
        VelocityTracker velocityTracker = bVar.f12293d;
        if (velocityTracker == null) {
            bVar.f12293d = VelocityTracker.obtain();
            bVar.f12294e = ViewConfiguration.get(bVar.f12291a.getContext()).getScaledMaximumFlingVelocity();
        } else {
            velocityTracker.clear();
        }
        eVar.f12304e = 4;
        eVar.h(true);
        if (eVar.f12305f != 0) {
            bVar.f12292c.C0();
        }
        long j2 = bVar.f12297h;
        MotionEvent motionEventObtain = MotionEvent.obtain(j2, j2, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
        bVar.f12293d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public final void b() {
        b bVar = this.n;
        e eVar = bVar.b;
        boolean z = eVar.f12312m;
        if (z) {
            if (eVar.f12305f != 1 || z) {
                eVar.f12312m = false;
                eVar.i();
                d dVar = eVar.f12306g;
                if (dVar.f12300c == 0) {
                    int i2 = dVar.f12299a;
                    if (i2 != eVar.f12307h) {
                        eVar.e(i2);
                    }
                    eVar.f(0);
                    eVar.g();
                } else {
                    eVar.f(2);
                }
            }
            VelocityTracker velocityTracker = bVar.f12293d;
            velocityTracker.computeCurrentVelocity(1000, bVar.f12294e);
            if (bVar.f12292c.N((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
                return;
            }
            ViewPager2 viewPager2 = bVar.f12291a;
            View viewG = viewPager2.f12285k.g(viewPager2.f12281g);
            if (viewG == null) {
                return;
            }
            int[] iArrC = viewPager2.f12285k.c(viewPager2.f12281g, viewG);
            int i3 = iArrC[0];
            if (i3 == 0 && iArrC[1] == 0) {
                return;
            }
            viewPager2.f12284j.x0(i3, iArrC[1], null);
        }
    }

    public final void c(float f2) {
        b bVar = this.n;
        if (bVar.b.f12312m) {
            float f3 = bVar.f12295f - f2;
            bVar.f12295f = f3;
            int iRound = Math.round(f3 - bVar.f12296g);
            bVar.f12296g += iRound;
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean z = bVar.f12291a.getOrientation() == 0;
            int i2 = z ? iRound : 0;
            if (z) {
                iRound = 0;
            }
            float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f5 = z ? bVar.f12295f : 0.0f;
            if (!z) {
                f4 = bVar.f12295f;
            }
            float f6 = f4;
            bVar.f12292c.scrollBy(i2, iRound);
            MotionEvent motionEventObtain = MotionEvent.obtain(bVar.f12297h, jUptimeMillis, 2, f5, f6, 0);
            bVar.f12293d.addMovement(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.f12284j.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.f12284j.canScrollVertically(i2);
    }

    public final void d(Context context, AttributeSet attributeSet) {
        ViewPager2 viewPager2;
        this.t = new o(this);
        m mVar = new m(this, context);
        this.f12284j = mVar;
        WeakHashMap weakHashMap = x0.f10008a;
        mVar.setId(View.generateViewId());
        this.f12284j.setDescendantFocusability(131072);
        i iVar = new i(this, context);
        this.f12281g = iVar;
        this.f12284j.setLayoutManager(iVar);
        int i2 = 1;
        this.f12284j.setScrollingTouchSlop(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.viewpager2.a.ViewPager2);
        if (Build.VERSION.SDK_INT >= 29) {
            viewPager2 = this;
            viewPager2.saveAttributeDataForStyleable(context, androidx.viewpager2.a.ViewPager2, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        } else {
            viewPager2 = this;
        }
        try {
            int i3 = 0;
            viewPager2.setOrientation(typedArrayObtainStyledAttributes.getInt(androidx.viewpager2.a.ViewPager2_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
            viewPager2.f12284j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            viewPager2.f12284j.j(new h());
            e eVar = new e(viewPager2);
            viewPager2.f12286l = eVar;
            viewPager2.n = new b(viewPager2, eVar, viewPager2.f12284j);
            l lVar = new l(viewPager2);
            viewPager2.f12285k = lVar;
            lVar.b(viewPager2.f12284j);
            viewPager2.f12284j.l(viewPager2.f12286l);
            g gVar = new g();
            viewPager2.f12287m = gVar;
            viewPager2.f12286l.f12301a = gVar;
            g gVar2 = new g(viewPager2, i3);
            g gVar3 = new g(viewPager2, i2);
            ((ArrayList) gVar.b).add(gVar2);
            ((ArrayList) viewPager2.f12287m.b).add(gVar3);
            o oVar = viewPager2.t;
            m mVar2 = viewPager2.f12284j;
            oVar.getClass();
            mVar2.setImportantForAccessibility(2);
            oVar.f12638d = new f(oVar, i2);
            ViewPager2 viewPager3 = (ViewPager2) oVar.f12639e;
            if (viewPager3.getImportantForAccessibility() == 0) {
                viewPager3.setImportantForAccessibility(1);
            }
            ((ArrayList) viewPager2.f12287m.b).add(viewPager2.f12277c);
            c cVar = new c(viewPager2.f12281g);
            viewPager2.o = cVar;
            ((ArrayList) viewPager2.f12287m.b).add(cVar);
            m mVar3 = viewPager2.f12284j;
            viewPager2.attachViewToParent(mVar3, 0, mVar3.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i2 = ((SavedState) parcelable).f12288a;
            sparseArray.put(this.f12284j.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        h();
    }

    public final boolean e() {
        return this.n.b.f12312m;
    }

    public final void f(j jVar) {
        ((ArrayList) this.f12277c.b).add(jVar);
    }

    public final void g() {
        if (this.o.b == null) {
            return;
        }
        e eVar = this.f12286l;
        eVar.i();
        d dVar = eVar.f12306g;
        double d2 = ((double) dVar.f12299a) + ((double) dVar.b);
        int i2 = (int) d2;
        float f2 = (float) (d2 - ((double) i2));
        this.o.b(i2, f2, Math.round(getPageSize() * f2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.t.getClass();
        this.t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public v0 getAdapter() {
        return this.f12284j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f12278d;
    }

    public int getItemDecorationCount() {
        return this.f12284j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.s;
    }

    public int getOrientation() {
        return this.f12281g.p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        m mVar = this.f12284j;
        if (getOrientation() == 0) {
            height = mVar.getWidth() - mVar.getPaddingLeft();
            paddingBottom = mVar.getPaddingRight();
        } else {
            height = mVar.getHeight() - mVar.getPaddingTop();
            paddingBottom = mVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f12286l.f12305f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        v0 adapter;
        if (this.f12282h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f12283i;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.k) {
                androidx.viewpager2.adapter.i iVar = (androidx.viewpager2.adapter.i) ((androidx.viewpager2.adapter.k) adapter);
                u uVar = iVar.f12270f;
                u uVar2 = iVar.f12271g;
                if (!uVar2.d() || !uVar.d()) {
                    defpackage.e.f("Expected the adapter to be 'fresh' while restoring state.");
                    return;
                }
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(iVar.getClass().getClassLoader());
                }
                for (String str : bundle.keySet()) {
                    if (str.startsWith("f#") && str.length() > 2) {
                        uVar.f(Long.parseLong(str.substring(2)), iVar.f12269e.getFragment(bundle, str));
                    } else {
                        if (!str.startsWith("s#") || str.length() <= 2) {
                            com.google.gson.internal.c.t("Unexpected key in savedState: ".concat(str));
                            return;
                        }
                        long j2 = Long.parseLong(str.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                        if (iVar.x(j2)) {
                            uVar2.f(j2, savedState);
                        }
                    }
                }
                if (!uVar.d()) {
                    iVar.f12275k = true;
                    iVar.f12274j = true;
                    iVar.z();
                    Handler handler = new Handler(Looper.getMainLooper());
                    y yVar = new y(iVar, 15);
                    iVar.f12268d.addObserver(new androidx.viewpager2.adapter.d(handler, yVar));
                    handler.postDelayed(yVar, 10000L);
                }
            }
            this.f12283i = null;
        }
        int iMax = Math.max(0, Math.min(this.f12282h, adapter.e() - 1));
        this.f12278d = iMax;
        this.f12282h = -1;
        this.f12284j.u0(iMax);
        this.t.m();
    }

    public final void i(int i2, boolean z) {
        if (e()) {
            defpackage.e.f("Cannot change current item when ViewPager2 is fake dragging");
        } else {
            j(i2, z);
        }
    }

    public final void j(int i2, boolean z) {
        v0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f12282h != -1) {
                this.f12282h = Math.max(i2, 0);
                return;
            }
            return;
        }
        if (adapter.e() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i2, 0), adapter.e() - 1);
        int i3 = this.f12278d;
        if (iMin == i3 && this.f12286l.f12305f == 0) {
            return;
        }
        if (iMin == i3 && z) {
            return;
        }
        double d2 = i3;
        this.f12278d = iMin;
        this.t.m();
        e eVar = this.f12286l;
        if (eVar.f12305f != 0) {
            eVar.i();
            d dVar = eVar.f12306g;
            d2 = ((double) dVar.f12299a) + ((double) dVar.b);
        }
        e eVar2 = this.f12286l;
        eVar2.getClass();
        eVar2.f12304e = z ? 2 : 3;
        eVar2.f12312m = false;
        boolean z2 = eVar2.f12308i != iMin;
        eVar2.f12308i = iMin;
        eVar2.f(2);
        if (z2) {
            eVar2.e(iMin);
        }
        if (!z) {
            this.f12284j.u0(iMin);
            return;
        }
        double d3 = iMin;
        double dAbs = Math.abs(d3 - d2);
        m mVar = this.f12284j;
        if (dAbs <= 3.0d) {
            mVar.y0(iMin);
            return;
        }
        mVar.u0(d3 > d2 ? iMin - 3 : iMin + 3);
        m mVar2 = this.f12284j;
        mVar2.post(new androidx.core.provider.a(iMin, mVar2));
    }

    public final void k(j jVar) {
        ((ArrayList) this.f12277c.b).remove(jVar);
    }

    public final void l() {
        l lVar = this.f12285k;
        if (lVar == null) {
            defpackage.e.f("Design assumption violated.");
            return;
        }
        View viewG = lVar.g(this.f12281g);
        if (viewG == null) {
            return;
        }
        this.f12281g.getClass();
        int iA = ((e1) viewG.getLayoutParams()).a();
        if (iA != this.f12278d && getScrollState() == 0) {
            this.f12287m.c(iA);
        }
        this.f12279e = false;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iE;
        int iE2;
        int iE3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.t.f12639e;
        if (viewPager2.getAdapter() == null) {
            iE = 0;
            iE2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iE = viewPager2.getAdapter().e();
            iE2 = 0;
        } else {
            iE2 = viewPager2.getAdapter().e();
            iE = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) androidx.core.view.accessibility.d.a(iE, iE2, 0).f9881a);
        v0 adapter = viewPager2.getAdapter();
        if (adapter == null || (iE3 = adapter.e()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.f12278d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.f12278d < iE3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.f12284j.getMeasuredWidth();
        int measuredHeight = this.f12284j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f12276a;
        rect.left = paddingLeft;
        rect.right = (i4 - i2) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i5 - i3) - getPaddingBottom();
        Rect rect2 = this.b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f12284j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f12279e) {
            l();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        measureChild(this.f12284j, i2, i3);
        int measuredWidth = this.f12284j.getMeasuredWidth();
        int measuredHeight = this.f12284j.getMeasuredHeight();
        int measuredState = this.f12284j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f12282h = savedState.b;
        this.f12283i = savedState.f12289c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12288a = this.f12284j.getId();
        int i2 = this.f12282h;
        if (i2 == -1) {
            i2 = this.f12278d;
        }
        savedState.b = i2;
        Parcelable parcelable = this.f12283i;
        if (parcelable != null) {
            savedState.f12289c = parcelable;
            return savedState;
        }
        Object adapter = this.f12284j.getAdapter();
        if (adapter instanceof androidx.viewpager2.adapter.k) {
            androidx.viewpager2.adapter.i iVar = (androidx.viewpager2.adapter.i) ((androidx.viewpager2.adapter.k) adapter);
            iVar.getClass();
            u uVar = iVar.f12270f;
            int iH = uVar.h();
            u uVar2 = iVar.f12271g;
            Bundle bundle = new Bundle(uVar2.h() + iH);
            for (int i3 = 0; i3 < uVar.h(); i3++) {
                long jE = uVar.e(i3);
                Fragment fragment = (Fragment) uVar.b(jE);
                if (fragment != null && fragment.isAdded()) {
                    iVar.f12269e.putFragment(bundle, androidx.camera.camera2.internal.l.k(jE, "f#"), fragment);
                }
            }
            for (int i4 = 0; i4 < uVar2.h(); i4++) {
                long jE2 = uVar2.e(i4);
                if (iVar.x(jE2)) {
                    bundle.putParcelable(androidx.camera.camera2.internal.l.k(jE2, "s#"), (Parcelable) uVar2.b(jE2));
                }
            }
            savedState.f12289c = bundle;
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        this.t.getClass();
        if (i2 != 8192 && i2 != 4096) {
            return super.performAccessibilityAction(i2, bundle);
        }
        o oVar = this.t;
        oVar.getClass();
        ViewPager2 viewPager2 = (ViewPager2) oVar.f12639e;
        if (i2 != 8192 && i2 != 4096) {
            kotlinx.io.a.z();
            return false;
        }
        int currentItem = i2 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.r) {
            viewPager2.j(currentItem, true);
        }
        return true;
    }

    public void setAdapter(v0 v0Var) {
        v0 adapter = this.f12284j.getAdapter();
        o oVar = this.t;
        if (adapter != null) {
            adapter.f11568a.unregisterObserver((f) oVar.f12638d);
        } else {
            oVar.getClass();
        }
        f fVar = this.f12280f;
        if (adapter != null) {
            adapter.f11568a.unregisterObserver(fVar);
        }
        this.f12284j.setAdapter(v0Var);
        this.f12278d = 0;
        h();
        o oVar2 = this.t;
        oVar2.m();
        if (v0Var != null) {
            v0Var.v((f) oVar2.f12638d);
        }
        if (v0Var != null) {
            v0Var.v(fVar);
        }
    }

    public void setCurrentItem(int i2) {
        i(i2, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.t.m();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1 && i2 != -1) {
            com.google.gson.internal.c.t("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.s = i2;
            this.f12284j.requestLayout();
        }
    }

    public void setOrientation(int i2) {
        this.f12281g.u1(i2);
        this.t.m();
    }

    public void setPageTransformer(k kVar) {
        boolean z = this.q;
        if (kVar != null) {
            if (!z) {
                this.p = this.f12284j.getItemAnimator();
                this.q = true;
            }
            this.f12284j.setItemAnimator(null);
        } else if (z) {
            this.f12284j.setItemAnimator(this.p);
            this.p = null;
            this.q = false;
        }
        c cVar = this.o;
        if (kVar == cVar.b) {
            return;
        }
        cVar.b = kVar;
        g();
    }

    public void setUserInputEnabled(boolean z) {
        this.r = z;
        this.t.m();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12276a = new Rect();
        this.b = new Rect();
        this.f12277c = new g();
        this.f12279e = false;
        this.f12280f = new f(this, 0);
        this.f12282h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        d(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f12276a = new Rect();
        this.b = new Rect();
        this.f12277c = new g();
        this.f12279e = false;
        this.f12280f = new f(this, 0);
        this.f12282h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        d(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f12276a = new Rect();
        this.b = new Rect();
        this.f12277c = new g();
        this.f12279e = false;
        this.f12280f = new f(this, 0);
        this.f12282h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        d(context, attributeSet);
    }
}

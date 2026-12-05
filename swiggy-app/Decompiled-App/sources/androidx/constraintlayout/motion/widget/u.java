package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements com.google.android.play.core.splitinstall.testing.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9402a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f9407g;

    public u(View view, in.swiggy.android.feature.landing.service.a aVar, View view2) {
        view.getClass();
        this.f9403c = view;
        this.f9404d = aVar;
        this.f9405e = view2;
        androidx.coordinatorlayout.widget.d dVar = new androidx.coordinatorlayout.widget.d(this, 1);
        androidx.camera.view.f fVar = new androidx.camera.view.f(this, 4);
        this.f9407g = fVar;
        boolean z = view instanceof ViewGroup;
        ViewGroup viewGroup = z ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(true);
        }
        view.setOutlineProvider(new androidx.compose.ui.graphics.layer.k(4));
        view.setClipToOutline(true);
        ViewGroup viewGroup2 = z ? (ViewGroup) view : null;
        if (viewGroup2 != null) {
            viewGroup2.setOnHierarchyChangeListener(dVar);
        }
        view.addOnLayoutChangeListener(fVar);
    }

    public static void d(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.core.widgets.f fVar2) {
        androidx.constraintlayout.core.widgets.e kVar;
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = fVar.u0;
        HashMap map = new HashMap();
        map.put(fVar, fVar2);
        fVar2.u0.clear();
        fVar2.h(fVar, map);
        for (androidx.constraintlayout.core.widgets.e eVar : arrayList) {
            if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
                kVar = new androidx.constraintlayout.core.widgets.a();
            } else if (eVar instanceof androidx.constraintlayout.core.widgets.j) {
                kVar = new androidx.constraintlayout.core.widgets.j();
            } else if (eVar instanceof androidx.constraintlayout.core.widgets.h) {
                kVar = new androidx.constraintlayout.core.widgets.h();
            } else if (eVar instanceof androidx.constraintlayout.core.widgets.m) {
                kVar = new androidx.constraintlayout.core.widgets.m();
            } else {
                kVar = eVar instanceof androidx.constraintlayout.core.widgets.k ? new androidx.constraintlayout.core.widgets.k() : new androidx.constraintlayout.core.widgets.e();
            }
            fVar2.V(kVar);
            map.put(eVar, kVar);
        }
        for (androidx.constraintlayout.core.widgets.e eVar2 : arrayList) {
            ((androidx.constraintlayout.core.widgets.e) map.get(eVar2)).h(eVar2, map);
        }
    }

    public static androidx.constraintlayout.core.widgets.e e(androidx.constraintlayout.core.widgets.f fVar, View view) {
        if (fVar.h0 == view) {
            return fVar;
        }
        ArrayList arrayList = fVar.u0;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) arrayList.get(i2);
            if (eVar.h0 == view) {
                return eVar;
            }
        }
        return null;
    }

    public static boolean f(View view) {
        if (view instanceof WebView) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            Iterable iterableK = kotlin.ranges.r.k(0, viewGroup.getChildCount());
            if (!(iterableK instanceof Collection) || !((Collection) iterableK).isEmpty()) {
                Iterator it = iterableK.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    View childAt = viewGroup.getChildAt(((k0) it).nextInt());
                    childAt.getClass();
                    if (f(childAt)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void h(View view, int i2) {
        if (i2 <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (layoutParams2.height == i2 && layoutParams2.gravity == 80) {
            return;
        }
        layoutParams2.height = i2;
        layoutParams2.gravity = 80;
        view.setLayoutParams(layoutParams2);
    }

    public void a(int i2) {
        int i3;
        this.b = i2;
        View view = (View) this.f9403c;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height != i2) {
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
        int i4 = this.b;
        boolean z = i4 > 0 && ((i3 = this.f9402a) <= 0 || i4 < i3);
        View view2 = (View) this.f9405e;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(z ? 0 : 8);
    }

    public void b() {
        int i2;
        HashMap map;
        SparseArray sparseArray;
        int[] iArr;
        int i3;
        Rect rect;
        Rect rect2;
        Interpolator interpolatorLoadInterpolator;
        MotionLayout motionLayout = (MotionLayout) this.f9407g;
        int childCount = motionLayout.getChildCount();
        HashMap map2 = motionLayout.f9243k;
        map2.clear();
        SparseArray sparseArray2 = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = motionLayout.getChildAt(i4);
            p pVar = new p(childAt);
            int id = childAt.getId();
            iArr2[i4] = id;
            sparseArray2.put(id, pVar);
            map2.put(childAt, pVar);
        }
        int i5 = 0;
        while (i5 < childCount) {
            View childAt2 = motionLayout.getChildAt(i5);
            p pVar2 = (p) map2.get(childAt2);
            if (pVar2 == null) {
                i2 = childCount;
                map = map2;
                sparseArray = sparseArray2;
                iArr = iArr2;
                i3 = i5;
            } else {
                Rect rect3 = pVar2.f9374a;
                y yVar = pVar2.f9378f;
                if (((androidx.constraintlayout.widget.q) this.f9405e) != null) {
                    androidx.constraintlayout.core.widgets.e eVarE = e((androidx.constraintlayout.core.widgets.f) this.f9403c, childAt2);
                    if (eVarE != null) {
                        Rect rectL = MotionLayout.l(motionLayout, eVarE);
                        map = map2;
                        androidx.constraintlayout.widget.q qVar = (androidx.constraintlayout.widget.q) this.f9405e;
                        iArr = iArr2;
                        int width = motionLayout.getWidth();
                        i3 = i5;
                        int height = motionLayout.getHeight();
                        sparseArray = sparseArray2;
                        int i6 = qVar.f9540d;
                        if (i6 != 0) {
                            p.f(rectL, rect3, i6, width, height);
                        }
                        yVar.f9414c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        yVar.f9415d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        pVar2.e(yVar);
                        i2 = childCount;
                        rect = rect3;
                        yVar.d(rectL.left, rectL.top, rectL.width(), rectL.height());
                        androidx.constraintlayout.widget.l lVarN = qVar.n(pVar2.f9375c);
                        yVar.a(lVarN);
                        androidx.constraintlayout.widget.n nVar = lVarN.f9490d;
                        pVar2.f9384l = nVar.f9512g;
                        pVar2.f9380h.c(rectL, qVar, i6, pVar2.f9375c);
                        pVar2.C = lVarN.f9492f.f9530i;
                        pVar2.E = nVar.f9515j;
                        pVar2.F = nVar.f9514i;
                        Context context = pVar2.b.getContext();
                        int i7 = nVar.f9517l;
                        String str = nVar.f9516k;
                        int i8 = nVar.f9518m;
                        if (i7 == -2) {
                            interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i8);
                        } else if (i7 == -1) {
                            interpolatorLoadInterpolator = new o(androidx.constraintlayout.core.motion.utils.e.d(str), 0);
                        } else if (i7 == 0) {
                            interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                        } else if (i7 == 1) {
                            interpolatorLoadInterpolator = new AccelerateInterpolator();
                        } else if (i7 == 2) {
                            interpolatorLoadInterpolator = new DecelerateInterpolator();
                        } else if (i7 != 4) {
                            interpolatorLoadInterpolator = i7 != 5 ? null : new OvershootInterpolator();
                        } else {
                            interpolatorLoadInterpolator = new BounceInterpolator();
                        }
                        pVar2.G = interpolatorLoadInterpolator;
                    } else {
                        i2 = childCount;
                        map = map2;
                        sparseArray = sparseArray2;
                        iArr = iArr2;
                        i3 = i5;
                        rect = rect3;
                        if (motionLayout.u != 0) {
                            Log.e("MotionLayout", in.swiggy.android.widgetlist.menufooter.di.a.w() + "no widget for  " + in.swiggy.android.widgetlist.menufooter.di.a.y(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                } else {
                    i2 = childCount;
                    map = map2;
                    sparseArray = sparseArray2;
                    iArr = iArr2;
                    i3 = i5;
                    rect = rect3;
                }
                if (((androidx.constraintlayout.widget.q) this.f9406f) != null) {
                    androidx.constraintlayout.core.widgets.e eVarE2 = e((androidx.constraintlayout.core.widgets.f) this.f9404d, childAt2);
                    if (eVarE2 != null) {
                        Rect rectL2 = MotionLayout.l(motionLayout, eVarE2);
                        androidx.constraintlayout.widget.q qVar2 = (androidx.constraintlayout.widget.q) this.f9406f;
                        int width2 = motionLayout.getWidth();
                        int height2 = motionLayout.getHeight();
                        y yVar2 = pVar2.f9379g;
                        int i9 = qVar2.f9540d;
                        if (i9 != 0) {
                            Rect rect4 = rect;
                            p.f(rectL2, rect4, i9, width2, height2);
                            rect2 = rect4;
                        } else {
                            rect2 = rectL2;
                        }
                        yVar2.f9414c = 1.0f;
                        yVar2.f9415d = 1.0f;
                        pVar2.e(yVar2);
                        yVar2.d(rect2.left, rect2.top, rect2.width(), rect2.height());
                        yVar2.a(qVar2.n(pVar2.f9375c));
                        pVar2.f9381i.c(rect2, qVar2, i9, pVar2.f9375c);
                    } else if (motionLayout.u != 0) {
                        Log.e("MotionLayout", in.swiggy.android.widgetlist.menufooter.di.a.w() + "no widget for  " + in.swiggy.android.widgetlist.menufooter.di.a.y(childAt2) + " (" + childAt2.getClass().getName() + ")");
                    }
                }
            }
            i5 = i3 + 1;
            map2 = map;
            iArr2 = iArr;
            sparseArray2 = sparseArray;
            childCount = i2;
        }
        SparseArray sparseArray3 = sparseArray2;
        int[] iArr3 = iArr2;
        int i10 = childCount;
        int i11 = 0;
        while (i11 < i10) {
            SparseArray sparseArray4 = sparseArray3;
            p pVar3 = (p) sparseArray4.get(iArr3[i11]);
            int i12 = pVar3.f9378f.f9422k;
            if (i12 != -1) {
                p pVar4 = (p) sparseArray4.get(i12);
                pVar3.f9378f.f(pVar4, pVar4.f9378f);
                pVar3.f9379g.f(pVar4, pVar4.f9379g);
            }
            i11++;
            sparseArray3 = sparseArray4;
        }
    }

    public void c(int i2, int i3) {
        MotionLayout motionLayout = (MotionLayout) this.f9407g;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.f9238f == motionLayout.getStartState()) {
            androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f9404d;
            androidx.constraintlayout.widget.q qVar = (androidx.constraintlayout.widget.q) this.f9406f;
            motionLayout.resolveSystem(fVar, optimizationLevel, (qVar == null || qVar.f9540d == 0) ? i2 : i3, (qVar == null || qVar.f9540d == 0) ? i3 : i2);
            androidx.constraintlayout.widget.q qVar2 = (androidx.constraintlayout.widget.q) this.f9405e;
            if (qVar2 != null) {
                androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) this.f9403c;
                int i4 = qVar2.f9540d;
                int i5 = i4 == 0 ? i2 : i3;
                if (i4 == 0) {
                    i2 = i3;
                }
                motionLayout.resolveSystem(fVar2, optimizationLevel, i5, i2);
                return;
            }
            return;
        }
        androidx.constraintlayout.widget.q qVar3 = (androidx.constraintlayout.widget.q) this.f9405e;
        if (qVar3 != null) {
            androidx.constraintlayout.core.widgets.f fVar3 = (androidx.constraintlayout.core.widgets.f) this.f9403c;
            int i6 = qVar3.f9540d;
            motionLayout.resolveSystem(fVar3, optimizationLevel, i6 == 0 ? i2 : i3, i6 == 0 ? i3 : i2);
        }
        androidx.constraintlayout.core.widgets.f fVar4 = (androidx.constraintlayout.core.widgets.f) this.f9404d;
        androidx.constraintlayout.widget.q qVar4 = (androidx.constraintlayout.widget.q) this.f9406f;
        int i7 = (qVar4 == null || qVar4.f9540d == 0) ? i2 : i3;
        if (qVar4 == null || qVar4.f9540d == 0) {
            i2 = i3;
        }
        motionLayout.resolveSystem(fVar4, optimizationLevel, i7, i2);
    }

    public void g(androidx.constraintlayout.widget.q qVar, androidx.constraintlayout.widget.q qVar2) {
        this.f9405e = qVar;
        this.f9406f = qVar2;
        this.f9403c = new androidx.constraintlayout.core.widgets.f();
        this.f9404d = new androidx.constraintlayout.core.widgets.f();
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f9403c;
        MotionLayout motionLayout = (MotionLayout) this.f9407g;
        androidx.constraintlayout.core.widgets.analyzer.c cVar = ((ConstraintLayout) motionLayout).mLayoutWidget.y0;
        fVar.y0 = cVar;
        fVar.w0.f9115f = cVar;
        androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) this.f9404d;
        androidx.constraintlayout.core.widgets.analyzer.c cVar2 = ((ConstraintLayout) motionLayout).mLayoutWidget.y0;
        fVar2.y0 = cVar2;
        fVar2.w0.f9115f = cVar2;
        ((androidx.constraintlayout.core.widgets.f) this.f9403c).u0.clear();
        ((androidx.constraintlayout.core.widgets.f) this.f9404d).u0.clear();
        d(((ConstraintLayout) motionLayout).mLayoutWidget, (androidx.constraintlayout.core.widgets.f) this.f9403c);
        d(((ConstraintLayout) motionLayout).mLayoutWidget, (androidx.constraintlayout.core.widgets.f) this.f9404d);
        if (motionLayout.o > 0.5d) {
            if (qVar != null) {
                m((androidx.constraintlayout.core.widgets.f) this.f9403c, qVar);
            }
            m((androidx.constraintlayout.core.widgets.f) this.f9404d, qVar2);
        } else {
            m((androidx.constraintlayout.core.widgets.f) this.f9404d, qVar2);
            if (qVar != null) {
                m((androidx.constraintlayout.core.widgets.f) this.f9403c, qVar);
            }
        }
        ((androidx.constraintlayout.core.widgets.f) this.f9403c).z0 = motionLayout.isRtl();
        androidx.constraintlayout.core.widgets.f fVar3 = (androidx.constraintlayout.core.widgets.f) this.f9403c;
        fVar3.v0.o(fVar3);
        ((androidx.constraintlayout.core.widgets.f) this.f9404d).z0 = motionLayout.isRtl();
        androidx.constraintlayout.core.widgets.f fVar4 = (androidx.constraintlayout.core.widgets.f) this.f9404d;
        fVar4.v0.o(fVar4);
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.width == -2) {
                androidx.constraintlayout.core.widgets.f fVar5 = (androidx.constraintlayout.core.widgets.f) this.f9403c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                fVar5.O(constraintWidget$DimensionBehaviour);
                ((androidx.constraintlayout.core.widgets.f) this.f9404d).O(constraintWidget$DimensionBehaviour);
            }
            if (layoutParams.height == -2) {
                androidx.constraintlayout.core.widgets.f fVar6 = (androidx.constraintlayout.core.widgets.f) this.f9403c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                fVar6.Q(constraintWidget$DimensionBehaviour2);
                ((androidx.constraintlayout.core.widgets.f) this.f9404d).Q(constraintWidget$DimensionBehaviour2);
            }
        }
    }

    public void i() {
        MotionLayout motionLayout = (MotionLayout) this.f9407g;
        int i2 = motionLayout.f9240h;
        int i3 = motionLayout.f9241i;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        motionLayout.S = mode;
        motionLayout.T = mode2;
        c(i2, i3);
        int i4 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            c(i2, i3);
            motionLayout.O = ((androidx.constraintlayout.core.widgets.f) this.f9403c).s();
            motionLayout.P = ((androidx.constraintlayout.core.widgets.f) this.f9403c).m();
            motionLayout.Q = ((androidx.constraintlayout.core.widgets.f) this.f9404d).s();
            int iM = ((androidx.constraintlayout.core.widgets.f) this.f9404d).m();
            motionLayout.R = iM;
            motionLayout.N = (motionLayout.O == motionLayout.Q && motionLayout.P == iM) ? false : true;
        }
        int i5 = motionLayout.O;
        int i6 = motionLayout.P;
        int i7 = motionLayout.S;
        if (i7 == Integer.MIN_VALUE || i7 == 0) {
            i5 = (int) ((motionLayout.U * (motionLayout.Q - i5)) + i5);
        }
        int i8 = motionLayout.T;
        if (i8 == Integer.MIN_VALUE || i8 == 0) {
            i6 = (int) ((motionLayout.U * (motionLayout.R - i6)) + i6);
        }
        int i9 = i6;
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f9403c;
        motionLayout.resolveMeasuredDimension(i2, i3, i5, i9, fVar.I0 || ((androidx.constraintlayout.core.widgets.f) this.f9404d).I0, fVar.J0 || ((androidx.constraintlayout.core.widgets.f) this.f9404d).J0);
        HashMap map = motionLayout.f9243k;
        int childCount = motionLayout.getChildCount();
        motionLayout.e1.b();
        motionLayout.s = true;
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = motionLayout.getChildAt(i10);
            sparseArray.put(childAt.getId(), (p) map.get(childAt));
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        a0 a0Var = motionLayout.f9234a.f9262c;
        int i11 = a0Var != null ? a0Var.p : -1;
        if (i11 != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                p pVar = (p) map.get(motionLayout.getChildAt(i12));
                if (pVar != null) {
                    pVar.B = i11;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[map.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            p pVar2 = (p) map.get(motionLayout.getChildAt(i14));
            int i15 = pVar2.f9378f.f9422k;
            if (i15 != -1) {
                sparseBooleanArray.put(i15, true);
                iArr[i13] = pVar2.f9378f.f9422k;
                i13++;
            }
        }
        for (int i16 = 0; i16 < i13; i16++) {
            p pVar3 = (p) map.get(motionLayout.findViewById(iArr[i16]));
            if (pVar3 != null) {
                motionLayout.f9234a.e(pVar3);
                pVar3.g(width, height, motionLayout.getNanoTime());
            }
        }
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt2 = motionLayout.getChildAt(i17);
            p pVar4 = (p) map.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && pVar4 != null) {
                motionLayout.f9234a.e(pVar4);
                pVar4.g(width, height, motionLayout.getNanoTime());
            }
        }
        a0 a0Var2 = motionLayout.f9234a.f9262c;
        float f2 = a0Var2 != null ? a0Var2.f9253i : 0.0f;
        if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            boolean z = ((double) f2) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            float fAbs = Math.abs(f2);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i18 = 0; i18 < childCount; i18++) {
                p pVar5 = (p) map.get(motionLayout.getChildAt(i18));
                if (!Float.isNaN(pVar5.f9384l)) {
                    for (int i19 = 0; i19 < childCount; i19++) {
                        p pVar6 = (p) map.get(motionLayout.getChildAt(i19));
                        if (!Float.isNaN(pVar6.f9384l)) {
                            fMin = Math.min(fMin, pVar6.f9384l);
                            fMax = Math.max(fMax, pVar6.f9384l);
                        }
                    }
                    while (i4 < childCount) {
                        p pVar7 = (p) map.get(motionLayout.getChildAt(i4));
                        if (!Float.isNaN(pVar7.f9384l)) {
                            pVar7.n = 1.0f / (1.0f - fAbs);
                            float f3 = pVar7.f9384l;
                            if (z) {
                                pVar7.f9385m = fAbs - (((fMax - f3) / (fMax - fMin)) * fAbs);
                            } else {
                                pVar7.f9385m = fAbs - (((f3 - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i4++;
                    }
                    return;
                }
                y yVar = pVar5.f9379g;
                float f4 = yVar.f9416e;
                float f5 = yVar.f9417f;
                float f6 = z ? f5 - f4 : f5 + f4;
                fMin2 = Math.min(fMin2, f6);
                fMax2 = Math.max(fMax2, f6);
            }
            while (i4 < childCount) {
                p pVar8 = (p) map.get(motionLayout.getChildAt(i4));
                y yVar2 = pVar8.f9379g;
                float f7 = yVar2.f9416e;
                float f8 = yVar2.f9417f;
                float f9 = z ? f8 - f7 : f8 + f7;
                pVar8.n = 1.0f / (1.0f - fAbs);
                pVar8.f9385m = fAbs - (((f9 - fMin2) * fAbs) / (fMax2 - fMin2));
                i4++;
            }
        }
    }

    @Override // com.google.android.play.core.splitinstall.testing.f
    public com.google.android.play.core.splitinstall.b j(com.google.android.play.core.splitinstall.b bVar) {
        Integer num = (Integer) this.f9403c;
        int i2 = this.f9402a;
        int i3 = this.b;
        Long l2 = (Long) this.f9404d;
        Long l3 = (Long) this.f9405e;
        List arrayList = (List) this.f9406f;
        List arrayList2 = (List) this.f9407g;
        com.google.android.play.core.splitinstall.b bVarA = bVar == null ? com.google.android.play.core.splitinstall.b.a(0, 0, 0, 0L, 0L, new ArrayList(), new ArrayList()) : bVar;
        int iIntValue = num == null ? bVarA.f22762a : num.intValue();
        long jLongValue = l2 == null ? bVarA.f22764d : l2.longValue();
        long jLongValue2 = l3 == null ? bVarA.f22765e : l3.longValue();
        if (arrayList == null) {
            List list = bVarA.f22766f;
            arrayList = list != null ? new ArrayList(list) : new ArrayList();
        }
        if (arrayList2 == null) {
            List list2 = bVarA.f22767g;
            arrayList2 = list2 != null ? new ArrayList(list2) : new ArrayList();
        }
        return com.google.android.play.core.splitinstall.b.a(iIntValue, i2, i3, jLongValue, jLongValue2, arrayList, arrayList2);
    }

    public void k() {
        in.swiggy.address.utils.e eVar = (in.swiggy.address.utils.e) this.f9406f;
        if (eVar == null) {
            return;
        }
        this.f9406f = null;
        ViewTreeObserver viewTreeObserver = ((View) this.f9403c).getViewTreeObserver();
        ViewTreeObserver viewTreeObserver2 = viewTreeObserver.isAlive() ? viewTreeObserver : null;
        if (viewTreeObserver2 != null) {
            viewTreeObserver2.removeOnPreDrawListener(eVar);
        }
    }

    public int l(int i2, ChangeWebViewHeightType changeWebViewHeightType) {
        int i3;
        int iN = n();
        int i4 = in.swiggy.android.foodcart.b.f51132a[changeWebViewHeightType.ordinal()];
        if (i4 == 1) {
            i3 = (int) (i2 * ((View) this.f9403c).getResources().getDisplayMetrics().density);
        } else {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                return 0;
            }
            i3 = (int) ((i2 * iN) / 100.0f);
        }
        return kotlin.ranges.r.d(i3, 0, iN);
    }

    public void m(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.widget.q qVar) {
        androidx.constraintlayout.widget.l lVar;
        androidx.constraintlayout.widget.l lVar2;
        SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray = new SparseArray<>();
        androidx.constraintlayout.widget.r rVar = new androidx.constraintlayout.widget.r(-2, -2);
        sparseArray.clear();
        sparseArray.put(0, fVar);
        MotionLayout motionLayout = (MotionLayout) this.f9407g;
        sparseArray.put(motionLayout.getId(), fVar);
        if (qVar != null && qVar.f9540d != 0) {
            androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) this.f9404d;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
            boolean z = MotionLayout.C1;
            motionLayout.resolveSystem(fVar2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        for (androidx.constraintlayout.core.widgets.e eVar : fVar.u0) {
            eVar.j0 = true;
            sparseArray.put(((View) eVar.h0).getId(), eVar);
        }
        for (androidx.constraintlayout.core.widgets.e eVar2 : fVar.u0) {
            View view = (View) eVar2.h0;
            int id = view.getId();
            HashMap map = qVar.f9543g;
            if (map.containsKey(Integer.valueOf(id)) && (lVar2 = (androidx.constraintlayout.widget.l) map.get(Integer.valueOf(id))) != null) {
                lVar2.b(rVar);
            }
            eVar2.S(qVar.n(view.getId()).f9491e.f9496c);
            eVar2.N(qVar.n(view.getId()).f9491e.f9497d);
            if (view instanceof androidx.constraintlayout.widget.b) {
                androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) view;
                int id2 = bVar.getId();
                HashMap map2 = qVar.f9543g;
                if (map2.containsKey(Integer.valueOf(id2)) && (lVar = (androidx.constraintlayout.widget.l) map2.get(Integer.valueOf(id2))) != null && (eVar2 instanceof androidx.constraintlayout.core.widgets.k)) {
                    bVar.j(lVar, (androidx.constraintlayout.core.widgets.k) eVar2, rVar, sparseArray);
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).m();
                }
            }
            rVar.resolveLayoutDirection(motionLayout.getLayoutDirection());
            boolean z2 = MotionLayout.C1;
            motionLayout.applyConstraintsFromLayoutParams(false, view, eVar2, rVar, sparseArray);
            if (qVar.n(view.getId()).f9489c.f9520c == 1) {
                eVar2.i0 = view.getVisibility();
            } else {
                eVar2.i0 = qVar.n(view.getId()).f9489c.b;
            }
        }
        for (androidx.constraintlayout.core.widgets.e eVar3 : fVar.u0) {
            if (eVar3 instanceof androidx.constraintlayout.core.widgets.n) {
                androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) eVar3.h0;
                androidx.constraintlayout.core.widgets.k kVar = (androidx.constraintlayout.core.widgets.k) eVar3;
                bVar2.getClass();
                kVar.v0 = 0;
                Arrays.fill(kVar.u0, (Object) null);
                for (int i2 = 0; i2 < bVar2.b; i2++) {
                    kVar.V(sparseArray.get(bVar2.f9438a[i2]));
                }
                androidx.constraintlayout.core.widgets.n nVar = (androidx.constraintlayout.core.widgets.n) kVar;
                for (int i3 = 0; i3 < nVar.v0; i3++) {
                    androidx.constraintlayout.core.widgets.e eVar4 = nVar.u0[i3];
                    if (eVar4 != null) {
                        eVar4.G = true;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public int n() {
        int height;
        k2 k2VarA;
        androidx.core.graphics.c cVarG;
        View view = (View) this.f9403c;
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        int i2 = 0;
        if (view2 == null || view2.getHeight() <= 0) {
            height = this.f9402a;
            if (height <= 0) {
                int i3 = view.getResources().getDisplayMetrics().heightPixels;
                WeakHashMap weakHashMap = x0.f10008a;
                k2VarA = p0.a(view);
                if (k2VarA != null && (cVarG = k2VarA.f9964a.g(519)) != null) {
                    i2 = cVarG.f9753d;
                }
                height = i3 - i2;
                if (height < 1) {
                    height = 1;
                }
            }
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            height = ((view2.getHeight() - view2.getPaddingTop()) - view2.getPaddingBottom()) - (marginLayoutParams != null ? marginLayoutParams.topMargin + marginLayoutParams.bottomMargin : 0);
            if (height <= 0) {
                height = this.f9402a;
                if (height <= 0) {
                    int i4 = view.getResources().getDisplayMetrics().heightPixels;
                    WeakHashMap weakHashMap2 = x0.f10008a;
                    k2VarA = p0.a(view);
                    if (k2VarA != null) {
                        i2 = cVarG.f9753d;
                    }
                    height = i4 - i2;
                    if (height < 1) {
                        height = 1;
                    }
                }
            }
        }
        if (height != this.f9402a) {
            this.f9402a = height;
            View view3 = (SwiggyLynxWebView) ((in.swiggy.android.feature.landing.service.a) this.f9404d).invoke();
            if (view3 != null) {
                ViewParent parent2 = view3.getParent();
                while ((parent2 instanceof View) && parent2 != view) {
                    view3 = parent2;
                    parent2 = view3.getParent();
                }
                View view4 = parent2 == view ? view3 : null;
                if (view4 != null) {
                    h(view4, height);
                }
            }
        }
        return this.f9402a;
    }

    public /* synthetic */ u(Integer num, int i2, int i3, Long l2, Long l3, List list, List list2) {
        this.f9403c = num;
        this.f9402a = i2;
        this.b = i3;
        this.f9404d = l2;
        this.f9405e = l3;
        this.f9406f = list;
        this.f9407g = list2;
    }

    public u(MotionLayout motionLayout) {
        this.f9407g = motionLayout;
        this.f9403c = new androidx.constraintlayout.core.widgets.f();
        this.f9404d = new androidx.constraintlayout.core.widgets.f();
        this.f9405e = null;
        this.f9406f = null;
    }
}

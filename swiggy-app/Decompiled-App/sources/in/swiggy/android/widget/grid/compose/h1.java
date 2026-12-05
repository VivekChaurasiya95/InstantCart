package in.swiggy.android.widget.grid.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r2v88, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    public static final void a(i1 i1Var, final ArrayList arrayList, final in.swiggy.android.widget.compose.kit.k0 k0Var, final Function1 function1, final Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        ?? r2;
        o1 o1Var;
        ?? r4;
        ?? arrayList2;
        ?? r5;
        int i3;
        y2 y2Var;
        final i1 i1Var2;
        int i4;
        Object objH;
        y2 y2Var2;
        y2 y2Var3;
        j1 j1Var;
        int i5;
        long jR0;
        boolean z;
        boolean z2;
        Float f2;
        k1 k1Var;
        ?? r10 = (androidx.compose.runtime.i0) mVar;
        r10.l0(1152171547);
        int i6 = i2 | (r10.g(i1Var) ? 4 : 2) | (r10.i(arrayList) ? 32 : 16) | (r10.g(k0Var) ? 256 : 128) | (r10.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (r10.i(function0) ? 16384 : 8192);
        if (r10.Z(i6 & 1, (i6 & 9363) != 9362)) {
            Configuration configuration = (Configuration) r10.k(AndroidCompositionLocals_androidKt.f7932a);
            y2 y2Var4 = (y2) r10.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            float fL0 = ((androidx.compose.ui.unit.d) r10.k(androidx.compose.ui.platform.i1.f8066h)).l0();
            float f3 = configuration.screenWidthDp;
            float f4 = i1Var.L;
            m1 m1Var = i1Var.K;
            GridItemOrderingUi gridItemOrderingUi = i1Var.B;
            int i7 = i1Var.f71624h;
            float f5 = i1Var.n;
            float f6 = i1Var.f71628l;
            int i8 = i1Var.f71625i;
            j1 j1Var2 = i1Var.C;
            n nVar = i1Var.F;
            String str = i1Var.f71619c;
            float f7 = f3 - f4;
            if (f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f7 = 0.0f;
            }
            final n1 n1Var = new n1(f7, configuration.screenHeightDp, ((Context) r10.k(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics().heightPixels / fL0);
            float f8 = ((((f7 - f6) - f5) - i1Var.p) - i1Var.r) - (j1Var2.f71633a ? 0.0f : ((i8 < 1 ? 1 : i8) - 1) * i1Var.f71626j);
            if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f8 = 0.0f;
            }
            c0 c0Var = i1Var.I;
            o1 o1VarL = (c0Var == null || (k1Var = c0Var.y) == null) ? null : f.l(k1Var.f71646e, k1Var.f71647f, n1Var, new com.swiggy.android.dw.renderer.compose.view.u(f8, 7));
            float fFloatValue = f8 - ((o1VarL == null || (f2 = o1VarL.f71699a) == null) ? 0.0f : f2.floatValue());
            float f9 = fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : fFloatValue;
            boolean zG = r10.g(arrayList) | r10.e(i7) | r10.e(i8) | r10.e(gridItemOrderingUi.ordinal());
            Object objU = r10.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (i7 < 1) {
                    i7 = 1;
                }
                if (arrayList.isEmpty()) {
                    arrayList2 = EmptyList.f87280a;
                } else {
                    if (gridItemOrderingUi == GridItemOrderingUi.ColumnWise || i7 == 1) {
                        o1Var = o1VarL;
                        ArrayList<List> arrayListM = CollectionsKt.M(arrayList, i7);
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayListM, 10));
                        for (List list : arrayListM) {
                            ArrayList arrayList4 = new ArrayList(i7);
                            for (int i9 = 0; i9 < i7; i9++) {
                                arrayList4.add(CollectionsKt.W(i9, list));
                            }
                            arrayList3.add(arrayList4);
                        }
                        r4 = arrayList3;
                    } else {
                        if (i8 < 1) {
                            i8 = 1;
                        }
                        int iMax = Math.max(i8, ((arrayList.size() + i7) - 1) / i7);
                        arrayList2 = new ArrayList(iMax);
                        for (int i10 = 0; i10 < iMax; i10++) {
                            ArrayList arrayList5 = new ArrayList(i7);
                            int i11 = 0;
                            while (i11 < i7) {
                                arrayList5.add(CollectionsKt.W((i11 * iMax) + i10, arrayList));
                                i11++;
                                o1VarL = o1VarL;
                            }
                            arrayList2.add(arrayList5);
                        }
                    }
                    r10.t0(r4);
                    r5 = r4;
                }
                o1Var = o1VarL;
                r4 = arrayList2;
                r10.t0(r4);
                r5 = r4;
            } else {
                o1Var = o1VarL;
                r5 = objU;
            }
            final List list2 = (List) r5;
            int size = list2.size();
            int i12 = size < 1 ? 1 : size;
            if (j1Var2.equals(new j1(true, false, GridAutoScrollTypeUi.None, 0L, 0L, false))) {
                boolean z3 = i1Var.t || i1Var.u;
                boolean z4 = i1Var.u;
                q1 q1Var = i1Var.A;
                GridAutoScrollTypeUi gridAutoScrollTypeUi = q1Var.b ? GridAutoScrollTypeUi.Paged : GridAutoScrollTypeUi.None;
                int i13 = q1Var.f71729c;
                if (i13 < 0) {
                    i13 = 0;
                }
                long j2 = ((long) i13) * 1000;
                int i14 = q1Var.f71730d;
                if (i14 < 0) {
                    i14 = 0;
                }
                j1Var2 = new j1(z3, z4, gridAutoScrollTypeUi, j2, ((long) i14) * 1000, q1Var.f71728a);
            }
            if (j1Var2.f71634c == GridAutoScrollTypeUi.ContinuousUnsupported) {
                GridAutoScrollTypeUi gridAutoScrollTypeUi2 = GridAutoScrollTypeUi.None;
                long j3 = j1Var2.f71635d;
                long j4 = j1Var2.f71636e;
                gridAutoScrollTypeUi2.getClass();
                j1Var2 = new j1(true, false, gridAutoScrollTypeUi2, j3, j4, false);
            }
            boolean z5 = j1Var2.f71637f && size > 1;
            int i15 = z5 ? Integer.MAX_VALUE : size;
            int iC = z5 ? 1073741823 - c(1073741823, i12) : 0;
            Object[] objArr = {str};
            androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
            boolean zE = r10.e(iC);
            Object objU2 = r10.U();
            if (zE || objU2 == w0Var) {
                objU2 = new com.moengage.richnotification.internal.j(iC, 9);
                r10.t0(objU2);
            }
            final androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU2, r10, 0);
            boolean zG2 = r10.g(d0Var);
            Object objU3 = r10.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.lazy.e(d0Var, 19));
                r10.t0(objU3);
            }
            y2 y2Var5 = (y2) objU3;
            in.swiggy.android.widget.compose.kit.m0 m0Var = (in.swiggy.android.widget.compose.kit.m0) r10.k(in.swiggy.android.widget.compose.kit.z.f70004a);
            Object[] objArr2 = {str};
            Object objU4 = r10.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.kit.q(5);
                r10.t0(objU4);
            }
            u2 u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU4, r10, 48);
            Object[] objArr3 = {m0Var, list2, Boolean.valueOf(z5), Integer.valueOf(i12)};
            int i16 = i6 & 14;
            boolean zG3 = r10.g(m0Var) | (i16 == 4) | r10.g(u2Var) | r10.i(list2) | r10.h(z5) | r10.g(y2Var5) | r10.e(i12) | r10.g(d0Var);
            Object objU5 = r10.U();
            if (zG3 || objU5 == w0Var) {
                i3 = 0;
                y2Var = y2Var5;
                objU5 = new GridRowRendererKt$GridRow$1$1(m0Var, i1Var, list2, z5, i12, d0Var, u2Var, y2Var, null);
                i1Var2 = i1Var;
                r10.t0(objU5);
            } else {
                i3 = 0;
                i1Var2 = i1Var;
                y2Var = y2Var5;
            }
            androidx.compose.runtime.j.j(objArr3, (Function2) objU5, r10);
            boolean zE2 = r10.e(b(y2Var)) | r10.h(z5) | r10.e(i12);
            Object objU6 = r10.U();
            if (zE2 || objU6 == w0Var) {
                objU6 = androidx.compose.runtime.t.h(new f1(z5, i12, y2Var, i3));
                r10.t0(objU6);
            }
            y2 y2Var6 = (y2) objU6;
            boolean zG4 = r10.g(d0Var) | r10.e(size);
            Object objU7 = r10.U();
            if (zG4 || objU7 == w0Var) {
                objU7 = androidx.compose.runtime.t.h(new in.swiggy.android.accounts.components.ui.screen.n(d0Var, size, 2));
                r10.t0(objU7);
            }
            final y2 y2Var7 = (y2) objU7;
            boolean zG5 = r10.g(d0Var) | r10.e(size) | r10.h(z5);
            Object objU8 = r10.U();
            if (zG5 || objU8 == w0Var) {
                i4 = size;
                objH = androidx.compose.runtime.t.h(new e1(z5, size, d0Var, y2Var6, y2Var7));
                r10.t0(objH);
            } else {
                objH = objU8;
                i4 = size;
            }
            final y2 y2Var8 = (y2) objH;
            Object objU9 = r10.U();
            if (objU9 == w0Var) {
                objU9 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, r10);
                r10.t0(objU9);
            }
            final kotlinx.coroutines.d0 d0Var2 = (kotlinx.coroutines.d0) objU9;
            androidx.compose.runtime.h1 h1VarA = androidx.compose.foundation.interaction.e.a(d0Var.f3761g, r10);
            boolean zG6 = r10.g(str);
            Object objU10 = r10.U();
            if (zG6 || objU10 == w0Var) {
                objU10 = androidx.compose.runtime.t.n(0L);
                r10.t0(objU10);
            }
            u2 u2Var2 = (u2) objU10;
            boolean zG7 = r10.g(str);
            Object objU11 = r10.U();
            if (zG7 || objU11 == w0Var) {
                objU11 = androidx.compose.runtime.t.p(Boolean.FALSE);
                r10.t0(objU11);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU11;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) r10.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zG8 = r10.g(lifecycleOwner);
            Object objU12 = r10.U();
            if (zG8 || objU12 == w0Var) {
                objU12 = androidx.compose.runtime.t.p(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                r10.t0(objU12);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU12;
            Context context = (Context) r10.k(AndroidCompositionLocals_androidKt.b);
            boolean zG9 = r10.g(context);
            Object objU13 = r10.U();
            if (zG9 || objU13 == w0Var) {
                objU13 = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
                r10.t0(objU13);
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) objU13;
            boolean zG10 = r10.g(accessibilityManager);
            Object objU14 = r10.U();
            if (zG10 || objU14 == w0Var) {
                if (accessibilityManager != null) {
                    y2Var2 = y2Var6;
                    boolean z6 = accessibilityManager.isTouchExplorationEnabled();
                    objU14 = com.airbnb.lottie.compose.a.c(z6, r10);
                } else {
                    y2Var2 = y2Var6;
                }
                objU14 = com.airbnb.lottie.compose.a.c(z6, r10);
            } else {
                y2Var2 = y2Var6;
            }
            androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) objU14;
            boolean zG11 = r10.g(h1Var2) | r10.i(lifecycleOwner);
            Object objU15 = r10.U();
            if (zG11 || objU15 == w0Var) {
                objU15 = new in.swiggy.android.widget.animated.carousel.compose.g(lifecycleOwner, h1Var2, 2);
                r10.t0(objU15);
            }
            androidx.compose.runtime.j.e(lifecycleOwner, (Function1) objU15, r10);
            boolean zG12 = r10.g(h1Var3) | r10.i(accessibilityManager);
            Object objU16 = r10.U();
            if (zG12 || objU16 == w0Var) {
                objU16 = new in.swiggy.android.compose.search.result.overlays.y(accessibilityManager, h1Var3, 3);
                r10.t0(objU16);
            }
            androidx.compose.runtime.j.e(accessibilityManager, (Function1) objU16, r10);
            boolean z7 = i16 == 4;
            Object objU17 = r10.U();
            if (z7 || objU17 == w0Var) {
                objU17 = new GridRowRendererKt$GridRow$4$1(i1Var2, null);
                r10.t0(objU17);
            }
            androidx.compose.runtime.j.g(r10, str, (Function2) objU17);
            Boolean bool = (Boolean) h1VarA.getValue();
            bool.getClass();
            boolean zG13 = (i16 == 4) | r10.g(h1VarA) | r10.g(u2Var2);
            Object objU18 = r10.U();
            if (zG13 || objU18 == w0Var) {
                objU18 = new GridRowRendererKt$GridRow$5$1(i1Var2, h1VarA, u2Var2, null);
                r10.t0(objU18);
            }
            androidx.compose.runtime.j.g(r10, bool, (Function2) objU18);
            String str2 = i1Var2.f71619c;
            Integer numValueOf = Integer.valueOf(i4);
            Boolean bool2 = (Boolean) h1Var.getValue();
            bool2.getClass();
            Boolean bool3 = (Boolean) h1Var2.getValue();
            bool3.getClass();
            Boolean bool4 = (Boolean) y2Var4.getValue();
            bool4.getClass();
            Boolean bool5 = (Boolean) h1Var3.getValue();
            bool5.getClass();
            Boolean bool6 = (Boolean) h1VarA.getValue();
            bool6.getClass();
            j1 j1Var3 = j1Var2;
            Object[] objArr4 = {str2, j1Var3, numValueOf, bool2, bool3, bool4, bool5, bool6};
            y2 y2Var9 = y2Var;
            boolean zI = r10.i(j1Var3) | r10.e(i4) | r10.g(h1Var) | r10.g(h1Var2) | r10.g(y2Var4) | r10.g(h1Var3) | r10.g(h1VarA) | r10.g(u2Var2) | r10.g(d0Var) | r10.h(z5) | r10.g(y2Var9);
            final int i17 = i4;
            final y2 y2Var10 = y2Var2;
            boolean zG14 = zI | r10.g(y2Var10);
            Object objU19 = r10.U();
            if (zG14 || objU19 == w0Var) {
                y2Var3 = y2Var9;
                j1Var = j1Var3;
                objU19 = new GridRowRendererKt$GridRow$6$1(j1Var, i17, d0Var, z5, h1Var, h1Var2, y2Var4, h1Var3, h1VarA, u2Var2, y2Var3, y2Var10, null);
                r10.t0(objU19);
            } else {
                y2Var3 = y2Var9;
                j1Var = j1Var3;
            }
            androidx.compose.runtime.j.j(objArr4, (Function2) objU19, r10);
            z zVar = nVar.f71668c;
            i iVar = nVar.f71667a;
            final androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(zVar.f71792a, zVar.b, zVar.f71794d, zVar.f71793c);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            boolean zG15 = r10.g(h1Var);
            Object objU20 = r10.U();
            if (zG15 || objU20 == w0Var) {
                objU20 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(21, h1Var);
                r10.t0(objU20);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.layout.i0.h(qVarE, 0L, 0.6f, (Function1) objU20, 4);
            androidx.compose.ui.graphics.a0 a0VarE0 = com.payu.otpparser.d.e0(iVar.f71610a);
            if (a0VarE0 == null) {
                a0VarE0 = com.payu.otpparser.d.e0(i1Var2.w);
            }
            if (a0VarE0 == null) {
                r10.j0(-864450706);
                r10.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) r10.k(in.swiggy.android.dls.compose.theme.i0.b);
                i5 = 0;
                r10.s(false);
                jR0 = wVar.r0();
                r10.s(false);
            } else {
                i5 = 0;
                r10.j0(-864455883);
                r10.s(false);
                jR0 = a0VarE0.f7017a;
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarH, jR0, androidx.compose.ui.graphics.i0.b);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, r10, i5);
            int iHashCode = Long.hashCode(r10.T);
            androidx.compose.runtime.internal.k kVarM = r10.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(r10, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            r10.n0();
            if (r10.S) {
                r10.l(function2);
            } else {
                r10.w0();
            }
            androidx.compose.runtime.j.r(r10, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r10, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r10, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r10, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r10, qVarD2, androidx.compose.ui.node.f.f7794d);
            l1 l1Var = nVar.f71670e;
            if (l1Var == null) {
                l1Var = m1Var != 0 ? m1Var.f71666a : null;
            }
            if (l1Var == null) {
                r10.j0(-1413888425);
                z = false;
            } else {
                z = false;
                r10.j0(-1413888424);
                com.payu.otpparser.d.l(l1Var, r10, 0);
            }
            r10.s(z);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar2, f6, i1Var2.f71629m, f5, i1Var2.o);
            final j1 j1Var4 = j1Var;
            final y2 y2Var11 = y2Var3;
            final float f10 = f9;
            final int i18 = i15;
            final o1 o1Var2 = o1Var;
            final boolean z8 = z5;
            kotlin.jvm.functions.c cVar = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.compose.b1
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    long jA;
                    boolean z9;
                    androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    vVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(vVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final i1 i1Var3 = i1Var2;
                        n nVar3 = i1Var3.F;
                        i iVar2 = nVar3.b;
                        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.n.b, fVarC);
                        String str3 = iVar2.b;
                        if (str3 == null || StringsKt.T(str3)) {
                            i0Var.j0(-585483527);
                            androidx.compose.ui.graphics.a0 a0VarE1 = com.payu.otpparser.d.e0(iVar2.f71610a);
                            if (a0VarE1 == null) {
                                a0VarE1 = com.payu.otpparser.d.e0(i1Var3.v);
                            }
                            if (a0VarE1 == null) {
                                i0Var.j0(-1681448196);
                                i0Var.j0(468356887);
                                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                            } else {
                                i0Var.j0(-1681454551);
                                i0Var.s(false);
                                jA = a0VarE1.f7017a;
                            }
                            i0Var.s(false);
                        } else {
                            i0Var.j0(-585227436);
                            i0Var.s(false);
                            jA = androidx.compose.ui.graphics.a0.f7014j;
                        }
                        androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarA, jA, androidx.compose.ui.graphics.i0.b);
                        k kVar = nVar3.f71669d;
                        z zVar2 = nVar3.f71668c;
                        qVarD3.getClass();
                        androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.h.a(qVarD3, new in.swiggy.android.widget.animated.carousel.compose.factory.a(7, kVar, zVar2));
                        final int i19 = i17;
                        final List list3 = list2;
                        final n1 n1Var2 = n1Var;
                        final float f11 = f10;
                        final o1 o1Var3 = o1Var2;
                        final androidx.compose.foundation.lazy.d0 d0Var3 = d0Var;
                        final int i20 = i18;
                        final boolean z10 = z8;
                        int i21 = iIntValue;
                        final j1 j1Var5 = j1Var4;
                        final in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
                        final Function0 function3 = function0;
                        final Function1 function4 = function1;
                        final ArrayList arrayList6 = arrayList;
                        final y2 y2Var12 = y2Var8;
                        final kotlinx.coroutines.d0 d0Var4 = d0Var2;
                        final y2 y2Var13 = y2Var11;
                        final y2 y2Var14 = y2Var10;
                        final y2 y2Var15 = y2Var7;
                        com.payu.otpparser.d.j(iVar2, qVarA2, androidx.compose.runtime.internal.g.d(307176401, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.compose.c1
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                boolean z11;
                                int i22;
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                ((androidx.compose.foundation.layout.v) obj4).getClass();
                                boolean z12 = false;
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar3;
                                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                                    int iHashCode2 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, androidx.compose.ui.n.b);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function5 = androidx.compose.ui.node.f.b;
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function5);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.f7794d);
                                    i1 i1Var4 = i1Var3;
                                    c0 c0Var2 = i1Var4.I;
                                    Function1 function6 = function4;
                                    if (c0Var2 == null) {
                                        i0Var2.j0(1345962490);
                                    } else {
                                        i0Var2.j0(1345962491);
                                        in.swiggy.android.commons.utils.c.e(c0Var2, function6, i0Var2, 0);
                                    }
                                    i0Var2.s(false);
                                    c0 c0Var3 = i1Var4.I;
                                    int i23 = i19;
                                    final androidx.compose.foundation.lazy.d0 d0Var5 = d0Var3;
                                    int i24 = i20;
                                    boolean z13 = z10;
                                    if ((c0Var3 == null || !c0Var3.w) && i23 > 0) {
                                        i0Var2.j0(1346090986);
                                        f.d(i1Var4, list3, n1Var2, f11, o1Var3, d0Var5, i24, z13, j1Var5, k0Var2, function3, i0Var2, 0);
                                    } else {
                                        i0Var2.j0(1333261915);
                                    }
                                    i0Var2.s(false);
                                    i0Var2.j0(-1896215068);
                                    b bVar = i1Var4.y;
                                    Collection<g0> collectionC = i1Var4.D;
                                    if (collectionC.isEmpty()) {
                                        collectionC = bVar != null ? kotlin.collections.z.c(new d0(bVar, i1Var4.x)) : EmptyList.f87280a;
                                    }
                                    if (i23 <= 1) {
                                        collectionC = null;
                                    }
                                    if (collectionC == null) {
                                        collectionC = EmptyList.f87280a;
                                    }
                                    for (g0 g0Var : collectionC) {
                                        int iIntValue3 = ((Number) y2Var14.getValue()).intValue();
                                        int size2 = arrayList6.size();
                                        int i25 = i1Var4.f71624h;
                                        int i26 = i25 < 1 ? 1 : i25;
                                        float fFloatValue2 = ((Number) y2Var15.getValue()).floatValue();
                                        final kotlinx.coroutines.d0 d0Var6 = d0Var4;
                                        boolean zI2 = i0Var2.i(d0Var6) | i0Var2.g(d0Var5);
                                        final y2 y2Var16 = y2Var13;
                                        boolean zG16 = zI2 | i0Var2.g(y2Var16);
                                        Object objU21 = i0Var2.U();
                                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                        if (zG16 || objU21 == w0Var2) {
                                            objU21 = new Function0() { // from class: in.swiggy.android.widget.grid.compose.d1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    kotlinx.coroutines.n.w(d0Var6, null, null, new GridRowRendererKt$GridRow$8$2$1$1$3$1$1$1(d0Var5, y2Var16, null), 3);
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var2.t0(objU21);
                                        }
                                        Function0 function7 = (Function0) objU21;
                                        boolean zI3 = i0Var2.i(d0Var6) | i0Var2.g(y2Var16) | i0Var2.h(z13) | i0Var2.e(i24) | i0Var2.g(d0Var5);
                                        Object objU22 = i0Var2.U();
                                        if (zI3 || objU22 == w0Var2) {
                                            int i27 = i24;
                                            boolean z14 = z13;
                                            e1 e1Var = new e1(d0Var6, z14, i27, d0Var5, y2Var16);
                                            z11 = z14;
                                            i22 = i27;
                                            i0Var2.t0(e1Var);
                                            objU22 = e1Var;
                                        } else {
                                            i22 = i24;
                                            z11 = z13;
                                        }
                                        f.e(g0Var, iIntValue3, i23, size2, i26, y2Var12, fFloatValue2, function7, (Function0) objU22, i0Var2, 0);
                                        d0Var5 = d0Var5;
                                        i24 = i22;
                                        z13 = z11;
                                        z12 = false;
                                    }
                                    boolean z15 = z12;
                                    i0Var2.s(z15);
                                    b0 b0Var = i1Var4.J;
                                    if (b0Var == null) {
                                        i0Var2.j0(1348047674);
                                    } else {
                                        i0Var2.j0(1348047675);
                                        in.swiggy.android.commons.utils.c.d(b0Var, function6, i0Var2, 8);
                                    }
                                    i0Var2.s(z15);
                                    i0Var2.s(true);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, 392);
                        g gVar = nVar3.f71673h;
                        if (gVar == null) {
                            i0Var.j0(-582511155);
                            z9 = false;
                        } else {
                            z9 = false;
                            i0Var.j0(-582511154);
                            com.payu.otpparser.d.k(vVar, gVar, function4, i0Var, i21 & 14);
                        }
                        i0Var.s(z9);
                    } else {
                        i0Var.c0();
                    }
                    return Unit.f87273a;
                }
            };
            ?? r3 = r10;
            com.payu.otpparser.d.j(iVar, qVarN, androidx.compose.runtime.internal.g.d(-149235573, cVar, r3), r3, 392);
            l1 l1Var2 = nVar.f71671f;
            if (l1Var2 == null) {
                l1Var2 = m1Var != null ? m1Var.b : null;
            }
            if (l1Var2 == null) {
                r3.j0(-1410081129);
                z2 = false;
            } else {
                z2 = false;
                r3.j0(-1410081128);
                com.payu.otpparser.d.l(l1Var2, r3, 0);
            }
            r3.s(z2);
            r3.s(true);
            r2 = r3;
        } else {
            ?? r6 = r10;
            r6.c0();
            r2 = r6;
        }
        y1 y1VarW = r2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(i1Var, arrayList, k0Var, function1, function0, i2, 19);
        }
    }

    public static final int b(y2 y2Var) {
        return ((Number) y2Var.getValue()).intValue();
    }

    public static final int c(int i2, int i3) {
        return ((i2 % i3) + i3) % i3;
    }
}

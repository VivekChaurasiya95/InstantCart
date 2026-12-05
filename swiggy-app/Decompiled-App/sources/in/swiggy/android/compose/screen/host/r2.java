package in.swiggy.android.compose.screen.host;

import android.app.Activity;
import androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecorator;
import androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecoratorKt;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f35490a = new androidx.compose.runtime.z2(new r1(3));

    /* JADX WARN: Code duplicated, block: B:122:0x021b  */
    /* JADX WARN: Code duplicated, block: B:128:0x023e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0263  */
    /* JADX WARN: Code duplicated, block: B:135:0x0282  */
    /* JADX WARN: Code duplicated, block: B:136:0x0284  */
    /* JADX WARN: Code duplicated, block: B:143:0x0298  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:162:0x030b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0315  */
    /* JADX WARN: Code duplicated, block: B:170:0x034b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final v4 v4Var, final Set set, final Set set2, final a2 a2Var, final Set set3, final in.swiggy.android.compose.navigation.i iVar, in.swiggy.android.compose.navigation.d dVar, final in.swiggy.android.compose.navigation.h hVar, final c2 c2Var, final w2 w2Var, final a2 a2Var2, final long j2, androidx.compose.runtime.m mVar, final int i2) {
        String f34558e;
        ComposeHostRoute composeHostRoute;
        in.swiggy.android.compose.navigation.d dVar2;
        boolean z;
        boolean z2;
        Object h3Var;
        int i3;
        androidx.navigation3.runtime.f fVar;
        final h3 h3Var2;
        boolean zG;
        Object objU;
        boolean z3;
        boolean zI;
        Object objU2;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objU3;
        a2 a2Var3;
        boolean zI2;
        Object composeHostNavRootKt$ComposeHostNavRoot$5$1;
        androidx.navigation3.runtime.f fVar2;
        a2 a2Var4;
        boolean z7;
        boolean z8;
        Object objU4;
        boolean zG2;
        Object objU5;
        c2 c2Var2 = c2Var;
        set.getClass();
        iVar.getClass();
        dVar.getClass();
        hVar.getClass();
        c2Var2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(620641886);
        int i4 = i2 | (i0Var.i(v4Var) ? 4 : 2) | (i0Var.i(set) ? 32 : 16) | (i0Var.i(set2) ? 256 : 128) | (i0Var.i(a2Var) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(set3) ? 16384 : 8192) | (i0Var.g(iVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(dVar) ? 1048576 : 524288) | (i0Var.i(hVar) ? 8388608 : 4194304) | (i0Var.i(c2Var2) ? 67108864 : 33554432) | (i0Var.i(w2Var) ? 536870912 : 268435456);
        if (i0Var.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (((i0Var.i(a2Var2) ? (char) 4 : (char) 2) | (i0Var.f(j2) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            f2 f2Var = new f2(set2);
            ComposeHostRoute composeHostRoute2 = v4Var.b;
            ComposeHostRoute composeHostRoute3 = v4Var.f35777a;
            if (composeHostRoute2 == null || (f34558e = composeHostRoute2.getF34558e()) == null) {
                f34558e = composeHostRoute3.getF34558e();
            }
            Object[] objArr = {f34558e};
            Object objU6 = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU6 == w0Var) {
                objU6 = new r1(2);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU6, i0Var, 48);
            androidx.navigation3.runtime.f fVarB = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.B(new ComposeHostRoute[]{composeHostRoute3}, i0Var);
            Activity activity = (Activity) i0Var.k(androidx.activity.compose.o.f153a);
            boolean zI3 = i0Var.i(fVarB) | i0Var.i(activity);
            Object objU7 = i0Var.U();
            if (zI3 || objU7 == w0Var) {
                objU7 = new ComposeHostNavRootKt$ComposeHostNavRoot$1$1(fVarB, activity, null);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var, fVarB, (Function2) objU7);
            ComposeHostActivity composeHostActivity = activity instanceof ComposeHostActivity ? (ComposeHostActivity) activity : null;
            boolean zI4 = i0Var.i(fVarB) | i0Var.i(composeHostActivity);
            Object objU8 = i0Var.U();
            if (zI4 || objU8 == w0Var) {
                composeHostRoute = null;
                objU8 = new ComposeHostNavRootKt$ComposeHostNavRoot$2$1(fVarB, composeHostActivity, null);
                i0Var.t0(objU8);
            } else {
                composeHostRoute = null;
            }
            androidx.compose.runtime.j.i(composeHostActivity, fVarB, (Function2) objU8, i0Var);
            boolean zG3 = i0Var.g(fVarB);
            Object objU9 = i0Var.U();
            if (zG3 || objU9 == w0Var) {
                String f34558e2 = composeHostRoute3.getF34558e();
                if (((Boolean) h1Var.getValue()).booleanValue() || composeHostRoute2 == null) {
                    f34558e2 = composeHostRoute;
                }
                if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    composeHostRoute = composeHostRoute2;
                }
                objU9 = new u0(composeHostRoute, f34558e2);
                i0Var.t0(objU9);
            }
            u0 u0Var = (u0) objU9;
            boolean zG4 = i0Var.g(fVarB) | i0Var.g(f2Var) | i0Var.g(u0Var) | i0Var.g(c2Var2) | ((i4 & 29360128) == 8388608 || i0Var.g(hVar));
            int i5 = i4 & 3670016;
            if (i5 != 1048576) {
                dVar2 = dVar;
                if (!i0Var.g(dVar2)) {
                    z = false;
                }
                z2 = zG4 | z;
                Object objU10 = i0Var.U();
                if (!z2 || objU10 == w0Var) {
                    i3 = 4;
                    h3Var = new h3(fVarB, f2Var, u0Var, c2Var2, hVar);
                    fVar = fVarB;
                    c2Var2 = c2Var2;
                    i0Var.t0(h3Var);
                } else {
                    h3Var = objU10;
                    fVar = fVarB;
                    i3 = 4;
                }
                h3Var2 = (h3) h3Var;
                zG = i0Var.g(h1Var);
                objU = i0Var.U();
                if (!zG || objU == w0Var) {
                    z3 = false;
                    objU = new j2(0, h1Var);
                    i0Var.t0(objU);
                } else {
                    z3 = false;
                }
                androidx.compose.runtime.j.k((Function0) objU, i0Var);
                zI = i0Var.i(w2Var) | i0Var.i(h3Var2) | i0Var.i(c2Var2);
                objU2 = i0Var.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new g(3, w2Var, h3Var2, c2Var2);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.c(w2Var, h3Var2, c2Var2, (Function1) objU2, i0Var);
                boolean zG5 = i0Var.g(h3Var2) | i0Var.g(a2Var);
                if ((i4 & 458752) == 131072) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                boolean zG6 = zG5 | z4 | i0Var.g(c2Var2);
                if (i5 != 1048576 || i0Var.g(dVar2)) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                z6 = zG6 | z5;
                objU3 = i0Var.U();
                if (!z6 || objU3 == w0Var) {
                    s2 s2Var = new s2(h3Var2, a2Var, iVar, c2Var2, dVar2);
                    h3Var2 = h3Var2;
                    a2Var3 = a2Var;
                    i0Var.t0(s2Var);
                    objU3 = s2Var;
                } else {
                    a2Var3 = a2Var;
                }
                s2 s2Var2 = (s2) objU3;
                zI2 = i0Var.i(a2Var2) | i0Var.i(fVar) | i0Var.i(set3) | i0Var.i(h3Var2);
                Object objU11 = i0Var.U();
                if (!zI2 || objU11 == w0Var) {
                    fVar2 = fVar;
                    a2Var4 = a2Var2;
                    composeHostNavRootKt$ComposeHostNavRoot$5$1 = new ComposeHostNavRootKt$ComposeHostNavRoot$5$1(a2Var4, fVar2, set3, h3Var2, null);
                    i0Var.t0(composeHostNavRootKt$ComposeHostNavRoot$5$1);
                } else {
                    composeHostNavRootKt$ComposeHostNavRoot$5$1 = objU11;
                    fVar2 = fVar;
                    a2Var4 = a2Var2;
                }
                androidx.compose.runtime.j.i(h3Var2, a2Var4, (Function2) composeHostNavRootKt$ComposeHostNavRoot$5$1, i0Var);
                boolean zG7 = i0Var.g(fVar2) | i0Var.g(c2Var);
                if (i5 != 1048576 || i0Var.g(dVar)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zG7;
                objU4 = i0Var.U();
                if (z8 || objU4 == w0Var) {
                    objU4 = new androidx.navigation3.runtime.h(new t7(i3, c2Var, dVar), new androidx.compose.runtime.internal.f(new m0(fVar2, 1), true, 1900912536));
                    i0Var.t0(objU4);
                }
                final androidx.navigation3.runtime.h hVar2 = (androidx.navigation3.runtime.h) objU4;
                androidx.compose.runtime.w1 w1VarA = f35490a.a(s2Var2);
                androidx.compose.runtime.z2 z2Var = s1.f35548a;
                zG2 = i0Var.g(h3Var2) | i0Var.g(a2Var3);
                objU5 = i0Var.U();
                if (zG2 || objU5 == w0Var) {
                    objU5 = new o2(h3Var2, a2Var3);
                    i0Var.t0(objU5);
                }
                final androidx.navigation3.runtime.f fVar3 = fVar2;
                androidx.compose.runtime.j.b(new androidx.compose.runtime.w1[]{w1VarA, z2Var.a((o2) objU5)}, androidx.compose.runtime.internal.g.d(-272960738, new Function2() { // from class: in.swiggy.android.compose.screen.host.k2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            androidx.navigation3.runtime.f fVar4 = fVar3;
                            Object objD0 = CollectionsKt.d0(fVar4);
                            SearchRoute searchRoute = objD0 instanceof SearchRoute ? (SearchRoute) objD0 : null;
                            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.f3607c, (searchRoute == null || (fVar4.f11132a.size() != 1 && searchRoute.f34588e)) ? j2 : androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                            h3 h3Var3 = h3Var2;
                            boolean zI5 = i0Var2.i(h3Var3);
                            a2 a2Var5 = a2Var;
                            boolean zI6 = zI5 | i0Var2.i(a2Var5);
                            Object objU12 = i0Var2.U();
                            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                            if (zI6 || objU12 == w0Var2) {
                                objU12 = new lc(3, h3Var3, a2Var5);
                                i0Var2.t0(objU12);
                            }
                            Function0 function1 = (Function0) objU12;
                            List listJ = kotlin.collections.a0.j(in.swiggy.android.widget.grid.meals.view.di.a.E(i0Var2), ViewModelStoreNavEntryDecoratorKt.rememberViewModelStoreNavEntryDecorator(null, null, i0Var2, 0, 3), iVar, hVar2);
                            Object objU13 = i0Var2.U();
                            if (objU13 == w0Var2) {
                                objU13 = new s4();
                                i0Var2.t0(objU13);
                            }
                            s4 s4Var = (s4) objU13;
                            Object objU14 = i0Var2.U();
                            if (objU14 == w0Var2) {
                                objU14 = new qh();
                                i0Var2.t0(objU14);
                            }
                            List listJ2 = kotlin.collections.a0.j(s4Var, (qh) objU14);
                            Object objU15 = i0Var2.U();
                            if (objU15 == w0Var2) {
                                objU15 = new in.swiggy.android.commonsui.ui.arch.b(19);
                                i0Var2.t0(objU15);
                            }
                            Function1 function2 = (Function1) objU15;
                            Object objU16 = i0Var2.U();
                            if (objU16 == w0Var2) {
                                objU16 = new in.swiggy.android.commonsui.ui.arch.b(20);
                                i0Var2.t0(objU16);
                            }
                            Function1 function3 = (Function1) objU16;
                            Object objU17 = i0Var2.U();
                            if (objU17 == w0Var2) {
                                objU17 = new in.swiggy.android.accounts.components.ui.header.f(21);
                                i0Var2.t0(objU17);
                            }
                            Function2 function4 = (Function2) objU17;
                            org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(p2.b);
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                ((e2) it.next()).a(eVar);
                            }
                            androidx.navigation3.ui.d.c(fVar4, null, null, function1, listJ, listJ2, null, function2, function3, function4, new androidx.compose.foundation.o1(eVar, 25), i0Var2, 805502976);
                            i0Var2.s(true);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 56);
            } else {
                dVar2 = dVar;
            }
            z = true;
            z2 = zG4 | z;
            Object objU12 = i0Var.U();
            if (z2) {
                i3 = 4;
                h3Var = new h3(fVarB, f2Var, u0Var, c2Var2, hVar);
                fVar = fVarB;
                c2Var2 = c2Var2;
                i0Var.t0(h3Var);
            } else {
                i3 = 4;
                h3Var = new h3(fVarB, f2Var, u0Var, c2Var2, hVar);
                fVar = fVarB;
                c2Var2 = c2Var2;
                i0Var.t0(h3Var);
            }
            h3Var2 = (h3) h3Var;
            zG = i0Var.g(h1Var);
            objU = i0Var.U();
            if (zG) {
                z3 = false;
                objU = new j2(0, h1Var);
                i0Var.t0(objU);
            } else {
                z3 = false;
                objU = new j2(0, h1Var);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.k((Function0) objU, i0Var);
            zI = i0Var.i(w2Var) | i0Var.i(h3Var2) | i0Var.i(c2Var2);
            objU2 = i0Var.U();
            if (zI) {
                objU2 = new g(3, w2Var, h3Var2, c2Var2);
                i0Var.t0(objU2);
            } else {
                objU2 = new g(3, w2Var, h3Var2, c2Var2);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.c(w2Var, h3Var2, c2Var2, (Function1) objU2, i0Var);
            boolean zG8 = i0Var.g(h3Var2) | i0Var.g(a2Var);
            if ((i4 & 458752) == 131072) {
                z4 = true;
            } else {
                z4 = z3;
            }
            boolean zG9 = zG8 | z4 | i0Var.g(c2Var2);
            if (i5 != 1048576) {
                z5 = true;
            } else {
                z5 = true;
            }
            z6 = zG9 | z5;
            objU3 = i0Var.U();
            if (z6) {
                s2 s2Var3 = new s2(h3Var2, a2Var, iVar, c2Var2, dVar2);
                h3Var2 = h3Var2;
                a2Var3 = a2Var;
                i0Var.t0(s2Var3);
                objU3 = s2Var3;
            } else {
                s2 s2Var4 = new s2(h3Var2, a2Var, iVar, c2Var2, dVar2);
                h3Var2 = h3Var2;
                a2Var3 = a2Var;
                i0Var.t0(s2Var4);
                objU3 = s2Var4;
            }
            s2 s2Var5 = (s2) objU3;
            zI2 = i0Var.i(a2Var2) | i0Var.i(fVar) | i0Var.i(set3) | i0Var.i(h3Var2);
            Object objU13 = i0Var.U();
            if (zI2) {
                fVar2 = fVar;
                a2Var4 = a2Var2;
                composeHostNavRootKt$ComposeHostNavRoot$5$1 = new ComposeHostNavRootKt$ComposeHostNavRoot$5$1(a2Var4, fVar2, set3, h3Var2, null);
                i0Var.t0(composeHostNavRootKt$ComposeHostNavRoot$5$1);
            } else {
                fVar2 = fVar;
                a2Var4 = a2Var2;
                composeHostNavRootKt$ComposeHostNavRoot$5$1 = new ComposeHostNavRootKt$ComposeHostNavRoot$5$1(a2Var4, fVar2, set3, h3Var2, null);
                i0Var.t0(composeHostNavRootKt$ComposeHostNavRoot$5$1);
            }
            androidx.compose.runtime.j.i(h3Var2, a2Var4, (Function2) composeHostNavRootKt$ComposeHostNavRoot$5$1, i0Var);
            boolean zG10 = i0Var.g(fVar2) | i0Var.g(c2Var);
            if (i5 != 1048576) {
                z7 = true;
            } else {
                z7 = true;
            }
            z8 = z7 | zG10;
            objU4 = i0Var.U();
            if (z8) {
                objU4 = new androidx.navigation3.runtime.h(new t7(i3, c2Var, dVar), new androidx.compose.runtime.internal.f(new m0(fVar2, 1), true, 1900912536));
                i0Var.t0(objU4);
            } else {
                objU4 = new androidx.navigation3.runtime.h(new t7(i3, c2Var, dVar), new androidx.compose.runtime.internal.f(new m0(fVar2, 1), true, 1900912536));
                i0Var.t0(objU4);
            }
            final androidx.navigation3.runtime.h hVar3 = (androidx.navigation3.runtime.h) objU4;
            androidx.compose.runtime.w1 w1VarA2 = f35490a.a(s2Var5);
            androidx.compose.runtime.z2 z2Var2 = s1.f35548a;
            zG2 = i0Var.g(h3Var2) | i0Var.g(a2Var3);
            objU5 = i0Var.U();
            if (zG2) {
                objU5 = new o2(h3Var2, a2Var3);
                i0Var.t0(objU5);
            } else {
                objU5 = new o2(h3Var2, a2Var3);
                i0Var.t0(objU5);
            }
            final androidx.navigation3.runtime.f fVar4 = fVar2;
            androidx.compose.runtime.j.b(new androidx.compose.runtime.w1[]{w1VarA2, z2Var2.a((o2) objU5)}, androidx.compose.runtime.internal.g.d(-272960738, new Function2() { // from class: in.swiggy.android.compose.screen.host.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.navigation3.runtime.f fVar5 = fVar4;
                        Object objD0 = CollectionsKt.d0(fVar5);
                        SearchRoute searchRoute = objD0 instanceof SearchRoute ? (SearchRoute) objD0 : null;
                        androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.f3607c, (searchRoute == null || (fVar5.f11132a.size() != 1 && searchRoute.f34588e)) ? j2 : androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                        h3 h3Var3 = h3Var2;
                        boolean zI5 = i0Var2.i(h3Var3);
                        a2 a2Var5 = a2Var;
                        boolean zI6 = zI5 | i0Var2.i(a2Var5);
                        Object objU14 = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zI6 || objU14 == w0Var2) {
                            objU14 = new lc(3, h3Var3, a2Var5);
                            i0Var2.t0(objU14);
                        }
                        Function0 function1 = (Function0) objU14;
                        List listJ = kotlin.collections.a0.j(in.swiggy.android.widget.grid.meals.view.di.a.E(i0Var2), ViewModelStoreNavEntryDecoratorKt.rememberViewModelStoreNavEntryDecorator(null, null, i0Var2, 0, 3), iVar, hVar3);
                        Object objU15 = i0Var2.U();
                        if (objU15 == w0Var2) {
                            objU15 = new s4();
                            i0Var2.t0(objU15);
                        }
                        s4 s4Var = (s4) objU15;
                        Object objU16 = i0Var2.U();
                        if (objU16 == w0Var2) {
                            objU16 = new qh();
                            i0Var2.t0(objU16);
                        }
                        List listJ2 = kotlin.collections.a0.j(s4Var, (qh) objU16);
                        Object objU17 = i0Var2.U();
                        if (objU17 == w0Var2) {
                            objU17 = new in.swiggy.android.commonsui.ui.arch.b(19);
                            i0Var2.t0(objU17);
                        }
                        Function1 function2 = (Function1) objU17;
                        Object objU18 = i0Var2.U();
                        if (objU18 == w0Var2) {
                            objU18 = new in.swiggy.android.commonsui.ui.arch.b(20);
                            i0Var2.t0(objU18);
                        }
                        Function1 function3 = (Function1) objU18;
                        Object objU19 = i0Var2.U();
                        if (objU19 == w0Var2) {
                            objU19 = new in.swiggy.android.accounts.components.ui.header.f(21);
                            i0Var2.t0(objU19);
                        }
                        Function2 function4 = (Function2) objU19;
                        org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(p2.b);
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((e2) it.next()).a(eVar);
                        }
                        androidx.navigation3.ui.d.c(fVar5, null, null, function1, listJ, listJ2, null, function2, function3, function4, new androidx.compose.foundation.o1(eVar, 25), i0Var2, 805502976);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            dVar = dVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final in.swiggy.android.compose.navigation.d dVar3 = dVar;
            y1VarW.f6839d = new Function2(set, set2, a2Var, set3, iVar, dVar3, hVar, c2Var, w2Var, a2Var2, j2, i2) { // from class: in.swiggy.android.compose.screen.host.l2
                public final /* synthetic */ Set b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Set f35180c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a2 f35181d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Set f35182e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.navigation.i f35183f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.navigation.d f35184g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.navigation.h f35185h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ c2 f35186i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ w2 f35187j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ a2 f35188k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ long f35189l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(18874369);
                    r2.a(this.f35179a, this.b, this.f35180c, this.f35181d, this.f35182e, this.f35183f, this.f35184g, this.f35185h, this.f35186i, this.f35187j, this.f35188k, this.f35189l, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(ComposeHostRoute composeHostRoute, Set set, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        composeHostRoute.getClass();
        set.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(954779801);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(composeHostRoute) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(set) ? 32 : 16;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            s2 s2Var = (s2) i0Var.k(f35490a);
            String f34558e = composeHostRoute.getF34558e();
            h3 h3Var = s2Var.f35549a;
            h3 h3Var2 = s2Var.f35549a;
            boolean zG = i0Var.g(f34558e) | i0Var.g(h3Var);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                h3Var2.getClass();
                h3Var2.f(composeHostRoute);
                u0 u0Var = h3Var2.f34994c;
                String f34558e2 = composeHostRoute.getF34558e();
                u0Var.getClass();
                f34558e2.getClass();
                Collection collection = (List) u0Var.b.remove(f34558e2);
                if (collection == null) {
                    collection = EmptyList.f87280a;
                }
                objU = (ComposeHostRoute[]) collection.toArray(new ComposeHostRoute[0]);
                i0Var.t0(objU);
            }
            ComposeHostRoute[] composeHostRouteArr = (ComposeHostRoute[]) objU;
            androidx.navigation3.runtime.f fVarB = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.B((ComposeHostRoute[]) Arrays.copyOf(composeHostRouteArr, composeHostRouteArr.length), i0Var);
            String f34558e3 = composeHostRoute.getF34558e();
            boolean zI = i0Var.i(s2Var) | i0Var.i(composeHostRoute) | i0Var.i(fVarB);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new g(2, s2Var, composeHostRoute, fVarB);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.c(f34558e3, fVarB, h3Var2, (Function1) objU2, i0Var);
            androidx.navigation3.runtime.i iVarE = in.swiggy.android.widget.grid.meals.view.di.a.E(i0Var);
            ViewModelStoreNavEntryDecorator viewModelStoreNavEntryDecoratorRememberViewModelStoreNavEntryDecorator = ViewModelStoreNavEntryDecoratorKt.rememberViewModelStoreNavEntryDecorator(null, null, i0Var, 0, 3);
            in.swiggy.android.compose.navigation.i iVar = s2Var.f35550c;
            boolean zG2 = i0Var.g(s2Var.f35551d) | i0Var.g(s2Var.f35552e);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new androidx.navigation3.runtime.h(new eg(s2Var, i4), s0.f35541a);
                i0Var.t0(objU3);
            }
            List listJ = kotlin.collections.a0.j(iVarE, viewModelStoreNavEntryDecoratorRememberViewModelStoreNavEntryDecorator, iVar, (androidx.navigation3.runtime.h) objU3);
            org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(p2.f35356c);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((e2) it.next()).a(eVar);
            }
            ArrayList arrayListG = in.swiggy.android.swiggylynx.utils.f.G(fVarB, listJ, new androidx.compose.foundation.o1(eVar, 25), i0Var, 0);
            boolean zG3 = i0Var.g(composeHostRoute.getF34558e());
            Object objU4 = i0Var.U();
            if (zG3 || objU4 == w0Var) {
                objU4 = new androidx.navigation3.runtime.g(composeHostRoute, new Object(), kotlin.collections.p0.c(), s0.b);
                i0Var.t0(objU4);
            }
            ArrayList arrayListJ0 = CollectionsKt.j0(arrayListG, kotlin.collections.z.c((androidx.navigation3.runtime.g) objU4));
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = new s4();
                i0Var.t0(objU5);
            }
            List listC = kotlin.collections.z.c((s4) objU5);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = new in.swiggy.android.commonsui.ui.arch.b(21);
                i0Var.t0(objU6);
            }
            Function1 function1 = (Function1) objU6;
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = new in.swiggy.android.commonsui.ui.arch.b(22);
                i0Var.t0(objU7);
            }
            Function1 function2 = (Function1) objU7;
            Object objU8 = i0Var.U();
            if (objU8 == w0Var) {
                objU8 = new in.swiggy.android.accounts.components.ui.header.f(22);
                i0Var.t0(objU8);
            }
            Function2 function3 = (Function2) objU8;
            boolean zI2 = i0Var.i(s2Var);
            Object objU9 = i0Var.U();
            if (zI2 || objU9 == w0Var) {
                objU9 = new i2(s2Var, 0);
                i0Var.t0(objU9);
            }
            androidx.navigation3.ui.d.b(arrayListJ0, null, null, listC, null, function1, function2, function3, (Function0) objU9, i0Var, 918555648, 0, 118);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(composeHostRoute, set, i2, 18);
        }
    }

    public static final androidx.compose.animation.v c(androidx.compose.animation.l lVar, int i2) {
        androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
        return new androidx.compose.animation.v(androidx.compose.animation.l.f(lVar, i2, w1VarI), androidx.compose.animation.l.g(lVar, i2, w1VarI));
    }

    public static final boolean d(androidx.navigation3.scene.b bVar, String str) {
        List listJ = bVar.j();
        if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                Object obj = ((androidx.navigation3.runtime.g) it.next()).b;
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 != null && kotlin.text.x.p(str2, str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean e(androidx.navigation3.scene.b bVar) {
        List listJ = bVar.j();
        if ((listJ instanceof Collection) && listJ.isEmpty()) {
            return false;
        }
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.e(((androidx.navigation3.runtime.g) it.next()).f11134c.get("compose_host_search_root"), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(androidx.navigation3.scene.b bVar, androidx.navigation3.scene.b bVar2) {
        boolean z;
        Map map;
        androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) CollectionsKt.d0(bVar.j());
        if ((gVar == null || (map = gVar.f11134c) == null) ? false : Intrinsics.e(map.get("compose_host_search_overlay_presentation"), Boolean.TRUE)) {
            List listQ = CollectionsKt.Q(bVar.j());
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listQ, 10));
            Iterator it = listQ.iterator();
            while (it.hasNext()) {
                arrayList.add(((androidx.navigation3.runtime.g) it.next()).b);
            }
            Set setI0 = CollectionsKt.I0(arrayList);
            if (!bVar2.j().isEmpty()) {
                List listJ = bVar2.j();
                if ((listJ instanceof Collection) && listJ.isEmpty()) {
                    z = true;
                } else {
                    Iterator it2 = listJ.iterator();
                    while (it2.hasNext()) {
                        if (!setI0.contains(((androidx.navigation3.runtime.g) it2.next()).b)) {
                            z = false;
                        }
                    }
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void g(Object obj, c2 c2Var, in.swiggy.android.compose.navigation.d dVar) {
        c2Var.getClass();
        if (!(obj instanceof String)) {
            com.google.gson.internal.c.t("ComposeHost entry content keys must be route.contentKey strings");
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c2Var.b((String) obj, linkedHashSet);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : linkedHashSet) {
            if (!Intrinsics.e((String) obj2, obj)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dVar.a(it.next());
        }
    }

    public static final androidx.compose.animation.v h(androidx.compose.animation.l lVar, androidx.compose.animation.v vVar) {
        return ((e((androidx.navigation3.scene.b) lVar.b()) && e((androidx.navigation3.scene.b) lVar.a())) || f((androidx.navigation3.scene.b) lVar.b(), (androidx.navigation3.scene.b) lVar.a()) || f((androidx.navigation3.scene.b) lVar.a(), (androidx.navigation3.scene.b) lVar.b())) ? new androidx.compose.animation.v(androidx.compose.animation.f0.b, androidx.compose.animation.g0.b) : vVar;
    }

    public static final androidx.compose.animation.v i(androidx.compose.animation.l lVar, androidx.compose.animation.v vVar) {
        return (d((androidx.navigation3.scene.b) lVar.a(), "/search-pre-search") || d((androidx.navigation3.scene.b) lVar.a(), "/search-result") || d((androidx.navigation3.scene.b) lVar.b(), "/search-result")) ? new androidx.compose.animation.v(androidx.compose.animation.f0.b, androidx.compose.animation.g0.b) : vVar;
    }
}

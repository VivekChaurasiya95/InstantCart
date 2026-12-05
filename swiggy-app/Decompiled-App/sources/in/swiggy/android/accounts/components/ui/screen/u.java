package in.swiggy.android.accounts.components.ui.screen;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.pager.x;
import androidx.compose.foundation.text.selection.s0;
import androidx.compose.foundation.v1;
import androidx.compose.material.f5;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    public static final void a(final ArrayList arrayList, final Function1 function1, final boolean z, final boolean z2, final Function0 function0, final Function0 function2, final ObservableInt observableInt, final ThemeType themeType, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Object obj;
        d0 d0Var;
        final c0 c0Var;
        function1.getClass();
        function0.getClass();
        function2.getClass();
        observableInt.getClass();
        themeType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-976460328);
        int i4 = i2 | (i0Var.i(arrayList) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.h(true) ? 1048576 : 524288) | (i0Var.i(observableInt) ? 8388608 : 4194304) | (i0Var.e(themeType.ordinal()) ? 67108864 : 33554432);
        if (i0Var.Z(i4 & 1, (38347923 & i4) != 38347922)) {
            d0 d0VarA = g0.a(0, 0, i0Var, 3);
            final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            WeakHashMap weakHashMap = y2.v;
            z2.h(com.moengage.core.internal.utils.a.q(i0Var).f3698g, i0Var);
            androidx.compose.runtime.z2 z2Var = i1.f8066h;
            int i5 = com.moengage.core.internal.utils.a.q(i0Var).f3697f.e().b;
            ThemeType themeType2 = ThemeType.POP;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (themeType == themeType2) {
                i0Var.j0(84508635);
                Integer numValueOf = Integer.valueOf(i5);
                i3 = i4;
                boolean zG = i0Var.g(d0VarA) | i0Var.e(i5) | ((i3 & 112) == 32);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = new AccountScreenKt$AccountScreen$1$1(d0VarA, i5, function1, null);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.i(d0VarA, numValueOf, (Function2) objU, i0Var);
                i0Var.s(false);
            } else {
                i3 = i4;
                i0Var.j0(84935629);
                Unit unit = Unit.f87273a;
                boolean zG2 = i0Var.g(d0VarA) | ((i3 & 112) == 32);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new AccountScreenKt$AccountScreen$2$1(d0VarA, function1, null);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
                i0Var.s(false);
            }
            Integer numValueOf2 = Integer.valueOf(d0VarA.f3759e.b());
            boolean zG3 = i0Var.g(d0VarA) | i0Var.i(observableInt);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new AccountScreenKt$AccountScreen$3$1(d0VarA, observableInt, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, numValueOf2, (Function2) objU3);
            i0Var.j0(-2075455141);
            ((androidx.compose.ui.unit.d) i0Var.k(z2Var)).S(((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp);
            i0Var.s(false);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.h(new androidx.compose.foundation.lazy.e(d0VarA, 6));
                i0Var.t0(objU4);
            }
            final androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU4;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                i0Var.t0(objU5);
            }
            c0 c0Var2 = (c0) objU5;
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU6);
            }
            final h1 h1Var = (h1) objU6;
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = androidx.compose.runtime.t.p(0);
                i0Var.t0(objU7);
            }
            final h1 h1Var2 = (h1) objU7;
            Unit unit2 = Unit.f87273a;
            boolean zI = i0Var.i(c0Var2) | i0Var.g(d0VarA);
            Object objU8 = i0Var.U();
            if (zI || objU8 == w0Var) {
                objU8 = new AccountScreenKt$AccountScreen$4$1(c0Var2, d0VarA, h1Var2, null);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.j.g(i0Var, unit2, (Function2) objU8);
            boolean zI2 = i0Var.i(arrayList);
            Object objU9 = i0Var.U();
            if (zI2 || objU9 == w0Var) {
                objU9 = new com.moengage.pushbase.internal.action.b(h1Var2, arrayList, false, 22);
                i0Var.t0(objU9);
            }
            androidx.compose.runtime.j.k((Function0) objU9, i0Var);
            boolean zI3 = i0Var.i(arrayList) | i0Var.g(d0VarA) | ((i3 & 3670016) == 1048576) | ((i3 & 458752) == 131072);
            Object objU10 = i0Var.U();
            if (zI3 || objU10 == w0Var) {
                obj = null;
                d0Var = d0VarA;
                c0Var = c0Var2;
                AccountScreenKt$AccountScreen$6$1 accountScreenKt$AccountScreen$6$1 = new AccountScreenKt$AccountScreen$6$1(arrayList, d0Var, function2, h1Var, null);
                i0Var.t0(accountScreenKt$AccountScreen$6$1);
                objU10 = accountScreenKt$AccountScreen$6$1;
            } else {
                obj = null;
                d0Var = d0VarA;
                c0Var = c0Var2;
            }
            androidx.compose.runtime.j.i(d0Var, arrayList, (Function2) objU10, i0Var);
            final d0 d0Var2 = d0Var;
            androidx.compose.runtime.j.a(v1.f5317a.a(obj), androidx.compose.runtime.internal.g.d(-696391016, new Function2() { // from class: in.swiggy.android.accounts.components.ui.screen.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    long jN;
                    a0 a0Var;
                    long jN2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        long jC = androidx.compose.ui.graphics.i0.c(4293980405L);
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        u0 u0Var = androidx.compose.ui.graphics.i0.b;
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.p.d(nVar, jC, u0Var), 1.0f);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function3 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function3);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        ArrayList arrayList2 = new ArrayList();
                        final ArrayList arrayList3 = arrayList;
                        for (Object obj4 : arrayList3) {
                            if (obj4 instanceof in.swiggy.android.accounts.components.data.header.h) {
                                arrayList2.add(obj4);
                            }
                        }
                        in.swiggy.android.accounts.components.data.header.h hVar = (in.swiggy.android.accounts.components.data.header.h) CollectionsKt.firstOrNull(arrayList2);
                        if (hVar == null) {
                            i0Var2.j0(792272260);
                            i0Var2.s(false);
                            a0Var = null;
                        } else {
                            i0Var2.j0(792272261);
                            if (hVar.f29329f) {
                                i0Var2.j0(353279502);
                                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.unboxing_data_color);
                                i0Var2.s(false);
                            } else {
                                String str = hVar.f29327d;
                                if (Intrinsics.e(str != null ? Boolean.valueOf(str.equals(in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) : null, Boolean.TRUE) && hVar.f29328e) {
                                    i0Var2.j0(353517768);
                                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.super_v3_bg_color);
                                    i0Var2.s(false);
                                } else {
                                    i0Var2.j0(-958423359);
                                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white100);
                                    i0Var2.s(false);
                                }
                            }
                            i0Var2.s(false);
                            a0Var = new a0(jN);
                        }
                        if (a0Var == null) {
                            i0Var2.j0(-667164469);
                            jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white100);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(-667181395);
                            i0Var2.s(false);
                            jN2 = a0Var.f7017a;
                        }
                        if (((Boolean) y2Var.getValue()).booleanValue()) {
                            i0Var2.j0(792832493);
                            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.e(n2.g(nVar, 2.0f), 1.0f), jN2, u0Var), i0Var2, 0);
                        } else {
                            i0Var2.j0(781162884);
                        }
                        i0Var2.s(false);
                        boolean zI4 = i0Var2.i(arrayList3);
                        Object objU11 = i0Var2.U();
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zI4 || objU11 == w0Var2) {
                            objU11 = new x(2, arrayList3);
                            i0Var2.t0(objU11);
                        }
                        d0 d0Var3 = d0Var2;
                        in.swiggy.android.composer.utils.a.a(d0Var3, (Function1) objU11, i0Var2, 0);
                        k0 k0Var = n2.f3607c;
                        Unit unit3 = Unit.f87273a;
                        ObservableInt observableInt2 = observableInt;
                        boolean zI5 = i0Var2.i(observableInt2);
                        Object objU12 = i0Var2.U();
                        if (zI5 || objU12 == w0Var2) {
                            objU12 = new s0(observableInt2, 1);
                            i0Var2.t0(objU12);
                        }
                        androidx.compose.ui.q qVarA = f0.a(k0Var, unit3, (PointerInputEventHandler) objU12);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function4 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function4);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD2, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                        float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(300.0f);
                        Iterator it = arrayList3.iterator();
                        final int i6 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i6 = -1;
                                break;
                            }
                            in.swiggy.android.accounts.dataModel.d dVar = (in.swiggy.android.accounts.dataModel.d) it.next();
                            if ((dVar instanceof in.swiggy.android.accounts.components.data.activeOrder.b) || (dVar instanceof in.swiggy.android.accounts.components.data.pastOrder.b)) {
                                break;
                            }
                            i6++;
                        }
                        if (i6 >= 0) {
                            i0Var2.j0(-261530660);
                            k0 k0Var2 = n2.f3607c;
                            boolean zG4 = i0Var2.g(d0Var3) | i0Var2.e(i6) | i0Var2.d(fV0);
                            Object objU13 = i0Var2.U();
                            if (zG4 || objU13 == w0Var2) {
                                objU13 = new l(d0Var3, fV0, i6, 0);
                                i0Var2.t0(objU13);
                            }
                            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.b(k0Var2, (Function1) objU13), i0Var2, 0);
                        } else {
                            i0Var2.j0(-274463426);
                        }
                        i0Var2.s(false);
                        c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 150.0f, 7);
                        k0 k0Var3 = n2.f3607c;
                        boolean zI6 = i0Var2.i(arrayList3);
                        final boolean z3 = z;
                        boolean zH = zI6 | i0Var2.h(z3) | i0Var2.e(i6);
                        final ThemeType themeType3 = themeType;
                        boolean zE = zH | i0Var2.e(themeType3.ordinal());
                        Object objU14 = i0Var2.U();
                        if (zE || objU14 == w0Var2) {
                            objU14 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.screen.m
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj5;
                                    lVar.getClass();
                                    ArrayList arrayList4 = arrayList3;
                                    lVar.n(arrayList4.size(), null, new s(0, arrayList4), new androidx.compose.runtime.internal.f(new t(arrayList4, z3, i6, arrayList4, themeType3), true, 2039820996));
                                    return Unit.f87273a;
                                }
                            };
                            i0Var2.t0(objU14);
                        }
                        androidx.compose.foundation.lazy.s.a(k0Var3, d0Var3, c2VarC, null, null, null, false, null, (Function1) objU14, i0Var2, 390, 504);
                        i0Var2.s(true);
                        if (z3) {
                            i0Var2.j0(798877152);
                            androidx.compose.ui.q qVarK = z2.k(androidx.compose.foundation.layout.k.o(w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7));
                            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                            int iHashCode3 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarK);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function5 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function5);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                            androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(600, 0, null, 6), 2);
                            w1 w1VarI = androidx.compose.animation.core.c.i(600, 0, null, 6);
                            Object objU15 = i0Var2.U();
                            if (objU15 == w0Var2) {
                                objU15 = new com.mixpanel.android.sessionreplay.models.a(22);
                                i0Var2.t0(objU15);
                            }
                            androidx.compose.animation.f0 f0VarA = f0VarE.a(androidx.compose.animation.c0.p(w1VarI, (Function1) objU15));
                            w1 w1VarI2 = androidx.compose.animation.core.c.i(600, 0, null, 6);
                            Object objU16 = i0Var2.U();
                            if (objU16 == w0Var2) {
                                objU16 = new com.mixpanel.android.sessionreplay.models.a(22);
                                i0Var2.t0(objU16);
                            }
                            androidx.compose.animation.o.f(zBooleanValue, null, f0VarA, androidx.compose.animation.c0.s(w1VarI2, (Function1) objU16).a(androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(600, 0, null, 6), 2)), null, androidx.compose.runtime.internal.g.d(-1285893442, new f5(view, z2, arrayList3, c0Var, function0, h1Var2, 1), i0Var2), i0Var2, 1600518, 18);
                            i0Var2.s(true);
                        } else {
                            i0Var2.j0(781162884);
                        }
                        i0Var2.s(false);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(arrayList, function1, z, z2, function0, function2, observableInt, themeType, i2) { // from class: in.swiggy.android.accounts.components.ui.screen.k

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ArrayList f29547a;
                public final /* synthetic */ Function1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f29548c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f29549d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f29550e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f29551f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ ObservableInt f29552g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ ThemeType f29553h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    u.a(this.f29547a, this.b, this.f29548c, this.f29549d, this.f29550e, this.f29551f, this.f29552g, this.f29553h, (androidx.compose.runtime.m) obj2, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}

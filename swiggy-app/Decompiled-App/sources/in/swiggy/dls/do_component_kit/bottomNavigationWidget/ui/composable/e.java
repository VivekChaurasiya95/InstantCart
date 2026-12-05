package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.material.v2;
import androidx.compose.material.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.transition.o;
import coil.request.i;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.compose.screen.host.cc;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.OverlayType;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.GradientType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static final void a(f fVar, boolean z, int i2, int i3, boolean z2, Function0 function0, q qVar, m mVar, int i4) {
        boolean z3 = z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1617918594);
        int i5 = i4 | (i0Var.g(fVar) ? 4 : 2) | (i0Var.h(z3) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z2) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(qVar) ? 1048576 : 524288);
        if (i0Var.Z(i5 & 1, (599187 & i5) != 599186)) {
            y2 y2VarB = androidx.compose.animation.core.e.b(z3 ? 1.1f : 1.0f, androidx.compose.animation.core.c.i(10, 0, null, 6), "scale", null, i0Var, 3120, 20);
            i0Var = i0Var;
            y2 y2VarC = androidx.compose.animation.core.e.c(z ? i2 : i3, androidx.compose.animation.core.c.i(10, 0, null, 6), "textColor", i0Var, 432, 8);
            q qVarC = n2.c(qVar, 1.0f);
            z2 z2VarA = androidx.compose.material.y2.a(40.0f, 4, 0L, false);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            q qVarM = k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, p.i(qVarC, (androidx.compose.foundation.interaction.l) objU, z2VarA, false, null, null, function0, 28));
            a0 a0VarA = z.a(k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
            g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            float fFloatValue = ((Number) y2VarB.getValue()).floatValue();
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c cVar = fVar.s;
            int i6 = i5 & 112;
            z3 = z;
            e(fVar, z3, fFloatValue, cVar != null ? Integer.valueOf(cVar.f82389d) : null, Boolean.valueOf(z2), i0Var, i5 & 57470);
            n1.a(i0Var, n2.g(n.b, 2.0f));
            String str = fVar.b;
            if (str == null) {
                str = "";
            }
            g(str, z3, z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : in.swiggy.android.dlsutils.e.g(((Number) y2VarC.getValue()).intValue(), TextColor.TEXT_COLOR_HIGH_EMPHASIS), i0Var, i6);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v2(fVar, z3, i2, i3, z2, function0, qVar, i4);
        }
    }

    public static final void b(final in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar, q qVar, final long j2, final long j3, final boolean z, m mVar, final int i2) {
        int i3;
        long j4;
        final boolean z2;
        final q qVar2;
        i0 i0Var;
        q qVar3;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar;
        q qVarN;
        List list = aVar.f82441a;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(78313137);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            j4 = j2;
            i4 |= i0Var2.f(j4) ? 256 : 128;
        } else {
            j4 = j2;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.f(j3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            z2 = z;
            i4 |= i0Var2.h(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i0Var2.e0();
            int i5 = i2 & 1;
            q qVar4 = n.b;
            if (i5 == 0 || i0Var2.F()) {
                qVar3 = qVar4;
            } else {
                i0Var2.c0();
                qVar3 = qVar;
            }
            i0Var2.t();
            boolean zG = i0Var2.g(list);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            Object obj = objU;
            if (zG || objU == w0Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = ((f) it.next()).f82402a;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                i0Var2.t0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new LinkedHashSet();
                i0Var2.t0(objU2);
            }
            Set set = (Set) objU2;
            boolean zI = ((i4 & 14) == 4) | i0Var2.i(set);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                objU3 = new ComposableBottomBarKt$ComposeBottomBar$1$1(aVar, set, null);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var2, list2, (Function2) objU3);
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar = aVar.f82444e;
            if (gVar != null && (jVar = gVar.b) != null && (qVarN = k.n(qVar4, jVar.f82423a, jVar.b, jVar.f82424c, jVar.f82425d)) != null) {
                qVar4 = qVarN;
            }
            final long j5 = j4;
            i0 i0Var3 = i0Var2;
            androidx.compose.foundation.layout.z2.a(qVar3.then(qVar4), null, false, androidx.compose.runtime.internal.g.d(-2007881209, new kotlin.jvm.functions.c() { // from class: in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.b
                /* JADX WARN: Code duplicated, block: B:65:0x0110  */
                /* JADX WARN: Code duplicated, block: B:66:0x0112  */
                /* JADX WARN: Code duplicated, block: B:70:0x011a  */
                /* JADX WARN: Code duplicated, block: B:72:0x011e  */
                /* JADX WARN: Code duplicated, block: B:79:0x0163  */
                /* JADX WARN: Code duplicated, block: B:81:0x0166  */
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                    List listZ;
                    androidx.compose.ui.graphics.w aVar2;
                    in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a aVar3;
                    String str2;
                    androidx.compose.ui.graphics.a0 a0VarA;
                    m0 m0Var;
                    Throwable th;
                    in.swiggy.dls.common_component_kit.model.l lVar;
                    in.swiggy.dls.common_component_kit.model.l lVar2;
                    q qVarF;
                    in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c cVar;
                    h hVar;
                    Float f2;
                    Float f3;
                    Float f4;
                    Float f5;
                    y yVar = (y) obj2;
                    m mVar2 = (m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    i0 i0Var4 = (i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fD = yVar.d() - 82.0f;
                        in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar4 = aVar;
                        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar2 = aVar4.f82444e;
                        CornerRadius cornerRadius = gVar2 != null ? gVar2.f82415c : null;
                        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c((cornerRadius == null || (f5 = cornerRadius.f79598a) == null) ? 0.0f : f5.floatValue(), (cornerRadius == null || (f4 = cornerRadius.b) == null) ? 0.0f : f4.floatValue(), (cornerRadius == null || (f3 = cornerRadius.f79600d) == null) ? 0.0f : f3.floatValue(), (cornerRadius == null || (f2 = cornerRadius.f79599c) == null) ? 0.0f : f2.floatValue());
                        q qVar5 = n.b;
                        q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.s(qVar5, fD), (gVar2 == null || (hVar = gVar2.f82418f) == null) ? 62.0f : hVar.b.b), fVarC);
                        if (gVar2 == null || (cVar = gVar2.f82419g) == null) {
                            if (gVar2 != null && (aVar3 = gVar2.f82416d) != null) {
                                str2 = aVar3.f82382d;
                                if (str2 == null) {
                                    str2 = aVar3.b;
                                }
                                if (str2 == null && (a0VarA = in.swiggy.android.widget.clustercard.di.a.A(str2)) != null) {
                                    long j6 = a0VarA.f7017a;
                                    m0Var = new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j6), new androidx.compose.ui.graphics.a0(j6)));
                                    aVar2 = m0Var;
                                }
                            }
                            listZ = in.swiggy.android.widget.clustercard.di.a.z(kotlin.collections.a0.j("#06558C", "#022740"));
                            if (listZ.isEmpty()) {
                                listZ = null;
                            }
                            if (listZ == null) {
                                listZ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j5), new androidx.compose.ui.graphics.a0(j3));
                            }
                            aVar2 = new in.swiggy.dls.do_component_kit.utils.compose.a(listZ, 225.0f);
                        } else {
                            List list3 = cVar.f83211a;
                            if (list3.isEmpty()) {
                                if (gVar2 != null) {
                                    str2 = aVar3.f82382d;
                                    if (str2 == null) {
                                        str2 = aVar3.b;
                                    }
                                    if (str2 == null) {
                                    }
                                }
                                listZ = in.swiggy.android.widget.clustercard.di.a.z(kotlin.collections.a0.j("#06558C", "#022740"));
                                if (listZ.isEmpty()) {
                                    listZ = null;
                                }
                                if (listZ == null) {
                                    listZ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j5), new androidx.compose.ui.graphics.a0(j3));
                                }
                                aVar2 = new in.swiggy.dls.do_component_kit.utils.compose.a(listZ, 225.0f);
                            } else {
                                List listZ2 = in.swiggy.android.widget.clustercard.di.a.z(list3);
                                if (listZ2.isEmpty()) {
                                    if (gVar2 != null) {
                                        str2 = aVar3.f82382d;
                                        if (str2 == null) {
                                            str2 = aVar3.b;
                                        }
                                        if (str2 == null) {
                                        }
                                    }
                                    listZ = in.swiggy.android.widget.clustercard.di.a.z(kotlin.collections.a0.j("#06558C", "#022740"));
                                    if (listZ.isEmpty()) {
                                        listZ = null;
                                    }
                                    if (listZ == null) {
                                        listZ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j5), new androidx.compose.ui.graphics.a0(j3));
                                    }
                                    aVar2 = new in.swiggy.dls.do_component_kit.utils.compose.a(listZ, 225.0f);
                                } else {
                                    GradientType gradientType = cVar.f83212c;
                                    int i6 = cVar.b;
                                    int i7 = a.f82431a[gradientType.ordinal()];
                                    if (i7 == 1 || i7 == 2) {
                                        aVar2 = new in.swiggy.dls.do_component_kit.utils.compose.a(listZ2, i6);
                                    } else if (i7 == 3) {
                                        long j7 = ((androidx.compose.ui.graphics.a0) CollectionsKt.c0(listZ2)).f7017a;
                                        m0Var = new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j7), new androidx.compose.ui.graphics.a0(j7)));
                                        aVar2 = m0Var;
                                    } else {
                                        if (i7 != 4) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        aVar2 = new in.swiggy.dls.do_component_kit.utils.compose.a(listZ2, i6);
                                    }
                                }
                            }
                        }
                        q qVarC = p.c(qVarA, aVar2, null, 6);
                        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b bVar = gVar2 != null ? gVar2.f82417e : null;
                        if (bVar != null) {
                            androidx.compose.ui.graphics.a0 a0VarA2 = in.swiggy.android.widget.clustercard.di.a.A(bVar.f82384a);
                            if (a0VarA2 != null) {
                                th = null;
                                qVarF = p.f(qVar5, bVar.b, androidx.compose.ui.graphics.a0.c(r.c(bVar.f82386d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), a0VarA2.f7017a, 14), fVarC);
                            } else {
                                th = null;
                                qVarF = null;
                            }
                            if (qVarF != null) {
                                qVar5 = qVarF;
                            }
                        } else {
                            th = null;
                        }
                        q qVarThen = qVarC.then(qVar5);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iJ = t.j(i0Var4);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        q qVarD = j.d(i0Var4, qVarThen);
                        g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function0);
                        } else {
                            i0Var4.w0();
                        }
                        Function2 function2 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
                        Function2 function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
                        Function2 function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iJ))) {
                            w.A(iJ, i0Var4, iJ, function4);
                        }
                        Function2 function5 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
                        k0 k0Var = n2.f3607c;
                        float f7 = (gVar2 == null || (lVar2 = gVar2.f82414a) == null) ? 8.0f : lVar2.f79671a;
                        if (gVar2 != null && (lVar = gVar2.f82414a) != null) {
                            f6 = lVar.b;
                        }
                        q qVarL = k.l(k0Var, f7, f6);
                        i2 i2VarA = g2.a(k.f3590f, androidx.compose.ui.b.f6888k, i0Var4, 54);
                        int iJ2 = t.j(i0Var4);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                        q qVarD2 = j.d(i0Var4, qVarL);
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function0);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
                        androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
                        if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iJ2))) {
                            w.A(iJ2, i0Var4, iJ2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
                        i0Var4.j0(688458264);
                        int i8 = 0;
                        for (Object obj5 : aVar4.f82441a) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                kotlin.collections.a0.p();
                                throw th;
                            }
                            f fVar = (f) obj5;
                            Object objValueOf = fVar.f82402a;
                            if (objValueOf == null) {
                                objValueOf = Integer.valueOf(i8);
                            }
                            i0Var4.g0(-861616190, objValueOf);
                            boolean z3 = i8 == aVar4.b;
                            int iF = in.swiggy.android.dlsutils.e.f(fVar.f82409i, "button_background_primary");
                            int iF2 = in.swiggy.android.dlsutils.e.f(fVar.f82410j, "button_background_primary");
                            boolean z4 = z2 && fVar.u != null;
                            boolean zG2 = i0Var4.g(aVar4) | i0Var4.e(i8) | i0Var4.g(fVar);
                            Object objU4 = i0Var4.U();
                            if (zG2 || objU4 == l.f6605a) {
                                objU4 = new com.moengage.pushbase.internal.r(aVar4, i8, fVar, 21);
                                i0Var4.t0(objU4);
                            }
                            e.a(fVar, z3, iF, iF2, z4, (Function0) objU4, new r1(1.0f, true), i0Var4, 0);
                            i0Var4.s(false);
                            i8 = i9;
                        }
                        a1.x(i0Var4, false, true, true);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var3, 3072, 6);
            qVar2 = qVar3;
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            qVar2 = qVar;
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    e.b(aVar, qVar2, j2, j3, z, (m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(f fVar, boolean z, Boolean bool, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1222455806);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(bool) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = z ? fVar.f82404d : fVar.f82405e;
            if (str == null || str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(1153453703);
            } else {
                i0Var.j0(1153453704);
                i iVar = new i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                if (bool.equals(Boolean.TRUE)) {
                    str = fVar.v;
                }
                iVar.f13340c = str;
                iVar.d(true);
                coil.compose.l.a(iVar.b(), fVar.p, n2.f3607c, null, null, null, null, i0Var, 384, 1016);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(fVar, z, bool, i2, 11);
        }
    }

    public static final void d(int i2, int i3, m mVar, q qVar, String str) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-387486044);
        int i4 = (i0Var.g(str) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16) | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, i0Var, 956);
            com.airbnb.lottie.j value = lVarG.getValue();
            boolean zG = i0Var.g(fVarA);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 25);
                i0Var.t0(objU);
            }
            qVar2 = n.b;
            com.airbnb.lottie.compose.c.c(value, (Function0) objU, qVar2, false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 384, 0, 131064);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.b(str, i2, qVar2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x019f  */
    public static final void e(f fVar, boolean z, float f2, Integer num, Boolean bool, m mVar, int i2) {
        int i3;
        OverlayType overlayType;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2021547301);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(num) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(bool) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Integer.valueOf(num != null ? num.intValue() : 0));
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zI = ((i3 & 7168) == 2048) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new ComposableBottomBarKt$TabIcon$1$1(num, h1Var, view, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, num, (Function2) objU2);
            q qVarI = o.I(n2.o(n.b, 24.0f), f2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarI);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = d.f82440a[fVar.f82406f.ordinal()];
            if (i4 == 1) {
                overlayType = null;
                i0Var.j0(1884660472);
                c(fVar, z, bool, i0Var, ((i3 >> 6) & 896) | (i3 & 126));
                i0Var.s(false);
            } else {
                if (i4 != 2) {
                    throw w.y(1884659236, i0Var, false);
                }
                i0Var.j0(1884662981);
                String str2 = "";
                if (!z ? (str = fVar.f82408h) != null : (str = fVar.f82407g) != null) {
                    str2 = str;
                }
                int i5 = z ? fVar.q : fVar.r;
                if (i5 == -1) {
                    i5 = Integer.MAX_VALUE;
                } else if (i5 < 1) {
                    i5 = 1;
                }
                overlayType = null;
                d(i5, 0, i0Var, null, str2);
                i0Var.s(false);
            }
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c cVar = fVar.s;
            if ((cVar != null ? cVar.f82387a : overlayType) != OverlayType.OVERLAY_TYPE_BADGE) {
                i0Var.j0(-1713429481);
            } else {
                if ((num != null ? num.intValue() : 0) > 0) {
                    i0Var.j0(-1704646220);
                    f(num != null ? num.intValue() : 0, i0Var, 0);
                } else {
                    i0Var.j0(-1713429481);
                }
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new cc(fVar, z, f2, num, bool, i2);
        }
    }

    public static final void f(int i2, m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1395527015);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(1.0f);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            Integer numValueOf = Integer.valueOf(i2);
            int i5 = i4 & 14;
            boolean zI = (i5 == 4) | i0Var.i(bVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new ComposableBottomBarKt$TabIconBadge$1$1(i2, bVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, numValueOf, (Function2) objU2);
            y2 y2VarC = androidx.compose.animation.core.e.c(i2, androidx.compose.animation.core.c.i(200, 0, null, 6), "badgeCount", i0Var, i5 | 432, 8);
            q qVarD = p.d(o.I(n1.g(n2.p(n.b, 16.0f, 16.0f), 8.0f, -4.0f), ((Number) bVar.d()).floatValue()), androidx.compose.ui.text.android.k.e(TextColor.COLOR_NEGATIVE, i0Var), androidx.compose.foundation.shape.g.b(10.0f));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarD);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            x.g(String.valueOf(((Number) y2VarC.getValue()).intValue()), TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.discovery.facets.compose.e(i2, i3, 3);
        }
    }

    public static final void g(String str, boolean z, TextColor textColor, m mVar, int i2) {
        String str2;
        int i3;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1296934339);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (i0Var2.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.e(textColor.ordinal()) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var = i0Var2;
            x.g(str2, z ? TextStyleV2.CAPTION_NEUTRAL_BLACK : TextStyleV2.CAPTION_NEUTRAL_MEDIUM, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597440 | (i3 & 896), 0, 8104);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(str, z, textColor, i2, 10);
        }
    }
}

package in.swiggy.android.dls.compose.tooltip;

import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44907a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f44908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44909d;

    public /* synthetic */ b(q qVar, i iVar, Object obj, int i2) {
        this.f44907a = i2;
        this.b = qVar;
        this.f44908c = iVar;
        this.f44909d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0099  */
    /* JADX WARN: Code duplicated, block: B:16:0x009d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00be  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:30:0x010c  */
    /* JADX WARN: Code duplicated, block: B:33:0x011c  */
    /* JADX WARN: Code duplicated, block: B:34:0x013f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0188  */
    /* JADX WARN: Code duplicated, block: B:40:0x019e  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x020d  */
    /* JADX WARN: Failed to calculate best type for var: r1v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v11 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v11 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v11 androidx.compose.runtime.i0, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jQ1;
        i0 i0Var;
        View view;
        int iHashCode;
        Function0 function0;
        Function2 function2;
        n nVar;
        int iHashCode2;
        j jVar;
        j jVar2;
        Object objU;
        Object obj3;
        boolean zI;
        Object objU2;
        int i2 = this.f44907a;
        Object obj4 = this.f44909d;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var2 = (i0) mVar;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        e.a(this.b, (c0) ((h1) obj4).getValue(), this.f44908c, mVar, 0, 0);
                    }
                } else {
                    e.a(this.b, (c0) ((h1) obj4).getValue(), this.f44908c, mVar, 0, 0);
                }
                break;
            default:
                m mVar2 = (m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.I()) {
                        i0Var3.c0();
                    } else {
                        i iVar = this.f44908c;
                        ArrowPosition arrowPosition = iVar.f44922a;
                        jQ1 = iVar.f44926f;
                        ArrowDirection arrowDirection = iVar.b;
                        boolean z = iVar.f44923c;
                        long jB = com.facebook.appevents.j.b(10.0f, 10.0f);
                        i0Var = (i0) mVar2;
                        i0Var.j0(-385399887);
                        if (a0.d(jQ1, a0.f7015k)) {
                            i0Var.j0(468356887);
                            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var.s(false);
                            jQ1 = wVar.Q1();
                        }
                        i0Var.s(false);
                        q qVarR = in.swiggy.android.nux.fragments.b.r(this.b, arrowPosition, arrowDirection, z, jB, jQ1, 14.0f, 16.0f);
                        view = (View) obj4;
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var, qVarR);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function3 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
                        Function2 function4 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM, function4);
                        function2 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                        }
                        Function2 function5 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                        nVar = n.b;
                        q qVarL = androidx.compose.foundation.layout.k.l(nVar, 12.0f, 12.0f);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar, i0Var, 54);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                        androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode2))) {
                            defpackage.w.A(iHashCode2, i0Var, iHashCode2, function2);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                        i0Var.j0(-87736142);
                        jVar = iVar.f44924d;
                        if (jVar != null) {
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(jVar.f44931a, jVar.f44933d, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), jVar.b, jVar.f44932c, i0Var, 384, 0);
                        }
                        i0Var.s(r14);
                        k kVar = iVar.f44925e;
                        x.g(kVar.f44935a, kVar.b, kVar.f44936c, androidx.compose.foundation.layout.k.o(new r1(1.0f, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                        jVar2 = iVar.f44929i;
                        i0Var.j0(-87710531);
                        if (jVar2 != null) {
                            in.swiggy.android.dls.icon.compose.b bVar = jVar2.f44931a;
                            String str = jVar2.f44933d;
                            IconColor iconColor = jVar2.b;
                            boolean z2 = jVar2.f44932c;
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            obj3 = l.f6605a;
                            if (objU == obj3) {
                                objU = androidx.camera.camera2.internal.l.e(i0Var);
                            }
                            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                            i0Var.s(r14);
                            i0Var.j0(-1633490746);
                            zI = i0Var.i(view) | i0Var.g(jVar2);
                            objU2 = i0Var.U();
                            if (zI || objU2 == obj3) {
                                objU2 = new in.swiggy.android.dash.tracking.cards.viewmodels.l(21, view, jVar2);
                                i0Var.t0(objU2);
                            }
                            i0Var.s(r14);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str, p.i(nVar, lVar, null, false, null, null, (Function0) objU2, 28), iconColor, z2, i0Var, 0, 0);
                        }
                        a1.x(i0Var, r14, true, true);
                    }
                } else {
                    i iVar2 = this.f44908c;
                    ArrowPosition arrowPosition2 = iVar2.f44922a;
                    jQ1 = iVar2.f44926f;
                    ArrowDirection arrowDirection2 = iVar2.b;
                    boolean z3 = iVar2.f44923c;
                    long jB2 = com.facebook.appevents.j.b(10.0f, 10.0f);
                    i0Var = (i0) mVar2;
                    i0Var.j0(-385399887);
                    if (a0.d(jQ1, a0.f7015k)) {
                        i0Var.j0(468356887);
                        w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jQ1 = wVar2.Q1();
                    }
                    i0Var.s(false);
                    q qVarR2 = in.swiggy.android.nux.fragments.b.r(this.b, arrowPosition2, arrowDirection2, z3, jB2, jQ1, 14.0f, 16.0f);
                    view = (View) obj4;
                    androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarR2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA2, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function7);
                    function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                    } else {
                        defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                    }
                    Function2 function8 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
                    androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                    nVar = n.b;
                    q qVarL2 = androidx.compose.foundation.layout.k.l(nVar, 12.0f, 12.0f);
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar2, i0Var, 54);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarL2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA2, function6);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function7);
                    if (i0Var.S) {
                        defpackage.w.A(iHashCode2, i0Var, iHashCode2, function2);
                    } else {
                        defpackage.w.A(iHashCode2, i0Var, iHashCode2, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
                    i0Var.j0(-87736142);
                    jVar = iVar2.f44924d;
                    if (jVar != null) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(jVar.f44931a, jVar.f44933d, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), jVar.b, jVar.f44932c, i0Var, 384, 0);
                    }
                    i0Var.s(r14);
                    k kVar2 = iVar2.f44925e;
                    x.g(kVar2.f44935a, kVar2.b, kVar2.f44936c, androidx.compose.foundation.layout.k.o(new r1(1.0f, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                    jVar2 = iVar2.f44929i;
                    i0Var.j0(-87710531);
                    if (jVar2 != null) {
                        in.swiggy.android.dls.icon.compose.b bVar2 = jVar2.f44931a;
                        String str2 = jVar2.f44933d;
                        IconColor iconColor2 = jVar2.b;
                        boolean z4 = jVar2.f44932c;
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        obj3 = l.f6605a;
                        if (objU == obj3) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(r14);
                        i0Var.j0(-1633490746);
                        zI = i0Var.i(view) | i0Var.g(jVar2);
                        objU2 = i0Var.U();
                        if (zI) {
                            objU2 = new in.swiggy.android.dash.tracking.cards.viewmodels.l(21, view, jVar2);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new in.swiggy.android.dash.tracking.cards.viewmodels.l(21, view, jVar2);
                            i0Var.t0(objU2);
                        }
                        i0Var.s(r14);
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, str2, p.i(nVar, lVar2, null, false, null, null, (Function0) objU2, 28), iconColor2, z4, i0Var, 0, 0);
                    }
                    a1.x(i0Var, r14, true, true);
                }
                break;
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.dls.compose.imagecard;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import in.swiggy.android.widget.stacked.widget.compose.v;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44312a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f44316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f44317g;

    public f(androidx.compose.ui.graphics.painter.c cVar, kotlin.jvm.functions.c cVar2, float f2, float f3, String str, c0 c0Var) {
        this.f44314d = cVar;
        this.f44315e = cVar2;
        this.b = f2;
        this.f44313c = f3;
        this.f44316f = str;
        this.f44317g = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0171  */
    /* JADX WARN: Code duplicated, block: B:54:0x018c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.graphics.painter.c cVar;
        String str;
        b0 b0Var;
        int iHashCode;
        Function0 function0;
        i0 i0Var;
        Function2 function2;
        Function2 function3;
        w wVar;
        float f2;
        float f3;
        boolean zD;
        Object objU;
        boolean z;
        boolean z2;
        Function2 function4;
        m mVar;
        int iHashCode2;
        q qVarG;
        int i2 = this.f44312a;
        Object obj3 = this.f44317g;
        Object obj4 = this.f44316f;
        Object obj5 = this.f44315e;
        Object obj6 = this.f44314d;
        n nVar = n.b;
        switch (i2) {
            case 0:
                m mVar2 = (m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        cVar = (androidx.compose.ui.graphics.painter.c) obj6;
                        kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) obj5;
                        str = (String) obj4;
                        b0Var = (b0) obj3;
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        z0 z0VarD = r.d(gVar, false);
                        i0 i0Var3 = (i0) mVar2;
                        iHashCode = Long.hashCode(i0Var3.T);
                        k kVarM = i0Var3.m();
                        q qVarD = j.d(mVar2, nVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var = (i0) mVar2;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        function2 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(mVar2, z0VarD, function2);
                        Function2 function5 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(mVar2, kVarM, function5);
                        function3 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            defpackage.w.A(iHashCode, i0Var, iHashCode, function3);
                        }
                        Function2 function6 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(mVar2, qVarD, function6);
                        i0Var.j0(-27745922);
                        wVar = w.f3660a;
                        if (cVar == null) {
                            mVar = mVar2;
                            function4 = function2;
                            z2 = false;
                        } else {
                            q qVarB = wVar.b(nVar);
                            i0Var.j0(-1746271574);
                            boolean zD2 = i0Var.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            f2 = this.b;
                            boolean zD3 = zD2 | i0Var.d(f2);
                            f3 = this.f44313c;
                            zD = zD3 | i0Var.d(f3);
                            objU = i0Var.U();
                            if (!zD || objU == l.f6605a) {
                                z = false;
                                objU = new e(f2, f3, 0);
                                i0Var.t0(objU);
                            } else {
                                z = false;
                            }
                            i0Var.s(z);
                            z2 = z;
                            function4 = function2;
                            p.a(cVar, str, androidx.compose.ui.graphics.i0.h(qVarB, (Function1) objU), null, o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, mVar2, 24576, 40);
                            mVar = mVar2;
                        }
                        i0Var.s(z2);
                        q qVarA = wVar.a(nVar, androidx.compose.ui.b.f6885h);
                        z0 z0VarD2 = r.d(gVar, z2);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        k kVarM2 = i0Var.m();
                        q qVarD2 = j.d(mVar, qVarA);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(mVar, z0VarD2, function4);
                        androidx.compose.runtime.j.r(mVar, kVarM2, function5);
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode2))) {
                            defpackage.w.A(iHashCode2, i0Var, iHashCode2, function3);
                        }
                        androidx.compose.runtime.j.r(mVar, qVarD2, function6);
                        cVar2.invoke(wVar, mVar, 6);
                        i0Var.s(true);
                        i0Var.s(true);
                    }
                } else {
                    cVar = (androidx.compose.ui.graphics.painter.c) obj6;
                    kotlin.jvm.functions.c cVar3 = (kotlin.jvm.functions.c) obj5;
                    str = (String) obj4;
                    b0Var = (b0) obj3;
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                    z0 z0VarD3 = r.d(gVar2, false);
                    i0 i0Var4 = (i0) mVar2;
                    iHashCode = Long.hashCode(i0Var4.T);
                    k kVarM3 = i0Var4.m();
                    q qVarD3 = j.d(mVar2, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var = (i0) mVar2;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(mVar2, z0VarD3, function2);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(mVar2, kVarM3, function7);
                    function3 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        defpackage.w.A(iHashCode, i0Var, iHashCode, function3);
                    } else {
                        defpackage.w.A(iHashCode, i0Var, iHashCode, function3);
                    }
                    Function2 function8 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(mVar2, qVarD3, function8);
                    i0Var.j0(-27745922);
                    wVar = w.f3660a;
                    if (cVar == null) {
                        mVar = mVar2;
                        function4 = function2;
                        z2 = false;
                    } else {
                        q qVarB2 = wVar.b(nVar);
                        i0Var.j0(-1746271574);
                        boolean zD4 = i0Var.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        f2 = this.b;
                        boolean zD5 = zD4 | i0Var.d(f2);
                        f3 = this.f44313c;
                        zD = zD5 | i0Var.d(f3);
                        objU = i0Var.U();
                        if (zD) {
                            z = false;
                            objU = new e(f2, f3, 0);
                            i0Var.t0(objU);
                        } else {
                            z = false;
                            objU = new e(f2, f3, 0);
                            i0Var.t0(objU);
                        }
                        i0Var.s(z);
                        z2 = z;
                        function4 = function2;
                        p.a(cVar, str, androidx.compose.ui.graphics.i0.h(qVarB2, (Function1) objU), null, o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, mVar2, 24576, 40);
                        mVar = mVar2;
                    }
                    i0Var.s(z2);
                    q qVarA2 = wVar.a(nVar, androidx.compose.ui.b.f6885h);
                    z0 z0VarD4 = r.d(gVar2, z2);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    k kVarM4 = i0Var.m();
                    q qVarD4 = j.d(mVar, qVarA2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(mVar, z0VarD4, function4);
                    androidx.compose.runtime.j.r(mVar, kVarM4, function7);
                    if (i0Var.S) {
                        defpackage.w.A(iHashCode2, i0Var, iHashCode2, function3);
                    } else {
                        defpackage.w.A(iHashCode2, i0Var, iHashCode2, function3);
                    }
                    androidx.compose.runtime.j.r(mVar, qVarD4, function8);
                    cVar3.invoke(wVar, mVar, 6);
                    i0Var.s(true);
                    i0Var.s(true);
                }
                break;
            default:
                m mVar3 = (m) obj;
                int iIntValue = ((Number) obj2).intValue();
                i0 i0Var5 = (i0) mVar3;
                if (i0Var5.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.unit.g gVar3 = (androidx.compose.ui.unit.g) obj3;
                    v.m((List) obj6, this.b, this.f44313c, ((in.swiggy.android.widget.stacked.widget.compose.kit.d) obj5).f78437f, (in.swiggy.android.widget.compose.factory.a) obj4, (gVar3 == null || (qVarG = n2.g(nVar, gVar3.f8729a)) == null) ? nVar : qVarG, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public f(List list, float f2, float f3, in.swiggy.android.widget.stacked.widget.compose.kit.d dVar, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.unit.g gVar) {
        this.f44314d = list;
        this.b = f2;
        this.f44313c = f3;
        this.f44315e = dVar;
        this.f44316f = aVar;
        this.f44317g = gVar;
    }
}

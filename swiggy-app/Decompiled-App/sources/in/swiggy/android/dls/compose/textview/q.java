package in.swiggy.android.dls.compose.textview;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.z0;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.i f44642a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.textview.q f44643c;

    public q(androidx.compose.ui.graphics.i iVar, float f2, in.swiggy.android.dls.textview.q qVar) {
        this.f44642a = iVar;
        this.b = f2;
        this.f44643c = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004e  */
    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:19:0x0090  */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iHashCode;
        Function0 function0;
        i0 i0Var;
        Function2 function2;
        androidx.compose.ui.q qVarH;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((String) obj).getClass();
        if ((iIntValue & 17) == 16) {
            i0 i0Var2 = (i0) mVar;
            if (i0Var2.I()) {
                i0Var2.c0();
            } else {
                k0 k0Var = n2.f3607c;
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                i0 i0Var3 = (i0) mVar;
                iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar, k0Var);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var = (i0) mVar;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(mVar, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar, kVarM, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(mVar, qVarD, androidx.compose.ui.node.f.f7794d);
                qVarH = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.c.a(this.b, n2.e(qVarH, 1.0f), false);
                if (this.f44643c.f45223d) {
                    qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, qVarH);
                }
                androidx.compose.foundation.p.b(this.f44642a, null, qVarA.then(qVarH), null, null, mVar, 48, 248);
                i0Var.s(true);
            }
        } else {
            k0 k0Var2 = n2.f3607c;
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            i0 i0Var4 = (i0) mVar;
            iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(mVar, k0Var2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var = (i0) mVar;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(mVar, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(mVar, kVarM2, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                w.A(iHashCode, i0Var, iHashCode, function2);
            } else {
                w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(mVar, qVarD2, androidx.compose.ui.node.f.f7794d);
            qVarH = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.c.a(this.b, n2.e(qVarH, 1.0f), false);
            if (this.f44643c.f45223d) {
                qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, qVarH);
            }
            androidx.compose.foundation.p.b(this.f44642a, null, qVarA2.then(qVarH), null, null, mVar, 48, 248);
            i0Var.s(true);
        }
        return Unit.f87273a;
    }
}

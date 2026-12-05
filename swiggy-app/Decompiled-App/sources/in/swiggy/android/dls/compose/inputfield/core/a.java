package in.swiggy.android.dls.compose.inputfield.core;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f44337a = new a();

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iHashCode;
        Function0 function0;
        i0 i0Var;
        Function2 function2;
        Function2 function3 = (Function2) obj;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Number) obj3).intValue();
        function3.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((i0) mVar).i(function3) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            i0 i0Var2 = (i0) mVar;
            if (i0Var2.I()) {
                i0Var2.c0();
            } else {
                k0 k0Var = n2.f3607c;
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, mVar, 48);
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
                androidx.compose.runtime.j.r(mVar, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar, kVarM, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(mVar, qVarD, androidx.compose.ui.node.f.f7794d);
                function3.invoke(mVar, Integer.valueOf(iIntValue & 14));
                i0Var.s(true);
            }
        } else {
            k0 k0Var2 = n2.f3607c;
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, mVar, 48);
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
            androidx.compose.runtime.j.r(mVar, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(mVar, kVarM2, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                w.A(iHashCode, i0Var, iHashCode, function2);
            } else {
                w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(mVar, qVarD2, androidx.compose.ui.node.f.f7794d);
            function3.invoke(mVar, Integer.valueOf(iIntValue & 14));
            i0Var.s(true);
        }
        return Unit.f87273a;
    }
}

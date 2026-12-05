package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5626a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5627c;

    public /* synthetic */ h(Function2 function2, androidx.compose.runtime.internal.f fVar, int i2) {
        this.f5626a = i2;
        this.b = function2;
        this.f5627c = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5626a;
        androidx.compose.runtime.internal.f fVar = this.f5627c;
        Function2 function2 = this.b;
        int i3 = 0;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (function2 == null) {
                        i0Var.j0(690531395);
                    } else {
                        i0Var.j0(-254819458);
                        function2.invoke(i0Var, 0);
                    }
                    i0Var.s(false);
                    fVar.invoke(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), 8.0f, 2.0f);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iJ = androidx.compose.runtime.t.j(i0Var2);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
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
                    Function2 function3 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var2, iJ, function3);
                    }
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    j.c(androidx.compose.runtime.internal.g.d(-1975681962, new h(function2, fVar, i3), i0Var2), i0Var2, 438);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}

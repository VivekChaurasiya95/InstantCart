package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5633a = 1;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f5635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f5636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5638g;

    public /* synthetic */ h4(androidx.compose.ui.q qVar, in.swiggy.android.dls.icon.compose.b bVar, String str, boolean z, boolean z2, Function0 function0, int i2) {
        this.b = qVar;
        this.f5637f = bVar;
        this.f5638g = str;
        this.f5634c = z;
        this.f5635d = z2;
        this.f5636e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5633a;
        Object obj3 = this.f5638g;
        Object obj4 = this.f5637f;
        switch (i2) {
            case 0:
                androidx.compose.foundation.h1 h1Var = (androidx.compose.foundation.h1) obj4;
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.selection.c.a(this.b, this.f5634c, null, h1Var, this.f5635d, new androidx.compose.ui.semantics.k(4), this.f5636e), 1.0f);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
                    int iJ = androidx.compose.runtime.t.j(i0Var);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(androidx.compose.foundation.layout.b0.f3543a, i0Var, 6);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart_widgets.di.b.a(this.b, (in.swiggy.android.dls.icon.compose.b) obj4, (String) obj3, this.f5634c, this.f5635d, this.f5636e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3457));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h4(androidx.compose.ui.q qVar, boolean z, z2 z2Var, boolean z2, Function0 function0, androidx.compose.runtime.internal.f fVar) {
        this.b = qVar;
        this.f5634c = z;
        this.f5637f = z2Var;
        this.f5635d = z2;
        this.f5636e = function0;
        this.f5638g = fVar;
    }
}

package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r3 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5913a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5914c;

    public /* synthetic */ r3(androidx.compose.runtime.internal.f fVar, Function2 function2, int i2) {
        this.f5913a = 0;
        this.f5914c = fVar;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5913a;
        int i3 = 2;
        androidx.compose.runtime.internal.f fVar = this.f5914c;
        Function2 function2 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                l.e(fVar, function2, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                int iIntValue = num.intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.x xVar = g0.f5606a;
                    long j2 = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
                    androidx.compose.runtime.j.a(xVar.a(Float.valueOf((!((c0) i0Var.k(d0.f5512a)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j2)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j2)) > 0.5d) ? 0.87f : 1.0f)), androidx.compose.runtime.internal.g.d(1236486620, new r3(function2, fVar, i3), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                int iIntValue2 = num.intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q5.a(((r5) i0Var2.k(s5.b)).f5933j, androidx.compose.runtime.internal.g.d(1789628237, new r3(function2, fVar, 3), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                int iIntValue3 = num.intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                if (!i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    i0Var3.c0();
                } else if (function2 == null) {
                    i0Var3.j0(1845819398);
                    l.j(fVar, i0Var3, 0);
                    i0Var3.s(false);
                } else {
                    i0Var3.j0(1845823628);
                    l.e(fVar, function2, i0Var3, 0);
                    i0Var3.s(false);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r3(Function2 function2, androidx.compose.runtime.internal.f fVar, int i2) {
        this.f5913a = i2;
        this.b = function2;
        this.f5914c = fVar;
    }
}

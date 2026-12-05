package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5474a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ c(int i2, Function2 function2) {
        this.f5474a = 5;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5474a;
        int i3 = 2;
        Function2 function2 = this.b;
        byte b = 0;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.x xVar = g0.f5606a;
                    long j2 = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
                    androidx.compose.runtime.j.a(xVar.a(Float.valueOf((!((c0) i0Var.k(d0.f5512a)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j2)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j2)) > 0.5d) ? 0.87f : 1.0f)), androidx.compose.runtime.internal.g.d(-1654653485, new c(function2, 3, b), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    androidx.compose.runtime.x xVar2 = g0.f5606a;
                    long j3 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    androidx.compose.runtime.j.a(xVar2.a(Float.valueOf((!((c0) i0Var2.k(d0.f5512a)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j3)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j3)) > 0.5d) ? 0.6f : 0.74f)), androidx.compose.runtime.internal.g.d(-2126650894, new c(function2, i3, b), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    q5.a(((r5) i0Var3.k(s5.b)).f5933j, function2, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    q5.a(((r5) i0Var4.k(s5.b)).f5930g, function2, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            case 4:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    q5.a(androidx.compose.ui.text.b1.b(((r5) i0Var5.k(s5.b)).f5934k, 0L, 0L, null, null, 0L, 3, 0L, null, null, 16744447), function2, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                j4.d(function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    function2.invoke(i0Var6, 0);
                } else {
                    i0Var6.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(Function2 function2, int i2, byte b) {
        this.f5474a = i2;
        this.b = function2;
    }
}

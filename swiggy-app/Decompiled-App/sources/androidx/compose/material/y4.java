package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6095a = 0;
    public final /* synthetic */ Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f6096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6097d;

    public /* synthetic */ y4(long j2, Float f2, Function2 function2) {
        this.f6097d = j2;
        this.b = f2;
        this.f6096c = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6095a;
        long j2 = this.f6097d;
        Function2 function2 = this.f6096c;
        Float f2 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.j.a(i0.f5646a.a(new androidx.compose.ui.graphics.a0(j2)), androidx.compose.runtime.internal.g.d(-1624601445, new y4(f2, function2, j2), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (!i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var2.c0();
                } else if (f2 != null) {
                    i0Var2.j0(1484860324);
                    androidx.compose.runtime.j.a(g0.f5606a.a(f2), function2, i0Var2, 8);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(1485059902);
                    androidx.compose.runtime.j.a(g0.f5606a.a(Float.valueOf(androidx.compose.ui.graphics.a0.e(j2))), function2, i0Var2, 8);
                    i0Var2.s(false);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ y4(Float f2, Function2 function2, long j2) {
        this.b = f2;
        this.f6096c = function2;
        this.f6097d = j2;
    }
}

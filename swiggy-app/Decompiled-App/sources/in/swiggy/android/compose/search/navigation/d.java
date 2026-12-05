package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.screen.host.g2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36353a;
    public final /* synthetic */ g2 b;

    public /* synthetic */ d(g2 g2Var, int i2) {
        this.f36353a = i2;
        this.b = g2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36353a;
        g2 g2Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h.a(androidx.compose.runtime.internal.g.d(-1200066593, new c(g2Var, 0), i0Var), i0Var, 6);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    h.a(androidx.compose.runtime.internal.g.d(-1200066593, new c(g2Var, 1), i0Var2), i0Var2, 6);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    h.a(androidx.compose.runtime.internal.g.d(-1200066593, new c(g2Var, 2), i0Var3), i0Var3, 6);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}

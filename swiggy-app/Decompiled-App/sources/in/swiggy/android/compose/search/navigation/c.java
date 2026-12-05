package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.compose.search.core.p0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36340a;
    public final /* synthetic */ g2 b;

    public /* synthetic */ c(g2 g2Var, int i2) {
        this.f36340a = i2;
        this.b = g2Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f36340a;
        g2 g2Var = this.b;
        switch (i2) {
            case 0:
                p0 p0Var = (p0) obj;
                int iIntValue = ((Number) obj3).intValue();
                p0Var.getClass();
                e eVar = (e) g2Var.f34949a;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(-2042762995);
                eVar.a(p0Var, i0Var, (((iIntValue << 3) & 112) >> 3) & 14);
                i0Var.s(false);
                break;
            case 1:
                p0 p0Var2 = (p0) obj;
                int iIntValue2 = ((Number) obj3).intValue();
                p0Var2.getClass();
                d0 d0Var = (d0) g2Var.f34949a;
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var2.j0(975089419);
                d0Var.a(p0Var2, i0Var2, (((iIntValue2 << 3) & 112) >> 3) & 14);
                i0Var2.s(false);
                break;
            default:
                p0 p0Var3 = (p0) obj;
                int iIntValue3 = ((Number) obj3).intValue();
                p0Var3.getClass();
                j0 j0Var = (j0) g2Var.f34949a;
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var3.j0(-243121681);
                j0Var.a(p0Var3, i0Var3, (((iIntValue3 << 3) & 112) >> 3) & 14);
                i0Var3.s(false);
                break;
        }
        return Unit.f87273a;
    }
}

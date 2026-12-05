package in.swiggy.address.ui.editaddressV2;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.platform.i1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28894a = 2;
    public final /* synthetic */ m0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f28895c;

    public /* synthetic */ g(float f2, m0 m0Var) {
        this.f28895c = f2;
        this.b = m0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28894a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        m0 m0Var = this.b;
        float f2 = this.f28895c;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                n.g(m0Var, f2, mVar, androidx.compose.runtime.j.t(49));
                break;
            case 1:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    n1.a(i0Var, p.c(n2.g(n2.e(nVar, 1.0f), ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).o0(f2)), m0Var, null, 6));
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    n1.a(i0Var2, p.c(n2.g(nVar, f2), m0Var, null, 6));
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(m0 m0Var, float f2) {
        this.b = m0Var;
        this.f28895c = f2;
    }

    public /* synthetic */ g(m0 m0Var, float f2, int i2) {
        this.b = m0Var;
        this.f28895c = f2;
    }
}

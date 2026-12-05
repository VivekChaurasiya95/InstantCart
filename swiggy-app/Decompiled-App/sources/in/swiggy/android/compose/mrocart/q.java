package in.swiggy.android.compose.mrocart;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33804a;
    public final /* synthetic */ x b;

    public /* synthetic */ q(x xVar, int i2) {
        this.f33804a = i2;
        this.b = xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33804a;
        x xVar = this.b;
        switch (i2) {
            case 0:
                xVar.c();
                break;
            case 1:
                boolean z = xVar.q;
                xVar.q = false;
                xVar.n = false;
                xVar.p = false;
                if (z) {
                    xVar.m(xVar.y, false);
                } else {
                    q0 q0Var = xVar.f33827l;
                    q0Var.l(null, t.a((t) q0Var.getValue(), false, null, null, false, false, null, false, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE));
                }
                break;
            case 2:
                x.p(xVar, "click-expand-cart-crouton", xVar.e());
                xVar.o = false;
                xVar.n = true;
                q0 q0Var2 = xVar.f33827l;
                q0Var2.l(null, t.a((t) q0Var2.getValue(), false, null, null, true, false, null, false, 119));
                break;
            default:
                x.p(xVar, "click-delete-all-carts", x.d(p0.c()));
                xVar.v.a(Integer.valueOf(xVar.y.size()));
                break;
        }
        return Unit.f87273a;
    }
}

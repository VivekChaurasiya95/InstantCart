package in.swiggy.android.activities;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29857a = 1;
    public final /* synthetic */ RequestAddressActivity b;

    public /* synthetic */ m0(RequestAddressActivity requestAddressActivity) {
        this.b = requestAddressActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29857a;
        RequestAddressActivity requestAddressActivity = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                int i3 = RequestAddressActivity.s;
                requestAddressActivity.D0(mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                int iIntValue = num.intValue();
                int i4 = RequestAddressActivity.s;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dish.dishviewmodels.h0.i((List) androidx.compose.runtime.t.d(requestAddressActivity.C0().f28381j, i0Var, 0).getValue(), (String) androidx.compose.runtime.t.d(requestAddressActivity.C0().f28383l, i0Var, 0).getValue(), ((Boolean) androidx.compose.runtime.t.d(requestAddressActivity.C0().n, i0Var, 0).getValue()).booleanValue(), (in.swiggy.address.requestAddress.actionHandler.b) requestAddressActivity.q.getF87262a(), ((Boolean) androidx.compose.runtime.t.d(requestAddressActivity.C0().p, i0Var, 0).getValue()).booleanValue(), i0Var, 4096);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m0(RequestAddressActivity requestAddressActivity, int i2) {
        this.b = requestAddressActivity;
    }
}

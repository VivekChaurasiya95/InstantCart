package in.swiggy.android.composer.dls.superbutton;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37791a = 1;
    public final /* synthetic */ a b;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37791a;
        a aVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.e(aVar, mVar, j.t(1));
                break;
            default:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.j0(-993381035);
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.e(aVar, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(a aVar, int i2) {
        this.b = aVar;
    }
}

package in.swiggy.address.v5.ui.errorDialog;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.address.v5.ui.errorDialog.data.i;
import in.swiggy.address.v5.ui.errorDialog.data.k;
import in.swiggy.android.utils.toolargetool.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29028a = 0;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f29029c;

    public /* synthetic */ a(k kVar, Function1 function1) {
        this.b = kVar;
        this.f29029c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29028a;
        Function1 function1 = this.f29029c;
        k kVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    d.c((i) kVar, function1, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                d.b(kVar, function1, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(k kVar, Function1 function1, int i2) {
        this.b = kVar;
        this.f29029c = function1;
    }
}

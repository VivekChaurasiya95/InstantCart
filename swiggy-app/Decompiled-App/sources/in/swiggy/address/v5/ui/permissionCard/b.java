package in.swiggy.address.v5.ui.permissionCard;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29203a = 1;
    public final /* synthetic */ in.swiggy.address.ui.addAddress.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f29204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f29205d;

    public /* synthetic */ b(in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1) {
        this.b = bVar;
        this.f29204c = function0;
        this.f29205d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29203a;
        Function0 function0 = this.f29205d;
        Function0 function1 = this.f29204c;
        in.swiggy.address.ui.addAddress.b bVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                in.swiggy.android.widget.clustercard.di.a.g(j.t(1), mVar, bVar, function1, function0);
                break;
            case 1:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.grid.meals.view.di.a.d(0, i0Var, bVar, function1, function0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.d(j.t(1), mVar, bVar, function1, function0);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, int i2) {
        this.b = bVar;
        this.f29204c = function0;
        this.f29205d = function1;
    }

    public /* synthetic */ b(Function0 function0, Function0 function1, in.swiggy.address.ui.addAddress.b bVar, int i2) {
        this.f29204c = function0;
        this.f29205d = function1;
        this.b = bVar;
    }
}

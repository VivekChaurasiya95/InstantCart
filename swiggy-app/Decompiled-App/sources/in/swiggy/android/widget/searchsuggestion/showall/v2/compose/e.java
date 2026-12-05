package in.swiggy.android.widget.searchsuggestion.showall.v2.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78295a = 0;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78296c;

    public /* synthetic */ e(c cVar, Function0 function0) {
        this.b = cVar;
        this.f78296c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78295a;
        Function0 function0 = this.f78296c;
        c cVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.list.expandable.cta.di.a.g(cVar, function0, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.g(cVar, function0, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(c cVar, Function0 function0, int i2) {
        this.b = cVar;
        this.f78296c = function0;
    }
}

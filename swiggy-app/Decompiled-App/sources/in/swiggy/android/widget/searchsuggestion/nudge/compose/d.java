package in.swiggy.android.widget.searchsuggestion.nudge.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78274a = 0;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78275c;

    public /* synthetic */ d(b bVar, Function0 function0) {
        this.b = bVar;
        this.f78275c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78274a;
        Function0 function0 = this.f78275c;
        b bVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    g.d(bVar, function0, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                g.d(bVar, function0, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(b bVar, Function0 function0, int i2) {
        this.b = bVar;
        this.f78275c = function0;
    }
}

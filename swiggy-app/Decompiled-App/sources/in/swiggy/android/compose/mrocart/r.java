package in.swiggy.android.compose.mrocart;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.ui.text.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33805a;
    public final /* synthetic */ g1 b;

    public /* synthetic */ r(g1 g1Var, int i2) {
        this.f33805a = i2;
        this.b = g1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f33805a;
        g1 g1Var = this.b;
        switch (i2) {
            case 0:
                ((s2) g1Var).j(((Integer) obj).intValue());
                break;
            case 1:
                ((s2) g1Var).j((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32));
                break;
            case 2:
                x0 x0Var = (x0) obj;
                x0Var.getClass();
                int iD = kotlin.ranges.r.d(x0Var.b.f8697f, 1, 2);
                s2 s2Var = (s2) g1Var;
                if (s2Var.i() != iD) {
                    s2Var.j(iD);
                }
                break;
            case 3:
                ((s2) g1Var).j((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L));
                break;
            case 4:
                ((s2) g1Var).j((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L));
                break;
            case 5:
                ((s2) g1Var).j(((Integer) obj).intValue());
                break;
            case 6:
                ((s2) g1Var).j(((Integer) obj).intValue());
                break;
            default:
                ((s2) g1Var).j((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L));
                break;
        }
        return Unit.f87273a;
    }
}

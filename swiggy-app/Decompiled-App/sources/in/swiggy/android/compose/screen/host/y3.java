package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y3 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35928a;
    public final /* synthetic */ androidx.compose.runtime.g1 b;

    public /* synthetic */ y3(androidx.compose.runtime.g1 g1Var, int i2) {
        this.f35928a = i2;
        this.b = g1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f35928a) {
            case 0:
                ((androidx.compose.runtime.s2) this.b).j(((Integer) obj).intValue());
                break;
            case 1:
                ((androidx.compose.runtime.s2) this.b).j((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L));
                break;
            case 2:
                ((androidx.compose.runtime.s2) this.b).j(((Integer) obj).intValue());
                break;
            case 3:
                ((androidx.compose.runtime.s2) this.b).j(((Integer) obj).intValue());
                break;
            default:
                ((androidx.compose.runtime.s2) this.b).j(((Integer) obj).intValue());
                break;
        }
        return Unit.f87273a;
    }
}

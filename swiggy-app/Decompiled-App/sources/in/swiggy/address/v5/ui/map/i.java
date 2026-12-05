package in.swiggy.address.v5.ui.map;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29170a;
    public final /* synthetic */ androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f29171c;

    public /* synthetic */ i(androidx.compose.ui.unit.d dVar, h1 h1Var, int i2) {
        this.f29170a = i2;
        this.b = dVar;
        this.f29171c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29170a;
        h1 h1Var = this.f29171c;
        androidx.compose.ui.unit.d dVar = this.b;
        androidx.compose.ui.unit.m mVar = (androidx.compose.ui.unit.m) obj;
        switch (i2) {
            case 0:
                h1Var.setValue(new androidx.compose.ui.unit.g(dVar.n0((int) (mVar.f8737a & 4294967295L))));
                break;
            case 1:
                h1Var.setValue(new androidx.compose.ui.unit.g(dVar.n0((int) (mVar.f8737a >> 32))));
                break;
            default:
                h1Var.setValue(new androidx.compose.ui.unit.g(dVar.n0((int) (mVar.f8737a & 4294967295L))));
                break;
        }
        return Unit.f87273a;
    }
}

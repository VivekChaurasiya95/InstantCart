package in.swiggy.android.food.fragment;

import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.food.pageviewmodels.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragment$initComposeHeaderView$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar = (y) this.receiver;
        yVar.G4();
        boolean z = n.f42264a;
        n.f42266d = false;
        if (yVar.f4 || yVar.s.f64514f || !yVar.z4) {
            yVar.g6 = true;
        } else {
            yVar.W6();
        }
        return Unit.f87273a;
    }
}

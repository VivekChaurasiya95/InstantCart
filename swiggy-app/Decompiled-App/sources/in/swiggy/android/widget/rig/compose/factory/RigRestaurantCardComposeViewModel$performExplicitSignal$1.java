package in.swiggy.android.widget.rig.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigRestaurantCardComposeViewModel$performExplicitSignal$1 extends FunctionReferenceImpl implements Function1<RigRestaurantCardExplicitSignalResult, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RigRestaurantCardExplicitSignalResult rigRestaurantCardExplicitSignalResult = (RigRestaurantCardExplicitSignalResult) obj;
        rigRestaurantCardExplicitSignalResult.getClass();
        ((b0) this.receiver).p(rigRestaurantCardExplicitSignalResult);
        return Unit.f87273a;
    }
}

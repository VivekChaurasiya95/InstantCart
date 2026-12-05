package in.swiggy.android.discovery.gifting;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftingWrapperUseCase$trackCroutonViewModel$2$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.overlays.trackCrouton.dataSource.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
        aVar.getClass();
        f fVar = (f) this.receiver;
        fVar.getClass();
        fVar.f41976e.d(fVar.f41976e.v(9999, "gifting", "click-tracking-hud", aVar.f61458a, p0.i(new Pair("bl", "GIFTING"), new Pair("subtext", aVar.f61459c), new Pair("shipmentID", aVar.f61458a))));
        fVar.o.setValue(aVar);
        return Unit.f87273a;
    }
}

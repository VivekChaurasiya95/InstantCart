package in.swiggy.android.discovery.usecases;

import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryListingUseCase$populateViewModels$3$6 extends FunctionReferenceImpl implements Function2<Tab, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Tab tab = (Tab) obj;
        ((Number) obj2).intValue();
        tab.getClass();
        o0.V3((o0) this.receiver, tab);
        return Unit.f87273a;
    }
}

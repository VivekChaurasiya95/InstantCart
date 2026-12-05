package in.swiggy.android.widget.instamart.grid.viewModel.section;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$6 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        in.swiggy.android.widget.instamart.item.autoplay.b bVar = (in.swiggy.android.widget.instamart.item.autoplay.b) this.receiver;
        if ((bVar.f73744g.remove(Integer.valueOf(iIntValue)) || iIntValue == bVar.f73742e) && !bVar.f73745h && iIntValue == bVar.f73742e) {
            bVar.i();
            bVar.p();
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.instamart.grid.viewModel.section;

import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        in.swiggy.android.widget.instamart.item.autoplay.b bVar = (in.swiggy.android.widget.instamart.item.autoplay.b) this.receiver;
        if ((bVar.f73742e >= 0 || bVar.f73741d != null || bVar.f73748k) && ((z = bVar.u) || bVar.v)) {
            bVar.v = false;
            if (z) {
                bVar.u = false;
                bVar.w.removeCallbacks(bVar.z);
            }
        }
        LinkedHashSet linkedHashSet = bVar.f73744g;
        if (!linkedHashSet.contains(Integer.valueOf(iIntValue))) {
            linkedHashSet.add(Integer.valueOf(iIntValue));
            bVar.l(iIntValue);
        }
        return Unit.f87273a;
    }
}

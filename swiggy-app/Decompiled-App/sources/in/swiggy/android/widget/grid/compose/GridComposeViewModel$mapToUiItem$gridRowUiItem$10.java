package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridComposeViewModel$mapToUiItem$gridRowUiItem$10 extends FunctionReferenceImpl implements Function0<Unit> {
    public GridComposeViewModel$mapToUiItem$gridRowUiItem$10(w wVar) {
        super(0, wVar, w.class, "onHorizontalScroll", "onHorizontalScroll()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w wVar = (w) this.receiver;
        if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue() && (wVar.b.getData().getWidgetItem() instanceof GridSimilarRestaurantSection)) {
            wVar.f71771h.a();
        }
        return Unit.f87273a;
    }
}

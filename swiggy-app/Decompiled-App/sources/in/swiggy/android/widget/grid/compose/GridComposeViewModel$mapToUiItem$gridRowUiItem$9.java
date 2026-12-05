package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridComposeViewModel$mapToUiItem$gridRowUiItem$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public GridComposeViewModel$mapToUiItem$gridRowUiItem$9(w wVar) {
        super(0, wVar, w.class, "onGridRendered", "onGridRendered()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w wVar = (w) this.receiver;
        GridWidgetItem widgetItem = wVar.b.getData().getWidgetItem();
        GridSimilarRestaurantSection gridSimilarRestaurantSection = widgetItem instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem : null;
        if (gridSimilarRestaurantSection != null && !wVar.f71774k) {
            wVar.f71774k = true;
            in.swiggy.android.perfmetrics.l lVar = wVar.f71772i;
            Pair pair = new Pair("rendered_widget_type", "WIDGET_TYPE_SIMILAR_RESTAURANTS");
            Pair pair2 = new Pair("number_of_similar_cards", String.valueOf(gridSimilarRestaurantSection.getInfo().size()));
            WidgetType expectedWidgetType = gridSimilarRestaurantSection.getExpectedWidgetType();
            if (expectedWidgetType == null) {
                expectedWidgetType = gridSimilarRestaurantSection.getWidgetType();
            }
            lVar.a("collection", kotlin.collections.p0.i(pair, pair2, new Pair("expected_widget_type", expectedWidgetType.name())));
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.tejas.feature.home.transformers.discovery.configs.dineoutLoyalty;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.e;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c gridTransformer;

    @NotNull
    private final c lottieTransformer;

    public a(p pVar, e eVar) {
        this.gridTransformer = pVar;
        this.lottieTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridWidget gridWidget;
        AnyMessage info_with_style;
        LotteInfoLayoutCard lotteInfoLayoutCard;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        List<Card> config_info = homeConfigData.getPageConfig().getConfig_info();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = config_info.iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (gridWidget = (GridWidget) card.unpackOrNull(GridWidget.ADAPTER)) != null) {
                GridEntity gridEntity = (GridEntity) this.gridTransformer.transform(gridWidget);
                GridElements grid_elements = gridWidget.getGrid_elements();
                if (grid_elements != null && (info_with_style = grid_elements.getInfo_with_style()) != null && (lotteInfoLayoutCard = (LotteInfoLayoutCard) info_with_style.unpackOrNull(LotteInfoLayoutCard.ADAPTER)) != null) {
                    arrayList.add(new in.swiggy.android.tejas.feature.home.model.pageconfig.a(gridEntity, (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) this.lottieTransformer.transform(lotteInfoLayoutCard)));
                }
            }
        }
        return arrayList;
    }
}

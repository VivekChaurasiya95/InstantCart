package in.swiggy.android.tejas.feature.menu.crossSell.transformer;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.CrossSellConstraints;
import com.swiggy.presentation.food.v2.CrossSellPerItem;
import com.swiggy.presentation.food.v2.CrossSellTable;
import com.swiggy.presentation.food.v2.MenuCrossSell;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.utils.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final b menuCrossSellPerItemTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public a(b bVar, g gVar) {
        this.menuCrossSellPerItemTransformer = bVar;
        this.textInfoV2Transformer = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CrossSellPerItem crossSellPerItem;
        WidgetType widgetTypeA;
        CrossSellConstraints cross_sell_constraints;
        CrossSellConstraints cross_sell_constraints2;
        MenuCrossSell menuCrossSell = (MenuCrossSell) obj;
        menuCrossSell.getClass();
        b bVar = this.menuCrossSellPerItemTransformer;
        CrossSellTable cross_sell = menuCrossSell.getCross_sell();
        if (cross_sell == null || (crossSellPerItem = cross_sell.getCross_sell_per_item()) == null) {
            crossSellPerItem = new CrossSellPerItem(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.menu.crossSell.model.b bVarTransform = bVar.transform(crossSellPerItem);
        if (bVarTransform == null) {
            return null;
        }
        g gVar = this.textInfoV2Transformer;
        TextInfo description_v2 = menuCrossSell.getDescription_v2();
        if (description_v2 == null) {
            description_v2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(description_v2);
        g gVar2 = this.textInfoV2Transformer;
        TextInfo title_v2 = menuCrossSell.getTitle_v2();
        if (title_v2 == null) {
            title_v2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(title_v2);
        CrossSellTable cross_sell2 = menuCrossSell.getCross_sell();
        int max_items = 0;
        int min_items = (cross_sell2 == null || (cross_sell_constraints2 = cross_sell2.getCross_sell_constraints()) == null) ? 0 : cross_sell_constraints2.getMin_items();
        CrossSellTable cross_sell3 = menuCrossSell.getCross_sell();
        if (cross_sell3 != null && (cross_sell_constraints = cross_sell3.getCross_sell_constraints()) != null) {
            max_items = cross_sell_constraints.getMax_items();
        }
        in.swiggy.android.tejas.feature.menu.crossSell.model.c cVar = new in.swiggy.android.tejas.feature.menu.crossSell.model.c(bVarTransform, min_items, max_items, menuCrossSell.getTitle(), textInfoV2Transform2, textInfoV2Transform, menuCrossSell.getImage_url(), Integer.valueOf(menuCrossSell.getFrequency_capping()));
        com.swiggy.presentation.food.v2.WidgetType widget_type = menuCrossSell.getWidget_type();
        if (widget_type != null) {
            j jVar = j.INSTANCE;
            WidgetType widgetType = WidgetType.INVALID;
            jVar.getClass();
            widgetTypeA = j.a(widget_type, widgetType);
            if (widgetTypeA == null) {
                widgetTypeA = WidgetType.INVALID;
            }
        } else {
            widgetTypeA = WidgetType.INVALID;
        }
        return new in.swiggy.android.tejas.feature.menu.crossSell.model.a(cVar, widgetTypeA, 2);
    }
}

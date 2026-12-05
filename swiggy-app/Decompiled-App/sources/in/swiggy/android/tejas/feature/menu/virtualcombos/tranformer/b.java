package in.swiggy.android.tejas.feature.menu.virtualcombos.tranformer;

import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.presentation.food.v2.CategoryGridStyle;
import com.swiggy.presentation.food.v2.ComboCollection;
import com.swiggy.presentation.food.v2.ComboEntity;
import com.swiggy.presentation.food.v2.Style;
import com.swiggy.presentation.food.v2.WidgetType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.s;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import in.swiggy.android.tejas.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final x gridLayoutTransformer;

    @NotNull
    private final s headerStyleTransformer;

    @NotNull
    private final c menuComboEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a styleTransformer;

    public b(a aVar, s sVar, x xVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar2) {
        xVar.getClass();
        this.menuComboEntityTransformer = aVar;
        this.headerStyleTransformer = sVar;
        this.gridLayoutTransformer = xVar;
        this.styleTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SeparatorStyle separatorStyle;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        Layout layout;
        Style style;
        CategoryStyle categoryStyle;
        ComboCollection comboCollection = (ComboCollection) obj;
        comboCollection.getClass();
        if (comboCollection.equals(new ComboCollection(null, null, null, false, null, null, null, null, null, null, 1023, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        s sVar = this.headerStyleTransformer;
        Header.HeaderStyle header_style = comboCollection.getHeader_style();
        if (header_style == null) {
            header_style = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
        }
        HeaderStyling headerStylingTransform = sVar.transform(header_style);
        Layout.SeparatorConfig.SeparatorStyle divider_style = comboCollection.getDivider_style();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if ((divider_style != null ? divider_style.getHeight() : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            separatorStyle = null;
        } else {
            Layout.SeparatorConfig.SeparatorStyle divider_style2 = comboCollection.getDivider_style();
            String color = divider_style2 != null ? divider_style2.getColor() : null;
            if (color == null) {
                color = "";
            }
            String str = color;
            Layout.SeparatorConfig.SeparatorStyle divider_style3 = comboCollection.getDivider_style();
            float height = divider_style3 != null ? divider_style3.getHeight() : 0.0f;
            Layout.SeparatorConfig.SeparatorStyle divider_style4 = comboCollection.getDivider_style();
            float left = (divider_style4 == null || (padding4 = divider_style4.getPadding()) == null) ? 0.0f : padding4.getLeft();
            Layout.SeparatorConfig.SeparatorStyle divider_style5 = comboCollection.getDivider_style();
            float right = (divider_style5 == null || (padding3 = divider_style5.getPadding()) == null) ? 0.0f : padding3.getRight();
            Layout.SeparatorConfig.SeparatorStyle divider_style6 = comboCollection.getDivider_style();
            float top = (divider_style6 == null || (padding2 = divider_style6.getPadding()) == null) ? 0.0f : padding2.getTop();
            Layout.SeparatorConfig.SeparatorStyle divider_style7 = comboCollection.getDivider_style();
            if (divider_style7 != null && (padding = divider_style7.getPadding()) != null) {
                bottom = padding.getBottom();
            }
            separatorStyle = new SeparatorStyle(str, height, new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom), null, 8, null);
        }
        Iterator<T> it = comboCollection.getCombo_entity().iterator();
        boolean zIsInStock = true;
        while (it.hasNext()) {
            MenuComboEntity menuComboEntity = (MenuComboEntity) this.menuComboEntityTransformer.transform((ComboEntity) it.next());
            if (menuComboEntity != null) {
                zIsInStock &= menuComboEntity.getData().isInStock();
                menuComboEntity.setSection(comboCollection.getTitle());
                arrayList.add(menuComboEntity);
            }
        }
        String title = comboCollection.getTitle();
        String subtitle = comboCollection.getSubtitle();
        boolean show_outside_panel = comboCollection.getShow_outside_panel();
        x xVar = this.gridLayoutTransformer;
        CategoryGridStyle category_style = comboCollection.getCategory_style();
        if (category_style == null || (layout = category_style.getLayout()) == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayoutTransform = xVar.transform(layout);
        in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar = this.styleTransformer;
        CategoryGridStyle category_style2 = comboCollection.getCategory_style();
        if (category_style2 == null || (style = category_style2.getItem_style()) == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyleTransform = aVar.transform(style);
        j jVar = j.INSTANCE;
        WidgetType widget_type = comboCollection.getWidget_type();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_DISH_FIRST;
        jVar.getClass();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA = j.a(widget_type, widgetType);
        if (gridLayoutTransform.getColumns() <= 0 || favouriteItemStyleTransform == null) {
            categoryStyle = null;
        } else {
            CategoryGridStyle category_style3 = comboCollection.getCategory_style();
            categoryStyle = new CategoryStyle(gridLayoutTransform, widgetTypeA, favouriteItemStyleTransform, category_style3 != null ? category_style3.getSupport_even_items_only() : false);
        }
        return new in.swiggy.android.tejas.feature.menu.virtualcombos.model.a(new in.swiggy.android.tejas.feature.menu.virtualcombos.model.b(title, subtitle, show_outside_panel, headerStylingTransform, categoryStyle, comboCollection.getScroll_identifier()), arrayList, comboCollection.getShow_outside_panel(), arrayList.size(), zIsInStock, 0, separatorStyle, "null", null);
    }
}

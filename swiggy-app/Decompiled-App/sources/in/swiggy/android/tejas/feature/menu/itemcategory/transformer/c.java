package in.swiggy.android.tejas.feature.menu.itemcategory.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.presentation.food.v2.CategoryGridStyle;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.ItemCategory;
import com.swiggy.presentation.food.v2.ItemCategoryCreative;
import com.swiggy.presentation.food.v2.Masthead;
import com.swiggy.presentation.food.v2.OOSTile;
import com.swiggy.presentation.food.v2.Style;
import com.swiggy.presentation.food.v2.SuffixCallout;
import com.swiggy.presentation.food.v2.WidgetType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.s;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import in.swiggy.android.tejas.feature.menu.header.model.CreativeType;
import in.swiggy.android.tejas.feature.menu.header.model.HeaderDescriptionSuffix;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MastheadV2Item;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.TitleFontItem;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;

    @NotNull
    private final a footerTransformer;

    @NotNull
    private final x gridLayoutTransformer;

    @NotNull
    private final GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer;

    @NotNull
    private final s headerStyleTransforer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerSuffixTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.c mastheadV2TTransformer;

    @NotNull
    private final b menuItemCategoryTitleFontTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a styleTransformer;

    public c(j jVar, a aVar, in.swiggy.android.tejas.feature.menu.header.transformer.b bVar, x xVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar2, s sVar, DimensionTransformer dimensionTransformer, in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.c cVar, b bVar2, GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer, ScrollAnchorTransformer scrollAnchorTransformer, AnalyticsTransformer analyticsTransformer, k kVar) {
        xVar.getClass();
        this.dishTransformer = jVar;
        this.footerTransformer = aVar;
        this.headerSuffixTransformer = bVar;
        this.gridLayoutTransformer = xVar;
        this.styleTransformer = aVar2;
        this.headerStyleTransforer = sVar;
        this.dimensionTransformer = dimensionTransformer;
        this.mastheadV2TTransformer = cVar;
        this.menuItemCategoryTitleFontTransformer = bVar2;
        this.gridScrollDotIndicatorTransformer = gridScrollDotIndicatorTransformer;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
        this.analyticsTransformer = analyticsTransformer;
        this.dynamicInfoV2Transformer = kVar;
    }

    public final CategoryStyle a(ItemCategory itemCategory) {
        Layout layout;
        Style style;
        x xVar = this.gridLayoutTransformer;
        CategoryGridStyle category_style = itemCategory.getCategory_style();
        if (category_style == null || (layout = category_style.getLayout()) == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayoutTransform = xVar.transform(layout);
        in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar = this.styleTransformer;
        CategoryGridStyle category_style2 = itemCategory.getCategory_style();
        if (category_style2 == null || (style = category_style2.getItem_style()) == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyleTransform = aVar.transform(style);
        in.swiggy.android.tejas.utils.j jVar = in.swiggy.android.tejas.utils.j.INSTANCE;
        WidgetType widget_type = itemCategory.getWidget_type();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_DISH_FIRST;
        jVar.getClass();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA = in.swiggy.android.tejas.utils.j.a(widget_type, widgetType);
        if (gridLayoutTransform.getColumns() <= 0 || favouriteItemStyleTransform == null) {
            return null;
        }
        CategoryGridStyle category_style3 = itemCategory.getCategory_style();
        return new CategoryStyle(gridLayoutTransform, widgetTypeA, favouriteItemStyleTransform, category_style3 != null ? category_style3.getSupport_even_items_only() : false);
    }

    public final in.swiggy.android.tejas.feature.menu.header.model.b b(ItemCategoryCreative itemCategoryCreative, ArrayList arrayList) {
        CreativeType creativeType;
        if (itemCategoryCreative.getCreative_id().length() == 0) {
            return null;
        }
        String creative_id = itemCategoryCreative.getCreative_id();
        com.swiggy.gandalf.widgets.v2.Style style = itemCategoryCreative.getStyle();
        if (style == null) {
            style = new com.swiggy.gandalf.widgets.v2.Style(null, null, null, null, null, 31, null);
        }
        DimensionTransformer dimensionTransformer = this.dimensionTransformer;
        Dimension width = style.getWidth();
        if (width == null) {
            width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = dimensionTransformer.transform(width);
        DimensionTransformer dimensionTransformer2 = this.dimensionTransformer;
        Dimension height = style.getHeight();
        if (height == null) {
            height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        FavouriteItemStyle favouriteItemStyle = new FavouriteItemStyle(dimensionTransform, dimensionTransformer2.transform(height), LayoutAlignment.valueOf("LAYOUT_ALIGNMENT_LEFT"), false);
        ItemCategoryCreative.CreativeType creative_type = itemCategoryCreative.getCreative_type();
        if (Intrinsics.e(creative_type, ItemCategoryCreative.CreativeType.CREATIVE_TYPE_LOTTIE.INSTANCE)) {
            creativeType = CreativeType.CREATIVE_TYPE_LOTTIE;
        } else {
            creativeType = Intrinsics.e(creative_type, ItemCategoryCreative.CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE) ? CreativeType.CREATIVE_TYPE_IMAGE : CreativeType.UNRECOGNIZED;
        }
        return new in.swiggy.android.tejas.feature.menu.header.model.b(creative_id, favouriteItemStyle, creativeType, arrayList);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SeparatorStyle separatorStyle;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        d dVar;
        ArrayList arrayList;
        List<DynamicInfoV2> dynamic_info_v2;
        List<DynamicInfoV2> dynamic_info_v3;
        Dish dish;
        MenuItemV2Entity menuItemV2Entity;
        ItemCategory itemCategory = (ItemCategory) obj;
        itemCategory.getClass();
        ArrayList arrayList2 = null;
        if (itemCategory.equals(new ItemCategory(null, null, null, false, null, null, 0, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 536870911, null))) {
            return null;
        }
        in.swiggy.android.tejas.utils.j jVar = in.swiggy.android.tejas.utils.j.INSTANCE;
        WidgetType widget_type = itemCategory.getWidget_type();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_DISH_FIRST;
        jVar.getClass();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA = in.swiggy.android.tejas.utils.j.a(widget_type, widgetType);
        CategoryStyle categoryStyleA = a(itemCategory);
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = itemCategory.getItem_cards().iterator();
        boolean z = false;
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (dish = (Dish) card.unpackOrNull(Dish.ADAPTER)) != null && (menuItemV2Entity = (MenuItemV2Entity) this.dishTransformer.transform(dish)) != null) {
                menuItemV2Entity.setShowInTabLayout(!itemCategory.getShow_outside_panel());
                menuItemV2Entity.setContainerStyleV2(categoryStyleA);
                menuItemV2Entity.setWidgetType(widgetTypeA);
                arrayList3.add(menuItemV2Entity);
                if (menuItemV2Entity.getData().getMenuItem().mIsInStock) {
                    z = true;
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.headerSuffixTransformer;
        SuffixCallout subtitle_suffix = itemCategory.getSubtitle_suffix();
        if (subtitle_suffix == null) {
            subtitle_suffix = new SuffixCallout(null, null, null, 7, null);
        }
        HeaderDescriptionSuffix headerDescriptionSuffix = (HeaderDescriptionSuffix) cVar.transform(subtitle_suffix);
        s sVar = this.headerStyleTransforer;
        Header.HeaderStyle header_style = itemCategory.getHeader_style();
        if (header_style == null) {
            header_style = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
        }
        HeaderStyling headerStylingTransform = sVar.transform(header_style);
        Layout.SeparatorConfig.SeparatorStyle divider_style = itemCategory.getDivider_style();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if ((divider_style != null ? divider_style.getHeight() : 0.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            separatorStyle = null;
        } else {
            Layout.SeparatorConfig.SeparatorStyle divider_style2 = itemCategory.getDivider_style();
            String color = divider_style2 != null ? divider_style2.getColor() : null;
            if (color == null) {
                color = "";
            }
            String str = color;
            Layout.SeparatorConfig.SeparatorStyle divider_style3 = itemCategory.getDivider_style();
            float height = divider_style3 != null ? divider_style3.getHeight() : 0.0f;
            Layout.SeparatorConfig.SeparatorStyle divider_style4 = itemCategory.getDivider_style();
            float left = (divider_style4 == null || (padding4 = divider_style4.getPadding()) == null) ? 0.0f : padding4.getLeft();
            Layout.SeparatorConfig.SeparatorStyle divider_style5 = itemCategory.getDivider_style();
            float right = (divider_style5 == null || (padding3 = divider_style5.getPadding()) == null) ? 0.0f : padding3.getRight();
            Layout.SeparatorConfig.SeparatorStyle divider_style6 = itemCategory.getDivider_style();
            float top = (divider_style6 == null || (padding2 = divider_style6.getPadding()) == null) ? 0.0f : padding2.getTop();
            Layout.SeparatorConfig.SeparatorStyle divider_style7 = itemCategory.getDivider_style();
            if (divider_style7 != null && (padding = divider_style7.getPadding()) != null) {
                bottom = padding.getBottom();
            }
            separatorStyle = new SeparatorStyle(str, height, new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom), null, 8, null);
        }
        if (itemCategory.getTitle().length() > 0) {
            ItemCategoryCreative title_creative = itemCategory.getTitle_creative();
            if (title_creative == null || (dynamic_info_v3 = title_creative.getDynamic_info_v2()) == null) {
                arrayList = null;
            } else {
                List<DynamicInfoV2> list = dynamic_info_v3;
                arrayList = new ArrayList(b0.q(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add((in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it2.next()));
                }
            }
            ItemCategoryCreative subtitle_creative = itemCategory.getSubtitle_creative();
            if (subtitle_creative != null && (dynamic_info_v2 = subtitle_creative.getDynamic_info_v2()) != null) {
                List<DynamicInfoV2> list2 = dynamic_info_v2;
                arrayList2 = new ArrayList(b0.q(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add((in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it3.next()));
                }
            }
            ItemCategoryCreative title_creative2 = itemCategory.getTitle_creative();
            if (title_creative2 == null) {
                title_creative2 = new ItemCategoryCreative(null, null, null, null, null, 31, null);
            }
            in.swiggy.android.tejas.feature.menu.header.model.b bVarB = b(title_creative2, arrayList);
            ItemCategoryCreative subtitle_creative2 = itemCategory.getSubtitle_creative();
            if (subtitle_creative2 == null) {
                subtitle_creative2 = new ItemCategoryCreative(null, null, null, null, null, 31, null);
            }
            dVar = new d(new in.swiggy.android.tejas.feature.menu.header.model.c(itemCategory.getTitle(), itemCategory.getSubtitle(), arrayList3.size(), !itemCategory.getShow_outside_panel(), headerDescriptionSuffix, itemCategory.getSubtitle_color(), headerStylingTransform, bVarB, b(subtitle_creative2, arrayList2), itemCategory.getScroll_identifier()), "null");
        } else {
            dVar = null;
        }
        a aVar = this.footerTransformer;
        Footer footer = itemCategory.getFooter();
        if (footer == null) {
            footer = new Footer(null, null, null, null, null, null, 63, null);
        }
        FooterEntity footerEntityTransform = aVar.transform(footer);
        in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.c cVar2 = this.mastheadV2TTransformer;
        Masthead masthead = itemCategory.getMasthead();
        if (masthead == null) {
            masthead = new Masthead(null, null, null, 7, null);
        }
        MastheadV2Item mastheadV2ItemTransform = cVar2.transform(masthead);
        b bVar = this.menuItemCategoryTitleFontTransformer;
        ItemCategory.TitleFont title_font = itemCategory.getTitle_font();
        if (title_font == null) {
            title_font = new ItemCategory.TitleFont(null, null, null, 7, null);
        }
        TitleFontItem titleFontItemTransform = bVar.transform(title_font);
        GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer = this.gridScrollDotIndicatorTransformer;
        DotScrollBar dot_scroll_bar = itemCategory.getDot_scroll_bar();
        if (dot_scroll_bar == null) {
            dot_scroll_bar = new DotScrollBar(null, null, 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, null, false, null, 16383, null);
        }
        GridScrollDotIndicator gridScrollDotIndicatorTransform = gridScrollDotIndicatorTransformer.transform(dot_scroll_bar);
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = itemCategory.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = itemCategory.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar2 = new in.swiggy.android.tejas.feature.menu.itemcategory.models.a(mastheadV2ItemTransform, titleFontItemTransform, itemCategory.getTitle(), gridScrollDotIndicatorTransform, scrollAnchorDataTransform, itemCategory.getDescription(), analyticsTransformer.transform(analytics));
        if (dVar != null && !arrayList3.isEmpty()) {
            in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVar3 = new in.swiggy.android.tejas.feature.menu.itemcategory.models.c(dVar, arrayList3, footerEntityTransform, Integer.valueOf(itemCategory.getVisible_item_count()), z, itemCategory.getShow_outside_panel(), a(itemCategory), aVar2, itemCategory.getType(), widgetTypeA, 16);
            OOSTile oos_tile = itemCategory.getOos_tile();
            e eVar = oos_tile != null ? new e(oos_tile.getIcon_id(), oos_tile.getIs_enabled()) : new e(0);
            AnalyticsTransformer analyticsTransformer2 = this.analyticsTransformer;
            Analytics analytics2 = itemCategory.getAnalytics();
            if (analytics2 == null) {
                analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            arrayList4.add(new in.swiggy.android.tejas.feature.menu.itemcategory.models.d(cVar3, separatorStyle, "null", widgetTypeA, false, eVar, analyticsTransformer2.transform(analytics2)));
        }
        return arrayList4;
    }
}

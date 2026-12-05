package in.swiggy.android.tejas.feature.menu.nestedCategory.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.presentation.food.v2.CategoryGridStyle;
import com.swiggy.presentation.food.v2.CategoryType;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.ItemCategory;
import com.swiggy.presentation.food.v2.Masthead;
import com.swiggy.presentation.food.v2.NestedItemCategory;
import com.swiggy.presentation.food.v2.Style;
import com.swiggy.presentation.food.v2.WidgetType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.s;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MastheadV2Item;
import in.swiggy.android.tejas.feature.menu.itemcategory.transformer.b;
import in.swiggy.android.tejas.feature.menu.nestedCategory.model.e;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final c dishTransformer;

    @NotNull
    private final x gridLayoutTransformer;

    @NotNull
    private final s headerStyleTransforer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.c mastheadV2Transformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a styleTransformer;

    @NotNull
    private final b titleFontTransformer;

    public a(j jVar, s sVar, x xVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar, DimensionTransformer dimensionTransformer, ScrollAnchorTransformer scrollAnchorTransformer, in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.c cVar, b bVar, AnalyticsTransformer analyticsTransformer) {
        xVar.getClass();
        this.dishTransformer = jVar;
        this.headerStyleTransforer = sVar;
        this.gridLayoutTransformer = xVar;
        this.styleTransformer = aVar;
        this.dimensionTransformer = dimensionTransformer;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
        this.mastheadV2Transformer = cVar;
        this.titleFontTransformer = bVar;
        this.analyticsTransformer = analyticsTransformer;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x03db A[PHI: r4
  0x03db: PHI (r4v17 java.lang.String) = (r4v16 java.lang.String), (r4v19 java.lang.String) binds: [B:168:0x03cf, B:170:0x03d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:31:0x010d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0110  */
    /* JADX WARN: Code duplicated, block: B:34:0x0113  */
    /* JADX WARN: Code duplicated, block: B:36:0x0120  */
    /* JADX WARN: Code duplicated, block: B:40:0x0139  */
    /* JADX WARN: Code duplicated, block: B:42:0x0145  */
    /* JADX WARN: Code duplicated, block: B:43:0x014e  */
    /* JADX WARN: Code duplicated, block: B:53:0x017e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0183  */
    /* JADX WARN: Code duplicated, block: B:57:0x0188  */
    /* JADX WARN: Code duplicated, block: B:58:0x018b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0193  */
    /* JADX WARN: Code duplicated, block: B:61:0x0198  */
    /* JADX WARN: Code duplicated, block: B:63:0x019b  */
    /* JADX WARN: Code duplicated, block: B:64:0x019e  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        float bottom;
        SeparatorStyle separatorStyle;
        d dVar;
        Layout layout;
        Style style;
        CategoryStyle categoryStyle;
        String str;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        String scrollAnchorId;
        String str2;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVar;
        Iterator<T> it;
        Layout.SeparatorConfig.SeparatorStyle divider_style;
        float height;
        Layout.SeparatorConfig.SeparatorStyle divider_style2;
        String color;
        String str3;
        Layout.SeparatorConfig.SeparatorStyle divider_style3;
        float height2;
        Layout.SeparatorConfig.SeparatorStyle divider_style4;
        float left;
        Layout.SeparatorConfig.SeparatorStyle divider_style5;
        float right;
        Layout.SeparatorConfig.SeparatorStyle divider_style6;
        float top;
        Layout.SeparatorConfig.SeparatorStyle divider_style7;
        SeparatorStyle separatorStyle2;
        Padding padding5;
        Padding padding6;
        Padding padding7;
        Padding padding8;
        Layout layout2;
        Style style2;
        CategoryStyle categoryStyle2;
        AnyMessage card;
        Dish dish;
        MenuItemV2Entity menuItemV2Entity;
        String category_id;
        String str4;
        NestedItemCategory nestedItemCategory = (NestedItemCategory) obj;
        nestedItemCategory.getClass();
        String str5 = null;
        if (nestedItemCategory.equals(new NestedItemCategory(null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = nestedItemCategory.getCategories().iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (!zHasNext) {
                break;
            }
            ItemCategory itemCategory = (ItemCategory) it2.next();
            s sVar = this.headerStyleTransforer;
            Header.HeaderStyle header_style = itemCategory.getHeader_style();
            if (header_style == null) {
                header_style = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
            }
            HeaderStyling headerStylingTransform = sVar.transform(header_style);
            if (itemCategory.getScroll_identifier().length() > 0) {
                scrollAnchorId = itemCategory.getScroll_identifier();
            } else {
                ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
                ScrollAnchor scroll_anchor = itemCategory.getScroll_anchor();
                if (scroll_anchor == null) {
                    scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
                }
                scrollAnchorId = scrollAnchorTransformer.transform(scroll_anchor).getScrollAnchorId();
                if (scrollAnchorId == null || scrollAnchorId.length() == 0) {
                    scrollAnchorId = itemCategory.getCategory_id();
                    if (scrollAnchorId.length() <= 0) {
                        str2 = str5;
                    }
                }
                if (itemCategory.getTitle().length() > 0) {
                    String title = itemCategory.getTitle();
                    Integer numValueOf = Integer.valueOf(itemCategory.getItem_cards().size());
                    String subtitle = itemCategory.getSubtitle();
                    boolean z = !nestedItemCategory.getShow_outside_panel();
                    category_id = itemCategory.getCategory_id();
                    if (category_id.length() <= 0) {
                        category_id = str5;
                    }
                    if (category_id == null) {
                        str4 = str2;
                    } else {
                        str4 = category_id;
                    }
                    cVar = new in.swiggy.android.tejas.feature.menu.nestedCategory.model.c(new in.swiggy.android.tejas.feature.menu.nestedCategory.model.b(title, numValueOf, subtitle, z, headerStylingTransform, str2, str4));
                } else {
                    cVar = str5;
                }
                ArrayList arrayList3 = new ArrayList();
                it = itemCategory.getItem_cards().iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    card = ((Card) it.next()).getCard();
                    if (card != null) {
                        dish = (Dish) card.unpackOrNull(Dish.ADAPTER);
                    } else {
                        dish = null;
                    }
                    if (dish == null && (menuItemV2Entity = (MenuItemV2Entity) this.dishTransformer.transform(dish)) != null) {
                        menuItemV2Entity.setShowInTabLayout(!nestedItemCategory.getShow_outside_panel());
                        arrayList3.add(menuItemV2Entity);
                        if (menuItemV2Entity.getData().getMenuItem().mIsInStock) {
                            z2 = true;
                        }
                    }
                    i2++;
                }
                divider_style = itemCategory.getDivider_style();
                if (divider_style != null) {
                    height = divider_style.getHeight();
                } else {
                    height = 0.0f;
                }
                if (height == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    separatorStyle2 = null;
                } else {
                    divider_style2 = itemCategory.getDivider_style();
                    if (divider_style2 != null) {
                        color = divider_style2.getColor();
                    } else {
                        color = null;
                    }
                    if (color == null) {
                        str3 = "";
                    } else {
                        str3 = color;
                    }
                    divider_style3 = itemCategory.getDivider_style();
                    if (divider_style3 != null) {
                        height2 = divider_style3.getHeight();
                    } else {
                        height2 = 0.0f;
                    }
                    divider_style4 = itemCategory.getDivider_style();
                    if (divider_style4 != null || (padding8 = divider_style4.getPadding()) == null) {
                        left = 0.0f;
                    } else {
                        left = padding8.getLeft();
                    }
                    divider_style5 = itemCategory.getDivider_style();
                    if (divider_style5 != null || (padding7 = divider_style5.getPadding()) == null) {
                        right = 0.0f;
                    } else {
                        right = padding7.getRight();
                    }
                    divider_style6 = itemCategory.getDivider_style();
                    if (divider_style6 != null || (padding6 = divider_style6.getPadding()) == null) {
                        top = 0.0f;
                    } else {
                        top = padding6.getTop();
                    }
                    divider_style7 = itemCategory.getDivider_style();
                    if (divider_style7 != null && (padding5 = divider_style7.getPadding()) != null) {
                        bottom = padding5.getBottom();
                    }
                    separatorStyle2 = new SeparatorStyle(str3, height2, new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom), null, 8, null);
                }
                if (cVar == 0 && arrayList3.size() > 0) {
                    x xVar = this.gridLayoutTransformer;
                    CategoryGridStyle category_style = itemCategory.getCategory_style();
                    if (category_style == null || (layout2 = category_style.getLayout()) == null) {
                        layout2 = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
                    }
                    GridLayout gridLayoutTransform = xVar.transform(layout2);
                    in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar = this.styleTransformer;
                    CategoryGridStyle category_style2 = itemCategory.getCategory_style();
                    if (category_style2 == null || (style2 = category_style2.getItem_style()) == null) {
                        style2 = new Style(null, null, null, false, null, null, null, null, 255, null);
                    }
                    FavouriteItemStyle favouriteItemStyleTransform = aVar.transform(style2);
                    in.swiggy.android.tejas.utils.j jVar = in.swiggy.android.tejas.utils.j.INSTANCE;
                    WidgetType widget_type = itemCategory.getWidget_type();
                    in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_DISH_FIRST;
                    jVar.getClass();
                    in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA = in.swiggy.android.tejas.utils.j.a(widget_type, widgetType);
                    if (gridLayoutTransform.getColumns() <= 0 || favouriteItemStyleTransform == null) {
                        categoryStyle2 = null;
                    } else {
                        CategoryGridStyle category_style3 = itemCategory.getCategory_style();
                        categoryStyle2 = new CategoryStyle(gridLayoutTransform, widgetTypeA, favouriteItemStyleTransform, category_style3 != null ? category_style3.getSupport_even_items_only() : false);
                    }
                    arrayList2.add(new e(new in.swiggy.android.tejas.feature.menu.nestedCategory.model.d(cVar, arrayList3, z2, categoryStyle2, itemCategory.getVisible_item_count(), itemCategory.getCollapse()), separatorStyle2, "null"));
                }
                str5 = null;
            }
            str2 = scrollAnchorId;
            if (itemCategory.getTitle().length() > 0) {
                String title2 = itemCategory.getTitle();
                Integer numValueOf2 = Integer.valueOf(itemCategory.getItem_cards().size());
                String subtitle2 = itemCategory.getSubtitle();
                boolean z3 = !nestedItemCategory.getShow_outside_panel();
                category_id = itemCategory.getCategory_id();
                if (category_id.length() <= 0) {
                    category_id = str5;
                }
                if (category_id == null) {
                    str4 = str2;
                } else {
                    str4 = category_id;
                }
                cVar = new in.swiggy.android.tejas.feature.menu.nestedCategory.model.c(new in.swiggy.android.tejas.feature.menu.nestedCategory.model.b(title2, numValueOf2, subtitle2, z3, headerStylingTransform, str2, str4));
            } else {
                cVar = str5;
            }
            ArrayList arrayList4 = new ArrayList();
            it = itemCategory.getItem_cards().iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                card = ((Card) it.next()).getCard();
                if (card != null) {
                    dish = (Dish) card.unpackOrNull(Dish.ADAPTER);
                } else {
                    dish = null;
                }
                if (dish == null) {
                }
                i2++;
            }
            divider_style = itemCategory.getDivider_style();
            if (divider_style != null) {
                height = divider_style.getHeight();
            } else {
                height = 0.0f;
            }
            if (height == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                separatorStyle2 = null;
            } else {
                divider_style2 = itemCategory.getDivider_style();
                if (divider_style2 != null) {
                    color = divider_style2.getColor();
                } else {
                    color = null;
                }
                if (color == null) {
                    str3 = "";
                } else {
                    str3 = color;
                }
                divider_style3 = itemCategory.getDivider_style();
                if (divider_style3 != null) {
                    height2 = divider_style3.getHeight();
                } else {
                    height2 = 0.0f;
                }
                divider_style4 = itemCategory.getDivider_style();
                if (divider_style4 != null) {
                    left = 0.0f;
                } else {
                    left = 0.0f;
                }
                divider_style5 = itemCategory.getDivider_style();
                if (divider_style5 != null) {
                    right = 0.0f;
                } else {
                    right = 0.0f;
                }
                divider_style6 = itemCategory.getDivider_style();
                if (divider_style6 != null) {
                    top = 0.0f;
                } else {
                    top = 0.0f;
                }
                divider_style7 = itemCategory.getDivider_style();
                if (divider_style7 != null) {
                    bottom = padding5.getBottom();
                }
                separatorStyle2 = new SeparatorStyle(str3, height2, new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom), null, 8, null);
            }
            if (cVar == 0) {
            }
            str5 = null;
        }
        s sVar2 = this.headerStyleTransforer;
        Header.HeaderStyle header_style2 = nestedItemCategory.getHeader_style();
        if (header_style2 == null) {
            header_style2 = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
        }
        HeaderStyling headerStylingTransform2 = sVar2.transform(header_style2);
        Layout.SeparatorConfig.SeparatorStyle divider_style8 = nestedItemCategory.getDivider_style();
        if (Intrinsics.c(divider_style8 != null ? Float.valueOf(divider_style8.getHeight()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            separatorStyle = null;
        } else {
            Layout.SeparatorConfig.SeparatorStyle divider_style9 = nestedItemCategory.getDivider_style();
            String color2 = divider_style9 != null ? divider_style9.getColor() : null;
            String str6 = color2 == null ? "" : color2;
            Layout.SeparatorConfig.SeparatorStyle divider_style10 = nestedItemCategory.getDivider_style();
            float height3 = divider_style10 != null ? divider_style10.getHeight() : 0.0f;
            Layout.SeparatorConfig.SeparatorStyle divider_style11 = nestedItemCategory.getDivider_style();
            float left2 = (divider_style11 == null || (padding4 = divider_style11.getPadding()) == null) ? 0.0f : padding4.getLeft();
            Layout.SeparatorConfig.SeparatorStyle divider_style12 = nestedItemCategory.getDivider_style();
            float right2 = (divider_style12 == null || (padding3 = divider_style12.getPadding()) == null) ? 0.0f : padding3.getRight();
            Layout.SeparatorConfig.SeparatorStyle divider_style13 = nestedItemCategory.getDivider_style();
            float top2 = (divider_style13 == null || (padding2 = divider_style13.getPadding()) == null) ? 0.0f : padding2.getTop();
            Layout.SeparatorConfig.SeparatorStyle divider_style14 = nestedItemCategory.getDivider_style();
            if (divider_style14 != null && (padding = divider_style14.getPadding()) != null) {
                bottom = padding.getBottom();
            }
            separatorStyle = new SeparatorStyle(str6, height3, new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left2, top2, right2, bottom), null, 8, null);
        }
        if (nestedItemCategory.getTitle().length() > 0) {
            String string = StringsKt.u0(nestedItemCategory.getTitle()).toString();
            String subtitle3 = nestedItemCategory.getSubtitle();
            boolean z5 = !nestedItemCategory.getShow_outside_panel();
            String scroll_identifier = nestedItemCategory.getScroll_identifier();
            if (scroll_identifier.length() <= 0) {
                scroll_identifier = null;
            }
            if (scroll_identifier == null) {
                scroll_identifier = nestedItemCategory.getCategory_id();
                if (scroll_identifier.length() > 0) {
                    str = scroll_identifier;
                } else {
                    str = null;
                }
            } else {
                str = scroll_identifier;
            }
            dVar = new d(new in.swiggy.android.tejas.feature.menu.header.model.c(string, subtitle3, i2, z5, headerStylingTransform2, str, 432), "null");
        } else {
            dVar = null;
        }
        ScrollAnchorTransformer scrollAnchorTransformer2 = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor2 = nestedItemCategory.getScroll_anchor();
        if (scroll_anchor2 == null) {
            scroll_anchor2 = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer2.transform(scroll_anchor2);
        String scrollAnchorId2 = scrollAnchorDataTransform.getScrollAnchorId();
        if (scrollAnchorId2 == null || scrollAnchorId2.length() == 0) {
            String scroll_identifier2 = nestedItemCategory.getScroll_identifier();
            if (scroll_identifier2.length() <= 0) {
                scroll_identifier2 = null;
            }
            if (scroll_identifier2 == null) {
                scroll_identifier2 = nestedItemCategory.getCategory_id();
                if (scroll_identifier2.length() <= 0) {
                    scroll_identifier2 = null;
                }
            }
            scrollAnchorDataTransform.setScrollAnchorId(scroll_identifier2);
        }
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = nestedItemCategory.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
        in.swiggy.android.tejas.utils.j jVar2 = in.swiggy.android.tejas.utils.j.INSTANCE;
        WidgetType widget_type2 = nestedItemCategory.getWidget_type();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType2 = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_DISH_FIRST;
        jVar2.getClass();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA2 = in.swiggy.android.tejas.utils.j.a(widget_type2, widgetType2);
        in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.c cVar2 = this.mastheadV2Transformer;
        Masthead masthead = nestedItemCategory.getMasthead();
        if (masthead == null) {
            masthead = new Masthead(null, null, null, 7, null);
        }
        MastheadV2Item mastheadV2ItemTransform = cVar2.transform(masthead);
        b bVar = this.titleFontTransformer;
        ItemCategory.TitleFont title_font = nestedItemCategory.getTitle_font();
        if (title_font == null) {
            title_font = new ItemCategory.TitleFont(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar2 = new in.swiggy.android.tejas.feature.menu.itemcategory.models.a(mastheadV2ItemTransform, bVar.transform(title_font), nestedItemCategory.getTitle(), null, scrollAnchorDataTransform, nestedItemCategory.getDescription(), analyticsDataTransform);
        boolean show_outside_panel = nestedItemCategory.getShow_outside_panel();
        x xVar2 = this.gridLayoutTransformer;
        CategoryGridStyle category_style4 = nestedItemCategory.getCategory_style();
        if (category_style4 == null || (layout = category_style4.getLayout()) == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayoutTransform2 = xVar2.transform(layout);
        in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar3 = this.styleTransformer;
        CategoryGridStyle category_style5 = nestedItemCategory.getCategory_style();
        if (category_style5 == null || (style = category_style5.getItem_style()) == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyleTransform2 = aVar3.transform(style);
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA3 = in.swiggy.android.tejas.utils.j.a(nestedItemCategory.getWidget_type(), widgetType2);
        if (gridLayoutTransform2.getColumns() <= 0 || favouriteItemStyleTransform2 == null) {
            categoryStyle = null;
        } else {
            CategoryGridStyle category_style6 = nestedItemCategory.getCategory_style();
            categoryStyle = new CategoryStyle(gridLayoutTransform2, widgetTypeA3, favouriteItemStyleTransform2, category_style6 != null ? category_style6.getSupport_even_items_only() : false);
        }
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar4 = new in.swiggy.android.tejas.feature.menu.nestedCategory.model.a(new in.swiggy.android.tejas.feature.menu.itemcategory.models.c(dVar, arrayList2, (FooterEntity) null, (Integer) null, false, show_outside_panel, categoryStyle, aVar2, (CategoryType) null, widgetTypeA2, 572), separatorStyle, "null");
        aVar4.setAnalyticsData(analyticsDataTransform);
        arrayList.add(aVar4);
        return arrayList;
    }
}

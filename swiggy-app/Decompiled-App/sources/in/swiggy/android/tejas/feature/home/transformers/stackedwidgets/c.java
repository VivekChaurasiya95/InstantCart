package in.swiggy.android.tejas.feature.home.transformers.stackedwidgets;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.Relevance;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.presentation.food.v2.StackedWidget;
import in.swiggy.android.tejas.commons.feature.container.transformers.ContainerStyleTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.SeparatorConfigTransformer;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.f;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.g;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.h;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.i;
import in.swiggy.android.tejas.feature.home.transformers.e;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.u;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final b Companion = new b(0);

    @NotNull
    public static final String TAG = "StackedGridTransformer";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final AutoscrollTransformer autoscrollTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerStyleTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final e frequencyCappingTransformer;

    @NotNull
    private final u gridHeaderTransformer;

    @NotNull
    private final d gridItemFactory;

    @NotNull
    private final x gridLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridThemeTransformer;

    @NotNull
    private final a progressBarConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c relevanceTransformer;

    @NotNull
    private final SeparatorConfigTransformer separatorConfigTransformer;

    @NotNull
    private final TabEntityTransformer tabEntityTransform;

    public c(d dVar, u uVar, x xVar, TabEntityTransformer tabEntityTransformer, GridThemeTransformer gridThemeTransformer, SeparatorConfigTransformer separatorConfigTransformer, e eVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, ContainerStyleTransformer containerStyleTransformer, AutoscrollTransformer autoscrollTransformer, a aVar, DimensionTransformer dimensionTransformer) {
        xVar.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.gridItemFactory = dVar;
        this.gridHeaderTransformer = uVar;
        this.gridLayoutTransformer = xVar;
        this.tabEntityTransform = tabEntityTransformer;
        this.gridThemeTransformer = gridThemeTransformer;
        this.separatorConfigTransformer = separatorConfigTransformer;
        this.frequencyCappingTransformer = eVar;
        this.relevanceTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.containerStyleTransformer = containerStyleTransformer;
        this.autoscrollTransformer = autoscrollTransformer;
        this.progressBarConfigTransformer = aVar;
        this.dimensionTransformer = dimensionTransformer;
    }

    public static in.swiggy.android.tejas.feature.home.model.stackedwidget.d a(StackedWidget.TabStyle.BarConfig barConfig) {
        String bar_color = barConfig.getBar_color();
        float height = barConfig.getHeight();
        Layout.CornerRadius corner_radius = barConfig.getCorner_radius();
        return new in.swiggy.android.tejas.feature.home.model.stackedwidget.d(bar_color, height, corner_radius != null ? new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : new CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }

    /* JADX WARN: Code duplicated, block: B:226:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:248:0x0538  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fd  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object next;
        ArrayList arrayList;
        Object next2;
        Object next3;
        StackedWidget.TabType tab_type;
        TabType tabType;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.b bVarA;
        h hVar;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.c cVar;
        StackedWidget.TabStyle.SelectionIndicator selection_indicator;
        Container.ContainerSize tab_item_image_size;
        StackedWidget.TabStyle.ProgressBarConfig progress_bar_config;
        Layout.AutoScrollConfig auto_scroll_config;
        StackedWidget.StackedDetails stacked_details;
        StackedWidget.StackedDetails stacked_details2;
        Object next4;
        boolean z;
        boolean z2;
        StackedWidget stackedWidget = (StackedWidget) obj;
        stackedWidget.getClass();
        u uVar = this.gridHeaderTransformer;
        Header header_ = stackedWidget.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        GridHeaderData gridHeaderDataA = uVar.transform(header_);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.containerStyleTransformer;
        Layout.ContainerStyle container_style = stackedWidget.getContainer_style();
        if (container_style == null) {
            container_style = new Layout.ContainerStyle(null, null, null, null, null, null, null, 127, null);
        }
        ContainerStyle containerStyle = (ContainerStyle) cVar2.transform(container_style);
        SeparatorConfigTransformer separatorConfigTransformer = this.separatorConfigTransformer;
        Layout.SeparatorConfig widget_separator_config = stackedWidget.getWidget_separator_config();
        if (widget_separator_config == null) {
            widget_separator_config = new Layout.SeparatorConfig(false, null, null, null, null, null, 63, null);
        }
        SeparatorConfig separatorConfigTransform = separatorConfigTransformer.transform(widget_separator_config);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = stackedWidget.getInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StackedWidget.InfoWithStyle infoWithStyle = (StackedWidget.InfoWithStyle) it.next();
            x xVar = this.gridLayoutTransformer;
            Layout layout = infoWithStyle.getLayout();
            if (layout == null) {
                layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
            }
            GridLayout gridLayoutTransform = xVar.transform(layout);
            d dVar = this.gridItemFactory;
            StackedWidget.StackedDetails stacked_details3 = infoWithStyle.getStacked_details();
            if (stacked_details3 == null) {
                stacked_details3 = new StackedWidget.StackedDetails(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
            }
            String displayStyle = gridLayoutTransform.getDisplayStyle();
            GridWidgetItem gridWidgetItemA = dVar.a(stacked_details3, displayStyle != null ? displayStyle : "");
            d dVar2 = this.gridItemFactory;
            StackedWidget.CtaDetail cta_detail = infoWithStyle.getCta_detail();
            if (cta_detail == null) {
                cta_detail = new StackedWidget.CtaDetail(null, null, null, null, 15, null);
            }
            in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVarB = dVar2.b(cta_detail);
            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.relevanceTransformer;
            Relevance relevance = infoWithStyle.getRelevance();
            if (relevance == null) {
                relevance = new Relevance(null, null, null, 7, null);
            }
            in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance relevance2 = (in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance) cVar3.transform(relevance);
            u uVar2 = this.gridHeaderTransformer;
            Header header_2 = infoWithStyle.getHeader_();
            if (header_2 == null) {
                header_2 = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
            }
            GridHeaderData gridHeaderDataA2 = uVar2.transform(header_2);
            if (gridWidgetItemA != null) {
                String tab_id = infoWithStyle.getTab_id();
                StackedWidget.StackedDetails stacked_details4 = infoWithStyle.getStacked_details();
                if ((stacked_details4 != null ? stacked_details4.getItem_collection_card() : null) != null) {
                    z = true;
                } else if ((stacked_details4 != null ? stacked_details4.getMulti_category_card() : null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                StackedWidget.StackedDetails stacked_details5 = infoWithStyle.getStacked_details();
                if ((stacked_details5 != null ? stacked_details5.getDineout_dynamic_list() : null) != null) {
                    z2 = true;
                } else if ((stacked_details5 != null ? stacked_details5.getDineout_restaurants() : null) != null) {
                    z2 = true;
                } else if ((stacked_details5 != null ? stacked_details5.getVoucher_sku() : null) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                StackedWidget.StackedDetails stacked_details6 = infoWithStyle.getStacked_details();
                arrayList2.add(new g(tab_id, gridWidgetItemA, gridLayoutTransform, z, z2, aVarB, relevance2, (stacked_details6 != null ? stacked_details6.getProduct_item_card() : null) != null, gridHeaderDataA2));
            }
        }
        ArrayList<TabEntity> arrayList3 = new ArrayList();
        Iterator<T> it2 = stackedWidget.getTabs().iterator();
        boolean zIsSelected = false;
        while (it2.hasNext()) {
            TabEntity tabEntityTransform = this.tabEntityTransform.transform((Tab) it2.next());
            arrayList3.add(tabEntityTransform);
            zIsSelected = tabEntityTransform.getData().isSelected();
        }
        if (!zIsSelected && !arrayList3.isEmpty()) {
            ((TabEntity) arrayList3.get(0)).getData().setSelected(true);
        }
        StackedWidget.TabStyle tab_style = stackedWidget.getTab_style();
        boolean zE = Intrinsics.e(tab_style != null ? tab_style.getTab_type() : null, StackedWidget.TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW.INSTANCE);
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            g gVar = (g) next;
            if (gVar.h() && (gVar.c() instanceof DineoutRestaurantSection)) {
                break;
            }
        }
        g gVar2 = (g) next;
        if (!zE || gVar2 == null) {
            arrayList = arrayList2;
        } else {
            ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
            for (TabEntity tabEntity : arrayList3) {
                Iterator it4 = arrayList2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                } while (!Intrinsics.e(((g) next4).g(), tabEntity.getData().getId()));
                g gVarA = (g) next4;
                if (gVarA == null) {
                    String id = tabEntity.getData().getId();
                    GridWidgetItem gridWidgetItemC = gVar2.c();
                    gridWidgetItemC.getClass();
                    gVarA = g.a(gVar2, id, DineoutRestaurantSection.copy$default((DineoutRestaurantSection) gridWidgetItemC, EmptyList.f87280a, null, null, 6, null), null, 156);
                }
                arrayList4.add(gVarA);
            }
            arrayList = arrayList4;
        }
        String id2 = stackedWidget.getId();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.gridThemeTransformer;
        Layout.Theme widget_theme = stackedWidget.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar4.transform(widget_theme);
        Iterator<T> it5 = stackedWidget.getInfo().iterator();
        do {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            stacked_details2 = ((StackedWidget.InfoWithStyle) next2).getStacked_details();
        } while ((stacked_details2 != null ? stacked_details2.getItem_collection_card() : null) == null);
        boolean z3 = next2 != null;
        Iterator<T> it6 = stackedWidget.getInfo().iterator();
        do {
            if (!it6.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it6.next();
            stacked_details = ((StackedWidget.InfoWithStyle) next3).getStacked_details();
        } while ((stacked_details != null ? stacked_details.getDynamic_card() : null) == null);
        boolean z4 = next3 != null;
        StackedWidget.TabStyle tab_style2 = stackedWidget.getTab_style();
        StackedWidget.TabType tab_type2 = tab_style2 != null ? tab_style2.getTab_type() : null;
        StackedWidget.TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT tab_type_image_with_text_adjacent = StackedWidget.TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT.INSTANCE;
        boolean z5 = (Intrinsics.e(tab_type2, tab_type_image_with_text_adjacent) || Intrinsics.e(tab_type2, StackedWidget.TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE.INSTANCE) || (!z3 && !z4)) ? false : true;
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.analyticsTransformer;
        Analytics analytics = stackedWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar5.transform(analytics);
        StackedWidget.TabStyle tab_style3 = stackedWidget.getTab_style();
        if (tab_style3 == null || (tab_type = tab_style3.getTab_type()) == null) {
            tab_type = StackedWidget.TabType.TAB_TYPE_INVALID.INSTANCE;
        }
        tab_type.getClass();
        if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_TEXT.INSTANCE)) {
            tabType = TabType.TAB_TYPE_TEXT;
        } else if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW.INSTANCE)) {
            tabType = TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW;
        } else if (tab_type.equals(tab_type_image_with_text_adjacent)) {
            tabType = TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT;
        } else if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE.INSTANCE)) {
            tabType = TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE;
        } else if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE.INSTANCE)) {
            tabType = TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE;
        } else if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED.INSTANCE)) {
            tabType = TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED;
        } else if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT.INSTANCE)) {
            tabType = TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR;
        } else if (tab_type.equals(StackedWidget.TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW.INSTANCE)) {
            tabType = TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW;
        } else {
            tabType = tab_type.equals(StackedWidget.TabType.TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW.INSTANCE) ? TabType.TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW : TabType.TAB_TYPE_INVALID;
        }
        TabType tabType2 = tabType;
        StackedWidget.TabStyle tab_style4 = stackedWidget.getTab_style();
        String tab_bg_color = tab_style4 != null ? tab_style4.getTab_bg_color() : null;
        String str = tab_bg_color == null ? "" : tab_bg_color;
        StackedWidget.TabStyle tab_style5 = stackedWidget.getTab_style();
        AutoscrollConfig autoscrollConfigTransform = (tab_style5 == null || (auto_scroll_config = tab_style5.getAuto_scroll_config()) == null) ? null : this.autoscrollTransformer.transform(auto_scroll_config);
        StackedWidget.TabStyle tab_style6 = stackedWidget.getTab_style();
        if (tab_style6 == null || (progress_bar_config = tab_style6.getProgress_bar_config()) == null) {
            bVarA = null;
        } else {
            this.progressBarConfigTransformer.getClass();
            bVarA = a.a(progress_bar_config);
        }
        StackedWidget.TabStyle tab_style7 = stackedWidget.getTab_style();
        if (tab_style7 == null || (tab_item_image_size = tab_style7.getTab_item_image_size()) == null) {
            hVar = null;
        } else {
            if (!zE) {
                tab_item_image_size = null;
            }
            if (tab_item_image_size != null) {
                Dimension width = tab_item_image_size.getWidth();
                in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = width != null ? this.dimensionTransformer.transform(width) : null;
                Dimension height = tab_item_image_size.getHeight();
                hVar = new h(dimensionTransform, height != null ? this.dimensionTransformer.transform(height) : null);
            } else {
                hVar = null;
            }
        }
        StackedWidget.TabStyle tab_style8 = stackedWidget.getTab_style();
        if (tab_style8 == null || (selection_indicator = tab_style8.getSelection_indicator()) == null) {
            stackedWidget = stackedWidget;
            widgetTheme = widgetTheme;
            cVar = null;
        } else {
            if (!zE) {
                selection_indicator = null;
            }
            if (selection_indicator != null) {
                StackedWidget.TabStyle.BarConfig selected_bar = selection_indicator.getSelected_bar();
                in.swiggy.android.tejas.feature.home.model.stackedwidget.d dVarA = selected_bar != null ? a(selected_bar) : null;
                StackedWidget.TabStyle.BarConfig track_bar = selection_indicator.getTrack_bar();
                in.swiggy.android.tejas.feature.home.model.stackedwidget.d dVarA2 = track_bar != null ? a(track_bar) : null;
                Padding padding = selection_indicator.getPadding();
                cVar = new in.swiggy.android.tejas.feature.home.model.stackedwidget.c(dVarA, dVarA2, padding != null ? new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : new in.swiggy.android.tejas.commons.listing.grid.model.Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null));
            } else {
                stackedWidget = stackedWidget;
                widgetTheme = widgetTheme;
                cVar = null;
            }
        }
        i iVar = new i(tabType2, str, autoscrollConfigTransform, bVarA, hVar, cVar);
        boolean z6 = stackedWidget.getFrequency_capping() != null;
        String entity_type = stackedWidget.getEntity_type();
        e eVar = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = stackedWidget.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        eVar.getClass();
        return new in.swiggy.android.tejas.feature.home.model.stackedwidget.e(new f(gridHeaderDataA, containerStyle, arrayList3, iVar, z5, widgetTheme, separatorConfigTransform, id2, arrayList, analyticsData, z6, entity_type, e.a(frequency_capping), stackedWidget.getEntity_id(), stackedWidget.getChange_tabs_on_scroll(), stackedWidget.getBackground_asset_id()));
    }
}

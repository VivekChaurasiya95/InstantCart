package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.home.protobuf.Dimension$Type;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.GridWidgetMeta;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    public static final String TAG = "CardGridTransformer";

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final ContainerAnimationTransformer containerAnimationTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a footerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.e frequencyCappingTransformer;

    @NotNull
    private final u gridHeaderTransformer;

    @NotNull
    private final v gridItemFactory;

    @NotNull
    private final x gridLayoutTransformer;

    public d(v vVar, u uVar, x xVar, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar, AnalyticsTransformer analyticsTransformer, ContainerAnimationTransformer containerAnimationTransformer, in.swiggy.android.tejas.feature.home.transformers.e eVar) {
        vVar.getClass();
        xVar.getClass();
        this.gridItemFactory = vVar;
        this.gridHeaderTransformer = uVar;
        this.gridLayoutTransformer = xVar;
        this.footerTransformer = aVar;
        this.analyticsTransformer = analyticsTransformer;
        this.containerAnimationTransformer = containerAnimationTransformer;
        this.frequencyCappingTransformer = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:108:0x02db  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:53:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x0226  */
    /* JADX WARN: Code duplicated, block: B:72:0x0237  */
    /* JADX WARN: Code duplicated, block: B:86:0x028f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0295  */
    /* JADX WARN: Code duplicated, block: B:90:0x029d  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridWidgetItem gridWidgetItem;
        GridLayout gridLayout;
        GridLayout gridLayoutCopy$default;
        GridLayout gridLayout2;
        Layout layout;
        int rows;
        ImageInfoLayoutCard image_grid_cards;
        Object type;
        ImageInfoLayoutCard image_grid_cards2;
        float value_;
        float value_2;
        ImageInfoLayoutCard image_grid_cards3;
        Object type2;
        ImageInfoLayoutCard image_grid_cards4;
        ImageInfoLayoutCard.ItemStyle style;
        Dimension height;
        ImageInfoLayoutCard.ItemStyle style2;
        Dimension height2;
        ImageInfoLayoutCard.ItemStyle style3;
        Dimension width;
        ImageInfoLayoutCard.ItemStyle style4;
        Dimension width2;
        int rows2;
        int i2;
        int columns;
        int i3;
        boolean z;
        GridWidgetMeta meta;
        GridWidget gridWidget = (GridWidget) obj;
        gridWidget.getClass();
        Layout layout2 = gridWidget.getLayout();
        GridLayout gridLayoutTransform = layout2 != null ? this.gridLayoutTransformer.transform(layout2) : null;
        u uVar = this.gridHeaderTransformer;
        Header header_ = gridWidget.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        GridHeaderData gridHeaderDataTransform = uVar.transform(header_);
        GridWidgetItem gridWidgetItemA = this.gridItemFactory.a(gridWidget);
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar = this.footerTransformer;
        Footer footer = gridWidget.getFooter();
        if (footer == null) {
            footer = new Footer(null, null, null, null, null, null, 63, null);
        }
        FooterEntity footerEntityTransform = aVar.transform(footer);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = gridWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
        ContainerAnimation containerAnimationTransform = this.containerAnimationTransformer.transform(gridWidget.getAnimation());
        in.swiggy.android.tejas.feature.home.transformers.e eVar = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = gridWidget.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        eVar.getClass();
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCappingA = in.swiggy.android.tejas.feature.home.transformers.e.a(frequency_capping);
        boolean is_menu_visitable = (Intrinsics.e(gridWidget.getMeta(), new GridWidgetMeta(false, null, null, 7, null)) || gridWidget.getMeta() == null || (meta = gridWidget.getMeta()) == null) ? false : meta.getIs_menu_visitable();
        in.swiggy.android.tejas.feature.listing.grid.b bVar = in.swiggy.android.tejas.feature.listing.grid.b.INSTANCE;
        String id = gridWidget.getId();
        bVar.getClass();
        id.getClass();
        if (gridWidgetItemA instanceof in.swiggy.android.tejas.feature.home.grid.model.stores.c) {
            id = "store-".concat(id);
        }
        String str = id;
        if ((gridWidgetItemA instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) && ((in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItemA).k() == ItemWidgetType.VIEW_TYPE_TOP_N_ITEMS) {
            if (gridLayoutTransform != null) {
                gridWidgetItem = gridWidgetItemA;
                gridLayout = null;
                gridLayoutTransform = GridLayout.copy$default(gridLayoutTransform, 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gridLayoutTransform.getLineSpacing() - 12.0f, null, null, ContainerStyle.copy$default(gridLayoutTransform.getContainerStyle(), Padding.copy$default(gridLayoutTransform.getContainerStyle().getContainerPadding(), gridLayoutTransform.getContainerStyle().getContainerPadding().getLeft() - 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14, null), null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16776927, null);
            } else {
                gridWidgetItem = gridWidgetItemA;
                gridLayout = null;
                gridLayoutCopy$default = null;
            }
            if (gridWidgetItem instanceof GridMealsSection) {
                boolean z2 = (gridLayoutCopy$default == null && gridLayoutCopy$default.getRows() == 0) || (gridLayoutCopy$default != null && gridLayoutCopy$default.getColumns() == 0);
                if (gridLayoutCopy$default != null) {
                    rows2 = gridLayoutCopy$default.getRows();
                    if (rows2 < 1) {
                        i2 = 1;
                    } else {
                        i2 = rows2;
                    }
                    columns = gridLayoutCopy$default.getColumns();
                    if (columns < 1) {
                        i3 = 1;
                    } else {
                        i3 = columns;
                    }
                    if (!gridLayoutCopy$default.getHorizontalScrollEnabled() || z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gridLayoutCopy$default = GridLayout.copy$default(gridLayoutCopy$default, i2, i3, z, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777208, null);
                } else {
                    gridLayoutCopy$default = gridLayout;
                }
            }
            if (gridLayoutCopy$default != null || (gridLayoutCopy$default.getRows() == 0 && gridLayoutCopy$default.getColumns() == 0)) {
                gridLayout2 = gridLayout;
            } else {
                gridLayout2 = gridLayoutCopy$default;
            }
            if (gridLayout2 == null && gridWidgetItem != null && gridWidgetItem.getItemsCount() > 0) {
                return new CardGrid(gridHeaderDataTransform, gridLayout2, gridWidgetItem, str, footerEntityTransform, null, is_menu_visitable, analyticsDataTransform, containerAnimationTransform, false, gridWidget.getFrequency_capping() != null, gridWidget.getEntity_type(), frequencyCappingA, gridWidget.getEntity_id(), 544, null);
            }
            String strK = defpackage.w.k("Wrong M*N configuration, dropping widget with id ", gridWidget.getId());
            in.swiggy.android.tejas.feature.listing.grid.d.INSTANCE.getClass();
            String id2 = gridWidget.getId();
            layout = gridWidget.getLayout();
            if (layout != null) {
                rows = layout.getRows();
            } else {
                rows = 0;
            }
            Layout layout3 = gridWidget.getLayout();
            int columns2 = layout3 != null ? layout3.getColumns() : 0;
            image_grid_cards = gridWidget.getImage_grid_cards();
            if (image_grid_cards != null || (style4 = image_grid_cards.getStyle()) == null || (width2 = style4.getWidth()) == null || (type = width2.getType()) == null) {
                type = Dimension$Type.TYPE_INVALID.INSTANCE;
            }
            String string = type.toString();
            image_grid_cards2 = gridWidget.getImage_grid_cards();
            value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (image_grid_cards2 != null || (style3 = image_grid_cards2.getStyle()) == null || (width = style3.getWidth()) == null) {
                value_2 = 0.0f;
            } else {
                value_2 = width.getValue_();
            }
            image_grid_cards3 = gridWidget.getImage_grid_cards();
            if (image_grid_cards3 != null || (style2 = image_grid_cards3.getStyle()) == null || (height2 = style2.getHeight()) == null || (type2 = height2.getType()) == null) {
                type2 = Dimension$Type.TYPE_INVALID.INSTANCE;
            }
            String string2 = type2.toString();
            image_grid_cards4 = gridWidget.getImage_grid_cards();
            if (image_grid_cards4 != null && (style = image_grid_cards4.getStyle()) != null && (height = style.getHeight()) != null) {
                value_ = height.getValue_();
            }
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(new in.swiggy.android.tejas.feature.listing.grid.c(id2, rows, columns2, string, value_2, string2, value_, strK));
            in.swiggy.android.commons.utils.w.l(TAG, new Throwable(strK));
            return gridLayout;
        }
        gridWidgetItem = gridWidgetItemA;
        gridLayout = null;
        gridLayoutCopy$default = gridLayoutTransform;
        if (gridWidgetItem instanceof GridMealsSection) {
            if (gridLayoutCopy$default == null) {
            }
            if (gridLayoutCopy$default != null) {
                rows2 = gridLayoutCopy$default.getRows();
                if (rows2 < 1) {
                    i2 = 1;
                } else {
                    i2 = rows2;
                }
                columns = gridLayoutCopy$default.getColumns();
                if (columns < 1) {
                    i3 = 1;
                } else {
                    i3 = columns;
                }
                if (gridLayoutCopy$default.getHorizontalScrollEnabled()) {
                    z = true;
                } else {
                    z = true;
                }
                gridLayoutCopy$default = GridLayout.copy$default(gridLayoutCopy$default, i2, i3, z, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777208, null);
            } else {
                gridLayoutCopy$default = gridLayout;
            }
        }
        if (gridLayoutCopy$default != null) {
            gridLayout2 = gridLayout;
        } else {
            gridLayout2 = gridLayout;
        }
        if (gridLayout2 == null) {
        }
        String strK2 = defpackage.w.k("Wrong M*N configuration, dropping widget with id ", gridWidget.getId());
        in.swiggy.android.tejas.feature.listing.grid.d.INSTANCE.getClass();
        String id3 = gridWidget.getId();
        layout = gridWidget.getLayout();
        if (layout != null) {
            rows = layout.getRows();
        } else {
            rows = 0;
        }
        Layout layout4 = gridWidget.getLayout();
        int columns3 = layout4 != null ? layout4.getColumns() : 0;
        image_grid_cards = gridWidget.getImage_grid_cards();
        if (image_grid_cards != null) {
            type = Dimension$Type.TYPE_INVALID.INSTANCE;
        } else {
            type = Dimension$Type.TYPE_INVALID.INSTANCE;
        }
        String string3 = type.toString();
        image_grid_cards2 = gridWidget.getImage_grid_cards();
        value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (image_grid_cards2 != null) {
            value_2 = 0.0f;
        } else {
            value_2 = 0.0f;
        }
        image_grid_cards3 = gridWidget.getImage_grid_cards();
        if (image_grid_cards3 != null) {
            type2 = Dimension$Type.TYPE_INVALID.INSTANCE;
        } else {
            type2 = Dimension$Type.TYPE_INVALID.INSTANCE;
        }
        String string4 = type2.toString();
        image_grid_cards4 = gridWidget.getImage_grid_cards();
        if (image_grid_cards4 != null) {
            value_ = height.getValue_();
        }
        in.swiggy.android.commons.rxjava.d.f31917a.onNext(new in.swiggy.android.tejas.feature.listing.grid.c(id3, rows, columns3, string3, value_2, string4, value_, strK2));
        in.swiggy.android.commons.utils.w.l(TAG, new Throwable(strK2));
        return gridLayout;
    }
}

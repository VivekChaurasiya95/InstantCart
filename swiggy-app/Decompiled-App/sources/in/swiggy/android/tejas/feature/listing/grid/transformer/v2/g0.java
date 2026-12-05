package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.WidgetType;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(GridWidget gridWidget) {
        List<Restaurant> restaurants;
        Padding padding;
        Padding paddingA;
        Padding padding2;
        Layout layout;
        Padding paddingA2;
        List<Restaurant> restaurants2;
        AnyMessage info_with_style;
        gridWidget.getClass();
        Companion.getClass();
        ByteString byteString = null;
        Object[] objArr = 0;
        if (a.a(gridWidget)) {
            Layout layout2 = gridWidget.getLayout();
            if (layout2 != null) {
                layout2.getColumns();
            }
            ArrayList arrayList = new ArrayList();
            GridElements grid_elements = gridWidget.getGrid_elements();
            FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (grid_elements == null || (info_with_style = grid_elements.getInfo_with_style()) == null) ? null : (FavouriteRestaurantInfoWithStyle) info_with_style.unpack(FavouriteRestaurantInfoWithStyle.ADAPTER);
            int i2 = 0;
            int size = (favouriteRestaurantInfoWithStyle == null || (restaurants2 = favouriteRestaurantInfoWithStyle.getRestaurants()) == null) ? 0 : restaurants2.size();
            if (favouriteRestaurantInfoWithStyle != null && (restaurants = favouriteRestaurantInfoWithStyle.getRestaurants()) != null) {
                for (Object obj : restaurants) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    GridWidget gridWidgetA = GridWidget.a(new GridWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, 524287, null), null, null, null, gridWidget.getId(), new GridElements(AnyMessage.INSTANCE.pack(new FavouriteRestaurantInfoWithStyle(kotlin.collections.z.c((Restaurant) obj), favouriteRestaurantInfoWithStyle.getTheme(), favouriteRestaurantInfoWithStyle.getWidget_type(), favouriteRestaurantInfoWithStyle.getStyle(), favouriteRestaurantInfoWithStyle.getCollection_id(), null, null, null, 224, null)), byteString, 2, objArr == true ? 1 : 0), null, null, null, null, null, null, null, null, null, 524263);
                    Layout layout3 = gridWidget.getLayout();
                    if (layout3 == null) {
                        layout3 = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
                    }
                    Layout layout4 = new Layout(1, 0, layout3.getHorizontal_scroll_enabled(), layout3.getShould_snap(), layout3.getItem_spacing(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, layout3.getAuto_scroll_config(), layout3.getSeparator_config(), layout3.getBackground_color(), null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268428258, null);
                    Padding widget_padding = layout3.getWidget_padding();
                    float left = widget_padding != null ? widget_padding.getLeft() : 0.0f;
                    Padding widget_padding2 = layout3.getWidget_padding();
                    FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle2 = favouriteRestaurantInfoWithStyle;
                    Padding padding3 = new Padding(left, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, widget_padding2 != null ? widget_padding2.getRight() : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 26, null);
                    Layout.ContainerStyle container_style = layout3.getContainer_style();
                    if (container_style == null || (padding = container_style.getContainer_padding()) == null) {
                        padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
                    }
                    Padding padding4 = new Padding(padding.getLeft(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding.getRight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 26, null);
                    if (i2 == 0) {
                        gridWidgetA = GridWidget.a(gridWidgetA, gridWidget.getHeader_(), null, null, null, null, null, null, null, null, null, null, null, null, null, 524286);
                        Padding widget_padding3 = layout3.getWidget_padding();
                        paddingA2 = Padding.a(padding3, widget_padding3 != null ? widget_padding3.getTop() : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 29);
                        paddingA = Padding.a(padding, padding.getTop(), layout3.getLine_spacing(), null, 21);
                    } else {
                        if (i2 == size - 1) {
                            gridWidgetA = GridWidget.a(gridWidgetA, null, null, null, null, null, gridWidget.getFooter(), null, null, null, null, null, null, null, null, 524255);
                            Padding padding5 = padding;
                            layout4 = Layout.a(layout4, null, null, layout3.getScroll_bar(), null, null, null, null, null, null, null, null, null, null, null, 268434943);
                            Padding widget_padding4 = layout3.getWidget_padding();
                            paddingA2 = Padding.a(padding3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, widget_padding4 != null ? widget_padding4.getBottom() : 0.0f, null, 23);
                            paddingA = Padding.a(padding4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding5.getBottom(), null, 23);
                        } else {
                            size = size;
                            paddingA = Padding.a(padding4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, layout3.getLine_spacing(), null, 23);
                            padding2 = padding3;
                            layout = layout4;
                        }
                        arrayList.add(GridWidget.a(gridWidgetA, null, Layout.a(layout, padding2, new Layout.ContainerStyle(paddingA, null, null, null, null, null, null, 126, null), null, null, null, null, null, null, null, null, null, null, null, null, 268435263), null, null, null, null, null, null, null, null, null, null, null, null, 524285));
                        favouriteRestaurantInfoWithStyle = favouriteRestaurantInfoWithStyle2;
                        i2 = i3;
                        size = size;
                    }
                    layout = layout4;
                    padding2 = paddingA2;
                    arrayList.add(GridWidget.a(gridWidgetA, null, Layout.a(layout, padding2, new Layout.ContainerStyle(paddingA, null, null, null, null, null, null, 126, null), null, null, null, null, null, null, null, null, null, null, null, null, 268435263), null, null, null, null, null, null, null, null, null, null, null, null, 524285));
                    favouriteRestaurantInfoWithStyle = favouriteRestaurantInfoWithStyle2;
                    i2 = i3;
                    size = size;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        public static boolean a(GridWidget gridWidget) {
            AnyMessage info_with_style;
            FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle;
            WidgetType widget_type;
            AnyMessage info_with_style2;
            gridWidget.getClass();
            Layout layout = gridWidget.getLayout();
            if (layout != null && layout.getColumns() == 1) {
                Layout layout2 = gridWidget.getLayout();
                if ((layout2 != null ? layout2.getRows() : 0) >= 1) {
                    GridElements grid_elements = gridWidget.getGrid_elements();
                    String strD = null;
                    if (((grid_elements == null || (info_with_style2 = grid_elements.getInfo_with_style()) == null) ? null : (FavouriteRestaurantInfoWithStyle) info_with_style2.unpackOrNull(FavouriteRestaurantInfoWithStyle.ADAPTER)) != null) {
                        GridElements grid_elements2 = gridWidget.getGrid_elements();
                        if (grid_elements2 != null && (info_with_style = grid_elements2.getInfo_with_style()) != null && (favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) info_with_style.unpack(FavouriteRestaurantInfoWithStyle.ADAPTER)) != null && (widget_type = favouriteRestaurantInfoWithStyle.getWidget_type()) != null) {
                            strD = com.facebook.appevents.ml.g.D(widget_type);
                        }
                        if (strD == null) {
                            strD = "";
                        }
                        if (in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.valueOf(strD) == in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_ALL_GOURMET) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private a() {
        }
    }
}

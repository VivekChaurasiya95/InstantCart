package in.swiggy.android.widget.restaurant.highlights.compose.factory;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextIconData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.c;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.d;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.e;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.f;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77269a;
    public final ThemeColorMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f77270c;

    /* JADX WARN: Code duplicated, block: B:35:0x00f5  */
    public a(String str, RestaurantHighlightsData restaurantHighlightsData, ThemeColorMode themeColorMode, int i2) {
        Padding widgetPadding;
        CornerRadius cornerRadius;
        WidgetBorderStyle borderStyle;
        WidgetBorder top;
        WidgetBorderStyle borderStyle2;
        WidgetBorder top2;
        float fFloatValue;
        Dimension height;
        Dimension width;
        this.f77269a = i2;
        int i3 = 1;
        switch (i2) {
            case 1:
                restaurantHighlightsData.getClass();
                themeColorMode.getClass();
                this.b = themeColorMode;
                GridLayout layout = restaurantHighlightsData.getLayout();
                if (layout != null) {
                    int rows = layout.getRows();
                    if (rows > 0) {
                        i3 = rows;
                    }
                } else {
                    i3 = 2;
                }
                int i4 = i3;
                List<TextIconData> contents = restaurantHighlightsData.getContents();
                ArrayList arrayList = new ArrayList(b0.q(contents, 10));
                Iterator<T> it = contents.iterator();
                while (true) {
                    String color = null;
                    color = null;
                    color = null;
                    if (!it.hasNext()) {
                        CardThemeColor cardThemeColorA = in.swiggy.android.dlsutils.a.a(layout != null ? layout.getBackgroundColor() : null, CardThemeColor.COLOR_BACKGROUND_SECONDARY_ALPHA);
                        if (layout != null && (borderStyle2 = layout.getBorderStyle()) != null && (top2 = borderStyle2.getTop()) != null) {
                            color = top2.getColor();
                        }
                        this.f77270c = i.d(i.a(new f(str, arrayList, i4, cardThemeColorA, in.swiggy.android.dlsutils.a.a(color, CardThemeColor.COLOR_BACKGROUND_DISABLED), (layout == null || (borderStyle = layout.getBorderStyle()) == null || (top = borderStyle.getTop()) == null) ? 0.0f : top.getHeight(), (layout == null || (cornerRadius = layout.getCornerRadius()) == null) ? new in.swiggy.android.widget.restaurant.highlights.compose.kit.a(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) : new in.swiggy.android.widget.restaurant.highlights.compose.kit.a(cornerRadius.getTopLeft(), cornerRadius.getTopRight(), cornerRadius.getBottomRight(), cornerRadius.getBottomLeft()), (layout == null || (widgetPadding = layout.getWidgetPadding()) == null) ? new in.swiggy.android.widget.restaurant.highlights.compose.kit.b(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) : new in.swiggy.android.widget.restaurant.highlights.compose.kit.b(widgetPadding.getLeft(), widgetPadding.getTop(), widgetPadding.getRight(), widgetPadding.getBottom()), this.b)));
                    } else {
                        TextIconData textIconData = (TextIconData) it.next();
                        DoTextInfoV2 doTextInfoV2C = g0.c(textIconData.getTitle());
                        DoTextInfoV2 doTextInfoV2C2 = g0.c(textIconData.getSubtitle());
                        String icon = textIconData.getIcon();
                        FavouriteItemStyle iconDimension = textIconData.getIconDimension();
                        float fFloatValue2 = 40.0f;
                        if (iconDimension == null || (width = iconDimension.getWidth()) == null) {
                            fFloatValue = 40.0f;
                        } else {
                            float value = width.getValue();
                            Float fValueOf = value <= b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(value);
                            if (fValueOf != null) {
                                fFloatValue = fValueOf.floatValue();
                            } else {
                                fFloatValue = 40.0f;
                            }
                        }
                        FavouriteItemStyle iconDimension2 = textIconData.getIconDimension();
                        if (iconDimension2 != null && (height = iconDimension2.getHeight()) != null) {
                            float value2 = height.getValue();
                            Float fValueOf2 = value2 > b.DEFAULT_ASPECT_RATIO ? Float.valueOf(value2) : null;
                            if (fValueOf2 != null) {
                                fFloatValue2 = fValueOf2.floatValue();
                            }
                        }
                        arrayList.add(new d(icon, fFloatValue, fFloatValue2, doTextInfoV2C.f79601a, doTextInfoV2C.b, doTextInfoV2C.f79602c, doTextInfoV2C.f79603d, doTextInfoV2C2.f79601a, doTextInfoV2C2.b, doTextInfoV2C2.f79602c, doTextInfoV2C2.f79603d));
                    }
                    break;
                }
                break;
            default:
                restaurantHighlightsData.getClass();
                themeColorMode.getClass();
                this.b = themeColorMode;
                String title = restaurantHighlightsData.getTitle();
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                boolean z = !StringsKt.T(restaurantHighlightsData.getTitle());
                int rowCount = restaurantHighlightsData.getRowCount() > 0 ? restaurantHighlightsData.getRowCount() : 1;
                List<TextIconData> contents2 = restaurantHighlightsData.getContents();
                ArrayList arrayList2 = new ArrayList(b0.q(contents2, 10));
                for (TextIconData textIconData2 : contents2) {
                    arrayList2.add(new c(textIconData2.getInfo(), textIconData2.getIcon()));
                }
                this.f77270c = i.d(i.a(new e(str, title, textColor, textStyleV2, z, rowCount, arrayList2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.BODY3_NEUTRAL_REGULAR, this.b)));
                break;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        switch (this.f77269a) {
            case 0:
                break;
        }
        return this.f77270c;
    }
}

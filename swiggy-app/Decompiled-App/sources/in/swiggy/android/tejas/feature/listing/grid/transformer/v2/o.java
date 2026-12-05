package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {
    public static WidgetBorderStyle a(Layout.WidgetBorderStyle widgetBorderStyle) {
        widgetBorderStyle.getClass();
        BorderStyle top = widgetBorderStyle.getTop();
        String color = top != null ? top.getColor() : null;
        if (color == null) {
            color = "";
        }
        BorderStyle top2 = widgetBorderStyle.getTop();
        float height = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        WidgetBorder widgetBorder = new WidgetBorder(color, top2 != null ? top2.getHeight() : 0.0f);
        BorderStyle bottom = widgetBorderStyle.getBottom();
        String color2 = bottom != null ? bottom.getColor() : null;
        if (color2 == null) {
            color2 = "";
        }
        BorderStyle bottom2 = widgetBorderStyle.getBottom();
        WidgetBorder widgetBorder2 = new WidgetBorder(color2, bottom2 != null ? bottom2.getHeight() : 0.0f);
        BorderStyle left = widgetBorderStyle.getLeft();
        String color3 = left != null ? left.getColor() : null;
        if (color3 == null) {
            color3 = "";
        }
        BorderStyle left2 = widgetBorderStyle.getLeft();
        WidgetBorder widgetBorder3 = new WidgetBorder(color3, left2 != null ? left2.getHeight() : 0.0f);
        BorderStyle right = widgetBorderStyle.getRight();
        String color4 = right != null ? right.getColor() : null;
        String str = color4 != null ? color4 : "";
        BorderStyle right2 = widgetBorderStyle.getRight();
        if (right2 != null) {
            height = right2.getHeight();
        }
        return new WidgetBorderStyle(widgetBorder, widgetBorder2, widgetBorder3, new WidgetBorder(str, height));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Layout.WidgetBorderStyle) obj);
    }
}

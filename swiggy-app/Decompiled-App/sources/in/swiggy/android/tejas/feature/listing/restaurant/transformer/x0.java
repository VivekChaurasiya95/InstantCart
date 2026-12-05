package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.b dynamicTooltipTransformer;

    public x0(in.swiggy.android.tejas.commons.transformers.b bVar) {
        this.dynamicTooltipTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ArrayList arrayList;
        DynamicTooltipV2Entity dynamicTooltipV2EntityTransform;
        GradientStyle gradient_style;
        TextInfo title;
        GradientStyle gradient_style2;
        List<String> colours;
        Ribbon ribbon = (Ribbon) obj;
        ribbon.getClass();
        InfoStyle style = ribbon.getStyle();
        ArrayList arrayList2 = null;
        if (style == null || (gradient_style2 = style.getGradient_style()) == null || (colours = gradient_style2.getColours()) == null) {
            arrayList = null;
        } else {
            List<String> list = colours;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
        TooltipV2 ribbon_tooltip = ribbon.getRibbon_tooltip();
        String info = (ribbon_tooltip == null || (title = ribbon_tooltip.getTitle()) == null) ? null : title.getInfo();
        if (info == null || info.length() == 0) {
            dynamicTooltipV2EntityTransform = null;
        } else {
            in.swiggy.android.tejas.commons.transformers.b bVar = this.dynamicTooltipTransformer;
            TooltipV2 ribbon_tooltip2 = ribbon.getRibbon_tooltip();
            if (ribbon_tooltip2 == null) {
                ribbon_tooltip2 = new TooltipV2(null, null, null, null, null, null, null, null, 255, null);
            }
            dynamicTooltipV2EntityTransform = bVar.transform(ribbon_tooltip2);
        }
        String text = ribbon.getText();
        InfoStyle style2 = ribbon.getStyle();
        String text_colour = style2 != null ? style2.getText_colour() : null;
        String str = text_colour == null ? "" : text_colour;
        InfoStyle style3 = ribbon.getStyle();
        String bg_colour = style3 != null ? style3.getBg_colour() : null;
        String str2 = bg_colour == null ? "" : bg_colour;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        InfoStyle style4 = ribbon.getStyle();
        return new RestaurantRibbon(text, str, str2, arrayList3, (style4 == null || (gradient_style = style4.getGradient_style()) == null) ? 0 : gradient_style.getGradient_angle(), ribbon.getImage_id(), dynamicTooltipV2EntityTransform);
    }
}

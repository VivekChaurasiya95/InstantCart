package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.SwiggyOnePotentialSavingsWidget;
import in.swiggy.android.tejas.feature.restaurant.model.u;
import in.swiggy.android.tejas.feature.restaurant.model.v;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget = (SwiggyOnePotentialSavingsWidget) obj;
        swiggyOnePotentialSavingsWidget.getClass();
        if (swiggyOnePotentialSavingsWidget.equals(new SwiggyOnePotentialSavingsWidget(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        String icon_image_id = swiggyOnePotentialSavingsWidget.getIcon_image_id();
        String text = swiggyOnePotentialSavingsWidget.getText();
        String background_color = swiggyOnePotentialSavingsWidget.getBackground_color();
        return new u(new v(icon_image_id, text, swiggyOnePotentialSavingsWidget.getText_color(), swiggyOnePotentialSavingsWidget.getHighlighted_text_color(), background_color));
    }
}

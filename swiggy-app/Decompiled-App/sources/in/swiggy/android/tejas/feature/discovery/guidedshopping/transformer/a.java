package in.swiggy.android.tejas.feature.discovery.guidedshopping.transformer;

import com.swiggy.presentation.food.v2.CustomBackground;
import com.swiggy.presentation.food.v2.Icon;
import com.swiggy.presentation.food.v2.MarkerComms;
import com.swiggy.presentation.food.v2.TextMessage;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String str;
        String str2;
        MarkerComms markerComms = (MarkerComms) obj;
        markerComms.getClass();
        TextMessage message = markerComms.getMessage();
        String text = message != null ? message.getText() : null;
        if (text == null) {
            text = "";
        }
        TextMessage message2 = markerComms.getMessage();
        String text_colour = message2 != null ? message2.getText_colour() : null;
        if (text_colour == null) {
            text_colour = "";
        }
        Icon icon = markerComms.getIcon();
        String image_id = icon != null ? icon.getImage_id() : null;
        if (image_id == null) {
            image_id = "";
        }
        Icon icon2 = markerComms.getIcon();
        String tint_colour = icon2 != null ? icon2.getTint_colour() : null;
        if (tint_colour == null) {
            tint_colour = "";
        }
        CustomBackground background = markerComms.getBackground();
        String bg_gradient_color_start = background != null ? background.getBg_gradient_color_start() : null;
        if (bg_gradient_color_start == null) {
            bg_gradient_color_start = "";
        }
        CustomBackground background2 = markerComms.getBackground();
        String bg_gradient_color_end = background2 != null ? background2.getBg_gradient_color_end() : null;
        if (bg_gradient_color_end == null) {
            String str3 = bg_gradient_color_start;
            str2 = "";
            str = str3;
        } else {
            str = bg_gradient_color_start;
            str2 = bg_gradient_color_end;
        }
        return new in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MarkerComms(text, text_colour, image_id, tint_colour, str, str2);
    }
}

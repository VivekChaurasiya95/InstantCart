package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.im.v1.StressComms;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StressComms stressComms;
        List<String> colours;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        SuccessResponse.PageConfigs pageConfig = homeConfigData.getPageConfig();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pageConfig.getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (stressComms = (StressComms) card.unpackOrNull(StressComms.ADAPTER)) != null) {
                GradientStyle background_gradient_style = stressComms.getBackground_gradient_style();
                if (background_gradient_style == null || (colours = background_gradient_style.getColours()) == null) {
                    colours = EmptyList.f87280a;
                }
                List<String> list = colours;
                String text = stressComms.getText();
                String lowerCase = stressComms.getText_color().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String icon_id = stressComms.getIcon_id();
                int auto_close_time_in_seconds = stressComms.getAuto_close_time_in_seconds();
                GradientStyle background_gradient_style2 = stressComms.getBackground_gradient_style();
                arrayList.add(new in.swiggy.android.tejas.feature.home.model.o(text, lowerCase, icon_id, auto_close_time_in_seconds, list, background_gradient_style2 != null ? background_gradient_style2.getGradient_angle() : 0));
            }
        }
        return arrayList;
    }
}

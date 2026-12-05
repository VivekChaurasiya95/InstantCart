package in.swiggy.android.tejas.im.configs;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.im.v1.ToolBar;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    public h(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        SuccessResponse.PageConfigs pageConfig = homeConfigData.getPageConfig();
        ArrayList arrayList = new ArrayList();
        for (Card card : pageConfig.getConfig_info()) {
            AnyMessage card2 = card.getCard();
            if ((card2 != null ? (ToolBar) card2.unpackOrNull(ToolBar.ADAPTER) : null) != null) {
                AnyMessage card3 = card.getCard();
                card3.getClass();
                ToolBar.Sla sla = ((ToolBar) card3.unpack(ToolBar.ADAPTER)).getSla();
                if (sla != null) {
                    arrayList.add(new g(sla.getValue_(), sla.getUnit(), sla.getBackground_color(), sla.getText_color(), (LabelFont) this.fontTransformer.transform(sla.getValue_font_name()), (LabelFont) this.fontTransformer.transform(sla.getUnit_font_name())));
                }
            }
        }
        return arrayList;
    }
}

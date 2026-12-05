package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.ContextTriggerWidget;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c contextualTriggerTransformer;

    public b(in.swiggy.android.tejas.feature.home.transformers.b bVar) {
        this.contextualTriggerTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ContextTriggerWidget contextTriggerWidget;
        ContextualTrigger contextualTrigger;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        SuccessResponse.PageConfigs pageConfig = homeConfigData.getPageConfig();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pageConfig.getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (contextTriggerWidget = (ContextTriggerWidget) card.unpackOrNull(ContextTriggerWidget.ADAPTER)) != null && (contextualTrigger = (ContextualTrigger) this.contextualTriggerTransformer.transform(contextTriggerWidget)) != null) {
                Map<String, Object> extraData = homeConfigData.getExtraData();
                Object obj2 = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    str = "null";
                }
                contextualTrigger.setRequestId(str);
                arrayList.add(contextualTrigger);
            }
        }
        return arrayList;
    }
}

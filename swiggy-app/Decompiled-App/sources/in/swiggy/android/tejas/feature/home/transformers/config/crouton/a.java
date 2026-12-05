package in.swiggy.android.tejas.feature.home.transformers.config.crouton;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CartCroutonWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeCartCroutonWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CartCroutonWidget cartCroutonWidget;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = homeConfigData.getPageConfig().getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (cartCroutonWidget = (CartCroutonWidget) card.unpackOrNull(CartCroutonWidget.ADAPTER)) != null) {
                arrayList.add(new HomeCartCroutonWidget(cartCroutonWidget));
            }
        }
        if (!arrayList.isEmpty()) {
            Map<String, Object> extraData = homeConfigData.getExtraData();
            Object obj2 = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((HomeCartCroutonWidget) it2.next()).setRequestId(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}

package in.swiggy.android.tejas.feature.home.transformers.discovery.configs.crouton;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Crouton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.model.pageconfig.e;
import in.swiggy.android.tejas.feature.home.transformers.config.crouton.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c croutonConfigTransformer;

    public a(b bVar) {
        this.croutonConfigTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Crouton crouton;
        e eVar;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        List<Card> config_info = homeConfigData.getPageConfig().getConfig_info();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = config_info.iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (crouton = (Crouton) card.unpackOrNull(Crouton.ADAPTER)) != null && (eVar = (e) this.croutonConfigTransformer.transform(crouton)) != null) {
                Map<String, Object> extraData = homeConfigData.getExtraData();
                Object obj2 = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    str = "null";
                }
                eVar.setRequestId(str);
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }
}

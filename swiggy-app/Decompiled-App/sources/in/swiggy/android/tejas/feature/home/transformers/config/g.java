package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.RedirectionConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import java.util.Iterator;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RedirectionConfig redirectionConfig;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        ListBuilder listBuilderB = z.b();
        Iterator<T> it = homeConfigData.getPageConfig().getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (redirectionConfig = (RedirectionConfig) card.unpackOrNull(RedirectionConfig.ADAPTER)) != null) {
                listBuilderB.add(new in.swiggy.android.tejas.feature.home.model.pageconfig.i(redirectionConfig.getIs_menu_redirection_disabled()));
            }
        }
        return z.a(listBuilderB);
    }
}

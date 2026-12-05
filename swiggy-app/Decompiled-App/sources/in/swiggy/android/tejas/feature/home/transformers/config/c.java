package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.FloatingCTAWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatingCtaWidgetTransformer;

    public c(in.swiggy.android.tejas.feature.home.transformers.c cVar) {
        this.floatingCtaWidgetTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(HomeConfigData homeConfigData) {
        FloatingCTAWidget floatingCTAWidget;
        in.swiggy.android.tejas.feature.home.model.g gVar;
        homeConfigData.getClass();
        Map<String, Object> extraData = homeConfigData.getExtraData();
        Object obj = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "null";
        }
        ListBuilder listBuilderB = z.b();
        Iterator<T> it = homeConfigData.getPageConfig().getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (floatingCTAWidget = (FloatingCTAWidget) card.unpackOrNull(FloatingCTAWidget.ADAPTER)) != null && (gVar = (in.swiggy.android.tejas.feature.home.model.g) this.floatingCtaWidgetTransformer.transform(floatingCTAWidget)) != null) {
                gVar.setRequestId(str);
                listBuilderB.add(gVar);
            }
        }
        return z.a(listBuilderB);
    }
}

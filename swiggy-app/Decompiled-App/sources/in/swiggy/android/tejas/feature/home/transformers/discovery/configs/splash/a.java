package in.swiggy.android.tejas.feature.home.transformers.discovery.configs.splash;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.SplashScreen;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.TextBanner;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.SplashConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.WidgetInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c splashWidgetTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.config.splash.c cVar, c cVar2) {
        cVar2.getClass();
        this.splashWidgetTransformer = cVar;
        this.frequencyCappingTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SplashScreen splashScreen;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        SuccessResponse.PageConfigs pageConfig = homeConfigData.getPageConfig();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pageConfig.getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (splashScreen = (SplashScreen) card.unpackOrNull(SplashScreen.ADAPTER)) != null) {
                String id = splashScreen.getId();
                c cVar = this.splashWidgetTransformer;
                TextBanner text_info = splashScreen.getText_info();
                if (text_info == null) {
                    text_info = new TextBanner(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
                }
                WidgetInfo widgetInfo = (WidgetInfo) cVar.transform(text_info);
                int screen_hold_time = splashScreen.getScreen_hold_time();
                int max_views = splashScreen.getMax_views();
                String entity_type = splashScreen.getEntity_type();
                c cVar2 = this.frequencyCappingTransformer;
                FrequencyCapping frequency_capping = splashScreen.getFrequency_capping();
                if (frequency_capping == null) {
                    frequency_capping = new FrequencyCapping(false, null, null, 7, null);
                }
                SplashConfig splashConfig = new SplashConfig(id, widgetInfo, screen_hold_time, max_views, entity_type, (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar2.transform(frequency_capping));
                Map<String, Object> extraData = homeConfigData.getExtraData();
                Object obj2 = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    str = "null";
                }
                splashConfig.setRequestId(str);
                arrayList.add(splashConfig);
            }
        }
        return arrayList;
    }
}

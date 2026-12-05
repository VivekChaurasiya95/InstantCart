package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.FtueConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FtueConfig ftueConfig;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        ListBuilder listBuilderB = z.b();
        for (Card card : homeConfigData.getPageConfig().getConfig_info()) {
            try {
                kotlin.k kVar = Result.b;
                AnyMessage card2 = card.getCard();
                if (card2 != null && (ftueConfig = (FtueConfig) card2.unpackOrNull(FtueConfig.ADAPTER)) != null) {
                    listBuilderB.add(new in.swiggy.android.tejas.feature.home.model.pageconfig.b(ftueConfig.getLottie_url(), ftueConfig.getFallback_asset_id(), ftueConfig.getCta_asset_id(), ftueConfig.getFtue_max_frequency(), ftueConfig.getBackground_color()));
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        return z.a(listBuilderB);
    }
}

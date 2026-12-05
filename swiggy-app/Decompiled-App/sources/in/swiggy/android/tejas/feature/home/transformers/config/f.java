package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Header;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageHeaderTransformer;

    public f(in.swiggy.android.tejas.feature.listing.pageheader.transformer.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.pageHeaderTransformer = aVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnyMessage card;
        Header header;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        Card card2 = (Card) CollectionsKt.firstOrNull(homeConfigData.getPageConfig().getConfig_info());
        if (card2 == null || (card = card2.getCard()) == null || (header = (Header) card.unpackOrNull(Header.ADAPTER)) == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = header.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar = (in.swiggy.android.tejas.feature.listing.pageheader.model.a) this.pageHeaderTransformer.transform(header);
        if (aVar == null) {
            return null;
        }
        String title = aVar.getData().getTitle();
        String str = title == null ? "" : title;
        String subtitle = aVar.getData().getSubtitle();
        String str2 = subtitle == null ? "" : subtitle;
        CTA action = aVar.getData().getAction();
        ShareCTA shareCTA = aVar.getData().getShareCTA();
        String imageId = aVar.getData().getImageId();
        return z.c(new in.swiggy.android.tejas.feature.listing.splitcard.model.a(str, str2, action, shareCTA, analyticsData, imageId == null ? "" : imageId));
    }
}

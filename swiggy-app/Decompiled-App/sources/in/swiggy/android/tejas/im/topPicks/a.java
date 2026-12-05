package in.swiggy.android.tejas.im.topPicks;

import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.TopPicksCard;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imProductTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c topPicksMediaConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c topPicksTagTransformer;

    public a(in.swiggy.android.tejas.im.product.a aVar, d dVar, b bVar) {
        this.imProductTransformer = aVar;
        this.topPicksTagTransformer = dVar;
        this.topPicksMediaConfigTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TopPicksCard.TopPicksInfoCard topPicksInfoCard = (TopPicksCard.TopPicksInfoCard) obj;
        topPicksInfoCard.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.imProductTransformer;
        Item item = topPicksInfoCard.getItem();
        if (item == null) {
            item = new Item(null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) cVar.transform(item);
        if (iMProductWithAnalytics == null) {
            return null;
        }
        TopPicksCard.Tag tag = topPicksInfoCard.getTag();
        in.swiggy.android.tejas.im.topPicks.data.b bVar = tag != null ? (in.swiggy.android.tejas.im.topPicks.data.b) this.topPicksTagTransformer.transform(tag) : null;
        MediaConfig media = topPicksInfoCard.getMedia();
        in.swiggy.android.tejas.im.topPicks.data.a aVar = media != null ? (in.swiggy.android.tejas.im.topPicks.data.a) this.topPicksMediaConfigTransformer.transform(media) : null;
        TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig top_picks_theme_config = topPicksInfoCard.getTop_picks_theme_config();
        return new in.swiggy.android.tejas.im.analytics.c(new in.swiggy.android.tejas.im.topPicks.data.d(topPicksInfoCard.getImage_id(), iMProductWithAnalytics.getItem(), bVar, aVar, top_picks_theme_config != null ? new in.swiggy.android.tejas.im.topPicks.data.c(top_picks_theme_config.getTitle_color(), top_picks_theme_config.getOffer_price_color(), top_picks_theme_config.getMrp_color()) : null), iMProductWithAnalytics.getAnalyticsData());
    }
}

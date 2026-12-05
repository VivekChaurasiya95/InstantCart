package in.swiggy.android.tejas.commons.feature.reels;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Bytes;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.ctaTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String id;
        c cVar = this;
        Bytes bytes = (Bytes) obj;
        bytes.getClass();
        String thumbnail = bytes.getThumbnail();
        Bytes.LogoCtx logo = bytes.getLogo();
        String image_id = logo != null ? logo.getImage_id() : null;
        if (image_id == null) {
            image_id = "";
        }
        Media media = (Media) CollectionsKt.firstOrNull(bytes.getMedia_files());
        if (media == null || (id = media.getId()) == null) {
            id = "";
        }
        String entity_id = bytes.getEntity_id();
        Bytes.ShareEntity share = bytes.getShare();
        String url = share != null ? share.getUrl() : null;
        if (url == null) {
            url = "";
        }
        TextInfo subtitle = bytes.getSubtitle();
        String info = subtitle != null ? subtitle.getInfo() : null;
        if (info == null) {
            info = "";
        }
        TextInfo subheading = bytes.getSubheading();
        String info2 = subheading != null ? subheading.getInfo() : null;
        if (info2 == null) {
            info2 = "";
        }
        Rating ratings_info = bytes.getRatings_info();
        String value_ = ratings_info != null ? ratings_info.getValue_() : null;
        if (value_ == null) {
            value_ = "";
        }
        in.swiggy.android.tejas.commons.transformers.c cVar2 = cVar.ctaTransformer;
        Cta cta = bytes.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        if (cta2 == null) {
            cta2 = new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        TextInfo title = bytes.getTitle();
        String info3 = title != null ? title.getInfo() : null;
        String str = info3 != null ? info3 : "";
        Bytes.FavouriteEntity favourite = bytes.getFavourite();
        boolean is_favourite = favourite != null ? favourite.getIs_favourite() : false;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = cVar.analyticsTransformer;
        Analytics analytics = bytes.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar3.transform(analytics);
        List<Bytes.Offer> offers = bytes.getOffers();
        ArrayList arrayList = new ArrayList(b0.q(offers, 10));
        Iterator it = offers.iterator();
        while (it.hasNext()) {
            Bytes.Offer offer = (Bytes.Offer) it.next();
            String image_id2 = offer.getImage_id();
            String text = offer.getText();
            String id2 = offer.getId();
            Iterator it2 = it;
            in.swiggy.android.tejas.commons.transformers.c cVar4 = cVar.ctaTransformer;
            Cta cta3 = offer.getCta();
            CTA cta4 = (CTA) cVar4.transform(cta3 == null ? new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null) : cta3);
            arrayList.add(new a(image_id2, text, id2, cta4 == null ? new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null) : cta4, offer.getDeal_category()));
            cVar = this;
            it = it2;
        }
        return new d(thumbnail, image_id, id, entity_id, url, info, info2, value_, cta2, str, is_favourite, analyticsData, arrayList, "", new MenuItem(), new Restaurant(), "", null);
    }
}

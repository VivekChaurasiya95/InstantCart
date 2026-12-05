package in.swiggy.android.tejas.feature.menu.offer.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.presentation.food.v2.OfferInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final FontTransformer fontTransformer;

    public b(FontTransformer fontTransformer, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
        this.fontTransformer = fontTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        offerInfo.getClass();
        if (offerInfo.equals(new OfferInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16777215, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = offerInfo.getOffer_ids().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        String header_ = offerInfo.getHeader_();
        String offer_tag = offerInfo.getOffer_tag();
        String offer_tag_color = offerInfo.getOffer_tag_color();
        String logo_top = offerInfo.getLogo_top();
        String logo_bottom = offerInfo.getLogo_bottom();
        Instant expiry_time = offerInfo.getExpiry_time();
        long epochSecond = expiry_time != null ? expiry_time.getEpochSecond() : 0L;
        boolean show_expiry_timer = offerInfo.getShow_expiry_timer();
        long j2 = epochSecond;
        String coupon_code = offerInfo.getCoupon_code();
        String description = offerInfo.getDescription();
        String description_text_color = offerInfo.getDescription_text_color();
        String secondary_discount_callout = offerInfo.getSecondary_discount_callout();
        String rest_id = offerInfo.getRest_id();
        String offer_type = offerInfo.getOffer_type();
        String offer_logo = offerInfo.getOffer_logo();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = offerInfo.getAnalytics();
        return new in.swiggy.android.tejas.feature.menu.offer.model.b(header_, offer_tag, offer_tag_color, logo_top, logo_bottom, arrayList, j2, show_expiry_timer, coupon_code, description, description_text_color, secondary_discount_callout, rest_id, offer_type, offer_logo, (AnalyticsData) cVar.transform(analytics == null ? new Analytics(null, null, null, null, null, null, null, 0, null, 511, null) : analytics), offerInfo.getPrimary_description(), this.fontTransformer.transform(offerInfo.getHeader_font()), offerInfo.getHeader_color());
    }
}

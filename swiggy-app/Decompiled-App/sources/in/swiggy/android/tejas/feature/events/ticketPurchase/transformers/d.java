package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.IncludedItems;
import com.swiggy.gandalf.widgets.v2.InventoryDetails;
import com.swiggy.gandalf.widgets.v2.OfferCoupon;
import com.swiggy.gandalf.widgets.v2.OfferDetails;
import com.swiggy.gandalf.widgets.v2.OfferInfo;
import com.swiggy.gandalf.widgets.v2.OfferTermsAndConditions;
import com.swiggy.gandalf.widgets.v2.Tags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inventoryDetailsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerCouponTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerDetailsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerTermsAndConditionsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c tagsTransformer;

    public d(e eVar, c cVar, a aVar, b bVar, h hVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        cVar2.getClass();
        cVar3.getClass();
        this.offerTermsAndConditionsTransformer = eVar;
        this.offerDetailsTransformer = cVar;
        this.inventoryDetailsTransformer = aVar;
        this.offerCouponTransformer = bVar;
        this.tagsTransformer = hVar;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        offerInfo.getClass();
        if (offerInfo.equals(new OfferInfo(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 262143, null))) {
            return null;
        }
        String type = offerInfo.getType();
        String title = offerInfo.getTitle();
        String subtitle = offerInfo.getSubtitle();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.offerTermsAndConditionsTransformer;
        OfferTermsAndConditions tnc = offerInfo.getTnc();
        if (tnc == null) {
            tnc = new OfferTermsAndConditions(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.g gVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.g) cVar.transform(tnc);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.offerDetailsTransformer;
        OfferDetails offer_details = offerInfo.getOffer_details();
        if (offer_details == null) {
            offer_details = new OfferDetails(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.e eVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.e) cVar2.transform(offer_details);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.inventoryDetailsTransformer;
        InventoryDetails inventory_details = offerInfo.getInventory_details();
        if (inventory_details == null) {
            inventory_details = new InventoryDetails(null, null, null, false, null, 0, 0, null, null, 511, null);
        }
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVar4 = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.c) cVar3.transform(inventory_details);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.offerCouponTransformer;
        OfferCoupon coupon = offerInfo.getCoupon();
        if (coupon == null) {
            coupon = new OfferCoupon(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.d dVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.d) cVar5.transform(coupon);
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.ctaTransformer;
        Cta cta = offerInfo.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar6.transform(cta);
        boolean is_super = offerInfo.getIs_super();
        String offer_id = offerInfo.getOffer_id();
        List<Tags> tags = offerInfo.getTags();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.j jVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.j) this.tagsTransformer.transform((Tags) it.next());
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        String expiry_text = offerInfo.getExpiry_text();
        String expiry_text_color = offerInfo.getExpiry_text_color();
        String description = offerInfo.getDescription();
        IncludedItems inclusions = offerInfo.getInclusions();
        String title2 = inclusions != null ? inclusions.getTitle() : null;
        if (title2 == null) {
            title2 = "";
        }
        IncludedItems inclusions2 = offerInfo.getInclusions();
        String description2 = inclusions2 != null ? inclusions2.getDescription() : null;
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.b bVar = new in.swiggy.android.tejas.feature.events.ticketPurchase.model.b(title2, description2 != null ? description2 : "");
        Map<String, String> availability = offerInfo.getAvailability();
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.analyticsTransformer;
        Analytics analytics = offerInfo.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.f(type, title, subtitle, gVar, eVar, cVar4, dVar, cta2, is_super, offer_id, arrayList, expiry_text, expiry_text_color, description, bVar, availability, (AnalyticsData) cVar7.transform(analytics));
    }
}

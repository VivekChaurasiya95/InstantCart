package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV4;
import com.swiggy.rng.growth.offersfoodbusiness.v1.DiscountCalloutInfo;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx;
import com.swiggy.rng.growth.offersfoodbusiness.v1.OfferComm;
import com.swiggy.rng.growth.offersfoodbusiness.v1.SecondaryHeaderType;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c discountCalloutInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTypeV2EnumTransformer;

    public m(o oVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.discountCalloutInfoTransformer = oVar;
        this.headerTypeV2EnumTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV4) obj;
        aggregatedDiscountInfoV4.getClass();
        ArrayList arrayList = new ArrayList();
        List<AggregatedDiscountInfoV3> discount_infos = aggregatedDiscountInfoV4.getDiscount_infos();
        if (discount_infos != null) {
            for (AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 : discount_infos) {
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3();
                aggregatedDiscountInfoV5.m(aggregatedDiscountInfoV3.getHeader_());
                aggregatedDiscountInfoV5.r(aggregatedDiscountInfoV3.getSub_header());
                aggregatedDiscountInfoV5.k(aggregatedDiscountInfoV3.getDiscount_tag());
                aggregatedDiscountInfoV5.n((HeaderTypeV2) this.headerTypeV2EnumTransformer.transform(aggregatedDiscountInfoV3.getHeader_type_v2()));
                aggregatedDiscountInfoV5.p(aggregatedDiscountInfoV3.getSecondary_discount_callout());
                in.swiggy.android.tejas.commons.transformers.c cVar = this.discountCalloutInfoTransformer;
                DiscountCalloutInfo discount_callout_info = aggregatedDiscountInfoV3.getDiscount_callout_info();
                if (discount_callout_info == null) {
                    discount_callout_info = new DiscountCalloutInfo(null, null, null, 7, null);
                }
                aggregatedDiscountInfoV5.j((in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo) cVar.transform(discount_callout_info));
                LogoCtx logo_ctx = aggregatedDiscountInfoV3.getLogo_ctx();
                String logo = logo_ctx != null ? logo_ctx.getLogo() : null;
                if (logo == null) {
                    logo = "";
                }
                aggregatedDiscountInfoV5.o(logo);
                SecondaryHeaderType secondary_header_type = aggregatedDiscountInfoV3.getSecondary_header_type();
                aggregatedDiscountInfoV5.q(Intrinsics.e(secondary_header_type, SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER : Intrinsics.e(secondary_header_type, SecondaryHeaderType.SECONDARY_HEADER_TYPE_EO_OFFER.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType.SECONDARY_HEADER_TYPE_EO_OFFER : in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType.INVALID);
                aggregatedDiscountInfoV5.l(aggregatedDiscountInfoV3.getFooter_text());
                arrayList.add(aggregatedDiscountInfoV5);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<OfferComm> offer_comms = aggregatedDiscountInfoV4.getOffer_comms();
        if (offer_comms != null) {
            int i2 = 0;
            for (Object obj2 : offer_comms) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                OfferComm offerComm = (OfferComm) obj2;
                if (i2 <= 1 && !StringsKt.T(offerComm.getDescription())) {
                    LogoCtx prefix_logo = offerComm.getPrefix_logo();
                    String logo2 = prefix_logo != null ? prefix_logo.getLogo() : null;
                    if (logo2 == null) {
                        logo2 = "";
                    }
                    arrayList2.add(new in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferComm(new in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferComm.PrefixLogo(logo2), offerComm.getDescription(), (HeaderTypeV2) this.headerTypeV2EnumTransformer.transform(offerComm.getHeader_type_v2())));
                }
                i2 = i3;
            }
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4 aggregatedDiscountInfoV6 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4();
        aggregatedDiscountInfoV6.c(arrayList);
        aggregatedDiscountInfoV6.d(arrayList2);
        return aggregatedDiscountInfoV6;
    }
}

package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3;
import com.swiggy.rng.growth.offersfoodbusiness.v1.DiscountCalloutInfo;
import com.swiggy.rng.growth.offersfoodbusiness.v1.SecondaryHeaderType;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c discountCalloutInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTypeV2EnumTransformer;

    public l(o oVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.discountCalloutInfoTransformer = oVar;
        this.headerTypeV2EnumTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        aggregatedDiscountInfoV3.getClass();
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3 aggregatedDiscountInfoV4 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3();
        aggregatedDiscountInfoV4.m(aggregatedDiscountInfoV3.getHeader_());
        aggregatedDiscountInfoV4.r(aggregatedDiscountInfoV3.getSub_header());
        aggregatedDiscountInfoV4.k(aggregatedDiscountInfoV3.getDiscount_tag());
        aggregatedDiscountInfoV4.n((HeaderTypeV2) this.headerTypeV2EnumTransformer.transform(aggregatedDiscountInfoV3.getHeader_type_v2()));
        aggregatedDiscountInfoV4.p(aggregatedDiscountInfoV3.getSecondary_discount_callout());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.discountCalloutInfoTransformer;
        DiscountCalloutInfo discount_callout_info = aggregatedDiscountInfoV3.getDiscount_callout_info();
        if (discount_callout_info == null) {
            discount_callout_info = new DiscountCalloutInfo(null, null, null, 7, null);
        }
        aggregatedDiscountInfoV4.j((in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo) cVar.transform(discount_callout_info));
        aggregatedDiscountInfoV4.l(aggregatedDiscountInfoV3.getFooter_text());
        aggregatedDiscountInfoV4.q(Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_header_type(), SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER : in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType.INVALID);
        return aggregatedDiscountInfoV4;
    }
}

package in.swiggy.android.tejas.feature.listing.relevance.transformer;

import com.swiggy.gandalf.widgets.v2.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Relevance relevance = (Relevance) obj;
        relevance.getClass();
        Relevance.RelevanceType type = relevance.getType();
        if (Intrinsics.e(type, Relevance.RelevanceType.RELEVANCE_TYPE_ON_MENU_RETURN.INSTANCE)) {
            return new in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance(RelevanceType.HYBRID_RESTAURANTS_WIDGET, relevance.getSection_id());
        }
        if (Intrinsics.e(type, Relevance.RelevanceType.RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD.INSTANCE)) {
            return new in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance(RelevanceType.MENU_CART_REJECT, relevance.getSection_id());
        }
        if (Intrinsics.e(type, Relevance.RelevanceType.RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE.INSTANCE)) {
            return new in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance(RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR, relevance.getSection_id());
        }
        if (Intrinsics.e(type, Relevance.RelevanceType.RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE.INSTANCE)) {
            return new in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance(RelevanceType.MENU_ITEM_CART_UPDATE, relevance.getSection_id());
        }
        if (Intrinsics.e(type, Relevance.RelevanceType.RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED.INSTANCE)) {
            return new in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance(RelevanceType.MENU_FILTER_TOGGLED, relevance.getSection_id());
        }
        if (Intrinsics.e(type, Relevance.RelevanceType.RELEVANCE_TYPE_ON_DISH_ITEM_ADD.INSTANCE)) {
            return new in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance(RelevanceType.DISH_CROSS_SELL, relevance.getSection_id());
        }
        return null;
    }
}

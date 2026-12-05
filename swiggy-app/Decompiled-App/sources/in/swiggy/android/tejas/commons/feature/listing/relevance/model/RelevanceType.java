package in.swiggy.android.tejas.commons.feature.listing.relevance.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/RelevanceType;", "", "<init>", "(Ljava/lang/String;I)V", "SIMILAR_RESTAURANTS", "CROSS_SELL", "MENU_CART_REJECT", "MENU_CART_REJECT_AND_MENU_PROGRESS_BAR", "MENU_ITEM_CART_UPDATE", "HYBRID_RESTAURANTS_WIDGET", "MENU_FILTER_TOGGLED", "DISH_CROSS_SELL", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum RelevanceType {
    SIMILAR_RESTAURANTS,
    CROSS_SELL,
    MENU_CART_REJECT,
    MENU_CART_REJECT_AND_MENU_PROGRESS_BAR,
    MENU_ITEM_CART_UPDATE,
    HYBRID_RESTAURANTS_WIDGET,
    MENU_FILTER_TOGGLED,
    DISH_CROSS_SELL;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}

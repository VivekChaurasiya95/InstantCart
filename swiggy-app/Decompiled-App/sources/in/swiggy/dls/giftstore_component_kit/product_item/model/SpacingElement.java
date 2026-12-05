package in.swiggy.dls.giftstore_component_kit.product_item.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/dls/giftstore_component_kit/product_item/model/SpacingElement;", "", "<init>", "(Ljava/lang/String;I)V", "CARD_PADDING", "PRODUCT_INFO_ROW_MARGIN_TOP", "BRAND_ROW_MARGIN_TOP", "OFFER_ROW_MARGIN_TOP", "PRICE_BUTTON_ROW_MARGIN_TOP", "giftstore_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum SpacingElement {
    CARD_PADDING,
    PRODUCT_INFO_ROW_MARGIN_TOP,
    BRAND_ROW_MARGIN_TOP,
    OFFER_ROW_MARGIN_TOP,
    PRICE_BUTTON_ROW_MARGIN_TOP;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}

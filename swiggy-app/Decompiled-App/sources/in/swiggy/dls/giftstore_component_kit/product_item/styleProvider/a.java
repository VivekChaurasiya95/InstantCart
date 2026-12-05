package in.swiggy.dls.giftstore_component_kit.product_item.styleProvider;

import in.swiggy.dls.giftstore_component_kit.product_item.model.SpacingElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f83389a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ViewTypeConfig.values().length];
        try {
            iArr[ViewTypeConfig.LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ViewTypeConfig.Small.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f83389a = iArr;
        int[] iArr2 = new int[SpacingElement.values().length];
        try {
            iArr2[SpacingElement.CARD_PADDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[SpacingElement.PRODUCT_INFO_ROW_MARGIN_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[SpacingElement.BRAND_ROW_MARGIN_TOP.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[SpacingElement.OFFER_ROW_MARGIN_TOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[SpacingElement.PRICE_BUTTON_ROW_MARGIN_TOP.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}

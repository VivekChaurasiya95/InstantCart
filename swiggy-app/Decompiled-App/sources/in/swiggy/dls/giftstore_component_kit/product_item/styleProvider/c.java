package in.swiggy.dls.giftstore_component_kit.product_item.styleProvider;

import in.swiggy.dls.giftstore_component_kit.product_item.model.TextElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f83391a;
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
        f83391a = iArr;
        int[] iArr2 = new int[TextElement.values().length];
        try {
            iArr2[TextElement.PRODUCT_NAME.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[TextElement.BRAND_NAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[TextElement.SLA.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[TextElement.OFFER_TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[TextElement.FINAL_PRICE.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[TextElement.INITIAL_PRICE.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}

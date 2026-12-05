package in.swiggy.android.widget.item.label;

import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74494a;

    static {
        int[] iArr = new int[WidgetVariant.values().length];
        try {
            iArr[WidgetVariant.VARIANT_SPLIT_CARD_HALF_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetVariant.VARIANT_SPLIT_CARD_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f74494a = iArr;
    }
}

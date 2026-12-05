package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryTabType;
import in.swiggy.dls.im.componentkit.items.CreativeAssetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78654a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f78655c;

    static {
        int[] iArr = new int[StackedDiscoveryTabType.values().length];
        try {
            iArr[StackedDiscoveryTabType.TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StackedDiscoveryTabType.TAB_STYLE_IMAGE_ABOVE_TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StackedDiscoveryTabType.TAB_STYLE_IMAGE_LEADING_TEXT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f78654a = iArr;
        int[] iArr2 = new int[ItemWidgetType.values().length];
        try {
            iArr2[ItemWidgetType.VIEW_TYPE_OIC_V4.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[CreativeAssetType.values().length];
        try {
            iArr3[CreativeAssetType.LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[CreativeAssetType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f78655c = iArr3;
    }
}

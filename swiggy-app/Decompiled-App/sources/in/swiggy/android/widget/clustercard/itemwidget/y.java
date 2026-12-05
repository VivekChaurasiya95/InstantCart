package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.dls.im.componentkit.items.CreativeAssetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69439a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f69440c;

    static {
        int[] iArr = new int[ReXClusterWidgetVariant.values().length];
        try {
            iArr[ReXClusterWidgetVariant.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ReXClusterWidgetVariant.TAB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f69439a = iArr;
        int[] iArr2 = new int[ItemsCollectionClusterCardViewModel$CardRefreshState.values().length];
        try {
            iArr2[ItemsCollectionClusterCardViewModel$CardRefreshState.STAGGERING.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ItemsCollectionClusterCardViewModel$CardRefreshState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ItemsCollectionClusterCardViewModel$CardRefreshState.LAST_DEAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ItemsCollectionClusterCardViewModel$CardRefreshState.READY.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[CreativeAssetType.values().length];
        try {
            iArr3[CreativeAssetType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[CreativeAssetType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        f69440c = iArr3;
    }
}

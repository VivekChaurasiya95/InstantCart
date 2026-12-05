package in.swiggy.android.widget.collection.masthead.compose.factory;

import in.swiggy.android.tejas.feature.restaurant.model.CollectionMastHeadType;
import in.swiggy.android.widget.collection.masthead.compose.kit.CollectionMastheadDisplayType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69499a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CollectionMastHeadType.values().length];
        try {
            iArr[CollectionMastHeadType.COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CollectionMastHeadType.COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f69499a = iArr;
        int[] iArr2 = new int[CollectionMastheadDisplayType.values().length];
        try {
            iArr2[CollectionMastheadDisplayType.ImageOnly.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[CollectionMastheadDisplayType.ImageWithText.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

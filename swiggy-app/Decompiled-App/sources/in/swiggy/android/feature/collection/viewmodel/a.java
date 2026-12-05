package in.swiggy.android.feature.collection.viewmodel;

import in.swiggy.android.tejas.feature.restaurant.model.CollectionMastHeadType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48250a;

    static {
        int[] iArr = new int[CollectionMastHeadType.values().length];
        try {
            iArr[CollectionMastHeadType.COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CollectionMastHeadType.COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48250a = iArr;
    }
}

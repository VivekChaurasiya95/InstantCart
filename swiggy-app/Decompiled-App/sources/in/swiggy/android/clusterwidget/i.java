package in.swiggy.android.clusterwidget;

import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31191a;

    static {
        int[] iArr = new int[CardListType.values().length];
        try {
            iArr[CardListType.MASTHEAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardListType.STORIES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31191a = iArr;
    }
}

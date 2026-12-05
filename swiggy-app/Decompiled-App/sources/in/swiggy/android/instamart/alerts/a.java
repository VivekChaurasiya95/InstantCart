package in.swiggy.android.instamart.alerts;

import in.swiggy.android.tejas.im.analytics.MultiCategoryItemViewType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53406a;

    static {
        int[] iArr = new int[MultiCategoryItemViewType.values().length];
        try {
            iArr[MultiCategoryItemViewType.VIEW_TYPE_YMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MultiCategoryItemViewType.VIEW_TYPE_RECENTLY_BROWSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f53406a = iArr;
    }
}

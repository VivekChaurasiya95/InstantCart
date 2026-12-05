package in.swiggy.android.widget.instamart.grid.viewModel.section;

import in.swiggy.android.tejas.im.analytics.MultiCategoryItemViewType;
import in.swiggy.android.tejas.im.multicategory.models.ViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73691a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[MultiCategoryItemViewType.values().length];
        try {
            iArr[MultiCategoryItemViewType.VIEW_TYPE_RECENTLY_BROWSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MultiCategoryItemViewType.VIEW_TYPE_YMAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MultiCategoryItemViewType.VIEW_TYPE_YGTI.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MultiCategoryItemViewType.VIEW_TYPE_DYNAMIC.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f73691a = iArr;
        int[] iArr2 = new int[ViewType.values().length];
        try {
            iArr2[ViewType.VIEW_TYPE_SHOPPING_LIST.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ViewType.VIEW_TYPE_RECENTLY_BROWSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ViewType.VIEW_TYPE_YMAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ViewType.VIEW_TYPE_YGTI.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[ViewType.INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
    }
}

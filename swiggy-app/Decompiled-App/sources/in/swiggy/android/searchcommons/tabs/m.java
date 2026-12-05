package in.swiggy.android.searchcommons.tabs;

import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.listing.navigation.model.NavigationViewType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63563a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[SearchEntryPoint.values().length];
        try {
            iArr[SearchEntryPoint.INSTAMART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f63563a = iArr;
        int[] iArr2 = new int[NavigationViewType.values().length];
        try {
            iArr2[NavigationViewType.NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[NavigationViewType.NAVIGATION_VIEW_TYPE_VERTICAL_TABS.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID_TABS.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

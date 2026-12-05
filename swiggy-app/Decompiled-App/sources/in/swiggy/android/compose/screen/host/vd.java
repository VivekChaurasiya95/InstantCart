package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.dish.compose.kit.MenuCategoryHeaderKind;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class vd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35808a;

    static {
        int[] iArr = new int[MenuCategoryHeaderKind.values().length];
        try {
            iArr[MenuCategoryHeaderKind.CATEGORY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuCategoryHeaderKind.SUBCATEGORY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f35808a = iArr;
    }
}

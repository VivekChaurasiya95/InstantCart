package in.swiggy.android.widget.menu.vertical.item.compose;

import in.swiggy.android.widget.menu.vertical.item.compose.kit.MenuVerticalItemDietaryType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75845a;

    static {
        int[] iArr = new int[MenuVerticalItemDietaryType.values().length];
        try {
            iArr[MenuVerticalItemDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuVerticalItemDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuVerticalItemDietaryType.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MenuVerticalItemDietaryType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f75845a = iArr;
    }
}

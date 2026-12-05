package in.swiggy.android.widget.menu.freebie.compose;

import in.swiggy.android.widget.menu.freebie.compose.kit.MenuFreebieDietaryType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75309a;

    static {
        int[] iArr = new int[MenuFreebieDietaryType.values().length];
        try {
            iArr[MenuFreebieDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuFreebieDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuFreebieDietaryType.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f75309a = iArr;
    }
}

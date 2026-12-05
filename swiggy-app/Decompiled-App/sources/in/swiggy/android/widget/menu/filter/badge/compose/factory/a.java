package in.swiggy.android.widget.menu.filter.badge.compose.factory;

import in.swiggy.android.widget.menu.filter.badge.compose.kit.MenuFilterChipKind;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75214a;

    static {
        int[] iArr = new int[MenuFilterChipKind.values().length];
        try {
            iArr[MenuFilterChipKind.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuFilterChipKind.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuFilterChipKind.PURE_VEG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MenuFilterChipKind.EAT_RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[MenuFilterChipKind.INLINE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[MenuFilterChipKind.IMAGE_VIEW.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f75214a = iArr;
    }
}

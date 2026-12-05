package in.swiggy.android.menupage.analytics;

import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f56187a;

    static {
        int[] iArr = new int[MenuFilterType.values().length];
        try {
            iArr[MenuFilterType.FILTER_TYPE_PURE_VEG_DISPLAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuFilterType.FILTER_TYPE_VEG_TOGGLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MenuFilterType.FILTER_TYPE_NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[MenuFilterType.FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[MenuFilterType.FILTER_TYPE_INVALID.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f56187a = iArr;
    }
}

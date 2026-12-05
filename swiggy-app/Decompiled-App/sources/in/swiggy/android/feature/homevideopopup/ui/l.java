package in.swiggy.android.feature.homevideopopup.ui;

import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49179a;

    static {
        int[] iArr = new int[PopupPosition.values().length];
        try {
            iArr[PopupPosition.BOTTOM_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PopupPosition.TOP_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PopupPosition.TOP_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PopupPosition.BOTTOM_RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PopupPosition.FULL_SCREEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f49179a = iArr;
    }
}

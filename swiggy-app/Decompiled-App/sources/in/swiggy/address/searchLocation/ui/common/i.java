package in.swiggy.address.searchLocation.ui.common;

import in.swiggy.address.searchLocation.sources.common.ItemBackground;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28735a;

    static {
        int[] iArr = new int[ItemBackground.values().length];
        try {
            iArr[ItemBackground.ALL_ROUNDED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemBackground.BOTTOM_ROUNDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemBackground.TOP_ROUNDED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ItemBackground.CENTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f28735a = iArr;
    }
}

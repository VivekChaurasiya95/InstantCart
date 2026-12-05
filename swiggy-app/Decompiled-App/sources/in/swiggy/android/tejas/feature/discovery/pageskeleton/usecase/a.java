package in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.DineoutShell.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppType.Toing.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}

package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54401a;

    static {
        int[] iArr = new int[CKToolTipType.values().length];
        try {
            iArr[CKToolTipType.VALUESAVER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CKToolTipType.MENU_DYNAMIC_FILTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CKToolTipType.SRP_FILTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CKToolTipType.MENU_SEARCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f54401a = iArr;
    }
}

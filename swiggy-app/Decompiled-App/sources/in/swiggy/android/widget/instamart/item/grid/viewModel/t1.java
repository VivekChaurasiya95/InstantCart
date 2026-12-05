package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74325a;

    static {
        int[] iArr = new int[CKToolTipType.values().length];
        try {
            iArr[CKToolTipType.GOURMET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CKToolTipType.HANDPICKED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CKToolTipType.MAXSAVERR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CKToolTipType.INSTARUSH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CKToolTipType.SWITCH.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f74325a = iArr;
    }
}

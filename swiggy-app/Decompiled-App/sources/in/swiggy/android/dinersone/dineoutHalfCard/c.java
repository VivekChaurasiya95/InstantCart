package in.swiggy.android.dinersone.dineoutHalfCard;

import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41542a;

    static {
        int[] iArr = new int[HalfCardDisplayType.values().length];
        try {
            iArr[HalfCardDisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HalfCardDisplayType.DISPLAY_TYPE_MX2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f41542a = iArr;
    }
}

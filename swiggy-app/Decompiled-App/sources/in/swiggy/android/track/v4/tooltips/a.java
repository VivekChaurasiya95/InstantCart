package in.swiggy.android.track.v4.tooltips;

import in.swiggy.android.dls.compose.tooltip.ArrowPosition;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f67308a;

    static {
        int[] iArr = new int[ArrowPosition.values().length];
        try {
            iArr[ArrowPosition.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ArrowPosition.END.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ArrowPosition.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f67308a = iArr;
    }
}

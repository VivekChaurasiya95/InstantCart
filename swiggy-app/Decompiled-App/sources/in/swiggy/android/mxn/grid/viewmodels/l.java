package in.swiggy.android.mxn.grid.viewmodels;

import in.swiggy.android.tejas.commons.listing.grid.model.BlockPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIconPosition;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59651a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OverlayIconPosition.values().length];
        try {
            iArr[OverlayIconPosition.POSITION_TOP_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OverlayIconPosition.POSITION_TOP_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OverlayIconPosition.POSITION_BOTTOM_LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[OverlayIconPosition.POSITION_BOTTOM_RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[OverlayIconPosition.POSITION_INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f59651a = iArr;
        int[] iArr2 = new int[BlockPosition.values().length];
        try {
            iArr2[BlockPosition.TOP_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BlockPosition.BOTTOM_CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}

package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4BadgeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53922a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OpenItemV4BadgeType.values().length];
        try {
            iArr[OpenItemV4BadgeType.HANDPICKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OpenItemV4BadgeType.GOURMET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f53922a = iArr;
        int[] iArr2 = new int[ToolTipType.values().length];
        try {
            iArr2[ToolTipType.HANDPICKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ToolTipType.GOURMET.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ToolTipType.MAXSAVERR.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ToolTipType.INSTARUSH.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ToolTipType.SWITCH.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}

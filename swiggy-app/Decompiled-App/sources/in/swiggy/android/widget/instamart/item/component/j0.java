package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.dls.im.componentkit.items.ItemBadgeType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73973a;

    static {
        int[] iArr = new int[ItemBadgeType.values().length];
        try {
            iArr[ItemBadgeType.BADGE_TYPE_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_HANDPICKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_GOURMET.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_INSTA_UPGRADE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_SOURCE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f73973a = iArr;
    }
}

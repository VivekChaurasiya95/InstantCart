package in.swiggy.dls.im.componentkit.items.tooltip;

import in.swiggy.dls.im.componentkit.items.ItemBadgeType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84154a;

    static {
        int[] iArr = new int[ItemBadgeType.values().length];
        try {
            iArr[ItemBadgeType.BADGE_TYPE_HANDPICKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_GOURMET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemBadgeType.BADGE_TYPE_INSTA_UPGRADE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f84154a = iArr;
    }
}

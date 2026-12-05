package in.swiggy.dls.im.componentkit.utils;

import in.swiggy.dls.im.componentkit.items.ItemBadgeType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84339a;

    static {
        int[] iArr = new int[ItemBadgeType.values().length];
        try {
            iArr[ItemBadgeType.BADGE_TYPE_GOURMET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f84339a = iArr;
    }
}

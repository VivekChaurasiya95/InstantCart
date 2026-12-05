package in.swiggy.android.tejas.commons.feature.listing.analytics.helpers;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[IconType.values().length];
        try {
            iArr[IconType.ICON_TYPE_EXPRESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IconType.ICON_TYPE_BOLT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}

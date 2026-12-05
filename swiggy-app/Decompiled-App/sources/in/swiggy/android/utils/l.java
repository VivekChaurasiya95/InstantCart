package in.swiggy.android.utils;

import in.swiggy.android.apputils.deeplink.DeeplinkSource;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f68039a;

    static {
        int[] iArr = new int[DeeplinkSource.values().length];
        try {
            iArr[DeeplinkSource.NORMAL_DEEPLINK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DeeplinkSource.FIREBASE_DYNAMIC_LINK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DeeplinkSource.APP_FLYER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DeeplinkSource.DEEPLINK_ACTIVITY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f68039a = iArr;
    }
}

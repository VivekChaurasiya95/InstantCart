package in.swiggy.android.notificationkit.utils;

import in.swiggy.android.notificationkit.models.PushNotificationType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60459a;

    static {
        int[] iArr = new int[PushNotificationType.values().length];
        try {
            iArr[PushNotificationType.RATINGS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PushNotificationType.AUTOPAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PushNotificationType.CASHBACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PushNotificationType.TRACK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PushNotificationType.HELP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[PushNotificationType.MISCELLANEOUS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[PushNotificationType.LIVE_UPDATE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f60459a = iArr;
    }
}

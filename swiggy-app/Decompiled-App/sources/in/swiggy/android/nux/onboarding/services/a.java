package in.swiggy.android.nux.onboarding.services;

import in.swiggy.android.nux.onboarding.GiftIntrigueLaunchSource;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60893a;

    static {
        int[] iArr = new int[GiftIntrigueLaunchSource.values().length];
        try {
            iArr[GiftIntrigueLaunchSource.NOTIFICATION_PERMISSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GiftIntrigueLaunchSource.SIGNUP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f60893a = iArr;
    }
}

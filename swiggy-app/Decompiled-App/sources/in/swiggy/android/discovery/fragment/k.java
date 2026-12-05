package in.swiggy.android.discovery.fragment;

import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41923a;

    static {
        int[] iArr = new int[IMRatingManager$IMRatingAction.values().length];
        try {
            iArr[IMRatingManager$IMRatingAction.IN_APP_REVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IMRatingManager$IMRatingAction.SHOW_CUSTOM_POPUP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[IMRatingManager$IMRatingAction.SUPPRESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f41923a = iArr;
    }
}

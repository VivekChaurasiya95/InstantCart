package in.swiggy.android.feature.homevideopopup.ui;

import in.swiggy.android.instamart.utils.VideoPopupState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49175a;

    static {
        int[] iArr = new int[VideoPopupState.values().length];
        try {
            iArr[VideoPopupState.HIDE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VideoPopupState.SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[VideoPopupState.TOGGLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f49175a = iArr;
    }
}

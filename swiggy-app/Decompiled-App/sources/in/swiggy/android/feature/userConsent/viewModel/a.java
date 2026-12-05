package in.swiggy.android.feature.userConsent.viewModel;

import in.swiggy.android.feature.userConsent.ui.EventType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50561a;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.CLICK_YES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EventType.CLICK_NO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EventType.CLOSE_POPUP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f50561a = iArr;
    }
}

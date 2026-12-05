package in.swiggy.android.feature.userConsent;

import in.swiggy.android.feature.userConsent.ui.ConsentSnackBarUiState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50542a;

    static {
        int[] iArr = new int[ConsentSnackBarUiState.values().length];
        try {
            iArr[ConsentSnackBarUiState.CONSENT_SHARED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConsentSnackBarUiState.CONSENT_REVOKED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ConsentSnackBarUiState.FAILURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f50542a = iArr;
    }
}

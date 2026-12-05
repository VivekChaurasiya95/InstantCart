package in.swiggy.android.widget.paybill.generation.compose;

import in.swiggy.android.dls.theme.ThemeColorMode;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76126a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f76127c;

    static {
        int[] iArr = new int[BillGenerationUiState.values().length];
        try {
            iArr[BillGenerationUiState.Generate.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BillGenerationUiState.Pending.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BillGenerationUiState.TakingLonger.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BillGenerationUiState.Default.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[BillGenerationUiState.Retry.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[BillGenerationUiState.Received.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f76126a = iArr;
        int[] iArr2 = new int[ThemeColorMode.values().length];
        try {
            iArr2[ThemeColorMode.DineoutDark.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[BillGenerationSecondaryButtonStyle.values().length];
        try {
            iArr3[BillGenerationSecondaryButtonStyle.Icon.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[BillGenerationSecondaryButtonStyle.Text.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        f76127c = iArr3;
    }
}

package in.swiggy.android.widget.presearchquery.compose;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76141a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f76142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f76143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int[] f76144e;

    static {
        int[] iArr = new int[PreSearchQueryWidgetBackground.values().length];
        try {
            iArr[PreSearchQueryWidgetBackground.REMOVAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PreSearchQueryWidgetBackground.DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f76141a = iArr;
        int[] iArr2 = new int[PreSearchQueryPresentation.values().length];
        try {
            iArr2[PreSearchQueryPresentation.V1.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[PreSearchQueryPresentation.V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[PreSearchQueryTitleStyle.values().length];
        try {
            iArr3[PreSearchQueryTitleStyle.V1.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[PreSearchQueryTitleStyle.V2_ALL_CAPS.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        f76142c = iArr3;
        int[] iArr4 = new int[PreSearchQueryLocalIcon.values().length];
        try {
            iArr4[PreSearchQueryLocalIcon.TRENDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr4[PreSearchQueryLocalIcon.RECENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        f76143d = iArr4;
        int[] iArr5 = new int[PreSearchQueryIconTint.values().length];
        try {
            iArr5[PreSearchQueryIconTint.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr5[PreSearchQueryIconTint.SLATE_45.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr5[PreSearchQueryIconTint.SLATE_ALPHA_45.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        f76144e = iArr5;
    }
}

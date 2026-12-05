package in.swiggy.dls.im.componentkit.items.selectButton;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f83996a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[SelectableButtonSize.values().length];
        try {
            iArr[SelectableButtonSize.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SelectableButtonSize.SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f83996a = iArr;
        int[] iArr2 = new int[SelectableButtonState.values().length];
        try {
            iArr2[SelectableButtonState.TEXT_ENABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[SelectableButtonState.TEXT_DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[SelectableButtonState.ICON_ENABLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}

package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class qg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35487a;

    static {
        int[] iArr = new int[MenuMicrophoneOrigin.values().length];
        try {
            iArr[MenuMicrophoneOrigin.Toolbar.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuMicrophoneOrigin.InlineSearch.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuMicrophoneOrigin.SearchPage.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f35487a = iArr;
    }
}

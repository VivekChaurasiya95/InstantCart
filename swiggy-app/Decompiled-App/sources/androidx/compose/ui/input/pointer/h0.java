package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7543a;

    static {
        int[] iArr = new int[PointerEventPass.values().length];
        try {
            iArr[PointerEventPass.Initial.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PointerEventPass.Final.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PointerEventPass.Main.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f7543a = iArr;
    }
}

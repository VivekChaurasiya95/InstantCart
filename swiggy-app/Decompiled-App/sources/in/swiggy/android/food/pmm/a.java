package in.swiggy.android.food.pmm;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51015a;

    static {
        int[] iArr = new int[AiSearchPmmAction.values().length];
        try {
            iArr[AiSearchPmmAction.CTA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiSearchPmmAction.CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiSearchPmmAction.BACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiSearchPmmAction.AUTO_DISMISS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f51015a = iArr;
    }
}

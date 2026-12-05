package in.swiggy.android.contextualtriggerkit.models;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39077a;

    static {
        int[] iArr = new int[TriggerReason.values().length];
        try {
            iArr[TriggerReason.Time.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TriggerReason.Search.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TriggerReason.MenuVisits.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f39077a = iArr;
    }
}

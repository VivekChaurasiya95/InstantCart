package in.swiggy.android.discovery.contextualtrigger.triggers;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41741a;

    static {
        int[] iArr = new int[FloatyOffsetBlockReason.values().length];
        try {
            iArr[FloatyOffsetBlockReason.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FloatyOffsetBlockReason.TrackCrouton.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FloatyOffsetBlockReason.RatingFeedbackCrouton.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f41741a = iArr;
    }
}

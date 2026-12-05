package in.swiggy.android.crosspollination.feature.productexpiryalert.analytics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39163a;

    static {
        int[] iArr = new int[ReminderAnalyticsEventHandler$ReminderType.values().length];
        try {
            iArr[ReminderAnalyticsEventHandler$ReminderType.Claim.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ReminderAnalyticsEventHandler$ReminderType.Expiry.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f39163a = iArr;
    }
}

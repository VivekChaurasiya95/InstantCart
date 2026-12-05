package in.swiggy.android.mxn_common.helpers;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60167a;

    static {
        int[] iArr = new int[ThirdPartyAdsTrackerEventType.values().length];
        try {
            iArr[ThirdPartyAdsTrackerEventType.CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThirdPartyAdsTrackerEventType.IMPRESSION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f60167a = iArr;
    }
}

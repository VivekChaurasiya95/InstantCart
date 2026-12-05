package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34712a;

    static {
        int[] iArr = new int[CollectionLoadingShimmerPolicy.values().length];
        try {
            iArr[CollectionLoadingShimmerPolicy.Hidden.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CollectionLoadingShimmerPolicy.Selected.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CollectionLoadingShimmerPolicy.Gourmet.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f34712a = iArr;
    }
}

package in.swiggy.android.discovery.instamart;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42006a;

    static {
        int[] iArr = new int[InstamartL2PageType.values().length];
        try {
            iArr[InstamartL2PageType.CATEGORY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InstamartL2PageType.COLLECTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42006a = iArr;
    }
}

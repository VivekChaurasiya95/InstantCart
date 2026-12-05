package in.swiggy.android.inappupdate;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53400a;

    static {
        int[] iArr = new int[InAppUpdateType.values().length];
        try {
            iArr[InAppUpdateType.OPTIONAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InAppUpdateType.FORCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f53400a = iArr;
    }
}

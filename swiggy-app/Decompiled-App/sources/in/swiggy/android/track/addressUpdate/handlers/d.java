package in.swiggy.android.track.addressUpdate.handlers;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f66193a;

    static {
        int[] iArr = new int[APIFailureCase.values().length];
        try {
            iArr[APIFailureCase.EDIT_API_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[APIFailureCase.EDIT_ELIGIBILITY_API_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[APIFailureCase.EDIT_NOT_ELIGIBLE_DE_ASSIGNED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[APIFailureCase.EDIT_NOT_ELIGIBLE_FROM_API.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f66193a = iArr;
    }
}

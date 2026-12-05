package in.swiggy.android.nux.onboarding.viewmodel;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60970a;

    static {
        int[] iArr = new int[NameAndEmailFragmentViewModel$Step.values().length];
        try {
            iArr[NameAndEmailFragmentViewModel$Step.BOTH_NAME_AND_EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NameAndEmailFragmentViewModel$Step.ONLY_NAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NameAndEmailFragmentViewModel$Step.ONLY_EMAIL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f60970a = iArr;
    }
}

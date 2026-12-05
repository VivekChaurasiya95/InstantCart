package in.swiggy.android.nux.loginsignup.notificationpermission.model;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60734a;

    static {
        int[] iArr = new int[DialogOptions.values().length];
        try {
            iArr[DialogOptions.ALLOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DialogOptions.DENY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DialogOptions.DISMISS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DialogOptions.NOT_NOW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DialogOptions.DEFAULT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f60734a = iArr;
    }
}

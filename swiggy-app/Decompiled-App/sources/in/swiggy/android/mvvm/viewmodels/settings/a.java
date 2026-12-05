package in.swiggy.android.mvvm.viewmodels.settings;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58218a;

    static {
        int[] iArr = new int[GTMEventsType.values().length];
        try {
            iArr[GTMEventsType.IMPRESSION_EVENTS_FOR_ACCOUNT_DELETION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GTMEventsType.DELETE_ACCOUNT_BUTTON_CLICKED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GTMEventsType.DELETE_ACCOUNT_PROCEED__BUTTON_CLICKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GTMEventsType.DELETE_ACCOUNT_CANCELLED_BUTTON_CLICKED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[GTMEventsType.IMPRESSION_RECONFIRMATION_POPUP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[GTMEventsType.ACCOUNT_DELETION_ERROR_MESSAGE_POPUP.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f58218a = iArr;
    }
}

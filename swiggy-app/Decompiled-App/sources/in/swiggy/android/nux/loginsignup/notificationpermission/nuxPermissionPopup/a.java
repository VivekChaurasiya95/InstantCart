package in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60735a;

    static {
        int[] iArr = new int[NuxNotificationPermissionPopupManager$NotificationPermissionResult.values().length];
        try {
            iArr[NuxNotificationPermissionPopupManager$NotificationPermissionResult.GRANTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NuxNotificationPermissionPopupManager$NotificationPermissionResult.DENIED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f60735a = iArr;
    }
}

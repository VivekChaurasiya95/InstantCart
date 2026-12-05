package in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"in/swiggy/android/nux/loginsignup/notificationpermission/nuxPermissionPopup/NuxNotificationPermissionPopupManager$NotificationPermissionResult", "", "Lin/swiggy/android/nux/loginsignup/notificationpermission/nuxPermissionPopup/NuxNotificationPermissionPopupManager$NotificationPermissionResult;", "<init>", "(Ljava/lang/String;I)V", "GRANTED", "DENIED", "ALREADY_GRANTED", "LAUNCH_FAILED", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum NuxNotificationPermissionPopupManager$NotificationPermissionResult {
    GRANTED,
    DENIED,
    ALREADY_GRANTED,
    LAUNCH_FAILED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}

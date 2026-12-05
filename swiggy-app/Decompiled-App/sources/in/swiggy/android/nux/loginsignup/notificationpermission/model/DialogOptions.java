package in.swiggy.android.nux.loginsignup.notificationpermission.model;

import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/nux/loginsignup/notificationpermission/model/DialogOptions;", "", "<init>", "(Ljava/lang/String;I)V", "ALLOW", "DENY", "DISMISS", "NOT_NOW", "DEFAULT", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DialogOptions {
    ALLOW,
    DENY,
    DISMISS,
    NOT_NOW,
    DEFAULT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}

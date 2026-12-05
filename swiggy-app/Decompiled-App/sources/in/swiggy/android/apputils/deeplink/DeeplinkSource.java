package in.swiggy.android.apputils.deeplink;

import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/apputils/deeplink/DeeplinkSource;", "", "<init>", "(Ljava/lang/String;I)V", "FIREBASE_DYNAMIC_LINK", "APP_FLYER", "NORMAL_DEEPLINK", "DEEPLINK_ACTIVITY", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DeeplinkSource {
    FIREBASE_DYNAMIC_LINK,
    APP_FLYER,
    NORMAL_DEEPLINK,
    DEEPLINK_ACTIVITY;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}

package in.juspay.hypersdk.lifecycle;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lin/juspay/hypersdk/lifecycle/FragmentEvent;", "", PayU3DS2Constants.KEY, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ON_PAUSE", "ON_RESUME", "ON_STOP", "ON_DESTROY", "ON_SAVED_STATE_INSTANCE", "ON_ACTIVITY_RESULT", "ON_REQUEST_PERMISSION_RESULT", "ON_ATTACH", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FragmentEvent {
    ON_PAUSE("onPause"),
    ON_RESUME("onResume"),
    ON_STOP("onStop"),
    ON_DESTROY("onDestroy"),
    ON_SAVED_STATE_INSTANCE("OnSavedStateInstance"),
    ON_ACTIVITY_RESULT("onActivityResult"),
    ON_REQUEST_PERMISSION_RESULT("onRequestPermissionResult"),
    ON_ATTACH("onAttach");


    @NotNull
    private final String key;

    FragmentEvent(String str) {
        this.key = str;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}

package in.swiggy.android.track.v4.network.transformer.pollingv2;

import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.PollingResponse;
import com.swiggy.gandalf.widgets.v2.PollingWidget;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.WidgetInfo;
import in.swiggy.android.tejas.api.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2ErrorChecker;", "Lin/swiggy/android/tejas/api/c;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "<init>", "()V", "t", "", "shouldCheckForErrors", "(Lcom/swiggy/gandalf/widgets/v2/Response;)Z", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackPollingWidgetV2ErrorChecker implements c {
    public static final int $stable = 0;

    @Override // in.swiggy.android.tejas.api.c
    public boolean shouldCheckForErrors(Response t) {
        if (t == null) {
            return false;
        }
        if (t.getFailure() != null) {
            if (!Intrinsics.e(t.getFailure(), new FailureResponse(0, null, null, null, 15, null))) {
                return true;
            }
        }
        if (Intrinsics.e(t.getPolling_widgets(), new PollingWidget(null, 0, null, null, 15, null)) || t.getPolling_widgets() == null) {
            return true;
        }
        PollingResponse polling_widgets = t.getPolling_widgets();
        List<WidgetInfo> widgets = polling_widgets != null ? polling_widgets.getWidgets() : null;
        return widgets == null || widgets.isEmpty();
    }
}

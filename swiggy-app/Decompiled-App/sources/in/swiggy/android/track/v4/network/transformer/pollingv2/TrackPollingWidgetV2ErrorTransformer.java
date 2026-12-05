package in.swiggy.android.track.v4.network.transformer.pollingv2;

import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.PollingResponse;
import com.swiggy.gandalf.widgets.v2.PollingWidget;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.WidgetInfo;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2ErrorTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/commons/error/s;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Response;)Lin/swiggy/android/tejas/commons/error/s;", "Companion", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackPollingWidgetV2ErrorTransformer implements c {
    public static final int $stable = 0;

    @NotNull
    private static final String DEFAULT_ERROR = "default_error";

    @NotNull
    private static final String EMPTY_WIDGETS = "empty_widgets_response";
    private static final int STATUS_CODE_SUCCESS = 200;

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public s transform(@NotNull Response t) {
        List<WidgetInfo> widgets;
        t.getClass();
        if (!Intrinsics.e(t.getFailure(), new FailureResponse(0, null, null, null, 15, null)) && t.getFailure() != null) {
            FailureResponse failure = t.getFailure();
            int error_code = failure != null ? failure.getError_code() : 0;
            FailureResponse failure2 = t.getFailure();
            String error_message = failure2 != null ? failure2.getError_message() : null;
            if (error_message == null) {
                error_message = "";
            }
            return new in.swiggy.android.tejas.commons.error.c(error_code, error_message, t.getTid(), t.getSid());
        }
        if (!Intrinsics.e(t.getPolling_widgets(), new PollingWidget(null, 0, null, null, 15, null)) && t.getPolling_widgets() != null) {
            PollingResponse polling_widgets = t.getPolling_widgets();
            if (polling_widgets == null || (widgets = polling_widgets.getWidgets()) == null) {
                widgets = EmptyList.f87280a;
            }
            if (widgets.isEmpty()) {
                return new q(EMPTY_WIDGETS, 200, t.getTid(), t.getSid(), null, 16);
            }
        }
        return new q(DEFAULT_ERROR, 200, t.getTid(), t.getSid(), null, 16);
    }
}

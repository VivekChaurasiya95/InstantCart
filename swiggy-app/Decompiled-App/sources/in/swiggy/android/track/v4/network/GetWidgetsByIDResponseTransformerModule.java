package in.swiggy.android.track.v4.network;

import in.swiggy.android.tejas.api.c;
import in.swiggy.android.track.v4.network.transformer.GetWidgetsByIDErrorChecker;
import in.swiggy.android.track.v4.network.transformer.GetWidgetsByIDErrorTransformer;
import in.swiggy.android.track.v4.network.transformer.GetWidgetsByIDResponseTransformer;
import in.swiggy.android.track.v4.network.transformer.pollingv2.TrackPollingWidgetV2ErrorChecker;
import in.swiggy.android.track.v4.network.transformer.pollingv2.TrackPollingWidgetV2ErrorTransformer;
import in.swiggy.android.track.v4.network.transformer.pollingv2.TrackPollingWidgetV2Transformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lin/swiggy/android/track/v4/network/GetWidgetsByIDResponseTransformerModule;", "", "Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDResponseTransformer;", "getWidgetsByIDResponseTransformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;", "Lin/swiggy/android/tejas/feature/listing/l;", "bindsGetWidgetsByIDResponseTransformer", "(Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDResponseTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDErrorChecker;", "getWidgetsByIDErrorChecker", "Lin/swiggy/android/tejas/api/c;", "bindsGetWidgetsByIDErrorChecked", "(Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDErrorChecker;)Lin/swiggy/android/tejas/api/c;", "Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDErrorTransformer;", "getWidgetsByIDErrorTransformer", "Lin/swiggy/android/tejas/commons/error/s;", "bindsGetWidgetsByIDErrorTransformer", "(Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDErrorTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2Transformer;", "trackPollingWidgetV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Response;", "bindTrackPollingWidgetV2Transformer", "(Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2Transformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2ErrorChecker;", "trackPollingWidgetV2ErrorChecker", "bindTrackPollingWidgetV2ErrorChecker", "(Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2ErrorChecker;)Lin/swiggy/android/tejas/api/c;", "Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2ErrorTransformer;", "trackPollingWidgetV2ErrorTransformer", "bindTrackPollingWidgetV2ErrorTransformer", "(Lin/swiggy/android/track/v4/network/transformer/pollingv2/TrackPollingWidgetV2ErrorTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface GetWidgetsByIDResponseTransformerModule {
    @NotNull
    c bindTrackPollingWidgetV2ErrorChecker(@NotNull TrackPollingWidgetV2ErrorChecker trackPollingWidgetV2ErrorChecker);

    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindTrackPollingWidgetV2ErrorTransformer(@NotNull TrackPollingWidgetV2ErrorTransformer trackPollingWidgetV2ErrorTransformer);

    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindTrackPollingWidgetV2Transformer(@NotNull TrackPollingWidgetV2Transformer trackPollingWidgetV2Transformer);

    @NotNull
    c bindsGetWidgetsByIDErrorChecked(@NotNull GetWidgetsByIDErrorChecker getWidgetsByIDErrorChecker);

    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindsGetWidgetsByIDErrorTransformer(@NotNull GetWidgetsByIDErrorTransformer getWidgetsByIDErrorTransformer);

    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindsGetWidgetsByIDResponseTransformer(@NotNull GetWidgetsByIDResponseTransformer getWidgetsByIDResponseTransformer);
}

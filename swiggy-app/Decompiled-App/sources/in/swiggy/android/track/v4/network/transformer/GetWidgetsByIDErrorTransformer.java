package in.swiggy.android.track.v4.network.transformer;

import com.swiggy.sf.foundation.gateway.v1.GetWidgetsByIDResponse;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDErrorTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;", "Lin/swiggy/android/tejas/commons/error/s;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;)Lin/swiggy/android/tejas/commons/error/s;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetWidgetsByIDErrorTransformer implements c {
    public static final int $stable = 0;

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public s transform(@NotNull GetWidgetsByIDResponse t) {
        t.getClass();
        if (t.equals(new GetWidgetsByIDResponse(null, null, 3, null)) || t.getWidgets().isEmpty()) {
            return new q("defaultFailure", null, null, null, null, 30);
        }
        return null;
    }
}

package in.swiggy.android.track.v4.network.transformer;

import com.swiggy.sf.foundation.gateway.v1.GetWidgetsByIDResponse;
import com.swiggy.sf.foundation.gateway.v1.WidgetInfo;
import in.swiggy.android.tejas.api.c;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDErrorChecker;", "Lin/swiggy/android/tejas/api/c;", "Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;", "<init>", "()V", "t", "", "shouldCheckForErrors", "(Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;)Z", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetWidgetsByIDErrorChecker implements c {
    public static final int $stable = 0;

    @Override // in.swiggy.android.tejas.api.c
    public boolean shouldCheckForErrors(GetWidgetsByIDResponse t) {
        List<WidgetInfo> widgets;
        return (t != null && t.equals(new GetWidgetsByIDResponse(null, null, 3, null))) || !(t == null || (widgets = t.getWidgets()) == null || !widgets.isEmpty());
    }
}

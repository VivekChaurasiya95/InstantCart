package in.swiggy.android.track.v4.network.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.PollingWidget;
import com.swiggy.sf.foundation.gateway.v1.GetWidgetsByIDResponse;
import com.swiggy.sf.foundation.gateway.v1.WidgetInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.tejas.feature.trackv4.d;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/track/v4/network/transformer/GetWidgetsByIDResponseTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;", "Lin/swiggy/android/tejas/feature/listing/l;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;)Lin/swiggy/android/tejas/feature/listing/l;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetWidgetsByIDResponseTransformer implements c {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public l transform(@NotNull GetWidgetsByIDResponse t) {
        t.getClass();
        ArrayList arrayList = new ArrayList();
        for (WidgetInfo widgetInfo : t.getWidgets()) {
            if (widgetInfo.getCard() != null) {
                Card card = widgetInfo.getCard();
                card.getClass();
                AnyMessage card2 = card.getCard();
                if ((card2 != null ? (PollingWidget) card2.unpackOrNull(PollingWidget.ADAPTER) : null) != null) {
                    PollingWidget pollingWidget = (PollingWidget) card2.unpack(PollingWidget.ADAPTER);
                    arrayList.add(new d(pollingWidget.getInfo() != null ? pollingWidget.getInfo() : null, pollingWidget.getId(), pollingWidget.getUpdate_interval_seconds()));
                }
            } else {
                arrayList.add(new d(new AnyMessage("", null == true ? 1 : 0, 2, null == true ? 1 : 0), widgetInfo.getWidget_id(), 0));
            }
        }
        return new l(arrayList, null, null, 0, null, null, false, false, null, 4022);
    }
}

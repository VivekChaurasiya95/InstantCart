package in.swiggy.android.tejas.feature.timeline;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import io.reactivex.d;
import io.reactivex.internal.operators.flowable.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final in.swiggy.android.tejas.c dashAPI;

    @NotNull
    private final c transformer;

    public b(in.swiggy.android.tejas.c cVar, c cVar2) {
        this.dashAPI = cVar;
        this.transformer = cVar2;
    }

    public static in.swiggy.android.tejas.commons.api.models.a a(b bVar, in.swiggy.android.tejas.commons.api.models.a aVar) {
        TimelineResponseData timelineResponseDataA;
        aVar.getClass();
        Integer errorCode = aVar.getErrorCode();
        Integer statusCode = aVar.getStatusCode();
        String statusTitle = aVar.getStatusTitle();
        String statusMessage = aVar.getStatusMessage();
        String tid = aVar.getTid();
        String sid = aVar.getSid();
        TimelineResponseData timelineResponseData = (TimelineResponseData) aVar.getData();
        if (timelineResponseData != null) {
            bVar.transformer.getClass();
            timelineResponseDataA = c.a(timelineResponseData);
        } else {
            timelineResponseDataA = null;
        }
        return new in.swiggy.android.tejas.commons.api.models.a(errorCode, statusCode, statusTitle, statusMessage, tid, sid, timelineResponseDataA);
    }

    public static in.swiggy.android.tejas.commons.api.models.a b(b bVar, in.swiggy.android.tejas.commons.api.models.a aVar) {
        TimelineResponseData timelineResponseDataA;
        aVar.getClass();
        Integer errorCode = aVar.getErrorCode();
        Integer statusCode = aVar.getStatusCode();
        String statusTitle = aVar.getStatusTitle();
        String statusMessage = aVar.getStatusMessage();
        String tid = aVar.getTid();
        String sid = aVar.getSid();
        TimelineResponseData timelineResponseData = (TimelineResponseData) aVar.getData();
        if (timelineResponseData != null) {
            bVar.transformer.getClass();
            timelineResponseDataA = c.a(timelineResponseData);
        } else {
            timelineResponseDataA = null;
        }
        return new in.swiggy.android.tejas.commons.api.models.a(errorCode, statusCode, statusTitle, statusMessage, tid, sid, timelineResponseDataA);
    }

    public final z c(Long l2, String str, String str2) {
        str.getClass();
        str2.getClass();
        d<in.swiggy.android.tejas.commons.api.models.a<TimelineResponseData>> dVarD = this.dashAPI.d(str, str2, l2, APIConstants.TXN_S2S_FLOW_VALUE, null);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(20, new a(this, 0));
        dVarD.getClass();
        return new z(dVarD, aVar);
    }

    public final z d(String str, Long l2) {
        str.getClass();
        d<in.swiggy.android.tejas.commons.api.models.a<TimelineResponseData>> dVarA = this.dashAPI.a(str, l2, APIConstants.TXN_S2S_FLOW_VALUE, null);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(21, new a(this, 1));
        dVarA.getClass();
        return new z(dVarA, aVar);
    }
}

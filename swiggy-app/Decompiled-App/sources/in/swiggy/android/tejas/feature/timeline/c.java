package in.swiggy.android.tejas.feature.timeline;

import in.swiggy.android.tejas.feature.timeline.model.DashAction;
import in.swiggy.android.tejas.feature.timeline.model.ErrorResponseData;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    public static TimelineResponseData a(TimelineResponseData timelineResponseData) {
        timelineResponseData.getClass();
        Long updatedAt = timelineResponseData.getUpdatedAt();
        String orderJobId = timelineResponseData.getOrderJobId();
        String orderId = timelineResponseData.getOrderId();
        String orderGroupId = timelineResponseData.getOrderGroupId();
        ErrorResponseData errorResponse = timelineResponseData.getErrorResponse();
        String shareableUrl = timelineResponseData.getShareableUrl();
        HeaderInfo headerInfo = timelineResponseData.getHeaderInfo();
        ArrayList arrayList = new ArrayList();
        List<TimelineState> timelineState = timelineResponseData.getTimelineState();
        if (timelineState != null) {
            for (TimelineState timelineState2 : timelineState) {
                if (Intrinsics.e(timelineState2.getStatus(), "ACTIVE")) {
                    OrderInfo orderInfo = timelineResponseData.getOrderInfo();
                    if (!Intrinsics.e(orderInfo != null ? orderInfo.getStatus() : null, "DELIVERY_DELIVERED")) {
                        OrderInfo orderInfo2 = timelineResponseData.getOrderInfo();
                        if (!Intrinsics.e(orderInfo2 != null ? orderInfo2.getStatus() : null, "CANCELLED")) {
                            arrayList.add(timelineState2);
                        }
                    }
                    MetaInfo meta = timelineState2.getMeta();
                    MetaInfo meta2 = timelineState2.getMeta();
                    List actionList = meta2 != null ? meta2.getActionList() : null;
                    if (actionList == null || actionList.isEmpty()) {
                        OrderInfo orderInfo3 = timelineResponseData.getOrderInfo();
                        meta = meta != null ? MetaInfo.a(meta, Intrinsics.e(orderInfo3 != null ? orderInfo3.getStatus() : null, "DELIVERY_DELIVERED") ? a0.j(new DashAction(DashAction.TITLE_DEFAULT_1, DashAction.ACTION_CALL_PARTNER, DashAction.SUB_TITLE_DEFAULT_1), new DashAction(DashAction.TITLE_DEFAULT_2, DashAction.ACTION_TYPE_DELIVERED_CLOSE, DashAction.SUB_TITLE_DEFAULT_2)) : z.c(new DashAction(DashAction.TITLE_DEFAULT_3, DashAction.ACTION_TYPE_CANCELLED_CLOSE, DashAction.SUB_TITLE_DEFAULT_3))) : null;
                    }
                    arrayList.add(TimelineState.a(timelineState2, meta));
                } else {
                    arrayList.add(timelineState2);
                }
            }
        }
        return new TimelineResponseData(updatedAt, orderJobId, orderId, orderGroupId, arrayList, timelineResponseData.getOrderInfo(), headerInfo, errorResponse, shareableUrl, timelineResponseData.getHelpBulletText());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((TimelineResponseData) obj);
    }
}

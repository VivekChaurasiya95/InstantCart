package in.swiggy.android.tejas.feature.menu.header.transformer;

import com.swiggy.presentation.food.v2.FeeDetails;
import com.swiggy.presentation.food.v2.GeneralCommunication;
import com.swiggy.presentation.food.v2.NearestOutletNudge;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import com.swiggy.presentation.food.v2.RestaurantSla;
import com.swiggy.presentation.food.v2.SiblingOutletInfo;
import com.swiggy.presentation.food.v2.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textMessageTransformer;

    public c(in.swiggy.android.tejas.feature.menu.orderability.transformer.c cVar) {
        this.textMessageTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FastestOutletViewType fastestOutletViewTypeValueOf;
        TextMessage textMessage;
        TextMessage textMessage2;
        RestaurantInfo sibling_outlet;
        RestaurantSla sla;
        String sla_string;
        RestaurantInfo sibling_outlet2;
        String area_name;
        RestaurantInfo sibling_outlet3;
        RestaurantSla sla2;
        RestaurantInfo sibling_outlet4;
        FeeDetails fee_details;
        RestaurantInfo sibling_outlet5;
        RestaurantSla sla3;
        RestaurantInfo sibling_outlet6;
        NearestOutletNudge nearestOutletNudge = (NearestOutletNudge) obj;
        nearestOutletNudge.getClass();
        String id = null;
        if (Intrinsics.e(nearestOutletNudge, new NearestOutletNudge(null, null, null, null, 15, null))) {
            return null;
        }
        com.swiggy.presentation.food.v2.FastestOutletViewType fastest_outlet_view_type = nearestOutletNudge.getFastest_outlet_view_type();
        try {
            if (fastest_outlet_view_type != null) {
                fastestOutletViewTypeValueOf = FastestOutletViewType.valueOf(fastest_outlet_view_type instanceof com.swiggy.presentation.food.v2.FastestOutletViewType.Unrecognized ? "UNRECOGNIZED" : fastest_outlet_view_type.toString());
            } else {
                fastestOutletViewTypeValueOf = FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID;
            }
        } catch (Exception unused) {
            fastestOutletViewTypeValueOf = FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID;
        }
        FastestOutletViewType fastestOutletViewType = fastestOutletViewTypeValueOf;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textMessageTransformer;
        GeneralCommunication nearest_outlet_comms = nearestOutletNudge.getNearest_outlet_comms();
        if (nearest_outlet_comms == null || (textMessage = nearest_outlet_comms.getTitle()) == null) {
            textMessage = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage3 = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar.transform(textMessage);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textMessageTransformer;
        GeneralCommunication nearest_outlet_comms2 = nearestOutletNudge.getNearest_outlet_comms();
        if (nearest_outlet_comms2 == null || (textMessage2 = nearest_outlet_comms2.getSub_title()) == null) {
            textMessage2 = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage4 = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar2.transform(textMessage2);
        SiblingOutletInfo nearest_outlet_info = nearestOutletNudge.getNearest_outlet_info();
        if (nearest_outlet_info != null && (sibling_outlet6 = nearest_outlet_info.getSibling_outlet()) != null) {
            id = sibling_outlet6.getId();
        }
        String str = id;
        SiblingOutletInfo nearest_outlet_info2 = nearestOutletNudge.getNearest_outlet_info();
        int delivery_time = (nearest_outlet_info2 == null || (sibling_outlet5 = nearest_outlet_info2.getSibling_outlet()) == null || (sla3 = sibling_outlet5.getSla()) == null) ? 0 : sla3.getDelivery_time();
        SiblingOutletInfo nearest_outlet_info3 = nearestOutletNudge.getNearest_outlet_info();
        float last_mile_travel = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Float fValueOf = Float.valueOf(((nearest_outlet_info3 == null || (sibling_outlet4 = nearest_outlet_info3.getSibling_outlet()) == null || (fee_details = sibling_outlet4.getFee_details()) == null) ? 0.0f : fee_details.getTotal_fee()) / 100.0f);
        SiblingOutletInfo nearest_outlet_info4 = nearestOutletNudge.getNearest_outlet_info();
        if (nearest_outlet_info4 != null && (sibling_outlet3 = nearest_outlet_info4.getSibling_outlet()) != null && (sla2 = sibling_outlet3.getSla()) != null) {
            last_mile_travel = sla2.getLast_mile_travel();
        }
        float f2 = last_mile_travel;
        SiblingOutletInfo nearest_outlet_info5 = nearestOutletNudge.getNearest_outlet_info();
        String str2 = (nearest_outlet_info5 == null || (sibling_outlet2 = nearest_outlet_info5.getSibling_outlet()) == null || (area_name = sibling_outlet2.getArea_name()) == null) ? "" : area_name;
        SiblingOutletInfo nearest_outlet_info6 = nearestOutletNudge.getNearest_outlet_info();
        return new FasterOutletBanner(fastestOutletViewType, textMessage3, textMessage4, str, delivery_time, fValueOf, f2, str2, (nearest_outlet_info6 == null || (sibling_outlet = nearest_outlet_info6.getSibling_outlet()) == null || (sla = sibling_outlet.getSla()) == null || (sla_string = sla.getSla_string()) == null) ? "" : sla_string);
    }
}

package in.swiggy.android.tejas.feature.menu.orderability.transformer;

import com.swiggy.presentation.food.v2.CommsStyling;
import com.swiggy.presentation.food.v2.CustomIcon;
import com.swiggy.presentation.food.v2.OrderabilityCommunication;
import com.swiggy.presentation.food.v2.TextMessage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c customIconTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textMessageTransformer;

    public b(c cVar, a aVar) {
        this.textMessageTransformer = cVar;
        this.customIconTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        orderabilityCommunication.getClass();
        if (Intrinsics.e(orderabilityCommunication, new OrderabilityCommunication(null, null, null, null, false, false, null, null, 255, null))) {
            return null;
        }
        CommsStyling comms_styling = orderabilityCommunication.getComms_styling();
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.CommsStyling commsStyling = (Intrinsics.e(comms_styling, new CommsStyling(null, null, null, null, null, null, 63, null)) || comms_styling == null) ? null : new in.swiggy.android.tejas.commons.feature.menu.orderability.model.CommsStyling(comms_styling.getSla_text_colour(), comms_styling.getSla_icon(), comms_styling.getFree_delivery_text_color(), comms_styling.getOffer_text_color(), comms_styling.getOffer_background_image());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textMessageTransformer;
        TextMessage title = orderabilityCommunication.getTitle();
        if (title == null) {
            title = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar.transform(title);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textMessageTransformer;
        TextMessage sub_title = orderabilityCommunication.getSub_title();
        if (sub_title == null) {
            sub_title = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage2 = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar2.transform(sub_title);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.textMessageTransformer;
        TextMessage message = orderabilityCommunication.getMessage();
        if (message == null) {
            message = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage3 = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar3.transform(message);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.customIconTransformer;
        CustomIcon custom_icon = orderabilityCommunication.getCustom_icon();
        if (custom_icon == null) {
            custom_icon = new CustomIcon(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication(textMessage, textMessage2, textMessage3, (in.swiggy.android.tejas.commons.feature.menu.orderability.model.CustomIcon) cVar4.transform(custom_icon), orderabilityCommunication.getShow_raining_nudge(), commsStyling);
    }
}

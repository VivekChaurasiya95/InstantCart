package in.swiggy.android.tejas.feature.menu.cartreject.transformer;

import com.swiggy.presentation.food.v2.OrderabilityCommunication;
import com.swiggy.presentation.food.v2.PopUpCrouton;
import com.swiggy.presentation.food.v2.PopUpMessage;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c orderabilityCommsTransformer;

    @NotNull
    private final c popUpMessageTransformer;

    public a(in.swiggy.android.tejas.feature.menu.orderability.transformer.b bVar, b bVar2) {
        this.orderabilityCommsTransformer = bVar;
        this.popUpMessageTransformer = bVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpCrouton popUpCrouton = (PopUpCrouton) obj;
        popUpCrouton.getClass();
        if (popUpCrouton.equals(new PopUpCrouton(null, null, null, null, 15, null))) {
            return null;
        }
        c cVar = this.orderabilityCommsTransformer;
        OrderabilityCommunication orderability_communication = popUpCrouton.getOrderability_communication();
        if (orderability_communication == null) {
            orderability_communication = new OrderabilityCommunication(null, null, null, null, false, false, null, null, 255, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication orderabilityCommunication = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication) cVar.transform(orderability_communication);
        c cVar2 = this.popUpMessageTransformer;
        PopUpMessage pop_up_message = popUpCrouton.getPop_up_message();
        if (pop_up_message == null) {
            pop_up_message = new PopUpMessage(null, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.feature.menu.cartreject.model.b(new in.swiggy.android.tejas.feature.menu.cartreject.model.a(orderabilityCommunication, (in.swiggy.android.tejas.feature.menu.cartreject.model.c) cVar2.transform(pop_up_message)));
    }
}

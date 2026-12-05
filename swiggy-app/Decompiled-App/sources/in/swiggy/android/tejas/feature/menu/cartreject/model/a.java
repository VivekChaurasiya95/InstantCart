package in.swiggy.android.tejas.feature.menu.cartreject.model;

import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final OrderabilityCommunication orderabilityComms;
    private final c popUpMessage;

    public a(OrderabilityCommunication orderabilityCommunication, c cVar) {
        this.orderabilityComms = orderabilityCommunication;
        this.popUpMessage = cVar;
    }

    public final c a() {
        return this.popUpMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.orderabilityComms, aVar.orderabilityComms) && Intrinsics.e(this.popUpMessage, aVar.popUpMessage);
    }

    public final int hashCode() {
        OrderabilityCommunication orderabilityCommunication = this.orderabilityComms;
        int iHashCode = (orderabilityCommunication == null ? 0 : orderabilityCommunication.hashCode()) * 31;
        c cVar = this.popUpMessage;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "PopUpCrouton(orderabilityComms=" + this.orderabilityComms + ", popUpMessage=" + this.popUpMessage + ")";
    }

    public a() {
        this(null, null);
    }
}

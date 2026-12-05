package in.swiggy.android.dish.pdp.views;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PdpFooterViewModel$addButtonDataModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Restaurant restaurant;
        b bVar = (b) this.receiver;
        MenuComboItem menuComboItem = bVar.f43792l;
        if (menuComboItem != null && (restaurant = bVar.f43793m) != null) {
            Function1 function1 = bVar.q;
            if (function1 != null) {
                function1.invoke(bVar.f43790j.b == 0 ? "click-meal-item-add" : "click-meal-item-increment");
            }
            in.swiggy.android.cartkit.interfaces.a aVar = bVar.r;
            if (aVar == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            aVar.d(menuComboItem, restaurant, MenuItem.NON_VEG);
        }
        return Unit.f87273a;
    }
}

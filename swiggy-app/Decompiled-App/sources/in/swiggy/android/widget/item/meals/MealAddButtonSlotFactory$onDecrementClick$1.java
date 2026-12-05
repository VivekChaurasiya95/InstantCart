package in.swiggy.android.widget.item.meals;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MealAddButtonSlotFactory$onDecrementClick$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        b bVar = (b) this.receiver;
        Restaurant restaurant = bVar.f74509h;
        in.swiggy.android.cartkit.interfaces.a aVar = bVar.b;
        ArrayList arrayList = bVar.f74511j;
        MenuComboItem menuComboItem = bVar.f74512k;
        if (!bVar.o && (menuComboItem != null || CollectionsKt.p0(arrayList) != null)) {
            bVar.f74506e.invoke("click-meal-item-decrement");
            if (menuComboItem != null) {
                aVar.g(menuComboItem, restaurant, MenuItem.NON_VEG);
            } else {
                MenuItem menuItem = (MenuItem) CollectionsKt.p0(arrayList);
                if (menuItem != null) {
                    aVar.e(menuItem, restaurant, menuItem.r());
                }
            }
            ICartService iCartService = bVar.f74513l;
            if (bVar.f74507f && (cart = iCartService.getCart()) != null) {
                cart.H(bVar.f74510i);
                iCartService.save();
            }
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HorizontalMenuItemComposeViewModel$init$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.listingkit.handlers.a aVar;
        String string;
        e eVar = (e) this.receiver;
        q0 q0Var = eVar.f73138f;
        j jVar = eVar.f73134a;
        ListingMenuItem listingMenuItem = jVar.f73160a;
        if (!eVar.f73145m) {
            int iIntValue = ((Number) q0Var.getValue()).intValue();
            a aVar2 = eVar.b;
            MenuItem menuItem = listingMenuItem.getMenuItem();
            Restaurant restaurant = jVar.b;
            menuItem.getClass();
            int iC0 = aVar2.d(restaurant).getCart().c0(menuItem);
            a aVar3 = eVar.f73135c;
            MenuItem menuItem2 = listingMenuItem.getMenuItem();
            in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) aVar3.f73123c;
            menuItem2.getClass();
            if (iIntValue != iC0) {
                if (iIntValue < iC0 && iC0 == 1) {
                    string = kVar.getString(k.horizontal_menu_item_added_short);
                } else if (iIntValue < iC0) {
                    string = kVar.d(k.horizontal_menu_item_added_description, menuItem2.mName, Integer.valueOf(iC0));
                } else {
                    string = iC0 == 0 ? kVar.getString(k.horizontal_menu_item_removed_short) : kVar.d(k.horizontal_menu_item_removed_description, menuItem2.mName, Integer.valueOf(iC0));
                }
                ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar3.b)).M(a.class, string);
            }
            q0Var.l(null, Integer.valueOf(iC0));
            if (iC0 > 0 && (aVar = eVar.f73141i) != null) {
                in.swiggy.android.analytics.attribution.b bVar = jVar.f73164f;
                if (bVar != null) {
                    eVar.f73137e.k(bVar);
                }
                aVar.Q0(eVar.f73142j);
            }
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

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
final /* synthetic */ class HorizontalMenuItemV2ComposeViewModel$init$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.listingkit.handlers.a aVar;
        String string;
        f fVar = (f) this.receiver;
        q0 q0Var = fVar.f73270f;
        k kVar = fVar.f73266a;
        ListingMenuItem listingMenuItem = kVar.f73292a;
        if (!fVar.n) {
            int iIntValue = ((Number) q0Var.getValue()).intValue();
            com.airbnb.lottie.network.f fVar2 = fVar.b;
            MenuItem menuItem = listingMenuItem.getMenuItem();
            Restaurant restaurant = kVar.b;
            menuItem.getClass();
            int iC0 = fVar2.p(restaurant).getCart().c0(menuItem);
            a aVar2 = fVar.f73267c;
            MenuItem menuItem2 = listingMenuItem.getMenuItem();
            in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) aVar2.b;
            menuItem2.getClass();
            if (iIntValue != iC0) {
                if (iIntValue < iC0 && iC0 == 1) {
                    string = kVar2.getString(l.horizontal_menu_item_v2_added_short);
                } else if (iIntValue < iC0) {
                    string = kVar2.d(l.horizontal_menu_item_v2_added_description, menuItem2.mName, Integer.valueOf(iC0));
                } else {
                    string = iC0 == 0 ? kVar2.getString(l.horizontal_menu_item_v2_removed_short) : kVar2.d(l.horizontal_menu_item_v2_removed_description, menuItem2.mName, Integer.valueOf(iC0));
                }
                ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.f73254a)).M(a.class, string);
            }
            q0Var.l(null, Integer.valueOf(iC0));
            if (iC0 > 0 && (aVar = fVar.f73273i) != null) {
                in.swiggy.android.analytics.attribution.b bVar = kVar.f73296f;
                if (bVar != null) {
                    fVar.f73269e.k(bVar);
                }
                aVar.Q0(fVar.f73274j);
            }
        }
        return Unit.f87273a;
    }
}

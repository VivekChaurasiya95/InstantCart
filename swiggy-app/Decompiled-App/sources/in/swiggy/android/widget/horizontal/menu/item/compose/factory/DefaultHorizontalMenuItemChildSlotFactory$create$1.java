package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultHorizontalMenuItemChildSlotFactory$create$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        e eVar = (e) this.receiver;
        q0 q0Var = eVar.f73138f;
        x xVar = (x) eVar.b.f73123c;
        j jVar = eVar.f73134a;
        ListingMenuItem listingMenuItem = jVar.f73160a;
        Restaurant restaurant = jVar.b;
        if (!eVar.f73145m) {
            if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.compose.kit.d.f73177a)) {
                eVar.c(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.compose.kit.f.f73179a)) {
                eVar.c("item_info");
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.compose.kit.a.f73174a)) {
                eVar.a();
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.compose.kit.e.f73178a)) {
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                if (iIntValue == 0) {
                    eVar.a();
                } else {
                    eVar.b(Integer.valueOf(iIntValue + 1), "click-item-increment");
                    MenuItem menuItem = listingMenuItem.getMenuItem();
                    menuItem.getClass();
                    restaurant.getClass();
                    xVar.j(menuItem, restaurant, MenuItem.NON_VEG);
                }
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.compose.kit.b.f73175a)) {
                eVar.b(Integer.valueOf(((Number) q0Var.getValue()).intValue() - 1), "click-item-decrement");
                MenuItem menuItem2 = listingMenuItem.getMenuItem();
                menuItem2.getClass();
                restaurant.getClass();
                xVar.e(menuItem2, restaurant, MenuItem.NON_VEG);
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.compose.kit.c.f73176a)) {
                HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
                AnalyticsData analyticsData = jVar.f73162d;
                if (analyticsData != null) {
                    in.swiggy.android.analytics.interfaces.a aVar = eVar.f73137e;
                    aVar.d(aVar.v(9999, analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) eVar.f73135c.b)).H()), analyticsData.getExtraData()));
                    in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f73137e;
                    aVar2.d(aVar2.s(analyticsData.getScreenName(), "click-cart-button", restaurant.mId, 9999, "item_list", analyticsData.getExtraData()));
                }
                in.swiggy.android.listingkit.interfaces.k.v(xVar, "web_cart", null, mapE, 2);
            }
        }
        return Unit.f87273a;
    }
}

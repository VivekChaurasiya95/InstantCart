package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import androidx.compose.foundation.pager.h0;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.rig.compose.factory.g0;
import in.swiggy.android.widget.rig.compose.factory.k;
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
final /* synthetic */ class DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String clickObjectName;
        Integer position;
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        f fVar = (f) this.receiver;
        q0 q0Var = fVar.f73399g;
        AnalyticsData analyticsData = fVar.f73398f;
        m mVar = fVar.b;
        x xVar = (x) mVar.f57184c;
        h hVar = fVar.f73394a;
        ListingMenuItem listingMenuItem = hVar.f73408c;
        Restaurant restaurant = hVar.f73409d;
        if (!fVar.f73404l) {
            if (bVar.equals(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.c.f73422a)) {
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click_mux_widget_item";
                }
                fVar.d((analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue(), clickObjectName);
                in.swiggy.android.widget.rig.compose.factory.a aVar = hVar.p.f73406a;
                MenuItem menuItem = listingMenuItem.getMenuItem();
                menuItem.getClass();
                int iC0 = mVar.m(restaurant).getCart().c0(menuItem);
                AnalyticsData analyticsData2 = fVar.f73398f;
                AnalyticsData analyticsData3 = hVar.f73411f;
                h0 h0Var = new h0(fVar, iC0, 17);
                restaurant.getClass();
                k kVar = ((in.swiggy.android.widget.rig.compose.factory.q0) aVar.b).f77568j;
                g0 g0Var = kVar.f77520a;
                in.swiggy.android.widget.rig.compose.factory.m mVar2 = kVar.b;
                if (((Boolean) g0Var.f77505c.invoke()).booleanValue()) {
                    mVar2.p.m(new in.swiggy.android.widget.rig.compose.factory.g(listingMenuItem, null, analyticsData2, analyticsData3, restaurant, null, new in.swiggy.android.widget.menu.filter.badge.compose.b(10, g0Var, h0Var), false));
                }
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.a.f73420a)) {
                fVar.a();
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.e.f73424a)) {
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                if (iIntValue == 0) {
                    fVar.a();
                } else {
                    fVar.d(iIntValue + 1, "click-item-increment");
                    MenuItem menuItem2 = listingMenuItem.getMenuItem();
                    menuItem2.getClass();
                    restaurant.getClass();
                    String strR = menuItem2.r();
                    strR.getClass();
                    xVar.j(menuItem2, restaurant, strR);
                }
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.b.f73421a)) {
                fVar.d(((Number) q0Var.getValue()).intValue() - 1, "click-item-decrement");
                MenuItem menuItem3 = listingMenuItem.getMenuItem();
                menuItem3.getClass();
                restaurant.getClass();
                String strR2 = menuItem3.r();
                strR2.getClass();
                xVar.e(menuItem3, restaurant, strR2);
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.d.f73423a)) {
                if (analyticsData != null) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f73397e;
                    aVar2.d(aVar2.t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) fVar.f73395c.b)).H()), 9999));
                    in.swiggy.android.analytics.interfaces.a aVar3 = fVar.f73397e;
                    aVar3.d(aVar3.f(9999, analyticsData.getScreenName(), "click-cart-button", restaurant.mId, "item_list"));
                }
                in.swiggy.android.listingkit.interfaces.k.v(xVar, "web_cart", null, p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility")), 2);
            }
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import java.util.Map;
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
final /* synthetic */ class DefaultHorizontalMenuItemV2ChildSlotFactory$create$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        AnalyticsData analyticsDataCopyWithModifiedContext;
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        f fVar = (f) this.receiver;
        q0 q0Var = fVar.f73270f;
        x xVar = (x) fVar.b.f14457c;
        k kVar = fVar.f73266a;
        AnalyticsData analyticsData = kVar.f73294d;
        Restaurant restaurant = kVar.b;
        ListingMenuItem listingMenuItem = kVar.f73292a;
        if (!fVar.n) {
            if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.d.f73307a)) {
                fVar.c(analyticsData != null ? analyticsData.getPosition() : null, kVar.o ? "click-item-image-ad" : "click-item-image");
                g gVar = fVar.f73272h;
                if (gVar != null) {
                    Restaurant restaurant2 = kVar.b;
                    AnalyticsData analyticsDataCopyWithModifiedClickObjectName = (analyticsData == null || (analyticsDataCopyWithModifiedContext = analyticsData.copyWithModifiedContext(fVar.f73268d.m(kVar, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE))) == null) ? null : analyticsDataCopyWithModifiedContext.copyWithModifiedClickObjectName("click-item");
                    Map map = kVar.f73298h;
                    gVar.o(new h(listingMenuItem, restaurant2, analyticsDataCopyWithModifiedClickObjectName, map != null ? new HashMap(map) : null, kVar.f73299i, kVar.f73295e, (!kVar.n || (str = kVar.b.adTrackingID) == null || str.length() == 0) ? false : true));
                }
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.a.f73304a)) {
                fVar.a();
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.e.f73308a)) {
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                if (iIntValue == 0) {
                    fVar.a();
                } else {
                    fVar.c(Integer.valueOf(iIntValue + 1), "click-item-increment");
                    MenuItem menuItem = listingMenuItem.getMenuItem();
                    menuItem.getClass();
                    restaurant.getClass();
                    xVar.j(menuItem, restaurant, MenuItem.NON_VEG);
                }
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.b.f73305a)) {
                fVar.c(Integer.valueOf(((Number) q0Var.getValue()).intValue() - 1), "click-item-decrement");
                MenuItem menuItem2 = listingMenuItem.getMenuItem();
                menuItem2.getClass();
                restaurant.getClass();
                xVar.e(menuItem2, restaurant, MenuItem.NON_VEG);
            } else if (bVar.equals(in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.c.f73306a)) {
                HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
                if (analyticsData != null) {
                    in.swiggy.android.analytics.interfaces.a aVar = fVar.f73269e;
                    aVar.d(aVar.v(9999, analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) fVar.f73267c.f73254a)).H()), analyticsData.getExtraData()));
                    in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f73269e;
                    aVar2.d(aVar2.s(analyticsData.getScreenName(), "click-cart-button", restaurant.mId, 9999, "item_list", analyticsData.getExtraData()));
                }
                in.swiggy.android.listingkit.interfaces.k.v(xVar, "web_cart", null, mapE, 2);
            }
        }
        return Unit.f87273a;
    }
}

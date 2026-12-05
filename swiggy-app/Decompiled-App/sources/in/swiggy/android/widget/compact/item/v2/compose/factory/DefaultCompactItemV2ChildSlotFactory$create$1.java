package in.swiggy.android.widget.compact.item.v2.compose.factory;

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
final /* synthetic */ class DefaultCompactItemV2ChildSlotFactory$create$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        c cVar = (c) this.receiver;
        q0 q0Var = cVar.f69756g;
        x xVar = (x) cVar.b.f68557c;
        h hVar = cVar.f69751a;
        f fVar = hVar.r;
        Restaurant restaurant = hVar.f69770c;
        ListingMenuItem listingMenuItem = hVar.b;
        AnalyticsData analyticsData = hVar.f69771d;
        if (!cVar.f69762m) {
            if (bVar.equals(in.swiggy.android.widget.compact.item.v2.compose.kit.d.f69796a)) {
                cVar.b(analyticsData != null ? analyticsData.getPosition() : null, "click-item-image");
                d dVar = fVar.f69767a;
                Restaurant restaurant2 = hVar.f69770c;
                AnalyticsData analyticsDataCopyWithModifiedContext = analyticsData != null ? analyticsData.copyWithModifiedContext(cVar.f69753d.h(hVar, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) : null;
                Map map = hVar.f69777j;
                dVar.c(new e(listingMenuItem, restaurant2, analyticsDataCopyWithModifiedContext, map != null ? new HashMap(map) : null, hVar.f69778k));
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.v2.compose.kit.a.f69793a)) {
                cVar.a();
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.v2.compose.kit.e.f69797a)) {
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                if (iIntValue == 0) {
                    cVar.a();
                } else {
                    cVar.b(Integer.valueOf(iIntValue + 1), "click-item-increment");
                    MenuItem menuItem = listingMenuItem.getMenuItem();
                    menuItem.getClass();
                    restaurant.getClass();
                    xVar.j(menuItem, restaurant, MenuItem.NON_VEG);
                }
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.v2.compose.kit.b.f69794a)) {
                cVar.b(Integer.valueOf(((Number) q0Var.getValue()).intValue() - 1), "click-item-decrement");
                MenuItem menuItem2 = listingMenuItem.getMenuItem();
                menuItem2.getClass();
                restaurant.getClass();
                xVar.e(menuItem2, restaurant, MenuItem.NON_VEG);
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.v2.compose.kit.c.f69795a)) {
                HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
                if (analyticsData != null) {
                    in.swiggy.android.analytics.interfaces.a aVar = cVar.f69755f;
                    aVar.d(aVar.t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) cVar.f69752c.b)).H()), 9999));
                    in.swiggy.android.analytics.interfaces.a aVar2 = cVar.f69755f;
                    aVar2.d(aVar2.f(9999, analyticsData.getScreenName(), "click-cart-button", restaurant.mId, "item_list"));
                }
                fVar.b.a(mapE);
            }
        }
        return Unit.f87273a;
    }
}

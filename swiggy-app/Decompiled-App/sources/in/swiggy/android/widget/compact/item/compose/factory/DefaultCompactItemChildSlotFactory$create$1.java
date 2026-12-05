package in.swiggy.android.widget.compact.item.compose.factory;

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
final /* synthetic */ class DefaultCompactItemChildSlotFactory$create$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        b bVar2 = (b) this.receiver;
        q0 q0Var = bVar2.f69662f;
        x xVar = (x) bVar2.b.f57224c;
        h hVar = bVar2.f69658a;
        e eVar = hVar.p;
        Restaurant restaurant = hVar.f69674c;
        ListingMenuItem listingMenuItem = hVar.b;
        AnalyticsData analyticsData = hVar.f69675d;
        if (!bVar2.f69666j) {
            if (bVar.equals(in.swiggy.android.widget.compact.item.compose.kit.d.f69700a)) {
                bVar2.b(analyticsData != null ? analyticsData.getPosition() : null, "click-item-image");
                c cVar = eVar.f69671a;
                Restaurant restaurant2 = hVar.f69674c;
                AnalyticsData analyticsDataCopyWithModifiedContext = analyticsData != null ? analyticsData.copyWithModifiedContext(bVar2.f69660d.d(hVar, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) : null;
                Map map = hVar.f69681j;
                cVar.b(new d(listingMenuItem, restaurant2, analyticsDataCopyWithModifiedContext, map != null ? new HashMap(map) : null, hVar.f69682k));
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.compose.kit.a.f69697a)) {
                bVar2.a();
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.compose.kit.e.f69701a)) {
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                if (iIntValue == 0) {
                    bVar2.a();
                } else {
                    bVar2.b(Integer.valueOf(iIntValue + 1), "click-item-increment");
                    MenuItem menuItem = listingMenuItem.getMenuItem();
                    menuItem.getClass();
                    restaurant.getClass();
                    xVar.j(menuItem, restaurant, MenuItem.NON_VEG);
                }
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.compose.kit.b.f69698a)) {
                bVar2.b(Integer.valueOf(((Number) q0Var.getValue()).intValue() - 1), "click-item-decrement");
                MenuItem menuItem2 = listingMenuItem.getMenuItem();
                menuItem2.getClass();
                restaurant.getClass();
                xVar.e(menuItem2, restaurant, MenuItem.NON_VEG);
            } else if (bVar.equals(in.swiggy.android.widget.compact.item.compose.kit.c.f69699a)) {
                HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
                if (analyticsData != null) {
                    in.swiggy.android.analytics.interfaces.a aVar = bVar2.f69661e;
                    aVar.d(aVar.t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) bVar2.f69659c.b)).H()), 9999));
                    in.swiggy.android.analytics.interfaces.a aVar2 = bVar2.f69661e;
                    aVar2.d(aVar2.f(9999, analyticsData.getScreenName(), "click-cart-button", restaurant.mId, "item_list"));
                }
                eVar.b.a(mapE);
            }
        }
        return Unit.f87273a;
    }
}

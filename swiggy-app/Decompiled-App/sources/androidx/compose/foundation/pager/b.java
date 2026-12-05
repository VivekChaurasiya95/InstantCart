package androidx.compose.foundation.pager;

import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import okhttp3.Handshake;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4351a;
    public final /* synthetic */ List b;

    public /* synthetic */ b(List list, int i2) {
        this.f4351a = i2;
        this.b = list;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<DineoutOffer> offers;
        DineoutOffer dineoutOffer;
        Object next;
        RestaurantRibbon restaurantRibbon;
        RestaurantRibbon restaurantRibbon2;
        int i2 = this.f4351a;
        List list = this.b;
        switch (i2) {
            case 0:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            case 1:
                return "RichPush_6.4.1_RichPushUtils clearNotificationsAndCancelAlarms() : active template campaigns: " + list.size();
            case 2:
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (!((in.swiggy.android.accounts.components.data.pastOrdersServiceLines.a) it.next()).b) {
                        i3++;
                    }
                }
                Integer numValueOf = i3 != -1 ? Integer.valueOf(i3) : null;
                return androidx.compose.runtime.j.p(numValueOf != null ? numValueOf.intValue() : 0);
            case 3:
                return Integer.valueOf(list.size());
            case 4:
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    OffersInfo dineCashInfo = ((DayWiseOfferInfo) it2.next()).getDineCashInfo();
                    DynamicTooltipV2Entity dinecashToolTip = (dineCashInfo == null || (offers = dineCashInfo.getOffers()) == null || (dineoutOffer = (DineoutOffer) CollectionsKt.firstOrNull(offers)) == null) ? null : dineoutOffer.getDinecashToolTip();
                    if (dinecashToolTip != null) {
                        return dinecashToolTip;
                    }
                }
                return null;
            case 5:
                return Integer.valueOf(list.size());
            case 6:
                return Integer.valueOf(list.size());
            case 7:
                if (list == null) {
                    return null;
                }
                Iterator it3 = list.iterator();
                do {
                    if (it3.hasNext()) {
                        next = it3.next();
                        restaurantRibbon2 = (RestaurantRibbon) next;
                    } else {
                        next = null;
                    }
                    restaurantRibbon = (RestaurantRibbon) next;
                    if (restaurantRibbon != null) {
                        return restaurantRibbon.getToolTipV2();
                    }
                    return null;
                } while ((restaurantRibbon2 != null ? restaurantRibbon2.getToolTipV2() : null) == null);
                restaurantRibbon = (RestaurantRibbon) next;
                if (restaurantRibbon != null) {
                    return restaurantRibbon.getToolTipV2();
                }
                return null;
            case 8:
                return ((kotlin.reflect.l) list.get(0)).c();
            default:
                return Handshake.Companion.get$lambda$0(list);
        }
    }
}

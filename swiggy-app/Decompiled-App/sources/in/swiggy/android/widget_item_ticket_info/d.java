package in.swiggy.android.widget_item_ticket_info;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.m;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79417a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f79417a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA cta;
        String link;
        int i2 = this.f79417a;
        String str = "";
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.analytics.interfaces.a aVarA = eVar.a();
                String str2 = eVar.b;
                int i3 = eVar.f79419c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                DinersoneRestaurantEntity dinersoneRestaurantEntity = eVar.f79418a;
                d0 d0VarC = m.c(dinersoneRestaurantEntity.getData().getId());
                d0VarC.getClass();
                d0 d0VarA = m.a(dinersoneRestaurantEntity.getData().getPromoted());
                d0VarA.getClass();
                eVar.a().d(aVarA.f(i3, str2, "restro-deal", "restro-click", h.r(linkedHashMap)));
                k kVar = eVar.f79420d;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                String link2 = dinersoneRestaurantEntity.getCta().getLink();
                k.v(kVar, "deeplink", link2 != null ? link2 : "", null, 4);
                return Unit.f87273a;
            default:
                in.swiggy.android.analytics.interfaces.a aVarA2 = eVar.a();
                String str3 = eVar.b;
                int i4 = eVar.f79419c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                DinersoneRestaurantEntity dinersoneRestaurantEntity2 = eVar.f79418a;
                String id = dinersoneRestaurantEntity2.getData().getId();
                if (id == null) {
                    id = "";
                }
                Boolean promoted = dinersoneRestaurantEntity2.getData().getPromoted();
                d0 d0VarA2 = m.a(Boolean.valueOf(promoted != null ? promoted.booleanValue() : false));
                d0VarA2.getClass();
                eVar.a().d(aVarA2.f(i4, str3, "restro-deal", "restro-view-detail-click", h.r(linkedHashMap2)));
                k kVar2 = eVar.f79420d;
                if (kVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                TicketInfo ticketInfo = dinersoneRestaurantEntity2.getData().getTicketInfo();
                if (ticketInfo != null && (cta = ticketInfo.getCta()) != null && (link = cta.getLink()) != null) {
                    str = link;
                }
                k.v(kVar2, "deeplink", str, null, 4);
                return Unit.f87273a;
        }
    }
}

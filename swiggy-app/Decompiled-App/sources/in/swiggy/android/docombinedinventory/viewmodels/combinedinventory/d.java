package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoInternal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateAndGuestEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketDetailEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends a implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DateAndGuestEntity f45763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f45766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f45767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.b f45768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.b f45769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f45770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f45771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f45772m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(DateAndGuestEntity dateAndGuestEntity, String str, String str2, AnalyticsData analyticsData, int i2) {
        super(analyticsData);
        dateAndGuestEntity.getClass();
        str.getClass();
        str2.getClass();
        this.f45763d = dateAndGuestEntity;
        this.f45764e = str;
        this.f45765f = str2;
        this.f45766g = analyticsData;
        this.f45767h = i2;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.a(this);
        final int i3 = 0;
        this.f45770k = new c(this, i3);
        this.f45771l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        j jVar = new j(new TicketDetailEntity(dVar.f45763d.getData().getTicketDetail()), dVar.f45764e, dVar.f45765f, dVar.f45766g, dVar.f45767h);
                        dagger.b bVar = dVar.f45768i;
                        if (bVar != null) {
                            bVar.injectMembers(jVar);
                            return jVar;
                        }
                        Intrinsics.l("guestCountViewModelMembersInjector");
                        throw null;
                    default:
                        f fVar = new f(new CombinedInventoryEntity(dVar.f45763d.getData().getDealTimingInfo().getData()), dVar.f45766g, dVar.f45764e, dVar.f45765f);
                        dagger.b bVar2 = dVar.f45769j;
                        if (bVar2 != null) {
                            bVar2.injectMembers(fVar);
                            return fVar;
                        }
                        Intrinsics.l("dateSlotViewModelMembersInjector");
                        throw null;
                }
            }
        });
        final int i4 = 1;
        this.f45772m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        j jVar = new j(new TicketDetailEntity(dVar.f45763d.getData().getTicketDetail()), dVar.f45764e, dVar.f45765f, dVar.f45766g, dVar.f45767h);
                        dagger.b bVar = dVar.f45768i;
                        if (bVar != null) {
                            bVar.injectMembers(jVar);
                            return jVar;
                        }
                        Intrinsics.l("guestCountViewModelMembersInjector");
                        throw null;
                    default:
                        f fVar = new f(new CombinedInventoryEntity(dVar.f45763d.getData().getDealTimingInfo().getData()), dVar.f45766g, dVar.f45764e, dVar.f45765f);
                        dagger.b bVar2 = dVar.f45769j;
                        if (bVar2 != null) {
                            bVar2.injectMembers(fVar);
                            return fVar;
                        }
                        Intrinsics.l("dateSlotViewModelMembersInjector");
                        throw null;
                }
            }
        });
    }

    public static String M0(d dVar) {
        dVar.getClass();
        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, dVar.f45764e);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        String strC = dVarA.c(p0.e(pair, new Pair("guestCount", aVar != null ? Integer.valueOf(aVar.f82500g) : null), new Pair("Source", dVar.f45765f), new Pair("widgetType", "guest-count-dropdown")));
        strC.getClass();
        return strC;
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b
    public final void c0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, Integer num) {
        aVar.getClass();
        if (num != null) {
            int iIntValue = num.intValue();
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45764e), new Pair("slotDate", aVar.b), new Pair(FirebaseAnalytics.Param.DISCOUNT, aVar.f82513c), new Pair("Source", this.f45765f)));
            strC.getClass();
            a.K0(this, strC, iIntValue + 1, "when-visiting-dropdown-item-click", null, 8);
        }
    }

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        Integer position;
        Iterator<T> it = this.f45763d.getData().getDealTimingInfo().getData().getDates().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DealDateInfoInternal) next).getAvailableInventoryCount() <= 0);
        DealDateInfoInternal dealDateInfoInternal = (DealDateInfoInternal) next;
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45764e), new Pair("defaultSelection", dealDateInfoInternal != null ? p0.e(new Pair("invStatus", Integer.valueOf(dealDateInfoInternal.getAvailableInventoryCount())), new Pair("date", dealDateInfoInternal.getDate()), new Pair(FirebaseAnalytics.Param.DISCOUNT, dealDateInfoInternal.getSubtext())) : null)));
        strC.getClass();
        AnalyticsData analyticsData = this.f45766g;
        a.I0(this, strC, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), "when-visiting-dropdown-view", null, 8);
    }
}

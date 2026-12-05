package in.swiggy.android.docombinedinventory.databinding;

import androidx.lifecycle.MutableLiveData;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.perfmetrics.h;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45699a;
    public in.swiggy.android.docombinedinventory.viewmodels.a b;

    public /* synthetic */ b(int i2) {
        this.f45699a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45699a) {
            case 0:
                in.swiggy.android.docombinedinventory.viewmodels.a aVar = this.b;
                aVar.getClass();
                in.swiggy.android.perfmetrics.b bVar = h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("-", "DO-DealSelection");
                aVar.J.f(false);
                aVar.b4();
                aVar.R3();
                return null;
            default:
                in.swiggy.android.docombinedinventory.viewmodels.a aVar2 = this.b;
                MutableLiveData mutableLiveData = aVar2.H;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                in.swiggy.dls.common_component_kit.model.e eVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d;
                int i2 = eVar != null ? eVar.f79634m : 0;
                int i3 = eVar != null ? eVar.n : 0;
                if (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f() < i2) {
                    mutableLiveData.postValue(aVar2.V3().g(new Object[]{Integer.valueOf(i2)}, in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_proceed_min_proceed_error, i2));
                } else if (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f() > i3) {
                    mutableLiveData.postValue(aVar2.V3().g(new Object[]{Integer.valueOf(i3)}, in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_proceed_max_proceed_error, i3));
                } else {
                    aVar2.M.postValue(Boolean.TRUE);
                }
                int iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                in.swiggy.dls.common_component_kit.model.e eVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d;
                String str = eVar2 != null ? eVar2.f79623a : null;
                String str2 = eVar2 != null ? eVar2.f79631j : null;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVarE = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
                String str3 = hVarE != null ? hVarE.f82560c : null;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVarE2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
                Float f2 = hVarE2 != null ? hVarE2.f82561d : null;
                Float fValueOf = f2 != null ? Float.valueOf(f2.floatValue() * iF) : null;
                in.swiggy.android.commons.utils.gson.c cVar = aVar2.f45752m;
                if (cVar == null) {
                    Intrinsics.l("gson");
                    throw null;
                }
                Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, aVar2.u);
                Pair pair2 = new Pair("Source", aVar2.t);
                Pair pair3 = new Pair("guestCount", Integer.valueOf(iF));
                Pair pair4 = new Pair("offerId", str);
                Pair pair5 = new Pair("offerDetails", str3);
                Pair pair6 = new Pair("dealCategory", str2);
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
                String str4 = aVar4 != null ? aVar4.b : null;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                String strC = cVar.c(p0.e(pair, pair2, pair3, pair4, pair5, pair6, new Pair("slotDetails", w.m(str4, " - ", cVar2 != null ? cVar2.b : null)), new Pair("billAmount", fValueOf)));
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar2.f45748i;
                if (aVar5 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar5.s(aVar2.j(), "buy-deal", "proceed-click", 9999, strC, ((in.swiggy.android.docombinedinventory.factories.a) aVar2.W3().get()).d());
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar2.f45748i;
                if (aVar6 != null) {
                    aVar6.d(cVarS);
                    return null;
                }
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
        }
    }
}

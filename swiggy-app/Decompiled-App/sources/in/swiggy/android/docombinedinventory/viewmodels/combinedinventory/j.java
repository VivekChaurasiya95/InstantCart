package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketDetailEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends a implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TicketDetailEntity f45801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f45804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.discovery.services.b f45805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CombinedInventoryDisplayType f45806i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TicketDetailEntity ticketDetailEntity, String str, String str2, AnalyticsData analyticsData, int i2) {
        super(analyticsData);
        ticketDetailEntity.getClass();
        str.getClass();
        str2.getClass();
        this.f45801d = ticketDetailEntity;
        this.f45802e = str;
        this.f45803f = str2;
        this.f45804g = i2;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        this.f45806i = coil3.network.g.x(ticketDetailEntity.getData().getDisplayType());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a, still in use, count: 2, list:
          (r1v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a) from 0x009b: MOVE (r17v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a) = (r1v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a) (LINE:156)
          (r1v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a) from 0x009e: PHI (r17v1 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a) = 
          (r17v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a)
          (r1v0 in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a)
         binds: [B:28:0x009b, B:27:0x0097] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a M0() {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j.M0():in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    public final String P0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar, String str) {
        int i2;
        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45802e);
        Integer numValueOf = null;
        if ((aVar != null ? Integer.valueOf(aVar.f82500g) : null) == null) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            if (aVar3 != null) {
                i2 = aVar3.f82500g;
            }
            Pair pair2 = new Pair("guestCount", numValueOf);
            Pair pair3 = new Pair("Source", this.f45803f);
            if (str == null) {
                str = "guest_count_selector";
            }
            String strC = dVarA.c(p0.e(pair, pair2, pair3, new Pair("widgetType", str)));
            strC.getClass();
            return strC;
        }
        i2 = aVar.f82500g;
        numValueOf = Integer.valueOf(i2);
        Pair pair4 = new Pair("guestCount", numValueOf);
        Pair pair5 = new Pair("Source", this.f45803f);
        if (str == null) {
            str = "guest_count_selector";
        }
        String strC2 = dVarA.c(p0.e(pair, pair4, pair5, new Pair("widgetType", str)));
        strC2.getClass();
        return strC2;
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
        CombinedInventoryDisplayType combinedInventoryDisplayType = this.f45806i;
        CombinedInventoryDisplayType combinedInventoryDisplayType2 = CombinedInventoryDisplayType.DISPLAY_TYPE_DROPDOWN;
        a.K0(this, P0(aVar, combinedInventoryDisplayType == combinedInventoryDisplayType2 ? "guest-count-dropdown" : "guest_count_selector"), 0, combinedInventoryDisplayType == combinedInventoryDisplayType2 ? "guest-counter-dropdown-item-click" : "guest-counter", "buy-deal", 2);
    }
}

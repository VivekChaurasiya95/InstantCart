package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotGroups;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStyles;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketIdCtx;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TimeSlot;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.r;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends a implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CombinedInventoryEntity f45774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f45775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.docombinedinventory.viewmodels.a f45778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f45779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f45780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f45781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f45782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CombinedInventoryDisplayType f45783m;
    public List n;
    public final c o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(CombinedInventoryEntity combinedInventoryEntity, AnalyticsData analyticsData, String str, String str2) {
        super(analyticsData);
        combinedInventoryEntity.getClass();
        str.getClass();
        str2.getClass();
        this.f45774d = combinedInventoryEntity;
        this.f45775e = analyticsData;
        this.f45776f = str;
        this.f45777g = str2;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.a(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82596m = this;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.add(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.o = this;
        this.f45782l = new ObservableBoolean(false);
        this.f45783m = coil3.network.g.x(combinedInventoryEntity.getData().getDisplayType());
        this.n = EmptyList.f87280a;
        this.o = new c(this, 1);
    }

    public static in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d R0(SlotStyles slotStyles) {
        p pVarD = in.swiggy.android.dlsutils.e.d(slotStyles != null ? slotStyles.getBorderColor() : null, CardThemeColor.COLOR_BORDER_SECONDARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4);
        String backgroundColor = slotStyles != null ? slotStyles.getBackgroundColor() : null;
        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d(pVarD, in.swiggy.android.dlsutils.e.e(backgroundColor, cardThemeColor), in.swiggy.android.dlsutils.e.c(slotStyles != null ? slotStyles.getTextColor() : null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(slotStyles != null ? slotStyles.getSecondaryTextColor() : null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(slotStyles != null ? slotStyles.getSubtextColor() : null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.e(slotStyles != null ? slotStyles.getSubtextBackgroundColor() : null, cardThemeColor), null, slotStyles != null ? slotStyles.getBackgroundColorOpacity() : null);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e M0() {
        /*
            Method dump skipped, instruction units count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f.M0():in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    public final in.swiggy.android.dls.imageloading.e P0(String str) {
        boolean z;
        d0 d0Var = this.f45781k;
        in.swiggy.android.dls.imageloading.e eVar = null;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zI = d0Var.i();
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f45779i;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        BusinessLine businessLine = BusinessLine.Dineout;
        if (zI) {
            d0 d0Var2 = this.f45781k;
            if (d0Var2 == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var2.h()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, null, null, zI, z, 190);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f45780j;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        if (str != null) {
            try {
                if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused) {
            }
            eVar = new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
        }
        return eVar;
    }

    public final List Q0(List list) {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar;
        if (list == null) {
            return EmptyList.f87280a;
        }
        List list2 = list;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            SlotGroups slotGroups = (SlotGroups) it.next();
            String title = slotGroups.getTitle();
            String subtitle = slotGroups.getSubtitle();
            int id = slotGroups.getId();
            boolean zIsSlotGroupExpanded = slotGroups.isSlotGroupExpanded();
            String iconUrl = slotGroups.getIconUrl();
            in.swiggy.android.commonsui.utils.dls.j jVar = this.f45779i;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
            in.swiggy.android.commonsui.utils.dls.i iVar = this.f45780j;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(iconUrl, aVarA, in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31));
            int availableInventoryCount = slotGroups.getAvailableInventoryCount();
            String availableInventoryText = slotGroups.getAvailableInventoryText();
            List<TimeSlot> slots = slotGroups.getSlots();
            ArrayList arrayList2 = new ArrayList(b0.q(slots, i2));
            for (TimeSlot timeSlot : slots) {
                String strValueOf = String.valueOf(timeSlot.getId());
                String time = timeSlot.getTime();
                String groupName = timeSlot.getGroupName();
                String slotTime = timeSlot.getSlotTime();
                int availableInventoryCount2 = this.f45774d.getData().isSlotSoldOutEnabled() ? timeSlot.getAvailableInventoryCount() : slotGroups.getAvailableInventoryCount();
                Iterator it2 = it;
                SlotGroups slotGroups2 = slotGroups;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar2 = bVar;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f fVar = new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f(R0(timeSlot.getSlotStyles().getSelected()), R0(timeSlot.getSlotStyles().getDefault()), R0(timeSlot.getSlotStyles().getDisabled()));
                Map<String, TicketIdCtx> ticketIdCtx = timeSlot.getTicketIdCtx();
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(ticketIdCtx.size()));
                Iterator it3 = ticketIdCtx.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Iterator it4 = it3;
                    Object key = entry.getKey();
                    TicketIdCtx ticketIdCtx2 = (TicketIdCtx) entry.getValue();
                    int slotId = ticketIdCtx2.getSlotId();
                    int availableInventoryCount3 = ticketIdCtx2.getAvailableInventoryCount();
                    String title2 = ticketIdCtx2.getTitle();
                    Float bookingPrice = ticketIdCtx2.getBookingPrice();
                    Float flashBookingPrice = ticketIdCtx2.getFlashBookingPrice();
                    Float discountPercentage = ticketIdCtx2.getDiscountPercentage();
                    String displayFee = ticketIdCtx2.getDisplayFee();
                    String offerSubText = ticketIdCtx2.getOfferSubText();
                    String offerSubTextColor = ticketIdCtx2.getOfferSubTextColor();
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f fVar2 = fVar;
                    linkedHashMap.put(key, new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h(slotId, availableInventoryCount3, title2, bookingPrice, flashBookingPrice, discountPercentage, displayFee, offerSubText, in.swiggy.android.dlsutils.e.c((offerSubTextColor == null || offerSubTextColor.length() == 0) ? "color_positive" : ticketIdCtx2.getOfferSubTextColor(), "text_color_high_emphasis"), ticketIdCtx2.getShowSeat()));
                    it3 = it4;
                    fVar = fVar2;
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c(strValueOf, time, groupName, slotTime, availableInventoryCount2, fVar, linkedHashMap, timeSlot.getSubText(), timeSlot.getPrimeTag().getTitle(), timeSlot.getPrimeTag().getTitleTextColor(), Integer.valueOf(in.swiggy.android.dls.f.textColorLowEmphasis), new in.swiggy.android.dataencryption.c(this, 27), timeSlot.isDefaultSelected());
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                timeSlot.isDefaultSelected();
                arrayList2.add(cVar);
                it = it2;
                slotGroups = slotGroups2;
                bVar = bVar2;
            }
            Iterator it5 = it;
            TextLimiterInternal limiter = slotGroups.getLimiter();
            limiter.getClass();
            arrayList.add(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b(title, subtitle, id, zIsSlotGroupExpanded, eVar, availableInventoryCount, availableInventoryText, arrayList2, new r(g0.c(limiter.getText()), limiter.getMaxConciseLines(), g0.c(limiter.getExpandOption()), g0.c(limiter.getCollapseOption()))));
            it = it5;
            i2 = 10;
        }
        return arrayList;
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b
    public final void c0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, Integer num) {
        aVar.getClass();
        if (this.f45783m == CombinedInventoryDisplayType.DISPLAY_TYPE_DROPDOWN || num == null) {
            return;
        }
        int iIntValue = num.intValue();
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45776f), new Pair("slotDate", aVar.b), new Pair(EntityTileTextContainer.MONTH, aVar.f82521k), new Pair(FirebaseAnalytics.Param.DISCOUNT, aVar.f82513c), new Pair("Source", this.f45777g)));
        strC.getClass();
        a.K0(this, strC, iIntValue, "when-visiting-click", null, 8);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void g(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar, Integer num) {
        String str;
        String str2;
        int i2 = (cVar.f82538i.length() == 0 ? 1 : 0) ^ 1;
        if (num != null) {
            int iIntValue = num.intValue();
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45776f);
            Pair pair2 = new Pair("Source", this.f45777g);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82588e;
            Pair pair3 = new Pair("slotDetails", bVar != null ? bVar.f82523a : null);
            Pair pair4 = new Pair("time", cVar.b);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
            if (aVar != null) {
                str = aVar.f82521k;
                str2 = null;
            } else {
                str = null;
                str2 = null;
            }
            String strC = dVarA.c(p0.e(pair, pair2, pair3, pair4, new Pair(EntityTileTextContainer.MONTH, str), new Pair(FirebaseAnalytics.Param.DISCOUNT, aVar != null ? aVar.f82513c : str2), new Pair("dateSelected", aVar != null ? aVar.b : str2), new Pair("peakTimeCallout", Integer.valueOf(i2))));
            strC.getClass();
            a.K0(this, strC, iIntValue + 1, "tod-slot-time", null, 8);
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void i() {
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
        ObservableBoolean observableBoolean = this.f45782l;
        if (observableBoolean.b) {
            return;
        }
        observableBoolean.f(true);
    }
}

package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryOffers;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStyles;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStylesData;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketDetail;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketListings;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.DealNoteType;
import in.swiggy.dls.common_component_kit.model.o;
import in.swiggy.dls.common_component_kit.model.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends a implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CombinedInventoryOffers f45784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f45785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f45788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f45789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f45790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f45791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f45792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f45793m;
    public in.swiggy.android.commonsui.utils.dls.i n;
    public in.swiggy.android.discovery.services.b o;
    public in.swiggy.android.mvvm.services.k p;
    public io.reactivex.disposables.b q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CombinedInventoryOffers combinedInventoryOffers, AnalyticsData analyticsData, String str, String str2) {
        super(analyticsData);
        str.getClass();
        str2.getClass();
        this.f45784d = combinedInventoryOffers;
        this.f45785e = analyticsData;
        this.f45786f = str;
        this.f45787g = str2;
        this.f45789i = EmptyList.f87280a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.add(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.add(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.a(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.n = this;
        this.f45790j = new ObservableBoolean(false);
        this.f45791k = new ObservableBoolean(false);
        this.f45792l = new ObservableField();
    }

    public static in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d T0(SlotStyles slotStyles) {
        Float backgroundColorOpacity;
        p pVarD = in.swiggy.android.dlsutils.e.d(slotStyles != null ? slotStyles.getBorderColor() : null, CardThemeColor.COLOR_BORDER_SECONDARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4);
        String backgroundColor = slotStyles != null ? slotStyles.getBackgroundColor() : null;
        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d(pVarD, in.swiggy.android.dlsutils.e.e(backgroundColor, cardThemeColor), in.swiggy.android.dlsutils.e.c(slotStyles != null ? slotStyles.getTextColor() : null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(slotStyles != null ? slotStyles.getSecondaryTextColor() : null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(slotStyles != null ? slotStyles.getSubtextColor() : null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.e(slotStyles != null ? slotStyles.getSubtextBackgroundColor() : null, cardThemeColor), in.swiggy.android.dlsutils.e.e(slotStyles != null ? slotStyles.getRadioButtonColor() : null, CardThemeColor.COLOR_PRIMARY), Float.valueOf((slotStyles == null || (backgroundColorOpacity = slotStyles.getBackgroundColorOpacity()) == null) ? 1.0f : backgroundColorOpacity.floatValue()));
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void J() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    public final String M0(Object obj, boolean z) {
        boolean z2;
        Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45786f);
        Pair pair2 = new Pair("Source", this.f45787g);
        in.swiggy.android.repositories.interfaces.a aVar = this.f45788h;
        if (aVar == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).X().booleanValue()) {
            in.swiggy.android.repositories.interfaces.a aVar2 = this.f45788h;
            if (aVar2 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) aVar2).P().booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        HashMap mapE = p0.e(pair, pair2, new Pair("isOneUser", Boolean.valueOf(z2)), new Pair("offers", obj));
        if (z) {
            mapE.put("preSelectedFlag", Integer.valueOf(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.r ? 1 : 0));
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(mapE);
        strC.getClass();
        return strC;
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void P(in.swiggy.dls.common_component_kit.model.e eVar, Integer num) {
        eVar.getClass();
        if (num != null) {
            String str = eVar.f79623a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVarE = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
            Pair pair = new Pair("offerText", hVarE != null ? hVarE.f82560c : null);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVarE2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
            String strM0 = M0(p0.e(pair, new Pair("inventoryLeft", String.valueOf(hVarE2 != null ? Integer.valueOf(hVarE2.b) : null)), new Pair("offerId", str), new Pair("bookingPrice", String.valueOf(hVarE != null ? hVarE.f82561d : null)), new Pair("offerCallout", hVarE != null ? hVarE.f82565h : null), new Pair("dealCategory", eVar.f79631j)), false);
            AnalyticsData analyticsData = this.f45785e;
            a.K0(this, strM0, 0, analyticsData.getClickObjectName(), analyticsData.getValue(), 2);
        }
    }

    public final HashMap P0() {
        Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45786f);
        Pair pair2 = new Pair("Source", this.f45787g);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
        Pair pair3 = new Pair("dateSelected", String.valueOf(aVar2 != null ? aVar2.b : null));
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
        return p0.e(pair, pair2, pair3, new Pair("timeSelected", String.valueOf(aVar3 != null ? Long.valueOf(aVar3.f82516f) : null)));
    }

    public final in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e Q0(List list) {
        CombinedInventoryOffers combinedInventoryOffers = this.f45784d;
        InventoryTextInfo header = combinedInventoryOffers.getHeader();
        String title = header != null ? header.getTitle() : null;
        InventoryTextInfo footer = combinedInventoryOffers.getFooter();
        String title2 = footer != null ? footer.getTitle() : null;
        InventoryTextInfo footer2 = combinedInventoryOffers.getFooter();
        return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e(title, title2, in.swiggy.android.dlsutils.e.c(footer2 != null ? footer2.getTitleTextColor() : null, "text_color_high_emphasis"), list, new in.swiggy.android.dataencryption.c(this, 28));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList R0(List list) {
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.android.dls.imageloading.e eVar2;
        String title;
        String subtitle;
        List list2 = list;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            TicketListings ticketListings = (TicketListings) it.next();
            List<TicketDetail> ticketDetail = ticketListings.getTicketDetail();
            ArrayList arrayList2 = new ArrayList(b0.q(ticketDetail, i2));
            Iterator it2 = ticketDetail.iterator();
            while (it2.hasNext()) {
                TicketDetail ticketDetail2 = (TicketDetail) it2.next();
                boolean z = false;
                in.swiggy.dls.common_component_kit.model.f fVar = new in.swiggy.dls.common_component_kit.model.f(ticketDetail2.getDealNote().getThingsToRemember().getTitle(), ticketDetail2.getDealNote().getThingsToRemember().getSubtitle(), DealNoteType.THINGSTOREMEMBER, false, null, null, false, z, null, null, null, null, null, 8176);
                in.swiggy.dls.common_component_kit.model.f fVar2 = new in.swiggy.dls.common_component_kit.model.f(ticketDetail2.getDealNote().getTnc().getTitle(), ticketDetail2.getDealNote().getTnc().getSubtitle(), DealNoteType.TNC, false, 0 == true ? 1 : 0, null, z, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0 == true ? 1 : 0, null, 8176);
                String dealCategory = ticketDetail2.getDealCategory();
                String strValueOf = String.valueOf(ticketDetail2.getTicketId());
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(ticketDetail2.getOffer().getTitleTextColor().length() == 0 ? "text_color_highest_emphasis" : ticketDetail2.getOffer().getTitleTextColor(), "text_color_high_emphasis");
                int min = ticketDetail2.getMinMaxCover().getMin();
                int max = ticketDetail2.getMinMaxCover().getMax();
                String title2 = ticketDetail2.getInventoryDetails().getTitle();
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ticketDetail2.getInventoryDetails().getTitleTextColor(), "text_color_high_emphasis");
                String adjoiningSubtext = ticketDetail2.getOffer().getAdjoiningSubtext();
                TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ticketDetail2.getOffer().getAdjoiningSubtextColor(), "text_color_high_emphasis");
                Iterator it3 = it;
                TicketListings ticketListings2 = ticketListings;
                Iterator it4 = it2;
                v vVar = new v(ticketDetail2.getViewMenu().getTitle(), in.swiggy.android.dlsutils.e.c(ticketDetail2.getViewMenu().getTitleTextColor(), "text_color_high_emphasis"), ticketDetail2.getViewMenu().getCtaLink(), ticketDetail2.getMenuImageList());
                vVar.f79722e = new in.swiggy.android.dls.span.d(2, this, vVar);
                InventoryTextInfo reminderNote = ticketDetail2.getReminderNote();
                String str = "";
                if (reminderNote == null || (title = reminderNote.getTitle()) == null) {
                    title = "";
                }
                InventoryTextInfo reminderNote2 = ticketDetail2.getReminderNote();
                if (reminderNote2 != null && (subtitle = reminderNote2.getSubtitle()) != null) {
                    str = subtitle;
                }
                o oVar = new o(title, str, new in.swiggy.android.dls.compose.filterchip.c(this, 3));
                String backgroundColor = ticketListings2.getBackgroundColor();
                CardThemeColor cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                cardThemeColorA.getClass();
                if (Intrinsics.e(backgroundColor, "button_background_secondary")) {
                    cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
                } else if (!Intrinsics.e(backgroundColor, "background_primary")) {
                    cardThemeColorA = in.swiggy.android.dlsutils.a.a(backgroundColor, cardThemeColorA);
                }
                arrayList2.add(new in.swiggy.dls.common_component_kit.model.e(strValueOf, textColorC, title2, textColorC2, adjoiningSubtext, textColorC3, cardThemeColorA, vVar, oVar, dealCategory, fVar, fVar2, min, max));
                it = it3;
                ticketListings = ticketListings2;
                it2 = it4;
            }
            Iterator it5 = it;
            TicketListings ticketListings3 = ticketListings;
            String imageId = ticketListings3.getHeader().getImageId();
            SlotStyles disabled = null;
            if (imageId == null) {
                eVar = null;
            } else {
                if (imageId.length() <= 0) {
                    imageId = null;
                }
                if (imageId != null) {
                    in.swiggy.android.commonsui.utils.dls.j jVar = this.f45793m;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                    in.swiggy.android.commonsui.utils.dls.i iVar = this.n;
                    if (iVar == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    eVar = new in.swiggy.android.dls.imageloading.e(imageId, aVarA, in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30));
                } else {
                    eVar = null;
                }
            }
            String imageId2 = ticketListings3.getDisabledHeaders().getImageId();
            if (imageId2 == null) {
                eVar2 = null;
            } else {
                if (imageId2.length() <= 0) {
                    imageId2 = null;
                }
                if (imageId2 != null) {
                    in.swiggy.android.commonsui.utils.dls.j jVar2 = this.f45793m;
                    if (jVar2 == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVarA2 = in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 1022);
                    in.swiggy.android.commonsui.utils.dls.i iVar2 = this.n;
                    if (iVar2 == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    eVar2 = new in.swiggy.android.dls.imageloading.e(imageId2, aVarA2, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, null, false, 30));
                } else {
                    eVar2 = null;
                }
            }
            String title3 = ticketListings3.getHeader().getTitle();
            String titleTextColor = ticketListings3.getHeader().getTitleTextColor();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d dVar = new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d(eVar, in.swiggy.android.dlsutils.e.c((titleTextColor == null || titleTextColor.length() == 0) ? "text_color_low_emphasis" : ticketListings3.getHeader().getTitleTextColor(), "text_color_high_emphasis"), title3);
            String title4 = ticketListings3.getDisabledHeaders().getTitle();
            String titleTextColor2 = ticketListings3.getDisabledHeaders().getTitleTextColor();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d dVar2 = new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d(eVar2, in.swiggy.android.dlsutils.e.c((titleTextColor2 == null || titleTextColor2.length() == 0) ? "text_color_disabled" : ticketListings3.getDisabledHeaders().getTitleTextColor(), "text_color_high_emphasis"), title4);
            String title5 = ticketListings3.getFooter().getTitle();
            String titleTextColor3 = ticketListings3.getFooter().getTitleTextColor();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b bVar = new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b(title5, in.swiggy.android.dlsutils.e.c((titleTextColor3 == null || titleTextColor3.length() == 0) ? "text_color_high_emphasis" : ticketListings3.getFooter().getTitleTextColor(), "text_color_high_emphasis"), ticketListings3.getFooter().getCtaLink(), new in.swiggy.android.dinersone.ui.scenes.a(this, 28));
            SlotStylesData slotStyles = ticketListings3.getSlotStyles();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVarT0 = T0(slotStyles != null ? slotStyles.getSelected() : null);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVarT1 = T0(slotStyles != null ? slotStyles.getDefault() : null);
            if (slotStyles != null) {
                disabled = slotStyles.getDisabled();
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c(dVar, dVar2, arrayList2, bVar, new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f(dVarT0, dVarT1, T0(disabled))));
            it = it5;
            i2 = 10;
        }
        return arrayList;
    }

    public final void U0(String str, String str2) {
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45786f), new Pair("Source", this.f45787g), new Pair("deeplink", str)));
        strC.getClass();
        a.K0(this, strC, 0, str2, "buy-deal", 2);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b
    public final void c0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, Integer num) {
        aVar.getClass();
        this.f45792l.f(Q0(this.f45789i));
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void e0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c) it.next()).f82576c;
            ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                String str = ((in.swiggy.dls.common_component_kit.model.e) it2.next()).f79623a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVarE = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
                String str2 = null;
                Pair pair = new Pair("offerText", hVarE != null ? hVarE.f82560c : null);
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVarE2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
                Pair pair2 = new Pair("inventoryLeft", String.valueOf(hVarE2 != null ? Integer.valueOf(hVarE2.b) : null));
                Pair pair3 = new Pair("offerId", str);
                Pair pair4 = new Pair("bookingPrice", String.valueOf(hVarE != null ? hVarE.f82561d : null));
                if (hVarE != null) {
                    str2 = hVarE.f82565h;
                }
                arrayList2.add(p0.e(pair, pair2, pair3, pair4, new Pair("offerCallout", str2)));
            }
            f0.u(arrayList2, arrayList);
        }
        String strM0 = M0(arrayList, true);
        AnalyticsData analyticsData = this.f45785e;
        a.I0(this, strM0, 0, analyticsData.getImpressionObjectName(), analyticsData.getValue(), 2);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void g(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar, Integer num) {
        ObservableBoolean observableBoolean = this.f45790j;
        observableBoolean.f(true);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.f45791k;
        observableBoolean2.f(true);
        observableBoolean2.b();
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void i() {
        ObservableBoolean observableBoolean = this.f45790j;
        observableBoolean.f(false);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.f45791k;
        observableBoolean2.f(false);
        observableBoolean2.b();
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.q);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.remove(this);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
        if (this.f45790j.b) {
            ObservableBoolean observableBoolean = this.f45791k;
            observableBoolean.f(true);
            observableBoolean.b();
        }
    }
}

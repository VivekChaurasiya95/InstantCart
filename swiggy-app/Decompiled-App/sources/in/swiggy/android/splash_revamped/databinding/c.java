package in.swiggy.android.splash_revamped.databinding;

import androidx.fragment.app.FragmentActivity;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.v4.viewmodels.widgetvm.x;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragment;
import in.swiggy.android.widget.clustercard.itemwidget.z;
import in.swiggy.android.widget.instamart.item.grid.viewModel.a2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.d1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.o;
import in.swiggy.android.widget.instamart.item.grid.viewModel.r;
import in.swiggy.android.widget.instamart.item.grid.viewModel.t;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.m;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64508a;
    public Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f64508a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Cta cta;
        Cta cta2;
        String link;
        Analytics analytics;
        String screenName;
        Cta cta3;
        String link2;
        String context;
        String screen_name;
        String link3;
        String link4;
        String value;
        String screenName2;
        CTA ctaT0;
        String str;
        String clickObjectName;
        Variation variationE;
        i fVar;
        CTA cta4;
        String link5;
        String str2 = "";
        switch (this.f64508a) {
            case 0:
                ((in.swiggy.android.splashrevamped.viewmodel.a) this.b).getClass();
                return null;
            case 1:
                FragmentActivity activity = ((in.swiggy.android.suggesterpage.viewmodel.d) this.b).f64693d.f64682a.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return null;
            case 2:
                in.swiggy.android.track.v4.viewmodels.widgetvm.c cVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.c) this.b;
                in.swiggy.android.analytics.interfaces.a aVar = cVar.f67663i;
                AnalyticsData analyticsData = cVar.f67658d.f66572e;
                String str3 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "im_track_v4" : screenName;
                String str4 = cVar.v;
                String str5 = cVar.f67659e;
                StylizedText stylizedText = cVar.f67658d.b.b;
                String context2 = (stylizedText == null || (analytics = stylizedText.getAnalytics()) == null) ? null : analytics.getContext();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str6 = cVar.f67660f;
                in.swiggy.android.track.v4.data.pharma.model.a aVar3 = cVar.f67658d;
                String str7 = aVar3.f66569a;
                AnalyticsData analyticsData2 = aVar3.f66572e;
                Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                aVar2.getClass();
                aVar.d(aVar.s(str3, str4, str5, 9999, context2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str6, str7, extraData)));
                in.swiggy.android.track.v4.navigation.a aVar4 = cVar.f67664j;
                StylizedText stylizedText2 = cVar.f67658d.b.b;
                if (stylizedText2 != null && (cta2 = stylizedText2.getCta()) != null && (link = cta2.getLink()) != null) {
                    str2 = link;
                }
                StylizedText stylizedText3 = cVar.f67658d.b.b;
                aVar4.a(str2, (stylizedText3 == null || (cta = stylizedText3.getCta()) == null) ? null : cta.getAdditional_info(), null);
                return null;
            case 3:
                in.swiggy.android.track.v4.viewmodels.widgetvm.b bVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.b) this.b;
                in.swiggy.android.track.v4.data.pharma.model.c cVar2 = bVar.f67647d;
                StylizedText stylizedText4 = cVar2.f66574a;
                Analytics analytics2 = stylizedText4 != null ? stylizedText4.getAnalytics() : null;
                in.swiggy.android.analytics.interfaces.a aVar5 = bVar.f67652i;
                aVar5.d(aVar5.s((analytics2 == null || (screen_name = analytics2.getScreen_name()) == null) ? "im_track_v4" : screen_name, "click-callout-widget", bVar.f67649f, 9999, (analytics2 == null || (context = analytics2.getContext()) == null) ? "-" : context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, bVar.f67650g, null, 2)));
                in.swiggy.android.track.v4.navigation.a aVar6 = bVar.f67648e;
                StylizedText stylizedText5 = cVar2.f66574a;
                if (stylizedText5 != null && (cta3 = stylizedText5.getCta()) != null && (link2 = cta3.getLink()) != null) {
                    str2 = link2;
                }
                aVar6.a(str2, null, null);
                return null;
            case 4:
                in.swiggy.android.track.v4.usecase.forceRefresh.b bVar2 = (in.swiggy.android.track.v4.usecase.forceRefresh.b) this.b;
                q0 q0Var = bVar2.f67341g;
                q0 q0Var2 = bVar2.f67339e;
                Boolean bool = Boolean.FALSE;
                q0Var2.getClass();
                q0Var2.l(null, bool);
                if (((in.swiggy.android.track.v4.usecase.forceRefresh.a) bVar2.f67342h.f87960a.getValue()).b) {
                    q0Var.l(null, in.swiggy.android.track.v4.usecase.forceRefresh.a.a((in.swiggy.android.track.v4.usecase.forceRefresh.a) q0Var.getValue(), false, false, 1));
                    com.facebook.appevents.internal.e.P(bVar2.f67337c, "track_force_refresh_ftue_shown_count_key", Integer.valueOf(bVar2.a() + 1));
                    q0Var.l(null, in.swiggy.android.track.v4.usecase.forceRefresh.a.a((in.swiggy.android.track.v4.usecase.forceRefresh.a) q0Var.getValue(), false, false, 1));
                }
                return null;
            case 5:
                in.swiggy.android.track.v4.viewmodels.immersiveads.c cVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.c) this.b;
                CTA ctaA = cVar3.o.a();
                if (ctaA != null && (link3 = ctaA.getLink()) != null) {
                    str2 = link3;
                }
                cVar3.e(str2);
                return null;
            case 6:
                in.swiggy.android.track.v4.viewmodels.immersiveads.d dVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.d) this.b;
                CTA ctaA2 = dVar.o.a();
                if (ctaA2 != null && (link4 = ctaA2.getLink()) != null) {
                    str2 = link4;
                }
                dVar.e(str2);
                return null;
            case 7:
                in.swiggy.android.track.v4.viewmodels.openboxdelivery.c cVar4 = (in.swiggy.android.track.v4.viewmodels.openboxdelivery.c) this.b;
                in.swiggy.android.track.v4.navigation.a aVar7 = cVar4.f67584i;
                CTA ctaC = cVar4.f67579d.c();
                in.swiggy.android.track.v4.navigation.a.b(aVar7, ctaC != null ? ctaC.getLink() : null, null, 6);
                in.swiggy.android.analytics.interfaces.a aVar8 = cVar4.f67585j;
                AnalyticsData analyticsData3 = cVar4.v;
                String str8 = (analyticsData3 == null || (screenName2 = analyticsData3.getScreenName()) == null) ? "im_track_v4" : screenName2;
                String str9 = (analyticsData3 == null || (value = analyticsData3.getValue()) == null) ? "-" : value;
                String context3 = analyticsData3 != null ? analyticsData3.getContext() : null;
                cVar4.f67585j.d(aVar8.s(str8, "obd-otp-click", str9, 9999, context3 == null ? "" : context3, analyticsData3 != null ? analyticsData3.getExtraData() : null));
                return null;
            case 8:
                x xVar = (x) this.b;
                in.swiggy.android.track.v4.data.savingswidget.model.c cVar5 = xVar.f67811d;
                CTA cta5 = cVar5.f66590i;
                if (cta5 != null) {
                    new y(17, xVar, cta5, cVar5.f66591j).invoke();
                }
                return null;
            case 9:
                ((in.swiggy.android.track.generated.callback.a) this.b).a();
                return null;
            case 10:
                ((l) this.b).s();
                return Unit.f87273a;
            case 11:
                in.swiggy.android.web.intentChooser.c cVar6 = (in.swiggy.android.web.intentChooser.c) this.b;
                cVar6.f68559c.a(2, -1, null);
                ((CustomIntentChooserBottomSheetFragment) cVar6.b.b).dismiss();
                return null;
            case 12:
                z zVar = (z) this.b;
                String str10 = zVar.b;
                int i2 = in.swiggy.android.widget.clustercard.itemwidget.y.b[zVar.n2.ordinal()];
                if (i2 != 1 && i2 != 2 && i2 != 3 && (ctaT0 = zVar.T0()) != null) {
                    AnalyticsData analytics3 = ctaT0.getAnalytics();
                    EventType eventType = EventType.CLICK;
                    if (analytics3 == null || (screenName = analytics3.getScreenName()) == null) {
                        AnalyticsData analyticsDataR0 = zVar.R0();
                        if (analyticsDataR0 != null) {
                            String screenName3 = analyticsDataR0.getScreenName();
                            str = screenName3;
                        } else {
                            str = str10;
                        }
                    } else {
                        str = screenName3;
                    }
                    if (analytics3 == null || (clickObjectName = analytics3.getClickObjectName()) == null) {
                        clickObjectName = "click-cta";
                    }
                    LinkedHashMap linkedHashMapQ0 = zVar.Q0(eventType, str, clickObjectName, analytics3 != null ? analytics3.getValue() : null, analytics3 != null ? analytics3.getContext() : null, analytics3 != null ? analytics3.getExtraData() : null);
                    BusinessLine businessLine = BusinessLine.Instamart;
                    Function0 function0 = zVar.f69449j;
                    ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
                    businessLine.getClass();
                    HashMap map = new HashMap();
                    map.putAll(linkedHashMapQ0);
                    if (str10 != null) {
                        map.put("screenName", str10);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList != null) {
                        arrayList2.addAll(arrayList);
                    }
                    n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
                    map.remove("storeId");
                    arrayList2.add(map);
                    dagger.a aVar9 = zVar.y1;
                    if (aVar9 == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    Object obj = aVar9.get();
                    obj.getClass();
                    k.q((k) obj, ctaT0.getType(), ctaT0.getLink(), null, arrayList2, 4);
                }
                return null;
            case 13:
                in.swiggy.android.widget.clustercard.itemwidget.tab.d dVar2 = (in.swiggy.android.widget.clustercard.itemwidget.tab.d) this.b;
                dVar2.getClass();
                dVar2.a(EventType.CLICK);
                dVar2.f69400g.invoke(Integer.valueOf(dVar2.f69395a));
                return null;
            case 14:
                ((in.swiggy.android.widget.clustercard.l) this.b).f69465f.invoke();
                return null;
            case 15:
                ((in.swiggy.android.widget.item.unserviceable.restaurant.d) this.b).onClick();
                return null;
            case 16:
                ((in.swiggy.android.widget.rxcards.viewmodels.cta.b) this.b).P0();
                return null;
            case 17:
                ((in.swiggy.android.widget.rxcards.viewmodels.cta.c) this.b).P0();
                return null;
            case 18:
                ((in.swiggy.android.widget.rxcards.viewmodels.a) this.b).onClick();
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.widget.rxcards.viewmodels.e) this.b).onClick();
                return null;
            case 20:
                ((in.swiggy.android.widget.stackedDiscovery.viewmodels.b) this.b).onClick();
                return null;
            case 21:
                ((in.swiggy.android.widget.stackedDiscovery.viewmodels.f) this.b).a();
                return null;
            case 22:
                ((m) this.b).a();
                return null;
            case 23:
                ((n) this.b).a();
                return null;
            case 24:
                ((d1) this.b).onClick();
                return null;
            case 25:
                a2 a2Var = (a2) this.b;
                IMProductWithAnalytics iMProductWithAnalytics = a2Var.f74153c;
                if (iMProductWithAnalytics.getItem().isAvailable() && a2Var.f74153c.getItem().getInStock() && (variationE = in.swiggy.android.instamart.utils.b.e(iMProductWithAnalytics.getItem())) != null) {
                    if (a2Var.F0()) {
                        EventType eventType2 = EventType.CLICK;
                        Variation variationE2 = in.swiggy.android.instamart.utils.b.e(iMProductWithAnalytics.getItem());
                        a2Var.I0(eventType2, variationE2 != null ? variationE2.getStoreId() : null, "click-item-remove");
                        fVar = new in.swiggy.android.imCart.operations.e(iMProductWithAnalytics.getItem().getProductId(), variationE.getItemId(), 0, 24, variationE.getSpinId(), null);
                    } else {
                        EventType eventType3 = EventType.CLICK;
                        Variation variationE3 = in.swiggy.android.instamart.utils.b.e(iMProductWithAnalytics.getItem());
                        a2Var.I0(eventType3, variationE3 != null ? variationE3.getStoreId() : null, "click-item-add");
                        fVar = new in.swiggy.android.imCart.operations.f(iMProductWithAnalytics.getItem().getProductId(), in.swiggy.android.imCart.utils.a.f(variationE.copy(((-9) & 1) != 0 ? variationE.itemId : null, ((-9) & 2) != 0 ? variationE.spinId : null, ((-9) & 4) != 0 ? variationE.storeId : null, ((-9) & 8) != 0 ? variationE.name : iMProductWithAnalytics.getItem().getDisplayName(), ((-9) & 16) != 0 ? variationE.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationE.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationE.subCategoryType : null, ((-9) & 128) != 0 ? variationE.brandName : null, ((-9) & 256) != 0 ? variationE.images : null, ((-9) & 512) != 0 ? variationE.mediaItems : null, ((-9) & 1024) != 0 ? variationE.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationE.isSuperSaver : false, ((-9) & 4096) != 0 ? variationE.price : null, ((-9) & 8192) != 0 ? variationE.category : null, ((-9) & 16384) != 0 ? variationE.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationE.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationE.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationE.weightInfo : null, ((-9) & 262144) != 0 ? variationE.inStock : false, ((-9) & 524288) != 0 ? variationE.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationE.isStockLimited : false, ((-9) & 2097152) != 0 ? variationE.shipmentId : null, ((-9) & 4194304) != 0 ? variationE.shortDescription : null, ((-9) & 8388608) != 0 ? variationE.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationE.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationE.isRxRequired : false, ((-9) & 67108864) != 0 ? variationE.isKycRequired : false, ((-9) & 134217728) != 0 ? variationE.rxTag : null, ((-9) & 268435456) != 0 ? variationE.healthTag : null, ((-9) & 536870912) != 0 ? variationE.defaultTag : null, ((-9) & 1073741824) != 0 ? variationE.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationE.attributeTags : null, (131071 & 1) != 0 ? variationE.isPrintItem : false, (131071 & 2) != 0 ? variationE.printAttributes : null, (131071 & 4) != 0 ? variationE.sla : null, (131071 & 8) != 0 ? variationE.instamartProductRating : null, (131071 & 16) != 0 ? variationE.isWishListed : false, (131071 & 32) != 0 ? variationE.aiAttributeTags : null, (131071 & 64) != 0 ? variationE.emiInfo : null, (131071 & 128) != 0 ? variationE.offerPanels : null, (131071 & 256) != 0 ? variationE.offerCallout : null, (131071 & 512) != 0 ? variationE.stealDealInfo : null, (131071 & 1024) != 0 ? variationE.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationE.obdCallOut : null, (131071 & 4096) != 0 ? variationE.prebookInfo : null, (131071 & 8192) != 0 ? variationE.quantityLeftText : null, (131071 & 16384) != 0 ? variationE.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationE.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationE.styleAttributes : null), iMProductWithAnalytics.getItem().getProductId(), false, 0, null, null, iMProductWithAnalytics.getItem().getParentProductId(), null, null, 222), 0, null, false, false, null, false, false, null, 2044);
                    }
                    a2Var.f74152a.o(fVar);
                }
                return null;
            case 26:
                o oVar = (o) this.b;
                if (!oVar.f74278k.b && oVar.f74269a.getToggledState() != null) {
                    in.swiggy.android.widget.instamart.item.grid.viewModel.m mVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.m(oVar, 0);
                    in.swiggy.android.listingkit.handlers.c cVarA = oVar.f74277j.a();
                    if (cVarA != null) {
                        cVarA.v0(new in.swiggy.android.widget.instamart.item.grid.viewModel.e(mVar, 1));
                    }
                }
                oVar.I0();
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                t tVar = (t) this.b;
                if (!tVar.f74278k.b && tVar.f74269a.getToggledState() != null) {
                    r rVar = new r(tVar, 1);
                    in.swiggy.android.listingkit.handlers.c cVarA2 = tVar.f74277j.a();
                    if (cVarA2 != null) {
                        cVarA2.v0(new in.swiggy.android.widget.instamart.item.grid.viewModel.e(rVar, 1));
                    }
                }
                tVar.I0();
                return null;
            case 28:
                ((m2) this.b).k1(null);
                return null;
            default:
                in.swiggy.android.widget_item_booking_card.a aVar10 = (in.swiggy.android.widget_item_booking_card.a) this.b;
                if (aVar10.u) {
                    in.swiggy.android.widget.commons.cardheader.b bVarM0 = aVar10.M0();
                    if (bVarM0 != null && (cta4 = bVarM0.f69527a) != null && (link5 = cta4.getLink()) != null) {
                        str2 = link5;
                    }
                    aVar10.K0("view-all", str2);
                }
                return null;
        }
    }

    public /* synthetic */ c(int i2) {
        this.f64508a = i2;
    }
}

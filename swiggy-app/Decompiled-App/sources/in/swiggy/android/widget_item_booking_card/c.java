package in.swiggy.android.widget_item_booking_card;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableArrayList;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingCardType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealValidityInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.feature.home.model.f;
import in.swiggy.dls.componentkit.deals.datamodels.CtaType;
import in.swiggy.dls.componentkit.deals.datamodels.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class c extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Deal f79278a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f79279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.b f79281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.impl.a f79282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f79283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f79284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f79285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f79286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f79287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f79288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f79289m;
    public in.swiggy.android.differentialapps.b n;
    public final GridHeaderData o;
    public final Padding p;
    public final Lazy q;
    public final Lazy r;
    public final boolean s;

    public c(int i2, BusinessLine businessLine, Deal deal, GridHeaderData gridHeaderData, String str) {
        HeaderStyling headerStyling;
        Padding padding;
        deal.getClass();
        str.getClass();
        businessLine.getClass();
        this.f79278a = deal;
        this.b = str;
        this.f79279c = businessLine;
        this.f79280d = i2;
        this.o = gridHeaderData;
        new ObservableArrayList();
        this.p = (gridHeaderData == null || (headerStyling = gridHeaderData.getHeaderStyling()) == null || (padding = headerStyling.getPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        boolean z = false;
        Lazy lazy = LazyKt.lazy(new b(this, 0));
        this.q = lazy;
        this.r = LazyKt.lazy(new b(this, 1));
        boolean z2 = ((f) lazy.getF87262a()).c() != null;
        if (((f) lazy.getF87262a()).m().length() > 0 && !z2) {
            z = true;
        }
        this.s = z;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x026b  */
    public final in.swiggy.dls.componentkit.deals.datamodels.b F0() {
        in.swiggy.android.dodineoutwidgets.viewmodels.f fVar;
        CtaType ctaType;
        Deal deal = this.f79278a;
        boolean zE = Intrinsics.e(deal.getDealInfo().getDealCategory(), "EVENTS");
        DealValidityInfo dealValidityInfo = deal.getDealInfo().getDealValidityInfo();
        in.swiggy.dls.componentkit.deals.datamodels.f fVar2 = dealValidityInfo != null ? new in.swiggy.dls.componentkit.deals.datamodels.f(w.m(dealValidityInfo.getAvailabilityDay(), " ", dealValidityInfo.getAvailabilityTime()), dealValidityInfo.getValidityDate(), TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BODY2_MEDIUM, 16) : null;
        in.swiggy.dls.componentkit.deals.datamodels.f fVar3 = new in.swiggy.dls.componentkit.deals.datamodels.f(deal.getDealInfo().getDateTimeInfo().getDay(), deal.getDealInfo().getDateTimeInfo().getDate(), null, null, 28);
        in.swiggy.dls.componentkit.deals.datamodels.c cVar = new in.swiggy.dls.componentkit.deals.datamodels.c(deal.getDealInfo().getBookingStatusText(), in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(deal.getDealInfo().getBookingStatusColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
        in.swiggy.dls.componentkit.deals.datamodels.f fVar4 = fVar2 == null ? new in.swiggy.dls.componentkit.deals.datamodels.f(deal.getDealInfo().getSlot(), deal.getDealInfo().getDateTimeInfo().getTimeString(), null, null, 28) : new in.swiggy.dls.componentkit.deals.datamodels.f("", "", null, null, 28);
        in.swiggy.dls.componentkit.deals.datamodels.f fVar5 = fVar2 == null ? new in.swiggy.dls.componentkit.deals.datamodels.f(deal.getDealInfo().getGuestInfo().getTitle(), deal.getDealInfo().getGuestInfo().getSubtitle(), null, null, 28) : new in.swiggy.dls.componentkit.deals.datamodels.f("", "", null, null, 28);
        String strO = zE ? l.o(deal.getRestaurantInfo().getRestaurantName(), ", ") : "";
        String locality = deal.getRestaurantInfo().getLocality();
        String city = deal.getRestaurantInfo().getCity();
        g gVar = new g(zE ? deal.getTitle() : deal.getRestaurantInfo().getRestaurantName(), w.m(strO, locality, (city == null || StringsKt.T(city)) ? "" : w.k(", ", deal.getRestaurantInfo().getCity())), deal.getPhoneDetails().getPhoneNumber().length() > 0, new b(this, 2));
        TextColor textColorP = !StringsKt.T(deal.getOfferDetails().getOfferTextColor()) ? in.swiggy.android.instamart_widgets.di.a.P(deal.getOfferDetails().getOfferTextColor(), TextColor.TEXT_COLOR_HIGHEST_EMPHASIS) : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        String offerLogo = deal.getOfferDetails().getOfferLogo();
        offerLogo.getClass();
        try {
            if (StringsKt.K(offerLogo, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                offerLogo = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(offerLogo, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        j jVar = this.f79284h;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, this.f79279c, null, null, false, false, 1022);
        i iVar = this.f79283g;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.dls.componentkit.deals.datamodels.e eVar = new in.swiggy.dls.componentkit.deals.datamodels.e(new in.swiggy.android.dls.imageloading.e(offerLogo, aVarA, i.c(iVar, in.swiggy.android.commonsui.ui.f.transparent, false, null, false, 30)), deal.getOfferDetails().getOfferText(), textColorP, deal.getOfferDetails().getGradientStyle().getColours(), in.swiggy.android.doutils.f.a(deal.getOfferDetails().getOfferRightText()), deal.getBookingCardType() == BookingCardType.BOOKING_CARD_TYPE_V2);
        List<CTA> ctas = deal.getCtas();
        ArrayList arrayList = new ArrayList(b0.q(ctas, 10));
        Iterator it = ctas.iterator();
        while (it.hasNext()) {
            CTA cta = (CTA) it.next();
            String text = cta.getText();
            if (text == null) {
                text = "";
            }
            String link = cta.getLink();
            if (link == null) {
                link = "";
            }
            String subText = cta.getSubText();
            if (subText == null) {
                subText = "";
            }
            Iterator it2 = it;
            int iHashCode = subText.hashCode();
            Deal deal2 = deal;
            if (iHashCode != -817598092) {
                if (iHashCode != -314765822) {
                    if (iHashCode == 270940796 && subText.equals("disabled")) {
                        ctaType = CtaType.Disabled;
                    } else {
                        ctaType = CtaType.Secondary;
                    }
                } else if (subText.equals("primary")) {
                    ctaType = CtaType.Primary;
                } else {
                    ctaType = CtaType.Secondary;
                }
            } else if (subText.equals("secondary")) {
                ctaType = CtaType.Secondary;
            } else {
                ctaType = CtaType.Secondary;
            }
            arrayList.add(new in.swiggy.dls.componentkit.deals.datamodels.a(text, link, ctaType, new in.swiggy.android.widget.menu.filter.badge.compose.b(21, this, cta)));
            it = it2;
            deal = deal2;
        }
        Deal deal3 = deal;
        in.swiggy.dls.common_component_kit.model.b bVar = new in.swiggy.dls.common_component_kit.model.b(in.swiggy.android.dlsutils.a.a(deal3.getBorderStyle().getColor(), CardThemeColor.COLOR_BACKGROUND_BUTTON_DISABLED), deal3.getBorderStyle().getHeight());
        NudgeData nudge = deal3.getNudge();
        if (nudge != null) {
            fVar = new in.swiggy.android.dodineoutwidgets.viewmodels.f(nudge, this.b, (BusinessLine) null, 12);
            dagger.b bVar2 = this.f79281e;
            if (bVar2 == null) {
                Intrinsics.l("nudgeCallOutViewModelMembersInjector");
                throw null;
            }
            bVar2.injectMembers(fVar);
            fVar.n();
        } else {
            fVar = null;
        }
        return new in.swiggy.dls.componentkit.deals.datamodels.b(cVar, fVar2 == null ? fVar3 : fVar2, fVar4, fVar5, gVar, eVar, arrayList, deal3.getCalloutText(), in.swiggy.android.dlsutils.e.c(deal3.getCalloutTextColor(), "text_color_high_emphasis"), deal3.getAccessibilityText(), bVar, new b(this, 3), fVar != null ? fVar.F0() : null);
    }

    public final in.swiggy.android.commons.utils.contextservice.c I0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f79287k;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    public final void K0(String str, String str2) {
        String restaurantId;
        boolean z;
        String queryParameter;
        String strJ = str2;
        Uri uri = Uri.parse(strJ);
        String authority = uri != null ? uri.getAuthority() : null;
        boolean zE = Intrinsics.e(authority, "pay");
        boolean zE2 = Intrinsics.e(authority, "details");
        boolean z2 = (uri == null || (queryParameter = uri.getQueryParameter("isExpressPayment")) == null) ? false : Boolean.parseBoolean(queryParameter);
        Deal deal = this.f79278a;
        if ((zE || (zE2 && z2)) && (restaurantId = deal.getRestaurantInfo().getRestaurantId()) != null) {
            if (StringsKt.T(restaurantId)) {
                restaurantId = null;
            }
            if (restaurantId != null) {
                in.swiggy.android.analytics.impl.a aVar = this.f79282f;
                if (aVar == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                aVar.e(restaurantId);
            }
        }
        if (StringsKt.T(strJ)) {
            z = false;
        } else {
            try {
                String queryParameter2 = Uri.parse(strJ).getQueryParameter("subPage");
                if (queryParameter2 == null || !queryParameter2.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Exception unused) {
            }
        }
        Pair pair = new Pair("cta", str);
        Pair pair2 = new Pair("deeplink", (StringsKt.K(strJ, "maps", false) || StringsKt.K(strJ, CTAData.TYPE_DIALER, false)) ? "" : strJ);
        String orderId = deal.getOrderId();
        String string = JSONObjectInstrumentation.toString(new JSONObject(p0.k(p0.g(pair, pair2, new Pair("orderId", orderId != null ? orderId : "")), z ? androidx.compose.ui.unit.a.q("payment_flow", "Scan QR") : p0.c())));
        string.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f79286j;
        if (aVar2 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(this.f79280d, this.b, "my-bookings", "my-bookings", string);
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f79286j;
        if (aVar3 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        aVar3.d(cVarF);
        if (StringsKt.K(strJ, "dailer-app", false)) {
            strJ = w.j(CollectionsKt.W(1, StringsKt__StringsKt.split$default(strJ, new String[]{"="}, false, 0, 6, null)), "swiggy://dialer?phone=");
        }
        k kVar = this.f79285i;
        if (kVar != null) {
            k.v(kVar, "deeplink", strJ, null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public void init() {
    }
}

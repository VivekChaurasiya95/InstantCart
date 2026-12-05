package in.swiggy.android.dodineoutwidgets.viewmodels.events;

import androidx.concurrent.futures.q;
import androidx.databinding.ObservableField;
import coil.f;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.k;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.l;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.h;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.i;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.w1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.landingkit.viewmodels.a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f46740a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f46741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f46742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f46743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f46744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f46745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f46746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f46747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f46748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f46749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public EventsTicketCartData f46750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f46751m;
    public float n;
    public final ObservableField o;
    public final ObservableField p;

    public c(l lVar, AnalyticsData analyticsData, HashMap map) {
        lVar.getClass();
        this.f46740a = lVar;
        this.b = analyticsData;
        this.f46744f = new ObservableField(0);
        this.f46745g = new ObservableField(new h(EmptyList.f87280a, true, new androidx.compose.foundation.text.contextmenu.a(2), new in.swiggy.android.mediabucketizer.video.a(9), false));
        f fVar = new f(a0.f87708a, 10);
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        this.f46746h = n.a(g.c(w1VarD, d.f88225a).plus(fVar));
        this.f46747i = LazyKt.lazy(new a(0, map));
        this.f46748j = LazyKt.lazy(new a(1, map));
        this.o = new ObservableField();
        this.p = new ObservableField();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object F0(c cVar, List list, ContinuationImpl continuationImpl) {
        TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1 ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1;
        if (continuationImpl instanceof TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1) {
            ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1 = (TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1) continuationImpl;
            int i2 = ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1.f46729c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1.f46729c = i2 - Integer.MIN_VALUE;
            } else {
                ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1 = new TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1(cVar, continuationImpl);
            }
        } else {
            ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1 = new TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1(cVar, continuationImpl);
        }
        Object obj = ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1.f46728a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1.f46729c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!((i) it.next()).f82732f.f82705d) {
                        return Unit.f87273a;
                    }
                }
            }
            dagger.a aVar = cVar.f46741c;
            if (aVar == null) {
                Intrinsics.l("eventsTicketCartStorage");
                throw null;
            }
            in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) aVar.get();
            ticketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1.f46729c = 1;
            ((in.swiggy.android.docart.persistance.a) gVar).a("EVENT_BOOKING_CART");
            if (Unit.f87273a == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        cVar.Q0();
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object I0(c cVar, List list, boolean z, ContinuationImpl continuationImpl) {
        TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1 ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1;
        Map<String, EventsCartItem> selectedTicketInfo;
        Map<String, EventsCartItem> selectedTicketInfo2;
        if (continuationImpl instanceof TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1) {
            ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1 = (TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1) continuationImpl;
            int i2 = ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46733e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46733e = i2 - Integer.MIN_VALUE;
            } else {
                ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1 = new TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1(cVar, continuationImpl);
            }
        } else {
            ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1 = new TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1(cVar, continuationImpl);
        }
        Object obj = ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46731c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46733e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            EventsTicketCartData eventsTicketCartData = cVar.f46750l;
            if (eventsTicketCartData != null) {
                if (!Intrinsics.e((String) cVar.f46747i.getF87262a(), eventsTicketCartData.getEventId()) || (!z && eventsTicketCartData.getSelectedTicketInfo().size() > 1)) {
                    eventsTicketCartData = null;
                }
                if (eventsTicketCartData != null) {
                    Iterator it = list.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        i iVar = (i) it.next();
                        EventsTicketCartData eventsTicketCartData2 = cVar.f46750l;
                        if (eventsTicketCartData2 != null && (selectedTicketInfo = eventsTicketCartData2.getSelectedTicketInfo()) != null) {
                            String str = iVar.f82736j;
                            in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c cVar2 = iVar.f82732f;
                            EventsCartItem eventsCartItem = selectedTicketInfo.get(str);
                            if (eventsCartItem != null) {
                                Integer quantity = eventsCartItem.getQuantity();
                                cVar2.f82710i = quantity != null ? quantity.intValue() : 0;
                                cVar2.f82705d = eventsCartItem.getOutOfStock();
                                if (eventsCartItem.getOutOfStock()) {
                                    EventsTicketCartData eventsTicketCartData3 = cVar.f46750l;
                                    if (eventsTicketCartData3 != null && (selectedTicketInfo2 = eventsTicketCartData3.getSelectedTicketInfo()) != null) {
                                        selectedTicketInfo2.remove(iVar.f82736j);
                                    }
                                    i4++;
                                } else {
                                    Float fL = in.swiggy.android.menupage.fragment.g.l(cVar2.b);
                                    float fFloatValue = fL != null ? fL.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    int i5 = cVar.f46751m;
                                    Integer quantity2 = eventsCartItem.getQuantity();
                                    cVar.R0(i5 + (quantity2 != null ? quantity2.intValue() : 0));
                                    float f2 = cVar.n;
                                    Integer quantity3 = eventsCartItem.getQuantity();
                                    cVar.T0(((quantity3 != null ? quantity3.intValue() : 0) * fFloatValue) + f2);
                                }
                            }
                        }
                        iVar.f82732f.f82710i = 0;
                    }
                    if (i4 > 0) {
                        list.size();
                    }
                    return list;
                }
            }
            dagger.a aVar = cVar.f46741c;
            if (aVar == null) {
                Intrinsics.l("eventsTicketCartStorage");
                throw null;
            }
            in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) aVar.get();
            ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46730a = list;
            ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.b = cVar;
            ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46733e = 1;
            ((in.swiggy.android.docart.persistance.a) gVar).a("EVENT_BOOKING_CART");
            if (Unit.f87273a == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.b;
            list = (List) ticketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1.f46730a;
            kotlin.l.b(obj);
        }
        cVar.Q0();
        return list;
    }

    public static final void K0(c cVar, String str, int i2, float f2) {
        Object next;
        Float fValueOf;
        AnalyticsData analyticsData = cVar.b;
        if (analyticsData == null) {
            return;
        }
        List list = cVar.f46749k;
        if (list == null) {
            Intrinsics.l("ticketList");
            throw null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(str, ((i) next).f82736j));
        i iVar = (i) next;
        if (iVar != null) {
            in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c cVar2 = iVar.f82732f;
            Float fL = in.swiggy.android.menupage.fragment.g.l(cVar2.f82704c);
            Float fL2 = in.swiggy.android.menupage.fragment.g.l(cVar2.b);
            fValueOf = Float.valueOf((fL == null || fL2 == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fL.floatValue() - fL2.floatValue());
        } else {
            fValueOf = null;
        }
        JSONObject jSONObjectM0 = cVar.M0();
        jSONObjectM0.put("ticketId", str);
        jSONObjectM0.put("no_of_guests", i2);
        jSONObjectM0.put("displayFee", Float.valueOf(f2));
        jSONObjectM0.put("savingsAmount", fValueOf);
        dagger.a aVar = cVar.f46743e;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
        String screenName = analyticsData.getScreenName();
        String clickObjectName = analyticsData.getClickObjectName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(position != null ? position.intValue() : 9999, screenName, clickObjectName, value, JSONObjectInstrumentation.toString(jSONObjectM0));
        dagger.a aVar3 = cVar.f46743e;
        if (aVar3 != null) {
            ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).d(cVarF);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    public final JSONObject M0() throws JSONException {
        String context;
        AnalyticsData analyticsData = this.b;
        JSONObject jSONObject = (analyticsData == null || (context = analyticsData.getContext()) == null) ? new JSONObject() : new JSONObject(context);
        jSONObject.put("isNativeScreen", true);
        jSONObject.put("r_id", (String) this.f46748j.getF87262a());
        jSONObject.put("eventId", (String) this.f46747i.getF87262a());
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.util.List] */
    public final List P0() {
        List listA;
        boolean z;
        ?? arrayList;
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        CtaMetaInfo meta3;
        CtaMetaInfo meta4;
        CtaMetaInfo meta5;
        CtaMetaInfo meta6;
        CtaMetaInfo meta7;
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.a aVarB;
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.a aVarB2;
        k kVarA = this.f46740a.a();
        if (kVarA == null || (listA = kVarA.a()) == null) {
            return EmptyList.f87280a;
        }
        List list = listA;
        ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            String strC = null;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.f fVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.f) obj;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.g gVarN = fVar.n();
            DoTextInfoV2 doTextInfoV2C = g0.c(gVarN != null ? gVarN.d() : null);
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.g gVarN2 = fVar.n();
            List<TextInfoV2> listC = gVarN2 != null ? gVarN2.c() : null;
            if (listC == null) {
                listC = EmptyList.f87280a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (TextInfoV2 textInfoV2 : listC) {
                DoTextInfoV2 doTextInfoV2C2 = textInfoV2 != null ? g0.c(textInfoV2) : null;
                if (doTextInfoV2C2 != null) {
                    arrayList3.add(doTextInfoV2C2);
                }
            }
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.g gVarN3 = fVar.n();
            String strA = gVarN3 != null ? gVarN3.a() : null;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.g gVarN4 = fVar.n();
            String strB = gVarN4 != null ? gVarN4.b() : null;
            if (i2 != 0) {
                z = false;
            } else {
                in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH = fVar.h();
                if (cVarH != null ? cVarH.h() : false) {
                    z = false;
                } else {
                    z = true;
                }
            }
            j jVar = new j(doTextInfoV2C, arrayList3, strA, strB, z);
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.e eVarI = fVar.i();
            DoTextInfoV2 doTextInfoV2C3 = g0.c(eVarI != null ? eVarI.d() : null);
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.e eVarI2 = fVar.i();
            String strA2 = eVarI2 != null ? eVarI2.a() : null;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.e eVarI3 = fVar.i();
            Integer numValueOf = (eVarI3 == null || (aVarB2 = eVarI3.b()) == null) ? null : Integer.valueOf(aVarB2.b());
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.e eVarI4 = fVar.i();
            in.swiggy.dls.do_component_kit.dineout.edp.datamodel.a aVar = new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.a(numValueOf, (eVarI4 == null || (aVarB = eVarI4.b()) == null) ? null : Integer.valueOf(aVarB.a()));
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.e eVarI5 = fVar.i();
            in.swiggy.dls.do_component_kit.dineout.edp.datamodel.e eVar = new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.e(doTextInfoV2C3, strA2, aVar, g0.c(eVarI5 != null ? eVarI5.c() : null));
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH2 = fVar.h();
            DoTextInfoV2 doTextInfoV2C4 = g0.c(cVarH2 != null ? cVarH2.g() : null);
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH3 = fVar.h();
            String strB2 = cVarH3 != null ? cVarH3.b() : null;
            if (strB2 == null) {
                strB2 = "";
            }
            if (!StringsKt.T(strB2) && Intrinsics.e(StringsKt.u0(strB2).toString(), "0")) {
                dagger.a aVar2 = this.f46742d;
                if (aVar2 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                strB2 = ((in.swiggy.android.mvvm.services.k) aVar2.get()).getString(in.swiggy.dls.componentkit.l.dls_ck_free);
            } else if (!StringsKt.T(strB2)) {
                strB2 = in.swiggy.android.dish.dishviewmodels.s.r(strB2);
            }
            String str = strB2;
            str.getClass();
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH4 = fVar.h();
            String strF = cVarH4 != null ? cVarH4.f() : null;
            String strR = strF != null ? strF : "";
            if (!StringsKt.T(strR)) {
                strR = in.swiggy.android.dish.dishviewmodels.s.r(strR);
            }
            String str2 = strR;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH5 = fVar.h();
            boolean zH = cVarH5 != null ? cVarH5.h() : false;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH6 = fVar.h();
            DoTextInfoV2 doTextInfoV2C5 = g0.c(cVarH6 != null ? cVarH6.e() : null);
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH7 = fVar.h();
            Integer numValueOf2 = cVarH7 != null ? Integer.valueOf(cVarH7.d()) : null;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH8 = fVar.h();
            Integer numValueOf3 = cVarH8 != null ? Integer.valueOf(cVarH8.c()) : null;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.c cVarH9 = fVar.h();
            in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c cVar = new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c(doTextInfoV2C4, str, str2, zH, doTextInfoV2C5, numValueOf2, numValueOf3, cVarH9 != null ? cVarH9.a() : null);
            CTA ctaC = fVar.c();
            String link = ctaC != null ? ctaC.getLink() : null;
            CTA ctaC2 = fVar.c();
            String text = ctaC2 != null ? ctaC2.getText() : null;
            CTA ctaC3 = fVar.c();
            String type = ctaC3 != null ? ctaC3.getType() : null;
            CTA ctaC4 = fVar.c();
            String ctaBgColor = (ctaC4 == null || (meta7 = ctaC4.getMeta()) == null) ? null : meta7.getCtaBgColor();
            CTA ctaC5 = fVar.c();
            String ctaTextColor = (ctaC5 == null || (meta6 = ctaC5.getMeta()) == null) ? null : meta6.getCtaTextColor();
            CTA ctaC6 = fVar.c();
            String ctaTextColor2 = (ctaC6 == null || (meta5 = ctaC6.getMeta()) == null) ? null : meta5.getCtaTextColor();
            CTA ctaC7 = fVar.c();
            Boolean floating = (ctaC7 == null || (meta4 = ctaC7.getMeta()) == null) ? null : meta4.getFloating();
            CTA ctaC8 = fVar.c();
            Boolean boolValueOf = (ctaC8 == null || (meta3 = ctaC8.getMeta()) == null) ? null : Boolean.valueOf(meta3.getUnderlined());
            CTA ctaC9 = fVar.c();
            String ctaBgImage = (ctaC9 == null || (meta2 = ctaC9.getMeta()) == null) ? null : meta2.getCtaBgImage();
            CTA ctaC10 = fVar.c();
            in.swiggy.dls.common_component_kit.model.d dVar = new in.swiggy.dls.common_component_kit.model.d(ctaBgColor, ctaTextColor, ctaTextColor2, floating, boolValueOf, ctaBgImage, (ctaC10 == null || (meta = ctaC10.getMeta()) == null) ? null : meta.getCtaImage());
            CTA ctaC11 = fVar.c();
            String subText = ctaC11 != null ? ctaC11.getSubText() : null;
            CTA ctaC12 = fVar.c();
            in.swiggy.dls.common_component_kit.model.c cVar2 = new in.swiggy.dls.common_component_kit.model.c(link, text, type, dVar, subText, ctaC12 != null ? ctaC12.getDisabledText() : null);
            List listL = fVar.l();
            if (listL != null) {
                List<in.swiggy.android.tejas.feature.events.ticketPurchase.model.j> list2 = listL;
                arrayList = new ArrayList(b0.q(list2, 10));
                for (in.swiggy.android.tejas.feature.events.ticketPurchase.model.j jVar2 : list2) {
                    arrayList.add(new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.f(g0.c(jVar2.c()), jVar2.a(), jVar2.d(), jVar2.b()));
                }
            } else {
                arrayList = EmptyList.f87280a;
            }
            ?? r27 = arrayList;
            String strO = fVar.o();
            String strM = fVar.m();
            String strK = fVar.k();
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.d dVarB = fVar.b();
            DoTextInfoV2 doTextInfoV2C6 = g0.c(dVarB != null ? dVarB.b() : null);
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.d dVarB2 = fVar.b();
            String strA3 = dVarB2 != null ? dVarB2.a() : null;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.d dVarB3 = fVar.b();
            String strD = dVarB3 != null ? dVarB3.d() : null;
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.d dVarB4 = fVar.b();
            if (dVarB4 != null) {
                strC = dVarB4.c();
            }
            arrayList2.add(new i(strO, strM, strK, jVar, eVar, cVar, new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.d(doTextInfoV2C6, strA3, strD, strC), cVar2, fVar.p(), fVar.j(), r27, fVar.e(), fVar.f(), fVar.d(), new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.b(fVar.g().b(), fVar.g().a()), fVar.a()));
            i2 = i3;
        }
        return arrayList2;
    }

    public final void Q0() {
        this.f46750l = new EventsTicketCartData((String) this.f46748j.getF87262a(), (String) null, (String) null, (String) null, (TicketContext) null, (String) this.f46747i.getF87262a(), (String) null, (Map) new LinkedHashMap(), System.currentTimeMillis() / 1000, (Long) null, (String) null, (String) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (String) null, true, 15966, (DefaultConstructorMarker) null);
        R0(0);
        T0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void R0(int i2) {
        this.f46751m = i2;
        dagger.a aVar = this.f46742d;
        if (aVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.o.f(((in.swiggy.android.mvvm.services.k) aVar.get()).g(new Object[]{Integer.valueOf(i2)}, in.swiggy.dls.do_component_kit.h.dls_ck_ticket_count, i2));
    }

    public final void T0(float f2) {
        String strQ;
        this.n = f2;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            dagger.a aVar = this.f46742d;
            if (aVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            strQ = ((in.swiggy.android.mvvm.services.k) aVar.get()).getString(in.swiggy.dls.componentkit.l.dls_ck_free);
        } else {
            strQ = in.swiggy.android.dish.dishviewmodels.s.q(f2);
        }
        this.p.f(strQ);
    }

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n.w(this.f46746h, null, null, new TicketPurchaseWidgetViewModel$init$1(this, null), 3);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() throws JSONException {
        AnalyticsData analyticsData = this.b;
        if (analyticsData == null) {
            return;
        }
        List listP0 = P0();
        ArrayList arrayList = new ArrayList(b0.q(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(((i) it.next()).f82736j);
        }
        JSONObject jSONObjectM0 = M0();
        jSONObjectM0.put("no_of_guests", this.f46751m);
        jSONObjectM0.put("ticketId", arrayList);
        jSONObjectM0.put("no_of_ticket_types", arrayList.size());
        dagger.a aVar = this.f46743e;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
        String screenName = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(position != null ? position.intValue() : 9999, screenName, impressionObjectName, value, JSONObjectInstrumentation.toString(jSONObjectM0));
        dagger.a aVar3 = this.f46743e;
        if (aVar3 != null) {
            ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).a(cVarF);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        n.h(this.f46746h, null);
    }
}

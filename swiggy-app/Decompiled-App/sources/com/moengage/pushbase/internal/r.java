package com.moengage.pushbase.internal;

import android.net.Uri;
import android.widget.ImageView;
import androidx.compose.foundation.pager.f0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y2;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.feature.fingerprint.FingerprintEventWorker;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSectionItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.v4.viewmodels.widgetvm.d0;
import in.swiggy.android.widget.clustercard.itemwidget.z;
import in.swiggy.android.widget.compose.kit.y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24713a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24715d;

    public /* synthetic */ r(k0 k0Var, String str, int i2) {
        this.f24713a = 10;
        this.f24715d = k0Var;
        this.f24714c = str;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01de  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.ui.unit.k kVar;
        String requestId;
        Integer position;
        boolean z;
        CTA ctaP;
        String link;
        AnalyticsData analyticsDataC;
        Map<String, String> extraData;
        String str;
        String strJ;
        String context;
        int i2 = this.f24713a;
        int i3 = this.b;
        Object obj = this.f24715d;
        Object obj2 = this.f24714c;
        switch (i2) {
            case 0:
                StringBuilder sbR = androidx.activity.a.r(i3, "PushBase_9.5.0_Utils isOEMBlackListedForGif() : deviceManufacturer=", (String) obj2, ", deviceVersion=", ", blackListedOEMS: ");
                sbR.append((Map) obj);
                return sbR.toString();
            case 1:
                in.swiggy.android.accounts.servicelines.i iVar = (in.swiggy.android.accounts.servicelines.i) obj2;
                Order order = (Order) obj;
                iVar.p.invoke(order, Integer.valueOf(i3));
                com.google.android.material.internal.l lVarA = iVar.b().a();
                String str2 = order.mOrderId;
                str2.getClass();
                ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.core.internal.i(str2, in.swiggy.android.accounts.servicelines.i.p(order), 5));
                return Unit.f87273a;
            case 2:
                in.swiggy.android.commonsui.view.storyView.utils.b bVar = (in.swiggy.android.commonsui.view.storyView.utils.b) obj;
                ((ImageView) obj2).setVisibility(0);
                bVar.f32983f.put(Integer.valueOf(i3), 1);
                bVar.f32982e.s(i3);
                return Unit.f87273a;
            case 3:
                ((s2) ((g1) obj2)).j(((androidx.compose.ui.unit.d) obj).S(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + i3);
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj;
                androidx.compose.foundation.lazy.grid.p pVarH = ((in.swiggy.android.widget.list.paging.j) obj2).b.h();
                List list = pVarH.f3849m;
                androidx.compose.foundation.lazy.grid.q qVar = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.firstOrNull(list);
                int i4 = qVar != null ? qVar.f3850a : -1;
                List<androidx.compose.foundation.lazy.grid.q> list2 = list;
                int iA = o0.a(b0.q(list2, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (androidx.compose.foundation.lazy.grid.q qVar2 : list2) {
                    linkedHashMap.put(Integer.valueOf(qVar2.f3850a), new androidx.compose.ui.unit.k(qVar2.t));
                }
                return Boolean.valueOf(i3 >= 0 && i4 >= 0 && (i3 < i4 || ((kVar = (androidx.compose.ui.unit.k) linkedHashMap.get(Integer.valueOf(i3))) != null && ((int) (kVar.f8732a & 4294967295L)) <= dVar.S(32.0f) + pVarH.n)));
            case 5:
                h1 h1Var = (h1) obj;
                h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                ((Function1) obj2).invoke(Integer.valueOf(i3));
                return Unit.f87273a;
            case 6:
                ((Function2) obj2).invoke(Integer.valueOf(i3), "");
                ((Function1) obj).invoke(-1);
                return Unit.f87273a;
            case 7:
                List list3 = (List) obj2;
                h1 h1Var2 = (h1) obj;
                if (((CharSequence) ((List) h1Var2.getValue()).get(i3)).length() != 0) {
                    ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var2.getValue());
                    arrayListG0.set(i3, "");
                    h1Var2.setValue(arrayListG0);
                } else if (i3 > 0) {
                    ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var2.getValue());
                    int i5 = i3 - 1;
                    arrayListG1.set(i5, "");
                    h1Var2.setValue(arrayListG1);
                    androidx.compose.ui.focus.r.a((androidx.compose.ui.focus.r) list3.get(i5));
                }
                return Unit.f87273a;
            case 8:
                String str3 = (String) obj2;
                in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar = (in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a) obj;
                if (str3.length() == i3 && !aVar.f46108e) {
                    aVar.f46109f.invoke(str3);
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.q qVar3 = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.q) obj2;
                qVar3.f46983h.invoke(((DineoutRestaurantSectionItem.ContentBanner) obj).getEntity(), Integer.valueOf(qVar3.f46978c + i3), Boolean.TRUE);
                return Unit.f87273a;
            case 10:
                k0 k0Var = (k0) obj;
                com.facebook.appevents.internal.e.P(k0Var.V6(), (String) obj2, Integer.valueOf(i3 + 1));
                k0Var.Z7("collection-ftue", true);
                return Unit.f87273a;
            case 11:
                Function2 function2 = (Function2) obj2;
                androidx.databinding.q qVar4 = (androidx.databinding.q) obj;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i3), Integer.valueOf(qVar4.size()));
                }
                qVar4.subList(i3, qVar4.size()).clear();
                return Unit.f87273a;
            case 12:
                in.swiggy.android.feature.explicitSignals.helpers.d dVar2 = (in.swiggy.android.feature.explicitSignals.helpers.d) obj2;
                in.swiggy.android.widget.rxcards.kit.contracts.g gVar = (in.swiggy.android.widget.rxcards.kit.contracts.g) obj;
                gVar.getClass();
                RestaurantEntity restaurantEntity = ((in.swiggy.android.widget.rxcards.viewmodels.p) gVar).f77997a;
                Restaurant data = restaurantEntity.getData();
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar2.f48670h;
                String str4 = dVar2.f48667e;
                String str5 = data.mId;
                AnalyticsData analyticsDataL = gVar.l();
                int iIntValue = (analyticsDataL == null || (position = analyticsDataL.getPosition()) == null) ? 0 : position.intValue();
                AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
                aVar2.d(aVar2.s(str4, "click-unhide-comm", str5, iIntValue, "undo", analyticsData != null ? analyticsData.getExtraData() : null));
                String str6 = data.parentId;
                String str7 = str6 != null ? str6 : "";
                String str8 = data.mId;
                str8.getClass();
                RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                    requestId = "null";
                }
                in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar3 = new in.swiggy.android.tejas.feature.menu.explicitsignals.d(str7, str8, true, new in.swiggy.android.tejas.feature.menu.explicitsignals.a(requestId, restaurantEntity.getWidgetId(), dVar2.f48667e));
                dVar2.f(dVar3, new com.moengage.richnotification.internal.b(dVar2, data, dVar3, this.b, 6), new in.swiggy.android.feature.explicitSignals.helpers.b(dVar2, 1));
                return Unit.f87273a;
            case 13:
                ((FingerprintEventWorker) obj2).b(i3, LogLevel.EXCEPTION, ((Throwable) obj).toString(), true);
                return Unit.f87273a;
            case 14:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b bVar2 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.b) obj2;
                in.swiggy.android.tejas.feature.search.suggestions.model.c cVar = (in.swiggy.android.tejas.feature.search.suggestions.model.c) obj;
                bVar2.R3(cVar, i3, true);
                CTA ctaB = cVar.b();
                if (ctaB != null) {
                    Object obj3 = bVar2.f58687g.get();
                    obj3.getClass();
                    in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) obj3;
                    String type = ctaB.getType();
                    if (type == null) {
                        type = "deeplink";
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(kVar2, type, ctaB.getLink(), null, 4);
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = (in.swiggy.android.tejas.feature.search.suggestions.model.f) obj2;
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar2 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) obj;
                CTA ctaI = fVar.a().I();
                String link2 = ctaI != null ? ctaI.getLink() : null;
                if (link2 == null || StringsKt.T(link2)) {
                    z = false;
                } else {
                    try {
                        String queryParameter = Uri.parse(link2).getQueryParameter("subPage");
                        if (queryParameter == null || !queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } catch (Exception unused) {
                    }
                }
                String str9 = fVar2.y2;
                in.swiggy.android.tejas.feature.search.suggestions.model.b bVar3 = fVar2.s;
                if (str9.length() == 0) {
                    str9 = "DO-presearch";
                }
                String str10 = str9;
                String strS = bVar3.S();
                String strK0 = fVar2.K0(fVar);
                String str11 = z ? "impression-auto-suggest-scan-qr-paybill" : null;
                String str12 = z ? "click-auto-suggest-scan-qr-paybill" : "click-auto-suggest-result";
                int i6 = i3 + 1;
                String str13 = fVar2.t;
                if (str13 == null) {
                    str13 = "";
                }
                Pair pair = new Pair("entity_name", str13);
                Pair pair2 = new Pair("entity_type", String.valueOf(bVar3.M()));
                String strR = bVar3.r();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(p0.g(pair, pair2, new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, strR != null ? strR : ""), new Pair("requestId", fVar2.X2)));
                if (fVar2.o2 == SearchEntryPoint.DINEOUT) {
                    List listB = bVar3.B();
                    linkedHashMap2.put("isNPR", String.valueOf(listB == null || listB.isEmpty()));
                }
                if (fVar2.o2 == SearchEntryPoint.EVENTS && (analyticsDataC = bVar3.c()) != null && (extraData = analyticsDataC.getExtraData()) != null && (str = extraData.get("entity_type")) != null) {
                    linkedHashMap2.put("entity_type", str);
                }
                String strS2 = bVar3.s();
                if (strS2 == null) {
                    String strH = bVar3.H();
                    String strM = bVar3.M();
                    ctaP = bVar3.p();
                    if (ctaP != null) {
                        link = ctaP.getLink();
                    } else {
                        link = null;
                    }
                    strS2 = in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.F1(strH, strM, link);
                } else {
                    if (StringsKt.T(strS2)) {
                        strS2 = null;
                    }
                    if (strS2 == null) {
                        String strH2 = bVar3.H();
                        String strM2 = bVar3.M();
                        ctaP = bVar3.p();
                        if (ctaP != null) {
                            link = ctaP.getLink();
                        } else {
                            link = null;
                        }
                        strS2 = in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.F1(strH2, strM2, link);
                    }
                }
                if (strS2 != null) {
                    linkedHashMap2.put("entity_id", strS2);
                }
                return new AnalyticsData(str10, strS, strK0, str11, str12, Integer.valueOf(i6), null, linkedHashMap2);
            case 16:
                d0 d0Var = (d0) obj2;
                in.swiggy.android.track.v4.data.statuswidget.model.h hVar = (in.swiggy.android.track.v4.data.statuswidget.model.h) obj;
                LinkedHashSet linkedHashSet = d0Var.c0;
                if (!linkedHashSet.contains(Integer.valueOf(i3))) {
                    linkedHashSet.add(Integer.valueOf(i3));
                    AnalyticsData analyticsData2 = hVar.f66621g;
                    in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                    in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                    if (analyticsData2 == null || (strJ = analyticsData2.getScreenName()) == null) {
                        strJ = d0Var.j();
                    }
                    String str14 = strJ;
                    String str15 = d0Var.f67676j;
                    int i7 = d0Var.f67678l;
                    if (analyticsData2 == null || (context = analyticsData2.getContext()) == null) {
                        context = "-";
                    } else {
                        if (StringsKt.T(context)) {
                            context = null;
                        }
                        if (context == null) {
                            context = "-";
                        }
                    }
                    String str16 = context;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String str17 = d0Var.f67677k;
                    String str18 = d0Var.Y;
                    Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                    aVar3.getClass();
                    aVarX3.a(aVarX4.s(str14, "impression-drawer-item", str15, i7, str16, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str17, str18, extraData2)));
                }
                return Unit.f87273a;
            case 17:
                ((in.swiggy.android.widget.animated.carousel.compose.factory.b) obj2).s((in.swiggy.android.tejas.commons.feature.reels.d) obj, i3);
                return Unit.f87273a;
            case 18:
                z zVar = (z) obj;
                String str19 = (String) obj2;
                if (zVar.p0 == i3) {
                    zVar.c0.remove(str19);
                    zVar.P0(i3, str19);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((y) obj2).f69998a.invoke(new in.swiggy.android.widget.rdp.footer.compose.kit.b(i3, ((in.swiggy.android.widget.rdp.footer.compose.kit.a) obj).f76700i));
                return Unit.f87273a;
            case 20:
                f0 f0Var = (f0) obj2;
                Boolean boolValueOf = Boolean.valueOf(f0Var.f4377k.a());
                int iD = f0Var.f4370d.d() % i3;
                return new Triple(boolValueOf, Integer.valueOf(iD + ((((iD ^ i3) & ((-iD) | iD)) >> 31) & i3)), ((y2) obj).getValue());
            case 21:
                ((in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) obj2).f82442c.invoke(Integer.valueOf(i3), (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj);
                return Unit.f87273a;
            default:
                return Http2Connection.pushRequestLater$lambda$1((Http2Connection) obj2, i3, (List) obj);
        }
    }

    public /* synthetic */ r(int i2, List list, h1 h1Var) {
        this.f24713a = 7;
        this.b = i2;
        this.f24714c = list;
        this.f24715d = h1Var;
    }

    public /* synthetic */ r(z zVar, int i2, String str) {
        this.f24713a = 18;
        this.f24715d = zVar;
        this.b = i2;
        this.f24714c = str;
    }

    public /* synthetic */ r(Object obj, int i2, Object obj2, int i3) {
        this.f24713a = i3;
        this.f24714c = obj;
        this.b = i2;
        this.f24715d = obj2;
    }

    public /* synthetic */ r(Object obj, Object obj2, int i2, int i3) {
        this.f24713a = i3;
        this.f24714c = obj;
        this.f24715d = obj2;
        this.b = i2;
    }
}

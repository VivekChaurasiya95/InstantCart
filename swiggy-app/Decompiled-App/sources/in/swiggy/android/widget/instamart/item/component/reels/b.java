package in.swiggy.android.widget.instamart.item.component.reels;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.t;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.dish.compose.factory.j;
import in.swiggy.android.widget.list.paging.WidgetListLoadSource;
import in.swiggy.android.widget.list.paging.WidgetLoadType;
import in.swiggy.android.widget.list.paging.c0;
import in.swiggy.android.widget.list.paging.e0;
import in.swiggy.android.widget.list.paging.f0;
import in.swiggy.android.widget.list.paging.j0;
import in.swiggy.android.widget.list.paging.s;
import in.swiggy.android.widget.rxcards.viewmodels.rig.r;
import in.swiggy.android.widget.rxcards.viewmodels.rig.u;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74029a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f74029a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x02ea  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        String name;
        Map<String, String> mapC;
        Map<String, String> metaData;
        CTA cta;
        String link;
        String costForTwo;
        int i2 = this.f74029a;
        boolean z = true;
        String str = "";
        j0 j0VarA = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Context context = ((c) obj).f74030a;
                context.getClass();
                return new in.swiggy.android.commonsui.exoplayerpool.d(new in.swiggy.android.commonsui.exoplayerpool.e(context, 2, new in.swiggy.android.widget.dish.compose.factory.d(5)));
            case 1:
                ((j) obj).invoke("click-meal-item");
                return Unit.f87273a;
            case 2:
                c0 c0Var = (c0) obj;
                if (!((Boolean) c0Var.E.getValue()).booleanValue()) {
                    c0Var.d();
                    f0 f0Var = c0Var.f74653j;
                    if (!f0Var.f()) {
                        s sVar = f0Var.f74676l;
                        WidgetLoadType widgetLoadType = sVar != null ? sVar.f74701a : null;
                        int i3 = widgetLoadType == null ? -1 : e0.f74664a[widgetLoadType.ordinal()];
                        if (i3 == -1) {
                            j0VarA = f0Var.a(WidgetListLoadSource.Retry);
                        } else if (i3 == 1) {
                            j0VarA = f0Var.b(WidgetListLoadSource.Retry);
                        } else {
                            if (i3 != 2) {
                                p.j();
                                return null;
                            }
                            j0VarA = f0Var.a(WidgetListLoadSource.Retry);
                        }
                    }
                    if (j0VarA != null) {
                        c0.p(c0Var, j0VarA);
                    }
                }
                return Unit.f87273a;
            case 3:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (in.swiggy.android.widget.compose.kit.f fVar : (Set) obj) {
                    for (kotlin.reflect.c cVar : fVar.a()) {
                        Object arrayList = linkedHashMap.get(cVar);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(cVar, arrayList);
                        }
                        ((List) arrayList).add(fVar);
                    }
                }
                return linkedHashMap;
            case 4:
                ((in.swiggy.android.composer.feature.remindNudge.d) obj).invoke("click-meal-item");
                return Unit.f87273a;
            case 5:
                in.swiggy.android.widget.meals.compose.factory.g gVar = (in.swiggy.android.widget.meals.compose.factory.g) obj;
                gVar.f74871c.invoke("click-item-decrement");
                ICartService iCartService = gVar.f74879k;
                if (gVar.f74872d && (cart = iCartService.getCart()) != null) {
                    cart.H(gVar.f74876h);
                    iCartService.save();
                }
                return Unit.f87273a;
            case 6:
                ((u1) obj).e(null);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.multisizemxn.item.g gVar2 = (in.swiggy.android.widget.multisizemxn.item.g) obj;
                if (gVar2.f75930a == null || gVar2.f75933e.f57131c) {
                    z = false;
                } else {
                    n nVar = gVar2.f75934f;
                    in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) nVar.b;
                    SharedPreferences sharedPreferences = (SharedPreferences) nVar.f57224c;
                    String string = sharedPreferences.getString("last_session_id", "");
                    str = string != null ? string : "";
                    if (n.class.isAnonymousClass()) {
                        name = n.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = n.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
                    w.e(name, "Session changed from " + str + " to " + fVar2.G());
                    if (str.equals(fVar2.G())) {
                        z = false;
                    } else {
                        com.facebook.appevents.internal.e.O(sharedPreferences, "last_session_id", fVar2.G());
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                in.swiggy.android.widget.page.section.navigator.compose.kit.e eVar = (in.swiggy.android.widget.page.section.navigator.compose.kit.e) obj;
                String str2 = eVar.f76064e;
                if (str2 == null) {
                    str2 = ((in.swiggy.android.widget.page.section.navigator.compose.kit.c) CollectionsKt.U(eVar.f76063d)).f76052a;
                }
                return t.p(str2);
            case 9:
                return ((in.swiggy.android.widget.primaryfilters.b) obj).r1() == ThemeType.THEME_TYPE_DARK ? ThemeCategories.THEME_GOURMET : ThemeCategories.THEME_DEFAULT;
            case 10:
                in.swiggy.android.widget.rdg.compose.factory.c cVar2 = (in.swiggy.android.widget.rdg.compose.factory.c) obj;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                boolean z2 = cVar2.p;
                in.swiggy.android.tejas.feature.listing.rdg.model.a aVar2 = cVar2.f76612a;
                if (z2) {
                    RequestContextMetadata contextMetadata = aVar2.getContextMetadata();
                    String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId != null ? requestId : "");
                }
                coil3.svg.internal.a.g(cVar2.f76623m, linkedHashMap2);
                linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, aVar2.getWidgetId());
                Map mapC2 = cVar2.f76615e;
                if (mapC2 == null) {
                    mapC2 = p0.c();
                }
                linkedHashMap2.putAll(mapC2);
                return linkedHashMap2;
            case 11:
                in.swiggy.android.widget.reminder.nudge.v2.compose.b bVar = (in.swiggy.android.widget.reminder.nudge.v2.compose.b) obj;
                return bVar.f76720j.e(bVar.f76718h, null, bVar.f76717g);
            case 12:
                return ((IFeatureFlags) ((in.swiggy.android.widget.compact.item.compose.factory.j) obj).b).getValue("enable_vertical_listing_spacing_change");
            case 13:
                return ((IFeatureFlags) ((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj).b).getValue("android_sla_font_migration");
            case 14:
                in.swiggy.android.widget.rxcards.viewmodels.cta.c cVar3 = (in.swiggy.android.widget.rxcards.viewmodels.cta.c) obj;
                in.swiggy.android.commonsui.utils.dls.j jVar = cVar3.q;
                k kVar = cVar3.r;
                return in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf((int) kVar.s(in.swiggy.android.widget.rxcards.c.dimen_129dp)), Integer.valueOf((int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_148dp)), true, true, 481);
            case 15:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.j jVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rdg.j) obj;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                boolean zH = jVar2.h();
                in.swiggy.android.tejas.feature.listing.rdg.model.a aVar3 = jVar2.f78031a;
                if (zH) {
                    RequestContextMetadata contextMetadata2 = aVar3.getContextMetadata();
                    String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                    linkedHashMap3.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId2 != null ? requestId2 : "");
                }
                coil3.svg.internal.a.g(jVar2.s(), linkedHashMap3);
                linkedHashMap3.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, aVar3.getWidgetId());
                HashMap map = jVar2.f78036g;
                Map mapC3 = map;
                if (map == null) {
                    mapC3 = p0.c();
                }
                linkedHashMap3.putAll(mapC3);
                return linkedHashMap3;
            case 16:
                r rVar = (r) obj;
                AnalyticsData analyticsDataL = rVar.l();
                RIGEntity rIGEntity = rVar.f78101a;
                if (analyticsDataL == null || (mapC = analyticsDataL.getExtraData()) == null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata3 = rIGEntity.getContextMetadata();
                    String requestId3 = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                    String widgetId = rIGEntity.getWidgetId();
                    aVar4.getClass();
                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, widgetId);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(mapC);
                RequestContextMetadata contextMetadata4 = rIGEntity.getContextMetadata();
                if (contextMetadata4 != null && (metaData = contextMetadata4.getMetaData()) != null) {
                    linkedHashMap4.putAll(metaData);
                }
                return linkedHashMap4;
            case 17:
                in.swiggy.android.widget.rxcards.viewmodels.rig.t tVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.t) obj;
                return Integer.valueOf(tVar.f78111l.n(tVar.W1 ? in.swiggy.android.commonsui.ui.g.dimen_28dp : in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case 18:
                u uVar = (u) obj;
                return Integer.valueOf(uVar.f78111l.n(uVar.X1 ? in.swiggy.android.commonsui.ui.g.dimen_28dp : in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.widget.stackedDiscovery.animation.d((in.swiggy.android.widget.stackedDiscovery.databinding.c) obj);
            case 20:
                in.swiggy.android.widget.stackedDiscovery.utils.c cVar4 = (in.swiggy.android.widget.stackedDiscovery.utils.c) obj;
                HashMap map2 = (HashMap) cVar4.b.getF87262a();
                map2.putAll(cVar4.f78595a.a());
                return map2;
            case 21:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.f fVar3 = (in.swiggy.android.widget.stackedDiscovery.viewmodels.f) obj;
                in.swiggy.android.commonsui.utils.dls.j jVar3 = fVar3.f78634h;
                if (jVar3 != null) {
                    return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, fVar3.f78631e, null, null, false, false, 1022);
                }
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            case 22:
                return new ObservableField(((m) obj).c());
            case 23:
                return new ObservableField(((in.swiggy.android.widget.stackedDiscovery.viewmodels.n) obj).c());
            case 24:
                in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.b bVar2 = (in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.b) obj;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str3 = (String) bVar2.f78971g.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                String str4 = bVar2.f78968d;
                String strValueOf = String.valueOf(bVar2.f78970f);
                aVar5.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.d(str3, str4, null, strValueOf);
            case 25:
                in.swiggy.android.mndutils.interfaces.p pVar = ((in.swiggy.android.widget_grid_dinersone_restaurant.items.a) obj).f79003a.v;
                if (pVar != null) {
                    pVar.w();
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
            case 26:
                in.swiggy.android.widget_item_booking_card.a aVar6 = (in.swiggy.android.widget_item_booking_card.a) obj;
                if (aVar6.u) {
                    in.swiggy.android.widget.commons.cardheader.b bVarM0 = aVar6.M0();
                    if (bVarM0 != null && (cta = bVarM0.f69527a) != null && (link = cta.getLink()) != null) {
                        str = link;
                    }
                    aVar6.K0("view-all", str);
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                DinersoneRestaurant data = ((DinersoneRestaurantEntity) obj).getData();
                StringBuilder sb = new StringBuilder();
                sb.append(CollectionsKt.b0(data.getCuisines(), ", ", null, null, null, 54));
                if (!data.getCuisines().isEmpty() && (costForTwo = data.getCostForTwo()) != null && costForTwo.length() != 0) {
                    sb.append(" • ");
                    sb.append(data.getCostForTwo());
                }
                return sb.toString();
            case 28:
                return Integer.valueOf(((in.swiggy.android.widget_item_dinersone_restaurant.t) obj).T0().n(in.swiggy.android.commonsui.ui.g.dimen_112dp));
            default:
                in.swiggy.android.mndutils.interfaces.p pVar2 = ((in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a) obj).o;
                if (pVar2 != null) {
                    pVar2.w();
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
        }
    }
}

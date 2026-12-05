package in.swiggy.android.widget.dish.compose.factory;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.x0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.dls.p;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryItemEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.k1;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.list.paging.c0;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.s;
import in.swiggy.android.widget.presearchquery.compose.d0;
import in.swiggy.android.widget.rig.compose.kit.r1;
import in.swiggy.android.widget.rig.compose.kit.z1;
import in.swiggy.android.widget.rig.compose.o;
import in.swiggy.android.widget.rig.compose.x;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealTncWidget;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70789a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f70790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f70791d;

    public /* synthetic */ j(in.swiggy.android.widget.stackedDiscovery.viewmodels.l lVar, List list, in.swiggy.android.widget.stackedDiscovery.viewmodels.h hVar) {
        this.f70789a = 21;
        this.f70790c = lVar;
        this.b = list;
        this.f70791d = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0790  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [androidx.databinding.ObservableBoolean, androidx.databinding.a] */
    /* JADX WARN: Type inference failed for: r2v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r31v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r31v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        Object obj2;
        int iIntValue;
        String str;
        String value;
        String screenName;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH;
        int i2 = 19;
        int i3 = 3;
        int i4 = 10;
        int i5 = 2;
        Object obj3 = null;
        int i6 = 0;
        int i7 = 1;
        switch (this.f70789a) {
            case 0:
                List list = (List) this.b;
                in.swiggy.android.widget.compose.kit.h hVar = (in.swiggy.android.widget.compose.kit.h) this.f70790c;
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) this.f70791d;
                in.swiggy.android.widget.compose.kit.f fVar = (in.swiggy.android.widget.compose.kit.f) obj;
                fVar.getClass();
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(fVar.d((GridEntity) it.next(), in.swiggy.android.widget.compose.kit.h.a(hVar, dVar.c().h().size(), dVar.c().h().size() + 1, null, false, null, null, null, null, null, null, null, null, 33554428)));
                    arrayList2 = arrayList3;
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4.isEmpty()) {
                    arrayList = arrayList4;
                } else {
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        if (((List) it2.next()).isEmpty()) {
                            arrayList = null;
                        }
                    }
                    arrayList = arrayList4;
                }
                if (arrayList != null) {
                    return b0.r(arrayList);
                }
                return null;
            case 1:
                in.swiggy.android.widget.entity.masthead.compose.kit.j jVar = (in.swiggy.android.widget.entity.masthead.compose.kit.j) this.b;
                y2 y2Var = (y2) this.f70790c;
                y2 y2Var2 = (y2) this.f70791d;
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                boolean z = jVar.f71330h;
                w0Var.F(z ? ((Number) y2Var.getValue()).floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.b(z ? ((Number) y2Var2.getValue()).floatValue() : 1.0f);
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.text.h hVar2 = (androidx.compose.ui.text.h) this.b;
                Function0 function0 = (Function0) this.f70790c;
                androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj;
                x0 x0Var = (x0) ((h1) this.f70791d).getValue();
                if (x0Var == null) {
                    return Unit.f87273a;
                }
                int iG = x0Var.b.g(bVar.f6991a);
                if (!hVar2.b(iG, iG, "URL").isEmpty()) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.widget.grid.compose.factory.a aVar = (in.swiggy.android.widget.grid.compose.factory.a) this.b;
                od odVar = (od) this.f70790c;
                w1 w1Var = (w1) this.f70791d;
                Throwable th = (Throwable) obj;
                if (aVar.f71585l != odVar || aVar.f71584k != w1Var) {
                    return Unit.f87273a;
                }
                odVar.getClass();
                ((c0) odVar.b).d();
                aVar.a();
                w.l("ComposeSimilarRestaurantsCoordinator", th);
                aVar.n = null;
                return Unit.f87273a;
            case 4:
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) this.b;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) this.f70790c;
                ((b2) eVar.f29598c).f69854a.a(new k1(((in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) eVar.f29599d).h(aVar2), ((Integer) obj).intValue(), (Function0) this.f70791d));
                return Unit.f87273a;
            case 5:
                Context context = (Context) this.b;
                View view = (View) this.f70790c;
                Function1 function1 = (Function1) this.f70791d;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                String string = context.getString(p.cart_button_description);
                string.getClass();
                y.h(b0Var, string);
                y.e(b0Var, context.getString(p.cart_button_cta), new in.swiggy.android.widget.compact.item.compose.e(8, view, function1));
                return Unit.f87273a;
            case 6:
                ArrayList arrayList5 = (ArrayList) this.b;
                in.swiggy.android.widget.inlineFilters.viewmodels.g gVar = (in.swiggy.android.widget.inlineFilters.viewmodels.g) this.f70790c;
                ObservableInt observableInt = (ObservableInt) obj;
                observableInt.getClass();
                int i8 = observableInt.b;
                if (i8 < 0) {
                    return Unit.f87273a;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.W(i8, arrayList5);
                if (eVar2 == null) {
                    return Unit.f87273a;
                }
                in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar2 = gVar.f73604a;
                ObservableArrayList observableArrayList = gVar.A;
                observableArrayList.clear();
                LinkedHashMap linkedHashMap = gVar.u;
                List list3 = (List) linkedHashMap.get(eVar2.j());
                if (list3 == null) {
                    List listW0 = CollectionsKt.w0(eVar2.e(), gVar.K0().f73566a);
                    ArrayList arrayList6 = new ArrayList(b0.q(listW0, 10));
                    int i9 = 0;
                    for (Object obj4 : listW0) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            ?? r31 = obj3;
                            a0.p();
                            throw r31;
                        }
                        in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj4;
                        boolean zQ0 = gVar.Q0(eVar2.j(), dVar2.a().getId());
                        in.swiggy.android.widget.inlineFilters.viewmodels.d dVar3 = new in.swiggy.android.widget.inlineFilters.viewmodels.d(gVar, dVar2, eVar2, i9, 0);
                        in.swiggy.android.analytics.interfaces.a aVarK = gVar.k();
                        dagger.a aVar3 = gVar.f73614l;
                        if (aVar3 == null) {
                            ?? r32 = obj3;
                            Intrinsics.l("dlsImageLoader");
                            throw r32;
                        }
                        Object obj5 = aVar3.get();
                        obj5.getClass();
                        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) obj5;
                        dagger.a aVar4 = gVar.f73613k;
                        if (aVar4 == null) {
                            ?? r33 = obj3;
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw r33;
                        }
                        Object obj6 = aVar4.get();
                        obj6.getClass();
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) obj6;
                        BusinessLine businessLine = gVar.f73609g;
                        in.swiggy.android.widget.inlineFilters.viewmodels.d dVar4 = new in.swiggy.android.widget.inlineFilters.viewmodels.d(gVar, dVar2, eVar2, i9, 1);
                        in.swiggy.android.mvvm.services.k kVar = gVar.f73606d;
                        FilterUiType filterUiType = gVar.D;
                        Integer ranking = dVar2.a().getRanking();
                        arrayList6.add(new in.swiggy.android.viewmodels.e(eVar2, dVar2, zQ0, dVar3, aVarK, iVar, jVar2, businessLine, dVar4, false, kVar, false, filterUiType, Integer.valueOf(ranking != null ? ranking.intValue() : eVar2.o()), null, new in.swiggy.android.widget.inlineFilters.viewmodels.d(gVar, eVar2, dVar2, i9), 16384));
                        i9 = i10;
                        obj3 = obj3;
                    }
                    obj2 = obj3;
                    ArrayList arrayList7 = new ArrayList(arrayList6);
                    if (gVar.K0().f73567c && eVar2.e().size() > gVar.K0().f73566a) {
                        int i11 = gVar.K0().f73566a;
                        in.swiggy.android.mvvm.services.k kVar2 = gVar.f73606d;
                        String string2 = kVar2.getString(in.swiggy.dls.componentkit.l.dls_ck_view_all);
                        in.swiggy.android.dls.a aVar5 = new in.swiggy.android.dls.a(kVar2.getString(com.example.widget_inline_filters.e.view_all), kVar2.getString(com.example.widget_inline_filters.e.open_all_filter_options));
                        Map mapG = p0.g(new Pair("filterName", string2), new Pair("filterType", "filter button"), new Pair("hPosPill", String.valueOf(i11 + 1)), new Pair("smartFilter", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("inlineFilter", "true"), new Pair("state", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
                        try {
                            Gson gson = kotlin.jvm.internal.m.t().f31976a;
                            String json = gson == null ? gson.toJson(mapG) : GsonInstrumentation.toJson(gson, mapG);
                            if (json == null) {
                                json = "-";
                            }
                            str = json;
                        } catch (Exception e2) {
                            w.l("InlineFiltersViewModel", e2);
                            str = "-";
                        }
                        AnalyticsData analyticsDataL = gVar.l();
                        String str2 = (analyticsDataL == null || (screenName = analyticsDataL.getScreenName()) == null) ? "-" : screenName;
                        AnalyticsData analyticsDataL2 = gVar.l();
                        String str3 = (analyticsDataL2 == null || (value = analyticsDataL2.getValue()) == null) ? "-" : value;
                        HashMap mapF0 = gVar.F0();
                        mapF0.put("widgetId", bVar2.getWidgetId());
                        mapF0.put("inlineFilter", "true");
                        AnalyticsData analyticsData = new AnalyticsData(str2, str3, "-", null, "click-filter-view-all-cta", 9999, null, mapF0, 64, null);
                        HashMap mapF1 = gVar.F0();
                        mapF1.put("widgetId", bVar2.getWidgetId());
                        mapF1.put("inlineFilter", "true");
                        arrayList7.add(new in.swiggy.android.viewmodels.a("", false, null, null, analyticsData, gVar.k(), aVar5, true, gVar.D, null, gVar.f73609g, null, null, AnalyticsData.copy$default(analyticsData, null, null, str, "impression-filters-pill", null, null, null, mapF1, 115, null), new in.swiggy.android.widget.inlineFilters.viewmodels.e(gVar, string2), null, null, new in.swiggy.android.widget.inlineFilters.viewmodels.f(gVar, 3), 104960));
                    }
                    linkedHashMap.put(eVar2.j(), arrayList7);
                    list3 = arrayList7;
                } else {
                    obj2 = null;
                    i7 = 1;
                }
                observableArrayList.addAll(list3);
                ?? r0 = gVar.B;
                if (r0.b) {
                    r0.b();
                } else {
                    r0.f(i7);
                }
                gVar.C.b();
                List listB = bVar2.b().b();
                if (listB != null) {
                    Iterator it3 = listB.iterator();
                    int i12 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i12 = -1;
                        } else if (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.e) it3.next()).j(), eVar2.j())) {
                            i12++;
                        }
                    }
                    ?? ValueOf = i12 > -1 ? Integer.valueOf(i12) : obj2;
                    if (ValueOf != 0) {
                        iIntValue = ValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                bVar2.d(iIntValue);
                List listE = bVar2.b().e();
                List listB2 = bVar2.b().b();
                if (listE != null && listB2 != null && !listE.isEmpty()) {
                    bVar2.d(bVar2.a() + 1);
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.instamart.item.component.reels.e eVar3 = (in.swiggy.android.widget.instamart.item.component.reels.e) this.b;
                String str4 = (String) this.f70790c;
                u1 u1Var = (u1) this.f70791d;
                synchronized (eVar3.b) {
                    if (eVar3.b.get(str4) == u1Var) {
                        eVar3.b.remove(str4);
                    }
                    break;
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.widget.item.meals.d dVar5 = (in.swiggy.android.widget.item.meals.d) this.b;
                AnalyticsData analyticsData2 = (AnalyticsData) this.f70790c;
                in.swiggy.android.widget.item.meals.f fVar2 = (in.swiggy.android.widget.item.meals.f) this.f70791d;
                String str5 = (String) obj;
                str5.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = dVar5.f74518a;
                String screenName2 = analyticsData2.getScreenName();
                String value2 = analyticsData2.getValue();
                String str6 = value2 == null ? "" : value2;
                int i13 = fVar2.f74537i;
                int i14 = fVar2.f74536h;
                int i15 = i13 + 1;
                String context2 = analyticsData2.getContext();
                String str7 = context2 == null ? "" : context2;
                Map<String, String> extraData = analyticsData2.getExtraData();
                if (extraData == null) {
                    extraData = p0.c();
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
                int i16 = i14 + 1;
                linkedHashMap2.putIfAbsent(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i16));
                linkedHashMap2.putIfAbsent("vposw", String.valueOf(i16));
                aVar6.d(aVar6.s(screenName2, str5, str6, i15, str7, linkedHashMap2));
                return Unit.f87273a;
            case 9:
                String str8 = (String) this.b;
                in.swiggy.android.widget.menu.combo.item.compose.kit.d dVar6 = (in.swiggy.android.widget.menu.combo.item.compose.kit.d) this.f70790c;
                Function0 function2 = (Function0) this.f70791d;
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, str8);
                y.l(b0Var2, 0);
                y.o(b0Var2, dVar6.f74993g ? dVar6.t : dVar6.u);
                y.k(b0Var2, 0);
                y.e(b0Var2, dVar6.f74993g ? dVar6.w : dVar6.v, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(6, function2));
                return Unit.f87273a;
            case 10:
                androidx.compose.ui.graphics.l lVar = (androidx.compose.ui.graphics.l) this.b;
                m0 m0Var = (m0) this.f70790c;
                androidx.compose.ui.graphics.l lVar2 = (androidx.compose.ui.graphics.l) this.f70791d;
                androidx.compose.ui.graphics.drawscope.d dVar7 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar7.getClass();
                androidx.compose.ui.graphics.drawscope.d.i0(dVar7, lVar, m0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                androidx.compose.ui.graphics.drawscope.d.j0(dVar7, lVar2, in.swiggy.android.dls.compose.theme.a.i0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 11:
                in.swiggy.android.widget.menu.filter.badge.compose.factory.b bVar3 = (in.swiggy.android.widget.menu.filter.badge.compose.factory.b) this.b;
                String str9 = (String) this.f70790c;
                s sVar = (s) this.f70791d;
                if (((Boolean) obj).booleanValue()) {
                    in.swiggy.android.tejas.feature.menu.filter.model.b bVar4 = bVar3.f75215a;
                    SharedPreferences sharedPreferences = bVar3.f75226m;
                    for (Object obj7 : bVar4.a().b()) {
                        if (Intrinsics.e(((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj7).getFilterId(), str9)) {
                            obj3 = obj7;
                            cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj3;
                            if (cVar != null || (dVarH = cVar.getTooltip()) == null) {
                                return Unit.f87273a;
                            }
                            if (!bVar3.o.a(str9, dVarH, sharedPreferences)) {
                                return Unit.f87273a;
                            }
                            String strConcat = "menu_filter_tooltip_frequency_".concat(str9);
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putInt(strConcat, sharedPreferences.getInt(strConcat, 0) + 1);
                            editorEdit.apply();
                            String str10 = sVar.f75282a;
                            int i17 = sVar.b;
                            String str11 = sVar.f75283c;
                            str10.getClass();
                            bVar3.p(new s(str10, i17, str11, true));
                        }
                    }
                    cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj3;
                    if (cVar != null) {
                    }
                    return Unit.f87273a;
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.tejas.feature.menu.reorder.model.b bVar5 = (in.swiggy.android.tejas.feature.menu.reorder.model.b) this.b;
                in.swiggy.android.widget.menu.reorder.compose.c0 c0Var = (in.swiggy.android.widget.menu.reorder.compose.c0) this.f70790c;
                in.swiggy.android.widget.menu.reorder.compose.factory.d dVar8 = (in.swiggy.android.widget.menu.reorder.compose.factory.d) this.f70791d;
                Iterator it4 = bVar5.a().a().iterator();
                while (it4.hasNext()) {
                    in.swiggy.android.widget.menu.reorder.compose.j jVarI = dVar8.i((MenuItemV2Entity) it4.next(), bVar5.getWidgetType() == WidgetType.WIDGET_TYPE_MENU_REORDER_REVAMP);
                    q0 q0Var = c0Var.f75733e;
                    Object value3 = q0Var.getValue();
                    in.swiggy.android.widget.menu.reorder.compose.a0 a0Var = value3 instanceof in.swiggy.android.widget.menu.reorder.compose.a0 ? (in.swiggy.android.widget.menu.reorder.compose.a0) value3 : null;
                    if (a0Var != null) {
                        List<in.swiggy.android.widget.menu.reorder.compose.j> list4 = a0Var.f75716f;
                        ArrayList arrayList8 = new ArrayList(b0.q(list4, 10));
                        for (in.swiggy.android.widget.menu.reorder.compose.j jVarA : list4) {
                            if (jVarA.f75775a.equals(jVarI.f75775a)) {
                                jVarA = in.swiggy.android.widget.menu.reorder.compose.j.a(jVarI, jVarA.w);
                            }
                            arrayList8.add(jVarA);
                        }
                        q0Var.l(null, in.swiggy.android.widget.menu.reorder.compose.a0.n(a0Var, arrayList8, a0Var.f75717g || !jVarI.z.isEmpty(), 39));
                    }
                }
                return Unit.f87273a;
            case 13:
                d0 d0Var = (d0) this.b;
                View view2 = (View) this.f70790c;
                Function2 function3 = (Function2) this.f70791d;
                androidx.compose.foundation.lazy.staggeredgrid.d dVar9 = (androidx.compose.foundation.lazy.staggeredgrid.d) obj;
                dVar9.getClass();
                kotlinx.collections.immutable.b bVar6 = d0Var.f76161h;
                dVar9.f4156a.a(bVar6.size(), new androidx.compose.foundation.lazy.staggeredgrid.c(new s0(25, new in.swiggy.android.widget.grid.open.item.v4.compose.a(i4), bVar6), new in.swiggy.address.ui.editaddressV2.j(bVar6, i2), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.k(bVar6, view2, function3, 5), true, -1466459515)));
                return Unit.f87273a;
            case 14:
                Function1 function4 = (Function1) this.b;
                in.swiggy.android.widget.rating.item.compose.kit.d dVar10 = (in.swiggy.android.widget.rating.item.compose.kit.d) this.f70790c;
                h1 h1Var = (h1) this.f70791d;
                String str12 = (String) obj;
                str12.getClass();
                h1Var.setValue(str12);
                function4.invoke(new in.swiggy.android.widget.rating.item.compose.kit.c(dVar10.f76577c, str12));
                return Unit.f87273a;
            case 15:
                Function0 function5 = (Function0) this.b;
                in.swiggy.android.widget.rig.compose.kit.m mVar = (in.swiggy.android.widget.rig.compose.kit.m) this.f70790c;
                k0 k0Var = (k0) this.f70791d;
                androidx.compose.foundation.lazy.l lVar3 = (androidx.compose.foundation.lazy.l) obj;
                lVar3.getClass();
                if (function5 != null) {
                    ArrayList arrayList9 = mVar.f77752e;
                    lVar3.n(arrayList9.size(), new s0(29, new in.swiggy.android.widget.grid.open.item.v4.compose.a(15), arrayList9), new in.swiggy.android.widget.rig.compose.n(arrayList9, i6), new androidx.compose.runtime.internal.f(new o(arrayList9, k0Var, function5, i6), true, 2039820996));
                }
                return Unit.f87273a;
            case 16:
                in.swiggy.android.widget.rig.compose.kit.w wVar = (in.swiggy.android.widget.rig.compose.kit.w) this.b;
                Function0 function6 = (Function0) this.f70790c;
                k0 k0Var2 = (k0) this.f70791d;
                androidx.compose.foundation.lazy.l lVar4 = (androidx.compose.foundation.lazy.l) obj;
                lVar4.getClass();
                if (!wVar.f77834g.isEmpty()) {
                    if (function6 == null) {
                        defpackage.e.f("Nested child slots require the shared renderer registry");
                        return null;
                    }
                    ListBuilder listBuilder = wVar.f77834g;
                    lVar4.n(listBuilder.size(), new x(i6, listBuilder, new in.swiggy.android.widget.grid.open.item.v4.compose.a(16)), new in.swiggy.android.widget.rig.compose.n(listBuilder, i7), new androidx.compose.runtime.internal.f(new o(listBuilder, k0Var2, function6, i7), true, 2039820996));
                }
                return Unit.f87273a;
            case 17:
                r1 r1Var = (r1) this.b;
                Function0 function7 = (Function0) this.f70790c;
                k0 k0Var3 = (k0) this.f70791d;
                androidx.compose.foundation.lazy.l lVar5 = (androidx.compose.foundation.lazy.l) obj;
                lVar5.getClass();
                if (!r1Var.f77792g.isEmpty()) {
                    if (function7 == null) {
                        defpackage.e.f("Nested child slots require the shared renderer registry");
                        return null;
                    }
                    List list5 = r1Var.f77792g;
                    lVar5.n(list5.size(), new x(i7, list5, new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2)), new in.swiggy.android.widget.rig.compose.n(list5, i5), new androidx.compose.runtime.internal.f(new o(list5, k0Var3, function7, i5), true, 2039820996));
                }
                return Unit.f87273a;
            case 18:
                z1 z1Var = (z1) this.b;
                Function0 function8 = (Function0) this.f70790c;
                k0 k0Var4 = (k0) this.f70791d;
                androidx.compose.foundation.lazy.l lVar6 = (androidx.compose.foundation.lazy.l) obj;
                lVar6.getClass();
                if (!z1Var.f77860h.isEmpty()) {
                    if (function8 == null) {
                        defpackage.e.f("Nested Toing child slots require the shared renderer registry");
                        return null;
                    }
                    ListBuilder listBuilder2 = z1Var.f77860h;
                    lVar6.n(listBuilder2.size(), new x(i5, listBuilder2, new in.swiggy.android.widget.grid.open.item.v4.compose.a(20)), new in.swiggy.android.widget.rig.compose.n(listBuilder2, i3), new androidx.compose.runtime.internal.f(new o(listBuilder2, k0Var4, function8, i3), true, 2039820996));
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c cVar2 = (in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c) this.b;
                String str13 = (String) this.f70790c;
                Function0 function9 = (Function0) this.f70791d;
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                y.h(b0Var3, CollectionsKt.b0(cVar2.f78293d, "", null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(i5), 30));
                y.l(b0Var3, 0);
                y.e(b0Var3, str13, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(11, function9));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.c cVar3 = (in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.c) this.b;
                String str14 = (String) this.f70790c;
                Function0 function10 = (Function0) this.f70791d;
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                y.h(b0Var4, cVar3.f78314h);
                y.e(b0Var4, str14, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(12, function10));
                return Unit.f87273a;
            case 21:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.l lVar7 = (in.swiggy.android.widget.stackedDiscovery.viewmodels.l) this.f70790c;
                List list6 = (List) this.b;
                in.swiggy.android.widget.stackedDiscovery.viewmodels.h hVar3 = (in.swiggy.android.widget.stackedDiscovery.viewmodels.h) this.f70791d;
                ObservableInt observableInt2 = (ObservableInt) obj;
                observableInt2.getClass();
                int i18 = observableInt2.b;
                lVar7.M0(i18, (StackedDiscoveryItemEntity) list6.get(i18));
                hVar3.s.f(lVar7.M);
                return Unit.f87273a;
            case 22:
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) this.b;
                in.swiggy.android.dls.span.e eVar4 = (in.swiggy.android.dls.span.e) this.f70790c;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.o oVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.o) this.f70791d;
                Drawable drawable = (Drawable) obj;
                int i19 = OrderTrackingStatusCardView.N;
                drawable.getClass();
                orderTrackingStatusCardView.x = drawable;
                DlsTextView dlsTextView = orderTrackingStatusCardView.binding.v;
                orderTrackingStatusCardView.p(drawable, eVar4, (ImageSpan) oVar.b.invoke(drawable), orderTrackingStatusCardView.f81251d);
                Context context3 = orderTrackingStatusCardView.getContext();
                context3.getClass();
                dlsTextView.setText(eVar4.a(context3));
                return Unit.f87273a;
            case 23:
                in.swiggy.dls.common_component_kit.model.f fVar3 = (in.swiggy.dls.common_component_kit.model.f) this.b;
                DetailHalfCardView detailHalfCardView = (DetailHalfCardView) this.f70790c;
                BuyDealTncWidget buyDealTncWidget = (BuyDealTncWidget) this.f70791d;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                int i20 = DetailHalfCardView.t;
                Function1 function11 = fVar3.f79638e;
                if (function11 != null) {
                    function11.invoke(bool);
                }
                if (zBooleanValue) {
                    buyDealTncWidget.post(new in.swiggy.dls.do_component_kit.vouchercard.ui.d(detailHalfCardView, buyDealTncWidget, i6));
                }
                return Unit.f87273a;
            default:
                String str15 = (String) this.b;
                View view3 = (View) this.f70790c;
                Function0 function12 = (Function0) this.f70791d;
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                y.h(b0Var5, str15);
                y.e(b0Var5, null, new in.swiggy.dls.im.componentkit.addbutton.compose.c(i6, view3, function12));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2, Object obj3) {
        this.f70789a = i2;
        this.b = obj;
        this.f70790c = obj2;
        this.f70791d = obj3;
    }
}

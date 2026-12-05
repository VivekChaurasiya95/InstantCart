package in.swiggy.android.widget.menu.header.compose;

import android.animation.ValueAnimator;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.instamart.discovery.landing.compose.screen.s1;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.menu.header.compose.kit.l1;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.common_component_kit.radialfilterwidget.ui.RadialFiltersWidget;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75378a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i2) {
        this.f75378a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.listingkit.handlers.a aVar;
        String screenName;
        in.swiggy.android.listingkit.handlers.a aVar2;
        in.swiggy.android.listingkit.handlers.a aVar3;
        in.swiggy.android.listingkit.handlers.a aVar4;
        String screenName2;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        Map<String, String> extraData3;
        Map<String, String> extraData4;
        Map<String, String> extraData5;
        Map<String, String> extraData6;
        int i2 = this.f75378a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                l1 l1Var = (l1) obj2;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                List listJ = kotlin.collections.a0.j(l1Var.b, l1Var.f75568c);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listJ) {
                    if (!StringsKt.T((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                androidx.compose.ui.semantics.y.h(b0Var, CollectionsKt.b0(arrayList, ". ", null, null, null, 62));
                return Unit.f87273a;
            case 1:
                CTA cta = (CTA) obj;
                cta.getClass();
                ((in.swiggy.android.widget.multisizemxn.item.r) obj2).b(cta);
                return Unit.f87273a;
            case 2:
                String str = (String) obj;
                str.getClass();
                return ((in.swiggy.android.widget.presearchquery.compose.factory.k) obj2).f76210f.d(in.swiggy.android.widget.presearchquery.compose.factory.l.pre_search_query_title_accessibility, str);
            case 3:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.y.h(b0Var2, ((in.swiggy.android.widget.quick.item.compose.kit.a) obj2).f76532i);
                return Unit.f87273a;
            case 4:
                ((in.swiggy.android.widget.rdg.compose.factory.c) obj2).y();
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, ((in.swiggy.android.widget.restaurant.card.compose.m) obj2).f77007j);
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.graphics.painter.c.h((androidx.compose.ui.graphics.painter.c) obj2, dVar, dVar.h(), null, 6);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar2 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) obj2;
                in.swiggy.dls.componentkit.nuggets.imagechicletcard.uistate.a aVar5 = (in.swiggy.dls.componentkit.nuggets.imagechicletcard.uistate.a) obj;
                aVar5.getClass();
                RestaurantEntity restaurantEntity = dVar2.x;
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar6 = dVar2.d2;
                in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVarK1 = dVar2.k1();
                aVar6.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new Pair("overlayOffers", Boolean.valueOf((eVarK1.f81218c == null || aVar5.f81233a) ? false : true)));
                arrayList2.add(new Pair("oneBannerInfo", Boolean.valueOf((eVarK1.b == null || aVar5.b) ? false : true)));
                Boolean bool = eVarK1.f81221f;
                Boolean bool2 = Boolean.TRUE;
                arrayList2.add(new Pair("promoted", Boolean.valueOf(Intrinsics.e(bool, bool2) && !aVar5.f81234c)));
                arrayList2.add(new Pair("special", Boolean.valueOf(Intrinsics.e(eVarK1.f81222g, bool2) && !aVar5.f81235d)));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (((Boolean) ((Pair) obj4).b).booleanValue()) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add((String) ((Pair) it.next()).f87263a);
                }
                if (!arrayList4.isEmpty() && restaurantEntity.getData().q()) {
                    String str2 = restaurantEntity.getData().mId;
                    str2.getClass();
                    String str3 = restaurantEntity.getData().mName;
                    str3.getClass();
                    dVar2.e2.b(new in.swiggy.android.apputils.usecase.c(str2, str3, restaurantEntity.getData().isPromoted, arrayList4, dVar2.B, dVar2.e1.getWidgetId(), "ItemAdaptiveChicletViewModel"));
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.b bVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.b) obj2;
                bVar.h();
                Integer num = (Integer) bVar.K.b;
                boolean z = (num != null ? num.intValue() : 0) > 0;
                MenuItemV2Entity menuItemV2Entity = bVar.y1;
                if (menuItemV2Entity != null && z && bVar.W && (aVar = bVar.f78029l) != null) {
                    bVar.n();
                    aVar.Q0(menuItemV2Entity);
                    bVar.W = false;
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.j jVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.j) obj2;
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty() && jVar.s().q()) {
                    String str4 = jVar.s().mId;
                    str4.getClass();
                    String str5 = jVar.s().mName;
                    str5.getClass();
                    boolean z2 = jVar.s().isPromoted;
                    AnalyticsData analyticsData = jVar.b;
                    jVar.x.b(new in.swiggy.android.apputils.usecase.c(str4, str5, z2, list, (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "" : screenName, jVar.f78031a.getWidgetId(), "RDGViewModel"));
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.widget.rxcards.viewmodels.rig.c cVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.c) obj2;
                cVar.c();
                Integer num2 = (Integer) cVar.z.b;
                if ((num2 != null ? num2.intValue() : 0) > 0 && (aVar2 = cVar.f78052g) != null) {
                    in.swiggy.android.analytics.attribution.b bVar2 = cVar.f78049d;
                    if (bVar2 != null) {
                        cVar.v.k(bVar2);
                    }
                    MenuItemV2Entity menuItemV2Entity2 = cVar.D;
                    if (menuItemV2Entity2 == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar2.Q0(menuItemV2Entity2);
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.widget.rxcards.viewmodels.rig.d dVar3 = (in.swiggy.android.widget.rxcards.viewmodels.rig.d) obj2;
                boolean zU = in.swiggy.android.dish.dishviewmodels.h0.u(dVar3.b, dVar3.s, dVar3.x);
                ObservableBoolean observableBoolean = dVar3.N;
                if (observableBoolean.b != zU) {
                    observableBoolean.f(zU);
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.widget.rxcards.viewmodels.rig.j jVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.j) obj2;
                boolean zU2 = in.swiggy.android.dish.dishviewmodels.h0.u(jVar2.b, jVar2.t, jVar2.z);
                ObservableBoolean observableBoolean2 = jVar2.U;
                if (observableBoolean2.b != zU2) {
                    observableBoolean2.f(zU2);
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) obj2;
                mVar.c();
                Integer num3 = (Integer) mVar.B.b;
                if ((num3 != null ? num3.intValue() : 0) > 0 && (aVar3 = mVar.f78081i) != null) {
                    mVar.e();
                    MenuItemV2Entity menuItemV2Entity3 = mVar.G;
                    if (menuItemV2Entity3 == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar3.Q0(menuItemV2Entity3);
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) obj2;
                pVar.g();
                Integer num4 = (Integer) pVar.C.b;
                if ((num4 != null ? num4.intValue() : 0) > 0 && (aVar4 = pVar.f78095i) != null) {
                    pVar.h();
                    MenuItemV2Entity menuItemV2Entity4 = pVar.H;
                    if (menuItemV2Entity4 == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar4.Q0(menuItemV2Entity4);
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.widget.rxcards.viewmodels.rig.r rVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.r) obj2;
                List list2 = (List) obj;
                list2.getClass();
                if (!list2.isEmpty()) {
                    Restaurant restaurant = rVar.f78106g;
                    if (restaurant.q()) {
                        String str6 = restaurant.mId;
                        str6.getClass();
                        String str7 = restaurant.mName;
                        str7.getClass();
                        boolean z3 = restaurant.isPromoted;
                        AnalyticsData analyticsDataL = rVar.l();
                        rVar.B.b(new in.swiggy.android.apputils.usecase.c(str6, str7, z3, list2, (analyticsDataL == null || (screenName2 = analyticsDataL.getScreenName()) == null) ? "" : screenName2, rVar.f78101a.getWidgetId(), "RIGViewModel"));
                    }
                }
                return Unit.f87273a;
            case 16:
                in.swiggy.android.widget.searchlanding.loading.compose.factory.b bVar3 = (in.swiggy.android.widget.searchlanding.loading.compose.factory.b) obj2;
                in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar4.getClass();
                if (bVar4 instanceof in.swiggy.android.widget.searchlanding.loading.compose.b) {
                    Throwable th = ((in.swiggy.android.widget.searchlanding.loading.compose.b) bVar4).f78137a;
                    th.getClass();
                    if (bVar3.b.compareAndSet(false, true)) {
                        bVar3.f78145a.invoke(th);
                    }
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.android.widget.searchsuggestion.loading.compose.factory.b bVar5 = (in.swiggy.android.widget.searchsuggestion.loading.compose.factory.b) obj2;
                in.swiggy.android.widget.compose.kit.b bVar6 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar6.getClass();
                if (bVar6 instanceof in.swiggy.android.widget.searchsuggestion.loading.compose.b) {
                    Throwable th2 = ((in.swiggy.android.widget.searchsuggestion.loading.compose.b) bVar6).f78240a;
                    th2.getClass();
                    if (bVar5.b.compareAndSet(false, true)) {
                        bVar5.f78244a.invoke(th2);
                    }
                }
                return Unit.f87273a;
            case 18:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new s1((ExecutorService) obj2, 1);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.instamart.item.kit.f fVar = (in.swiggy.android.widget.instamart.item.kit.f) obj;
                fVar.getClass();
                in.swiggy.android.mndutils.interfaces.p pVar2 = ((in.swiggy.android.widget.stackedDiscovery.viewmodels.l) obj2).f78661g;
                if (fVar instanceof in.swiggy.android.widget.instamart.item.kit.e) {
                    pVar2.D(((in.swiggy.android.widget.instamart.item.kit.e) fVar).f74371a);
                } else {
                    if (!(fVar instanceof in.swiggy.android.widget.instamart.item.kit.d)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    pVar2.w();
                }
                return Unit.f87273a;
            case 20:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                in.swiggy.android.mndutils.interfaces.p pVar3 = ((in.swiggy.android.widget_grid_dinersone_restaurant.items.a) obj2).f79003a.v;
                if (pVar3 != null) {
                    pVar3.D(toolTipTargetData);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
            case 21:
                ToolTipTargetData toolTipTargetData2 = (ToolTipTargetData) obj;
                toolTipTargetData2.getClass();
                in.swiggy.android.mndutils.interfaces.p pVar4 = ((in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a) obj2).o;
                if (pVar4 != null) {
                    pVar4.D(toolTipTargetData2);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
            case 22:
                in.swiggy.android.widgetitem.dishfirst.v vVar = ((in.swiggy.android.widgetitem.dishfirst.j) obj2).b2;
                boolean zA = vVar.a();
                ObservableBoolean observableBoolean3 = vVar.f79511e;
                if (observableBoolean3.b != zA) {
                    observableBoolean3.f(zA);
                }
                return Unit.f87273a;
            case 23:
                in.swiggy.android.widgetitem.dishfirst.v vVar2 = ((in.swiggy.android.widgetitem.dishfirst.p) obj2).a2;
                boolean zA2 = vVar2.a();
                ObservableBoolean observableBoolean4 = vVar2.f79511e;
                if (observableBoolean4.b != zA2) {
                    observableBoolean4.f(zA2);
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.widgetitem.dishfirst.q qVar = (in.swiggy.android.widgetitem.dishfirst.q) obj2;
                String str8 = (String) obj;
                str8.getClass();
                MenuItem menuItem = qVar.T;
                in.swiggy.android.analytics.interfaces.a aVar7 = qVar.o;
                ObservableField observableField = qVar.d2;
                AnalyticsData analyticsData2 = qVar.s;
                int iHashCode = str8.hashCode();
                if (iHashCode != -1830792679) {
                    if (iHashCode != -1637988038) {
                        if (iHashCode == 1197017486 && str8.equals("click-item-serve-add")) {
                            in.swiggy.android.analytics.interfaces.a aVar8 = qVar.o;
                            String str9 = qVar.p;
                            String value = analyticsData2.getValue();
                            Map<String, String> extraData7 = analyticsData2.getExtraData();
                            if (extraData7 != null) {
                                extraData3 = new LinkedHashMap<>(extraData7);
                                extraData3.put("variant", String.valueOf(observableField.b));
                            } else {
                                extraData3 = analyticsData2.getExtraData();
                            }
                            aVar7.d(aVar8.l(str9, "click-item-serve-add", value, "-", extraData3));
                        }
                    } else if (str8.equals("click-item-serve")) {
                        CharSequence charSequence = (CharSequence) observableField.b;
                        String strValueOf = (charSequence == null || charSequence.length() == 0) ? String.valueOf(menuItem.serveSize.getText()) : String.valueOf(observableField.b);
                        in.swiggy.android.analytics.interfaces.a aVar9 = qVar.o;
                        String str10 = qVar.p;
                        String value2 = analyticsData2.getValue();
                        Map<String, String> extraData8 = analyticsData2.getExtraData();
                        if (extraData8 != null) {
                            extraData2 = new LinkedHashMap<>(extraData8);
                            extraData2.put("variant", strValueOf);
                        } else {
                            extraData2 = analyticsData2.getExtraData();
                        }
                        aVar7.d(aVar9.l(str10, "click-item-serve", value2, "-", extraData2));
                    }
                } else if (str8.equals("impression-item-serve")) {
                    CharSequence charSequence2 = (CharSequence) observableField.b;
                    String strValueOf2 = (charSequence2 == null || charSequence2.length() == 0) ? String.valueOf(menuItem.serveSize.getText()) : String.valueOf(observableField.b);
                    in.swiggy.android.analytics.interfaces.a aVar10 = qVar.o;
                    String str11 = qVar.p;
                    String value3 = analyticsData2.getValue();
                    Map<String, String> extraData9 = analyticsData2.getExtraData();
                    if (extraData9 != null) {
                        extraData = new LinkedHashMap<>(extraData9);
                        extraData.put("variant", strValueOf2);
                    } else {
                        extraData = analyticsData2.getExtraData();
                    }
                    aVar7.a(aVar10.l(str11, "impression-item-serve", value3, "-", extraData));
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.widgetitem.dishfirst.u uVar = (in.swiggy.android.widgetitem.dishfirst.u) obj2;
                String str12 = (String) obj;
                str12.getClass();
                MenuItem menuItem2 = uVar.T;
                in.swiggy.android.analytics.interfaces.a aVar11 = uVar.o;
                ObservableField observableField2 = uVar.e2;
                AnalyticsData analyticsData3 = uVar.s;
                int iHashCode2 = str12.hashCode();
                if (iHashCode2 != -1830792679) {
                    if (iHashCode2 != -1637988038) {
                        if (iHashCode2 == 1197017486 && str12.equals("click-item-serve-add")) {
                            in.swiggy.android.analytics.interfaces.a aVar12 = uVar.o;
                            String str13 = uVar.p;
                            String value4 = analyticsData3.getValue();
                            Map<String, String> extraData10 = analyticsData3.getExtraData();
                            if (extraData10 != null) {
                                extraData6 = new LinkedHashMap<>(extraData10);
                                extraData6.put("variant", String.valueOf(observableField2.b));
                            } else {
                                extraData6 = analyticsData3.getExtraData();
                            }
                            aVar11.d(aVar12.l(str13, "click-item-serve-add", value4, "-", extraData6));
                        }
                    } else if (str12.equals("click-item-serve")) {
                        CharSequence charSequence3 = (CharSequence) observableField2.b;
                        String strValueOf3 = (charSequence3 == null || charSequence3.length() == 0) ? String.valueOf(menuItem2.serveSize.getText()) : String.valueOf(observableField2.b);
                        in.swiggy.android.analytics.interfaces.a aVar13 = uVar.o;
                        String str14 = uVar.p;
                        String value5 = analyticsData3.getValue();
                        Map<String, String> extraData11 = analyticsData3.getExtraData();
                        if (extraData11 != null) {
                            extraData5 = new LinkedHashMap<>(extraData11);
                            extraData5.put("variant", strValueOf3);
                        } else {
                            extraData5 = analyticsData3.getExtraData();
                        }
                        aVar11.d(aVar13.l(str14, "click-item-serve", value5, "-", extraData5));
                    }
                } else if (str12.equals("impression-item-serve")) {
                    CharSequence charSequence4 = (CharSequence) observableField2.b;
                    String strValueOf4 = (charSequence4 == null || charSequence4.length() == 0) ? String.valueOf(menuItem2.serveSize.getText()) : String.valueOf(observableField2.b);
                    in.swiggy.android.analytics.interfaces.a aVar14 = uVar.o;
                    String str15 = uVar.p;
                    String value6 = analyticsData3.getValue();
                    Map<String, String> extraData12 = analyticsData3.getExtraData();
                    if (extraData12 != null) {
                        extraData4 = new LinkedHashMap<>(extraData12);
                        extraData4.put("variant", strValueOf4);
                    } else {
                        extraData4 = analyticsData3.getExtraData();
                    }
                    aVar11.a(aVar14.l(str15, "impression-item-serve", value6, "-", extraData4));
                }
                return Unit.f87273a;
            case 26:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                int i3 = NudgeCallOutView.f79723i;
                valueAnimator.getClass();
                ((NudgeCallOutView) obj2).f79725c = valueAnimator;
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.dls.common_component_kit.model.m mVar2 = (in.swiggy.dls.common_component_kit.model.m) obj;
                int i4 = RadialFiltersWidget.f79747g;
                mVar2.getClass();
                in.swiggy.dls.common_component_kit.model.n nVar = ((RadialFiltersWidget) obj2).b;
                if (nVar != null) {
                    nVar.b.invoke(mVar2);
                }
                return Unit.f87273a;
            case 28:
                ((com.google.android.exoplayer2.ui.g0) obj2).i(((Integer) obj).intValue());
                return Unit.f87273a;
            default:
                return PayModalOfferWidget.o((PayModalOfferWidget) obj2, (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) obj);
        }
    }
}

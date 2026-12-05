package com.moengage.richnotification.internal;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.compose.foundation.lazy.grid.p;
import androidx.compose.foundation.lazy.grid.q;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.q2;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.compose.screen.host.wf;
import in.swiggy.android.dls.filterchip.inline.MoreFilterChip;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.r;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.widget.compose.kit.y;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24774a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24777e;

    public /* synthetic */ b(String str, kotlinx.datetime.internal.format.parser.f fVar, int i2, kotlinx.datetime.internal.format.parser.e eVar) {
        this.f24774a = 12;
        this.f24776d = str;
        this.f24775c = fVar;
        this.b = i2;
        this.f24777e = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.widget.instamart.item.kit.marker.c eVar;
        int i2 = this.f24774a;
        Object obj = null;
        int iIndexOf = this.b;
        Object obj2 = this.f24777e;
        Object obj3 = this.f24775c;
        Object obj4 = this.f24776d;
        switch (i2) {
            case 0:
                int i3 = MoERichPushIntentService.b;
                StringBuilder sb = new StringBuilder();
                androidx.compose.ui.unit.a.z(sb, ((MoERichPushIntentService) obj3).f24771a, " onHandleIntent() : Navigation Direction: ", (String) obj4, ", current index: ");
                sb.append(((Ref$IntRef) obj2).f87427a);
                sb.append(", Total image count: ");
                sb.append(iIndexOf);
                return sb.toString();
            case 1:
                in.swiggy.android.constants.f.f39056d.clear();
                ((m) obj3).R4((Order) obj4, iIndexOf, (ICartService) obj2);
                return Unit.f87273a;
            case 2:
                List list = (List) obj4;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj2;
                p pVarH = ((in.swiggy.android.widget.list.paging.j) obj3).b.h();
                List list2 = pVarH.f3849m;
                if (list2.isEmpty() || list.isEmpty()) {
                    return null;
                }
                int i4 = ((q) CollectionsKt.U(list2)).f3850a;
                List<q> list3 = list2;
                int iA = o0.a(b0.q(list3, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (q qVar : list3) {
                    linkedHashMap.put(Integer.valueOf(qVar.f3850a), new androidx.compose.ui.unit.k(qVar.t));
                }
                int i5 = pVarH.n + iIndexOf;
                float fL0 = dVar.l0();
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    wf wfVar = (wf) objPrevious;
                    int i6 = wfVar.f35849a;
                    if (i6 >= i4) {
                        androidx.compose.ui.unit.k kVar = (androidx.compose.ui.unit.k) linkedHashMap.get(Integer.valueOf(i6));
                        if (kVar != null) {
                            if (kotlin.math.c.b(wfVar.f35850c * fL0) + ((int) (kVar.f8732a & 4294967295L)) <= i5) {
                            }
                        }
                    }
                    obj = objPrevious;
                    return (wf) obj;
                }
                return (wf) obj;
            case 3:
                Function1 function1 = (Function1) obj3;
                q2 q2Var = (q2) obj4;
                ((h1) obj2).setValue(Boolean.valueOf(q2Var.i() < -100.0f));
                q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                function1.invoke(Integer.valueOf(iIndexOf));
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj4;
                Function0 function0 = (Function0) obj2;
                in.swiggy.android.widget.instamart.item.kit.marker.c cVar = ((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj3).f44228a;
                if (cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d) {
                    in.swiggy.android.dls.compose.filterchip.dropdown.d dVar2 = (in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar;
                    eVar = in.swiggy.android.dls.compose.filterchip.dropdown.d.K(dVar2, in.swiggy.android.dls.compose.filterchip.dropdown.f.a(dVar2.b, Integer.valueOf(iIndexOf)), null, 6);
                } else {
                    if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    eVar = new in.swiggy.android.dls.compose.filterchip.dropdown.e(in.swiggy.android.dls.compose.filterchip.dropdown.f.a(((in.swiggy.android.dls.compose.filterchip.dropdown.e) cVar).b, Integer.valueOf(iIndexOf)));
                }
                if (cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e) {
                    aVar.K(eVar);
                    function0.invoke();
                } else {
                    in.swiggy.android.dls.compose.filterchip.dropdown.h hVar = (in.swiggy.android.dls.compose.filterchip.dropdown.h) aVar.f73254a;
                    in.swiggy.android.widget.instamart.item.kit.marker.c cVarF = hVar.f44229c.f(eVar);
                    if (cVarF != null) {
                        ((h1) aVar.b).setValue(in.swiggy.android.dls.compose.filterchip.dropdown.h.a(hVar, cVarF, null, 6));
                    }
                }
                return Unit.f87273a;
            case 5:
                MoreFilterChip moreFilterChip = (MoreFilterChip) obj3;
                EditText editText = (EditText) obj4;
                int i7 = MoreFilterChip.B;
                moreFilterChip.setMinWidth(iIndexOf);
                moreFilterChip.setMaxWidth(iIndexOf);
                moreFilterChip.p = false;
                editText.requestFocus();
                Object systemService = moreFilterChip.getContext().getSystemService("input_method");
                systemService.getClass();
                ((InputMethodManager) systemService).showSoftInput(editText, 1);
                ((in.swiggy.android.dls.filterchip.inline.c) obj2).f45102g.invoke();
                editText.setText("");
                return Unit.f87273a;
            case 6:
                in.swiggy.android.feature.explicitSignals.helpers.d dVar3 = (in.swiggy.android.feature.explicitSignals.helpers.d) obj3;
                Restaurant restaurant = (Restaurant) obj4;
                HashMap map = dVar3.f48675m;
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) map.get(restaurant.mId);
                if (((in.swiggy.android.tejas.feature.menu.explicitsignals.d) obj2).getMarkDislike() && aVar2 != null) {
                    dVar3.f48665c.add(iIndexOf, aVar2);
                    map.remove(restaurant.mId);
                }
                return Unit.f87273a;
            case 7:
                u uVar = (u) obj3;
                in.swiggy.android.feature.explicitSignals.helpers.d dVar4 = (in.swiggy.android.feature.explicitSignals.helpers.d) obj4;
                in.swiggy.android.feature.explicitSignals.viewmodels.d dVar5 = (in.swiggy.android.feature.explicitSignals.viewmodels.d) obj2;
                if (uVar != null && dVar4.i(new in.swiggy.android.feature.explicitSignals.helpers.a(dVar5, 1)) == null) {
                    return Unit.f87273a;
                }
                if (uVar != null) {
                    iIndexOf = dVar4.k().indexOf(dVar5);
                }
                String str = dVar5.f48687a.getData().mId;
                str.getClass();
                dVar4.h(iIndexOf, str);
                return Unit.f87273a;
            case 8:
                ((r) obj3).Z3(iIndexOf + 1, (in.swiggy.android.mxn.feature.stackedwidget.a) obj4, (Function0) obj2);
                return Unit.f87273a;
            case 9:
                in.swiggy.android.widget.menu.vertical.item.compose.factory.a aVar3 = (in.swiggy.android.widget.menu.vertical.item.compose.factory.a) obj3;
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj4;
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f75849a;
                String str2 = ((in.swiggy.android.widget.compose.kit.h) obj2).f69878c;
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = aVar3.f75850c;
                }
                String str3 = str2;
                String str4 = menuItemV2Entity.getData().getMenuItem().mId;
                AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
                String context = analyticsData != null ? analyticsData.getContext() : null;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = menuItemV2Entity.getWidgetId();
                aVar5.getClass();
                aVar4.a(aVar4.s(str3, "impression-item", str4, this.b, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
                return Unit.f87273a;
            case 10:
                in.swiggy.android.widget.page.section.navigator.compose.kit.c cVar2 = (in.swiggy.android.widget.page.section.navigator.compose.kit.c) obj3;
                String str5 = cVar2.f76052a;
                ((h1) obj2).setValue(str5);
                ((y) obj4).f69998a.invoke(new in.swiggy.android.widget.page.section.navigator.compose.kit.d(str5, cVar2.f76053c, iIndexOf));
                return Unit.f87273a;
            case 11:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj4, (Haptic) obj2);
                ((in.swiggy.dls.componentkit.orderitemcard.models.e) obj3).b.invoke(Integer.valueOf(iIndexOf + 1));
                return Unit.f87273a;
            default:
                StringBuilder sbV = w.v("Can not interpret the string '", (String) obj4, "' as ");
                sbV.append(((kotlinx.datetime.internal.format.parser.c) ((kotlinx.datetime.internal.format.parser.f) obj3).f88378a.get(iIndexOf)).b);
                sbV.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                sbV.append(((kotlinx.datetime.internal.format.parser.e) obj2).d());
                return sbV.toString();
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, int i2, Object obj3, int i3) {
        this.f24774a = i3;
        this.f24775c = obj;
        this.f24776d = obj2;
        this.b = i2;
        this.f24777e = obj3;
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f24774a = i3;
        this.f24775c = obj;
        this.f24776d = obj2;
        this.f24777e = obj3;
        this.b = i2;
    }

    public /* synthetic */ b(Object obj, int i2, Object obj2, Object obj3, int i3) {
        this.f24774a = i3;
        this.f24775c = obj;
        this.b = i2;
        this.f24776d = obj2;
        this.f24777e = obj3;
    }
}

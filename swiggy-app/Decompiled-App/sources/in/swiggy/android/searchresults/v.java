package in.swiggy.android.searchresults;

import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f64133a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64135d;

    public /* synthetic */ v(long j2, o0 o0Var, String str, String str2) {
        this.f64133a = j2;
        this.b = o0Var;
        this.f64134c = str;
        this.f64135d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0139  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [in.swiggy.android.feature.search.instamart.b] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [in.swiggy.android.feature.search.instamart.b] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Object next;
        in.swiggy.android.tejas.feature.listing.instamartheader.model.b bVar;
        RequestContextMetadata contextMetadata;
        in.swiggy.android.mvvm.base.a aVar;
        Object next2;
        String str2;
        in.swiggy.android.widget.primaryfilters.b bVar2;
        ?? arrayList;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2;
        Object next3;
        final in.swiggy.android.searchkit.h hVar = (in.swiggy.android.searchkit.h) obj;
        final o0 o0Var = this.b;
        long j2 = o0Var.I3;
        Function1 function1 = o0Var.w;
        o oVar = o0Var.s;
        in.swiggy.android.searchpagecommons.o oVar2 = o0Var.q;
        in.swiggy.android.feature.search.g0 g0Var = o0Var.u;
        in.swiggy.android.searchresults.guidedsearch.d dVar = o0Var.K3;
        long j3 = this.f64133a;
        if (j3 != j2) {
            return Unit.f87273a;
        }
        boolean zD = dVar.d(j3);
        List list = hVar.f63584a;
        boolean z = hVar.f63588f;
        if ((CollectionsKt.firstOrNull(list) instanceof in.swiggy.android.searchcommons.error.c) || (CollectionsKt.firstOrNull(hVar.f63584a) instanceof in.swiggy.android.doutils.viewmodels.b) || (CollectionsKt.firstOrNull(hVar.f63584a) instanceof in.swiggy.android.viewmodelfactoryutils.d) || (CollectionsKt.firstOrNull(hVar.f63584a) instanceof in.swiggy.android.viewmodelfactoryutils.f)) {
            oVar.a();
            o0Var.x4("error_state", z, false);
            List list2 = hVar.f63584a;
            if (zD) {
                o0Var.a5(j3, list2);
            } else {
                in.swiggy.android.searchcommons.s.Z3(o0Var, list2, 0, 0, null, 62);
            }
            return Unit.f87273a;
        }
        if (zD) {
            List listJ0 = hVar.f63584a;
            listJ0.getClass();
            in.swiggy.android.searchresults.guidedsearch.b bVar3 = (in.swiggy.android.searchresults.guidedsearch.b) dVar.b;
            if ((bVar3 == null || (bVar2 = bVar3.f64024a) == null) && (bVar2 = (in.swiggy.android.widget.primaryfilters.b) dVar.f64030c) == null) {
                j3 = j3;
            } else {
                Iterator it = listJ0.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.widget.primaryfilters.b) {
                        break;
                    }
                    i2++;
                }
                int i3 = i2;
                Object objW = CollectionsKt.W(i3, listJ0);
                in.swiggy.android.widget.primaryfilters.b bVar4 = objW instanceof in.swiggy.android.widget.primaryfilters.b ? (in.swiggy.android.widget.primaryfilters.b) objW : null;
                if (bVar4 != null) {
                    bVar2.f76415i = bVar4.f76415i;
                    bVar2.G = bVar4.G;
                    bVar2.P0(bVar4.F, false, true);
                }
                in.swiggy.android.searchresults.guidedsearch.b bVar5 = (in.swiggy.android.searchresults.guidedsearch.b) dVar.b;
                if (bVar5 != null) {
                    in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar3 = bVar5.f64026d;
                    in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarG = in.swiggy.android.searchresults.guidedsearch.d.g(bVar2);
                    if (!Intrinsics.e(eVarG != null ? eVarG.g() : null, eVar3 != null ? eVar3.g() : null)) {
                        if (eVar3 != null) {
                            List list3 = bVar2.F;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list3) {
                                in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar4 = eVar3;
                                in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar5 = eVarG;
                                if (obj2 instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                                    arrayList2.add(obj2);
                                }
                                eVar3 = eVar4;
                                eVarG = eVar5;
                            }
                            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar6 = eVar3;
                            eVar = eVarG;
                            Iterator it2 = arrayList2.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it2.next();
                            } while (!Intrinsics.e(((in.swiggy.android.widget.primaryfilters.internal.e) next3).f76427a.g(), eVar6.g()));
                            in.swiggy.android.widget.primaryfilters.internal.e eVar7 = (in.swiggy.android.widget.primaryfilters.internal.e) next3;
                            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar8 = eVar7 != null ? eVar7.f76427a : null;
                            if (eVar8 != null) {
                                eVar2 = eVar8;
                            }
                            if (eVar2 != null) {
                                bVar2.Q0(eVar2);
                            }
                        } else {
                            eVar = eVarG;
                        }
                        eVar2 = eVar;
                        if (eVar2 != null) {
                            bVar2.Q0(eVar2);
                        }
                    }
                }
                List listP = i3 >= 0 ? CollectionsKt.P(listJ0, i3 + 1) : listJ0;
                if (i3 > 0) {
                    List listW0 = CollectionsKt.w0(listJ0, i3);
                    arrayList = new ArrayList();
                    for (Object obj3 : listW0) {
                        if (obj3 instanceof in.swiggy.android.searchcommons.q) {
                            arrayList.add(obj3);
                        }
                    }
                } else {
                    arrayList = EmptyList.f87280a;
                }
                listJ0 = CollectionsKt.j0(listP, CollectionsKt.j0(kotlin.collections.z.c(bVar2), (Collection) arrayList));
            }
            hVar.f63584a = listJ0;
        } else {
            j3 = j3;
        }
        if (!o0Var.E3 && hVar.f63584a.isEmpty()) {
            return Unit.f87273a;
        }
        List<in.swiggy.android.mvvm.base.a> list4 = hVar.f63584a;
        list4.getClass();
        for (in.swiggy.android.mvvm.base.a aVar2 : list4) {
            g0Var.getClass();
            aVar2.getClass();
            CTA ctaA = aVar2 instanceof in.swiggy.android.searchresults.redirect.a ? ((in.swiggy.android.searchresults.redirect.a) aVar2).f64096a.a().a() : null;
            if (ctaA != null) {
                in.swiggy.android.listingkit.interfaces.k kVar = o0Var.c0;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k.v(kVar, ctaA.getType(), ctaA.getLink(), null, 4);
                o0Var.x4("redirected", z, false);
                io.reactivex.d dVar2 = o0Var.A0;
                if (dVar2 != null) {
                    dVar2.k(new s(5, new p(o0Var, 4)));
                    return Unit.f87273a;
                }
                Intrinsics.l("foregroundSubject");
                throw null;
            }
        }
        if (o0Var.a3) {
            in.swiggy.android.pagination.d dVarN4 = o0Var.N4();
            List list5 = hVar.f63584a;
            in.swiggy.android.pagination.d.e(dVarN4, false, null, 0, null, list5 instanceof ArrayList ? (ArrayList) list5 : null, false, 0, 0, 0, 494);
        }
        if (com.google.android.play.core.splitinstall.l.z(o0Var.E4())) {
            oVar2.z();
        }
        ((in.swiggy.android.instamart.repository.g) o0Var.J4().get()).a().f54000c = false;
        boolean z2 = o0Var.G2;
        final String str3 = this.f64134c;
        if (z2) {
            final long j4 = j3;
            o0Var.b4 = new Function0() { // from class: in.swiggy.android.searchresults.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    o0 o0Var2 = o0Var;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var2), null, null, new SearchResultVMProvider$initSearch$4$2$1(hVar, o0Var2, str3, j4, null), 3);
                    return Unit.f87273a;
                }
            };
            boolean z3 = ((in.swiggy.android.instamart.repository.g) o0Var.J4().get()).a().b;
            ArrayList arrayList3 = o0Var.f63529j;
            if (arrayList3 != null && arrayList3.isEmpty()) {
                str2 = null;
                break;
            }
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a) {
                        Iterator it4 = o0Var.f63529j.iterator();
                        do {
                            if (!it4.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it4.next();
                        } while (!(((in.swiggy.android.mvvm.base.a) next2) instanceof in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a));
                        in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) next2;
                        if (aVar3 != null) {
                            in.swiggy.android.instamart_widgets.searchresults.shimmer.a aVar4 = (in.swiggy.android.instamart_widgets.searchresults.shimmer.a) ((in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a) aVar3);
                            com.facebook.appevents.j.H("api_contain_ai_search_results", kotlin.collections.p0.e(new Pair("isAISearchResults", String.valueOf(z3))));
                            in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.c cVar = (in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.c) aVar4.f54901c.b;
                            if (cVar != null) {
                                cVar.f55050a = true;
                            }
                            str2 = null;
                            aVar4.f54902d.f(null);
                            aVar4.f54903e.f(null);
                            break;
                        }
                    }
                }
                str2 = null;
                break;
            }
            str = str2;
        } else {
            long j5 = j3;
            u1 u1Var = o0Var.H2;
            if (u1Var != null) {
                u1Var.e(null);
            }
            oVar2.A();
            function1.invoke(new y(0));
            oVar.c(str3, hVar);
            if (dVar.d(j5)) {
                if (dVar.d(j5)) {
                    str = null;
                    dVar.f64029a = null;
                    dVar.b = null;
                } else {
                    str = null;
                }
                function1.invoke(b0.b);
            } else {
                str = null;
            }
            o0Var.x4(str, z, true);
        }
        List list6 = hVar.f63584a;
        String str4 = o0Var.y3;
        Iterator it5 = list6.iterator();
        do {
            if (!it5.hasNext()) {
                next = str;
                break;
            }
            next = it5.next();
            aVar = (in.swiggy.android.mvvm.base.a) next;
            g0Var.getClass();
            aVar.getClass();
        } while (!(aVar instanceof in.swiggy.android.feature.search.instamart.b));
        in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) next;
        g0Var.getClass();
        boolean z4 = aVar5 instanceof in.swiggy.android.feature.search.instamart.b;
        ?? r7 = z4 ? (in.swiggy.android.feature.search.instamart.b) aVar5 : str;
        ?? r8 = r7 != 0 ? r7.v : str;
        list6.getClass();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list6) {
            if (obj4 instanceof in.swiggy.android.feature.search.instamart.b) {
                arrayList4.add(obj4);
            }
        }
        if (!arrayList4.isEmpty()) {
            in.swiggy.android.analytics.interfaces.a aVarK = o0Var.k();
            String strJ = o0Var.j();
            String str5 = z4 ? ((in.swiggy.android.feature.search.instamart.b) aVar5).y : str;
            JSONObject jSONObject = new JSONObject();
            String str6 = this.f64135d;
            if (str6 != null) {
                jSONObject.put("query", str6);
            }
            jSONObject.put("queryUniqueId", str4);
            if (str5 != null) {
                jSONObject.put("grid", str5);
            }
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String requestId = (r8 == 0 || (contextMetadata = r8.getContextMetadata()) == null) ? str : contextMetadata.getRequestId();
            ?? r2 = z4 ? (in.swiggy.android.feature.search.instamart.b) aVar5 : str;
            String widgetId = (r2 == 0 || (bVar = r2.v) == null) ? str : bVar.getWidgetId();
            aVar6.getClass();
            aVarK.a(aVarK.s(strJ, "IM-page-redirect", str6, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
        }
        return Unit.f87273a;
    }
}

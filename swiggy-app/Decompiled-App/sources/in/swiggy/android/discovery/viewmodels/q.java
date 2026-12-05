package in.swiggy.android.discovery.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.d0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43291a;
    public final /* synthetic */ r b;

    public /* synthetic */ q(r rVar, int i2) {
        this.f43291a = i2;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String screenName;
        String value;
        String string;
        String context;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List listD;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        List listE;
        int i2 = this.f43291a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (rVar.i3 && zBooleanValue) {
                    rVar.i3 = false;
                    rVar.s2(rVar.b3);
                }
                break;
            case 1:
                ((ArrayList) obj).getClass();
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = rVar.X2;
                ArrayList arrayList = new ArrayList();
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = rVar.l2;
                if (bVar2 != null && (aVarA = bVar2.a()) != null && (listD = aVarA.d()) != null && (eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.firstOrNull(listD)) != null && (listE = eVar.e()) != null) {
                    Iterator it = listE.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a().getTitle());
                    }
                }
                AnalyticsData analyticsDataK = bVar.a().k();
                if (analyticsDataK == null || (screenName = analyticsDataK.getScreenName()) == null) {
                    screenName = "Do-Event-Home";
                }
                String str = screenName;
                AnalyticsData analyticsDataK2 = bVar.a().k();
                if (analyticsDataK2 == null || (value = analyticsDataK2.getValue()) == null) {
                    value = "event-list-dropdown";
                }
                String str2 = value;
                AnalyticsData analyticsDataK3 = bVar.a().k();
                if (analyticsDataK3 == null || (context = analyticsDataK3.getContext()) == null) {
                    String strB0 = CollectionsKt.b0(arrayList, ",", null, null, null, 62);
                    try {
                        int iC = bVar.a().c();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        d0 d0VarB = kotlinx.serialization.json.m.b(Integer.valueOf(iC));
                        d0VarB.getClass();
                        d0 d0VarC = kotlinx.serialization.json.m.c(strB0);
                        d0VarC.getClass();
                        string = new kotlinx.serialization.json.z(linkedHashMap).toString();
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l(r.class.getSimpleName(), e2);
                        string = "";
                    }
                    context = string;
                }
                rVar.u2().d(rVar.u2().q(str, "all-event-click-L1", str2, "", context));
                break;
            case 2:
                Facet facet = (Facet) obj;
                facet.getClass();
                rVar.v2(facet);
                break;
            case 3:
                in.swiggy.android.discovery.b.x(rVar.f3, ((Boolean) obj).booleanValue());
                break;
            default:
                ((Integer) obj).getClass();
                in.swiggy.android.listingkit.handlers.c cVar = rVar.Y2;
                if (cVar != null) {
                    cVar.D2();
                }
                break;
        }
        return Unit.f87273a;
    }
}

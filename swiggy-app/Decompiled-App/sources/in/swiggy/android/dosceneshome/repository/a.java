package in.swiggy.android.dosceneshome.repository;

import in.swiggy.android.dineout.api.b;
import in.swiggy.android.dineout.api.e;
import in.swiggy.android.donetwork.transformers.c;
import in.swiggy.android.donetwork.transformers.d;
import in.swiggy.android.doutils.DineoutMnDPage;
import in.swiggy.android.tejas.r;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f47270a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f47271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f47272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f47273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f47274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.donetwork.transformers.a f47275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f47276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mndutils.locationintelligence.a f47277i;

    public a(b bVar, e eVar, in.swiggy.android.commons.utils.a aVar, c cVar, d dVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar2, in.swiggy.android.dodigitalmenu.transformers.c cVar3, in.swiggy.android.mndutils.locationintelligence.a aVar3) {
        eVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        aVar3.getClass();
        this.f47270a = bVar;
        this.b = eVar;
        this.f47271c = aVar;
        this.f47272d = cVar;
        this.f47273e = dVar;
        this.f47274f = cVar2;
        this.f47275g = aVar2;
        this.f47276h = cVar3;
        this.f47277i = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:0: B:47:0x00b1->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    public final n a(String str, String str2, double d2, double d3, Object obj, boolean z, String str3) {
        String tags;
        boolean z2;
        g<Response<com.swiggy.gandalf.widgets.v2.Response>> gVarC;
        Map deselectedFacets;
        Collection collectionValues;
        Iterator it;
        str.getClass();
        Boolean boolValueOf = str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_HOME.getPageName()) ? Boolean.valueOf(((j) ((in.swiggy.koordinates.compass.impl.c) this.f47277i.f57181a).f85010f.getValue()).b instanceof l) : null;
        boolean z3 = obj instanceof in.swiggy.android.tejas.feature.restaurant.model.d;
        in.swiggy.android.tejas.feature.restaurant.model.d dVar = z3 ? (in.swiggy.android.tejas.feature.restaurant.model.d) obj : null;
        if (dVar == null || !str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_COLLECTION.getPageName())) {
            dVar = null;
        }
        if (dVar == null || (tags = dVar.getTags()) == null || StringsKt.T(tags)) {
            tags = null;
        }
        int i2 = 0;
        if (dVar == null) {
            z2 = false;
        } else {
            Map facets = dVar.getFacets();
            if (facets == null) {
                facets = p0.c();
            }
            Collection collectionValues2 = facets.values();
            if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
                deselectedFacets = dVar.getDeselectedFacets();
                if (deselectedFacets == null) {
                    deselectedFacets = p0.c();
                }
                collectionValues = deselectedFacets.values();
                if (collectionValues instanceof Collection) {
                    it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((List) it.next()).isEmpty()) {
                                z2 = true;
                            }
                        }
                    }
                } else {
                    it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((List) it.next()).isEmpty()) {
                                z2 = true;
                            }
                        }
                    }
                }
                z2 = false;
            } else {
                Iterator it2 = collectionValues2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        deselectedFacets = dVar.getDeselectedFacets();
                        if (deselectedFacets == null) {
                            deselectedFacets = p0.c();
                        }
                        collectionValues = deselectedFacets.values();
                        if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                            it = collectionValues.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((List) it.next()).isEmpty()) {
                                    }
                                }
                            }
                        }
                        z2 = false;
                    } else if (!((List) it2.next()).isEmpty()) {
                    }
                    z2 = true;
                }
            }
        }
        Map metaMap = dVar != null ? dVar.getMetaMap() : null;
        boolean z4 = metaMap == null || metaMap.isEmpty();
        if (str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_HOME.getPageName()) && !Intrinsics.e(boolValueOf, Boolean.TRUE) && in.swiggy.android.mndutils.litemode.a.b && !in.swiggy.android.mndutils.litemode.a.f57157d && !in.swiggy.android.mndutils.litemode.a.f57156c) {
            if (!in.swiggy.android.mndutils.litemode.a.f57158e) {
                in.swiggy.android.mndutils.litemode.a.f57156c = true;
                in.swiggy.android.mndutils.litemode.a.f57160g = 0;
                in.swiggy.android.mndutils.litemode.e eVar = in.swiggy.android.mndutils.litemode.a.f57159f;
                if (eVar != null) {
                    eVar.U3(new in.swiggy.android.instamart_widgets.pdp.infocard.d(eVar, 23));
                }
            } else if (in.swiggy.android.mndutils.litemode.a.b && !in.swiggy.android.mndutils.litemode.a.f57157d) {
                in.swiggy.android.mndutils.litemode.a.f57156c = true;
                in.swiggy.android.mndutils.litemode.e eVar2 = in.swiggy.android.mndutils.litemode.a.f57159f;
                if (eVar2 != null) {
                    eVar2.U3(new in.swiggy.android.mndutils.litemode.b(eVar2, in.swiggy.android.mndutils.litemode.a.f57160g, i2));
                }
            }
        }
        in.swiggy.android.tejas.feature.common.a aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
        if (str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_UPCOMING_BOOKINGS.getPageName())) {
            in.swiggy.android.tejas.feature.restaurant.model.d dVar2 = z3 ? (in.swiggy.android.tejas.feature.restaurant.model.d) obj : null;
            Object objA = dVar2 != null ? in.swiggy.android.tejas.feature.restaurant.model.d.a(dVar2, -2097153) : obj;
            String subPage = dVar2 != null ? dVar2.getSubPage() : null;
            boolean zG = ((in.swiggy.android.dependencyconfig.d) this.f47271c).g();
            b bVar = this.f47270a;
            gVarC = zG ? bVar.j(String.valueOf(d2), String.valueOf(d3), subPage, objA, boolValueOf, aVar, z) : bVar.a(String.valueOf(d2), String.valueOf(d3), subPage, objA, boolValueOf, aVar, z);
        } else {
            if (str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_COLLECTION.getPageName()) && tags != null && !z2 && z4) {
                if (str2 == null) {
                    str2 = "";
                }
                String strValueOf = String.valueOf(d2);
                String strValueOf2 = String.valueOf(d3);
                boolean zG2 = ((in.swiggy.android.dependencyconfig.d) this.f47271c).g();
                b bVar2 = this.f47270a;
                gVarC = zG2 ? bVar2.e(str2, strValueOf, strValueOf2, str3, tags) : bVar2.g(str2, strValueOf, strValueOf2, str3, tags);
            } else if (((in.swiggy.android.dependencyconfig.d) this.f47271c).g()) {
                boolean zEquals = str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_STEAL_DEAL_VOUCHER_COLLECTIONS.getPageName());
                b bVar3 = this.f47270a;
                if (zEquals) {
                    gVarC = bVar3.b(str2 != null ? str2 : "", String.valueOf(d2), String.valueOf(d3), str2, obj, boolValueOf, aVar, z);
                } else {
                    gVarC = bVar3.h(str, String.valueOf(d2), String.valueOf(d3), str2, obj, boolValueOf, aVar, z);
                }
            } else if (str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_STEAL_DEAL.getPageName())) {
                gVarC = this.f47270a.d(str, String.valueOf(d2), String.valueOf(d3), str2, obj, boolValueOf, aVar, z);
            } else {
                boolean zEquals2 = str.equals(DineoutMnDPage.DINEOUT_MND_PAGE_STEAL_DEAL_VOUCHER_COLLECTIONS.getPageName());
                b bVar4 = this.f47270a;
                if (zEquals2) {
                    gVarC = bVar4.i(str2 != null ? str2 : "", String.valueOf(d2), String.valueOf(d3), str2, obj, boolValueOf, aVar, z);
                } else {
                    gVarC = bVar4.c(str, String.valueOf(d2), String.valueOf(d3), str2, obj, boolValueOf, aVar, z);
                }
            }
        }
        return r.d(r.INSTANCE, gVarC, this.f47274f, this.f47272d, this.f47275g, this.f47276h, null, 66);
    }
}

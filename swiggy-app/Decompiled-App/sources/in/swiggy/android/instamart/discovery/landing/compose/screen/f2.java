package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor;
import in.swiggy.android.instamart_base.store.StoreType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 implements in.swiggy.android.widget.list.paging.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f53699a;

    public f2(g2 g2Var) {
        this.f53699a = g2Var;
    }

    @Override // in.swiggy.android.widget.list.paging.q
    public final Object a(in.swiggy.android.widget.list.paging.a0 a0Var, kotlin.coroutines.d dVar) {
        g2 g2Var = this.f53699a;
        in.swiggy.android.instamart.discovery.landing.compose.screen.api.a aVar = g2Var.f53717e;
        boolean z = g2Var.K;
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntityA = g2Var.f53716d;
        if (!z) {
            instamartDiscoveryLandingEntityA = InstamartDiscoveryLandingEntity.a(instamartDiscoveryLandingEntityA, null, null, null, null, 1048563);
        }
        String str = a0Var != null ? a0Var.f74639a : null;
        Map map = a0Var != null ? a0Var.b : null;
        instamartDiscoveryLandingEntityA.getClass();
        String str2 = instamartDiscoveryLandingEntityA.b;
        Map map2 = instamartDiscoveryLandingEntityA.r;
        Map map3 = instamartDiscoveryLandingEntityA.s;
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(map2);
        if (!StringsKt.T(str2)) {
            linkedHashMapS.putIfAbsent("collection.id", str2);
            linkedHashMapS.putIfAbsent("collection_id", str2);
        }
        String str3 = (String) map3.get(LandingCollectionDeeplinkProcessor.COLLECTION_COMPARISON_FIXTURE_FILE);
        if (str3 != null) {
        }
        String str4 = (String) map3.get(LandingCollectionDeeplinkProcessor.COLLECTION_COMPARISON_FIXTURE_ID);
        if (str4 != null) {
            linkedHashMapS.put(LandingCollectionDeeplinkProcessor.COLLECTION_COMPARISON_FIXTURE_ID, str4);
        }
        String str5 = instamartDiscoveryLandingEntityA.f33942e;
        if (str5 == null) {
            str5 = "";
        }
        if (StringsKt.T(str5)) {
            str5 = in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d.COLLECTION_PAGE_XP_KEY;
        }
        String str6 = str5;
        String strF = instamartDiscoveryLandingEntityA.f33940c;
        String str7 = instamartDiscoveryLandingEntityA.f33941d;
        String str8 = instamartDiscoveryLandingEntityA.f33943f;
        String str9 = instamartDiscoveryLandingEntityA.f33945h;
        if (StringsKt.T(str9)) {
            str9 = "store-menu-items-instamart";
        }
        String str10 = str9;
        in.swiggy.android.instamart.models.d dVar2 = new in.swiggy.android.instamart.models.d(instamartDiscoveryLandingEntityA.f33950m, instamartDiscoveryLandingEntityA.n, instamartDiscoveryLandingEntityA.o, instamartDiscoveryLandingEntityA.p, instamartDiscoveryLandingEntityA.q);
        String str11 = instamartDiscoveryLandingEntityA.f33948k;
        LinkedHashMap linkedHashMap = g2Var.b2;
        LinkedHashMap linkedHashMap2 = g2Var.c2;
        String str12 = g2Var.d2;
        in.swiggy.android.instamart.repository.k kVar = aVar.f53629c;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) aVar.b).f85010f.getValue()).f84864a;
        if (strF == null) {
            strF = kVar.f(StoreType.PRIMARY);
        }
        if (str7 == null) {
            str7 = (String) CollectionsKt.firstOrNull(kVar.e());
        }
        String strC = kVar.c();
        MapBuilder mapBuilder = new MapBuilder();
        if (strF != null) {
        }
        if (str7 != null) {
        }
        if (strC != null) {
            mapBuilder.put("metainfo", strC);
        }
        MapBuilder mapBuilderB = mapBuilder.b();
        String str13 = strF;
        in.swiggy.android.tejas.feature.restaurant.model.d dVar3 = new in.swiggy.android.tejas.feature.restaurant.model.d(str, str12, map, null, null, null, null, false, null, null, null, str2, null, null, null, null, null, null, !mapBuilderB.isEmpty() ? mapBuilderB : null, null, null, str11, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -2361352, 15);
        if (linkedHashMap != null) {
            dVar3.l(linkedHashMap);
        }
        if (linkedHashMap2 != null) {
            dVar3.k(linkedHashMap2);
        }
        return kotlinx.coroutines.flow.i.k(aVar.f53628a.c(str6, eVar.f85061a, eVar.b, dVar3, str13, str8, str10, dVar2, linkedHashMapS, null), dVar);
    }
}

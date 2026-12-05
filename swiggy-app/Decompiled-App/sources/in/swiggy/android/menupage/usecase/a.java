package in.swiggy.android.menupage.usecase;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.listing.m;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.tejas.feature.menu.usecase.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.repository.interfaces.a f56698a;
    public final in.swiggy.android.analytics.newrelic.b b;

    public a(in.swiggy.android.tejas.feature.menu.repository.interfaces.a aVar, in.swiggy.android.analytics.newrelic.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.f56698a = aVar;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(boolean z, double d2, double d3, String str, PostableMenuRequest postableMenuRequest, String str2, Map map, ContinuationImpl continuationImpl) {
        GetMenuListingUseCase$execute$1 getMenuListingUseCase$execute$1;
        String str3;
        String str4;
        long j2;
        if (continuationImpl instanceof GetMenuListingUseCase$execute$1) {
            getMenuListingUseCase$execute$1 = (GetMenuListingUseCase$execute$1) continuationImpl;
            int i2 = getMenuListingUseCase$execute$1.f56683f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                getMenuListingUseCase$execute$1.f56683f = i2 - Integer.MIN_VALUE;
            } else {
                getMenuListingUseCase$execute$1 = new GetMenuListingUseCase$execute$1(this, continuationImpl);
            }
        } else {
            getMenuListingUseCase$execute$1 = new GetMenuListingUseCase$execute$1(this, continuationImpl);
        }
        GetMenuListingUseCase$execute$1 getMenuListingUseCase$execute$2 = getMenuListingUseCase$execute$1;
        Object objB = getMenuListingUseCase$execute$2.f56681d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = getMenuListingUseCase$execute$2.f56683f;
        if (i3 == 0) {
            l.b(objB);
            long jCurrentTimeMillis = System.currentTimeMillis();
            getMenuListingUseCase$execute$2.f56679a = str;
            getMenuListingUseCase$execute$2.b = "old";
            getMenuListingUseCase$execute$2.f56680c = jCurrentTimeMillis;
            getMenuListingUseCase$execute$2.f56683f = 1;
            objB = ((in.swiggy.android.tejas.feature.menu.repository.impl.a) this.f56698a).b(str, z, d2, d3, str2, postableMenuRequest, map, getMenuListingUseCase$execute$2);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            str3 = str;
            str4 = "old";
            j2 = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = getMenuListingUseCase$execute$2.f56680c;
            str4 = getMenuListingUseCase$execute$2.b;
            str3 = getMenuListingUseCase$execute$2.f56679a;
            l.b(objB);
        }
        f fVar = (f) objB;
        Pair pair = new Pair("response_time", new Long(System.currentTimeMillis() - j2));
        Pair pair2 = new Pair("request_type", str4);
        if (str3 == null) {
            str3 = "";
        }
        this.b.a("menu_api_response_time", p0.g(pair, pair2, new Pair("rx_id", str3), new Pair("api_fallback", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            f.a aVar = f.Companion;
            in.swiggy.android.tejas.feature.listing.l lVarA = ((m) hVar.c()).a();
            Boolean boolD = hVar.d();
            Integer numB = hVar.b();
            aVar.getClass();
            return new h(lVarA, boolD, numB);
        }
        if (!(fVar instanceof g)) {
            return f.a.a(f.Companion, new q("Invalid response", null, null, null, null, 30), null, null, 30);
        }
        f.a aVar2 = f.Companion;
        g gVar = (g) fVar;
        s sVarA = gVar.a();
        Boolean boolE = gVar.e();
        Object objD = gVar.d();
        Integer numC = gVar.c();
        String strB = gVar.b();
        aVar2.getClass();
        sVarA.getClass();
        return new g(sVarA, boolE, objD, numC, strB);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, ContinuationImpl continuationImpl) {
        GetMenuListingUseCase$executeResolveMenu$1 getMenuListingUseCase$executeResolveMenu$1;
        String str3;
        String str4;
        long j2;
        if (continuationImpl instanceof GetMenuListingUseCase$executeResolveMenu$1) {
            getMenuListingUseCase$executeResolveMenu$1 = (GetMenuListingUseCase$executeResolveMenu$1) continuationImpl;
            int i2 = getMenuListingUseCase$executeResolveMenu$1.f56688f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                getMenuListingUseCase$executeResolveMenu$1.f56688f = i2 - Integer.MIN_VALUE;
            } else {
                getMenuListingUseCase$executeResolveMenu$1 = new GetMenuListingUseCase$executeResolveMenu$1(this, continuationImpl);
            }
        } else {
            getMenuListingUseCase$executeResolveMenu$1 = new GetMenuListingUseCase$executeResolveMenu$1(this, continuationImpl);
        }
        GetMenuListingUseCase$executeResolveMenu$1 getMenuListingUseCase$executeResolveMenu$2 = getMenuListingUseCase$executeResolveMenu$1;
        Object obj = getMenuListingUseCase$executeResolveMenu$2.f56686d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = getMenuListingUseCase$executeResolveMenu$2.f56688f;
        if (i3 == 0) {
            l.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            getMenuListingUseCase$executeResolveMenu$2.f56684a = str;
            getMenuListingUseCase$executeResolveMenu$2.b = "old";
            getMenuListingUseCase$executeResolveMenu$2.f56685c = jCurrentTimeMillis;
            getMenuListingUseCase$executeResolveMenu$2.f56688f = 1;
            Object objC = ((in.swiggy.android.tejas.feature.menu.repository.impl.a) this.f56698a).c(str, z, d2, d3, str2, postableMenuRequest, getMenuListingUseCase$executeResolveMenu$2);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            str3 = str;
            str4 = "old";
            obj = objC;
            j2 = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = getMenuListingUseCase$executeResolveMenu$2.f56685c;
            str4 = getMenuListingUseCase$executeResolveMenu$2.b;
            str3 = getMenuListingUseCase$executeResolveMenu$2.f56684a;
            l.b(obj);
        }
        f fVar = (f) obj;
        this.b.a("menu_api_response_time", p0.g(new Pair("response_time", new Long(System.currentTimeMillis() - j2)), new Pair("request_type", str4), new Pair("rx_id", str3), new Pair("api_fallback", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            f.a aVar = f.Companion;
            in.swiggy.android.tejas.feature.listing.l lVarA = ((m) hVar.c()).a();
            Boolean boolD = hVar.d();
            Integer numB = hVar.b();
            aVar.getClass();
            return new h(lVarA, boolD, numB);
        }
        if (!(fVar instanceof g)) {
            return f.a.a(f.Companion, new q("Invalid response", null, null, null, null, 30), null, null, 30);
        }
        f.a aVar2 = f.Companion;
        g gVar = (g) fVar;
        s sVarA = gVar.a();
        Boolean boolE = gVar.e();
        Object objD = gVar.d();
        Integer numC = gVar.c();
        String strB = gVar.b();
        aVar2.getClass();
        sVarA.getClass();
        return new g(sVarA, boolE, objD, numC, strB);
    }
}

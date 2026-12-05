package coil3.network.ktor3.internal;

import coil3.network.k;
import coil3.network.l;
import io.ktor.http.m;
import io.ktor.http.r;
import io.ktor.http.z;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final io.ktor.client.request.c a(l lVar, ContinuationImpl continuationImpl) {
        UtilsKt$toHttpRequestBuilder$1 utilsKt$toHttpRequestBuilder$1;
        if (continuationImpl instanceof UtilsKt$toHttpRequestBuilder$1) {
            utilsKt$toHttpRequestBuilder$1 = (UtilsKt$toHttpRequestBuilder$1) continuationImpl;
            int i2 = utilsKt$toHttpRequestBuilder$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                utilsKt$toHttpRequestBuilder$1.b = i2 - Integer.MIN_VALUE;
            } else {
                utilsKt$toHttpRequestBuilder$1 = new UtilsKt$toHttpRequestBuilder$1(continuationImpl);
            }
        } else {
            utilsKt$toHttpRequestBuilder$1 = new UtilsKt$toHttpRequestBuilder$1(continuationImpl);
        }
        Object obj = utilsKt$toHttpRequestBuilder$1.f13744a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = utilsKt$toHttpRequestBuilder$1.b;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            byte[] bArr = (byte[]) obj;
            if (bArr == null) {
                return null;
            }
            if (bArr instanceof io.ktor.http.content.c) {
                throw null;
            }
            throw null;
        }
        kotlin.l.b(obj);
        io.ktor.client.request.c cVar = new io.ktor.client.request.c();
        z.b(cVar.f86048a, lVar.f13757a);
        r rVar = r.b;
        String str = lVar.b;
        str.getClass();
        r rVar2 = r.b;
        if (!str.equals(rVar2.f86213a)) {
            rVar2 = r.f86204c;
            if (!str.equals(rVar2.f86213a)) {
                rVar2 = r.f86205d;
                if (!str.equals(rVar2.f86213a)) {
                    rVar2 = r.f86206e;
                    if (!str.equals(rVar2.f86213a)) {
                        rVar2 = r.f86210i;
                        if (!str.equals(rVar2.f86213a)) {
                            rVar2 = r.f86207f;
                            if (!str.equals(rVar2.f86213a)) {
                                rVar2 = r.f86208g;
                                if (!str.equals(rVar2.f86213a)) {
                                    rVar2 = r.f86211j;
                                    if (!str.equals(rVar2.f86213a)) {
                                        rVar2 = r.f86209h;
                                        if (!str.equals(rVar2.f86213a)) {
                                            rVar2 = new r(str);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        cVar.b = rVar2;
        for (Map.Entry entry : lVar.f13758c.f13737a.entrySet()) {
            cVar.f86049c.b((String) entry.getKey(), (List) entry.getValue());
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object b(io.ktor.client.call.e eVar, ContinuationImpl continuationImpl) {
        UtilsKt$toNetworkResponse$1 utilsKt$toNetworkResponse$1;
        io.ktor.client.call.e eVar2;
        int i2;
        k kVar;
        long j2;
        long j3;
        if (continuationImpl instanceof UtilsKt$toNetworkResponse$1) {
            utilsKt$toNetworkResponse$1 = (UtilsKt$toNetworkResponse$1) continuationImpl;
            int i3 = utilsKt$toNetworkResponse$1.f13750g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                utilsKt$toNetworkResponse$1.f13750g = i3 - Integer.MIN_VALUE;
            } else {
                utilsKt$toNetworkResponse$1 = new UtilsKt$toNetworkResponse$1(continuationImpl);
            }
        } else {
            utilsKt$toNetworkResponse$1 = new UtilsKt$toNetworkResponse$1(continuationImpl);
        }
        Object obj = utilsKt$toNetworkResponse$1.f13749f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = utilsKt$toNetworkResponse$1.f13750g;
        if (i4 == 0) {
            kotlin.l.b(obj);
            int i5 = eVar.d().f86229a;
            long j4 = eVar.b().f86269i;
            long j5 = eVar.c().f86269i;
            m headers = eVar.getHeaders();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : headers.a()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                linkedHashMap.put(lowerCase, CollectionsKt.G0(list));
            }
            k kVar2 = new k(p0.o(linkedHashMap));
            utilsKt$toNetworkResponse$1.f13745a = eVar;
            utilsKt$toNetworkResponse$1.b = kVar2;
            utilsKt$toNetworkResponse$1.f13746c = i5;
            utilsKt$toNetworkResponse$1.f13747d = j4;
            utilsKt$toNetworkResponse$1.f13748e = j5;
            utilsKt$toNetworkResponse$1.f13750g = 1;
            Object objA = io.ktor.client.statement.d.a(eVar, utilsKt$toNetworkResponse$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            eVar2 = eVar;
            i2 = i5;
            obj = objA;
            kVar = kVar2;
            j2 = j4;
            j3 = j5;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j6 = utilsKt$toNetworkResponse$1.f13748e;
            long j7 = utilsKt$toNetworkResponse$1.f13747d;
            int i6 = utilsKt$toNetworkResponse$1.f13746c;
            k kVar3 = utilsKt$toNetworkResponse$1.b;
            io.ktor.client.call.e eVar3 = utilsKt$toNetworkResponse$1.f13745a;
            kotlin.l.b(obj);
            i2 = i6;
            eVar2 = eVar3;
            j3 = j6;
            j2 = j7;
            kVar = kVar3;
        }
        return new coil3.network.m(i2, j2, j3, kVar, new c((io.ktor.utils.io.m) obj), eVar2);
    }
}

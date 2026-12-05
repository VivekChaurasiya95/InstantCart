package io.ktor.client.engine.okhttp;

import androidx.compose.ui.input.pointer.b0;
import androidx.work.impl.model.p;
import com.google.android.gms.ads.internal.client.r;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import io.ktor.client.engine.h;
import io.ktor.client.engine.i;
import io.ktor.client.engine.j;
import io.ktor.client.plugins.e0;
import io.ktor.http.Url;
import io.ktor.http.m;
import io.ktor.http.o;
import io.ktor.http.s;
import io.ktor.http.t;
import io.ktor.http.u;
import io.ktor.util.LRUCache;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.x;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.w1;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends io.ktor.client.engine.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy f85869j = LazyKt.lazy(new in.swiggy.klytics.transformer.b(22));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f85870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f85871f = x.U(new io.ktor.client.engine.d[]{e0.f86007a, io.ktor.client.plugins.websocket.a.f86042a, io.ktor.client.plugins.sse.a.f86037a});

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CoroutineContext f85872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CoroutineContext f85873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f85874i;

    public c(b bVar) {
        this.f85870e = bVar;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LRUCache(new OkHttpEngine$clientCache$1(1, this, c.class, "createOkHttpClient", "createOkHttpClient(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", 0), new io.ktor.client.b(3)));
        mapSynchronizedMap.getClass();
        this.f85874i = mapSynchronizedMap;
        if (System.getProperty("kotlinx.io.pool.size.bytes") == null && Intrinsics.e(System.getProperty("java.vm.name"), "Dalvik") && Runtime.getRuntime().maxMemory() > 10000000) {
            System.setProperty("kotlinx.io.pool.size.bytes", "2097152");
        }
        CoroutineContext coroutineContextC = kotlin.coroutines.g.c(new w1(n.r(super.getCoroutineContext())), new coil.f(a0.f87708a, 24));
        this.f85872g = coroutineContextC;
        this.f85873h = super.getCoroutineContext().plus(coroutineContextC);
        n.v(b1.f87717a, super.getCoroutineContext(), CoroutineStart.ATOMIC, new OkHttpEngine$1(this, null));
    }

    @Override // io.ktor.client.engine.a
    public final Set S1() {
        return this.f85871f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(r rVar, ContinuationImpl continuationImpl) {
        OkHttpEngine$execute$1 okHttpEngine$execute$1;
        r rVar2;
        Object obj;
        String string;
        String strValueOf;
        r rVar3;
        RequestBody requestBodyCreate;
        if (continuationImpl instanceof OkHttpEngine$execute$1) {
            okHttpEngine$execute$1 = (OkHttpEngine$execute$1) continuationImpl;
            int i2 = okHttpEngine$execute$1.f85850d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okHttpEngine$execute$1.f85850d = i2 - Integer.MIN_VALUE;
            } else {
                okHttpEngine$execute$1 = new OkHttpEngine$execute$1(this, continuationImpl);
            }
        } else {
            okHttpEngine$execute$1 = new OkHttpEngine$execute$1(this, continuationImpl);
        }
        OkHttpEngine$execute$1 okHttpEngine$execute$2 = okHttpEngine$execute$1;
        Object obj2 = okHttpEngine$execute$2.b;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = okHttpEngine$execute$2.f85850d;
        if (i3 == 0) {
            l.b(obj2);
            rVar2 = rVar;
            okHttpEngine$execute$2.f85848a = rVar2;
            okHttpEngine$execute$2.f85850d = 1;
            Set set = j.f85846a;
            CoroutineContext.Element element = okHttpEngine$execute$2.getContext().get(h.b);
            element.getClass();
            obj = ((h) element).f85844a;
            if (obj != obj3) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(obj2);
                return obj2;
            }
            if (i3 == 3) {
                l.b(obj2);
                return obj2;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        r rVar4 = okHttpEngine$execute$2.f85848a;
        l.b(obj2);
        obj = obj2;
        rVar2 = rVar4;
        CoroutineContext coroutineContext = (CoroutineContext) obj;
        Request.Builder builder = new Request.Builder();
        Url url = (Url) rVar2.b;
        io.ktor.http.content.c cVar = (io.ktor.http.content.c) rVar2.f20125e;
        builder.url(url.f86110e);
        io.ktor.http.r rVar5 = (io.ktor.http.r) rVar2.f20123c;
        Set set2 = s.f86214a;
        rVar5.getClass();
        String str = rVar5.f86213a;
        int i4 = 0;
        boolean z = s.f86214a.contains(rVar5) && (cVar instanceof io.ktor.client.utils.b);
        o oVar = (o) rVar2.f20124d;
        d dVar = new d(z, builder);
        Set set3 = j.f85846a;
        io.ktor.http.n nVar = new io.ktor.http.n(i4);
        int i5 = oVar.f86277f;
        for (int i6 = 0; i6 < i5; i6++) {
            String str2 = oVar.f86275d[i6];
            List list = oVar.f86276e[i6];
            str2.getClass();
            list.getClass();
            nVar.b(str2, list);
        }
        m mVarC = cVar.c();
        mVarC.getClass();
        for (Map.Entry entry : mVarC.a()) {
            String str3 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            str3.getClass();
            list2.getClass();
            nVar.b(str3, list2);
        }
        Map map = (Map) nVar.b;
        map.getClass();
        new o(map, true).b(new i(dVar, 0));
        if (oVar.get(Constants.Network.USER_AGENT_HEADER) == null && cVar.c().get(Constants.Network.USER_AGENT_HEADER) == null) {
            int i7 = io.ktor.util.f.f86271a;
            dVar.invoke(Constants.Network.USER_AGENT_HEADER, "ktor-client");
        }
        io.ktor.http.e eVarB = cVar.b();
        if (eVarB != null) {
            string = eVarB.toString();
        } else {
            string = cVar.c().get(Constants.Network.CONTENT_TYPE_HEADER);
            if (string == null) {
                string = oVar.get(Constants.Network.CONTENT_TYPE_HEADER);
            }
        }
        Long lA = cVar.a();
        if ((lA == null || (strValueOf = String.valueOf(lA.longValue())) == null) && (strValueOf = cVar.c().get(Constants.Network.CONTENT_LENGTH_HEADER)) == null) {
            strValueOf = oVar.get(Constants.Network.CONTENT_LENGTH_HEADER);
        }
        if (string != null) {
            dVar.invoke(Constants.Network.CONTENT_TYPE_HEADER, string);
        }
        if (strValueOf != null) {
            dVar.invoke(Constants.Network.CONTENT_LENGTH_HEADER, strValueOf);
        }
        if (HttpMethod.permitsRequestBody(str)) {
            coroutineContext.getClass();
            this.f85870e.getClass();
            if (cVar instanceof io.ktor.http.content.b) {
                byte[] bArrD = ((io.ktor.http.content.b) cVar).d();
                requestBodyCreate = RequestBody.INSTANCE.create(bArrD, MediaType.INSTANCE.parse(String.valueOf(cVar.b())), 0, bArrD.length);
            } else if (cVar instanceof io.ktor.client.plugins.e) {
                requestBodyCreate = new g(coroutineContext, cVar.a(), new in.swiggy.android.widget_item_textbanner.c(cVar, 23));
            } else {
                if (!(cVar instanceof io.ktor.client.utils.b)) {
                    p.j();
                    return null;
                }
                rVar3 = null;
                requestBodyCreate = RequestBody.INSTANCE.create(new byte[0], (MediaType) null, 0, 0);
            }
            rVar3 = null;
        } else {
            rVar3 = null;
            requestBodyCreate = null;
        }
        builder.method(str, requestBodyCreate);
        Request requestBuild = OkHttp3Instrumentation.build(builder);
        OkHttpClient okHttpClient = (OkHttpClient) this.f85874i.get(rVar2.a());
        if (okHttpClient == null) {
            defpackage.e.f("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return rVar3;
        }
        io.ktor.util.a aVar = io.ktor.client.request.d.f86053a;
        okHttpEngine$execute$2.f85848a = rVar3;
        okHttpEngine$execute$2.f85850d = 3;
        Object objD = d(okHttpClient, requestBuild, coroutineContext, rVar2, okHttpEngine$execute$2);
        return objD == obj3 ? obj3 : objD;
    }

    @Override // io.ktor.client.engine.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        CoroutineContext.Element element = this.f85872g.get(a0.b);
        element.getClass();
        ((h1) element).i0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(OkHttpClient okHttpClient, Request request, CoroutineContext coroutineContext, r rVar, ContinuationImpl continuationImpl) {
        OkHttpEngine$executeHttpRequest$1 okHttpEngine$executeHttpRequest$1;
        io.ktor.util.date.d dVar;
        CoroutineContext coroutineContext2;
        r rVar2 = rVar;
        if (continuationImpl instanceof OkHttpEngine$executeHttpRequest$1) {
            okHttpEngine$executeHttpRequest$1 = (OkHttpEngine$executeHttpRequest$1) continuationImpl;
            int i2 = okHttpEngine$executeHttpRequest$1.f85855f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                okHttpEngine$executeHttpRequest$1.f85855f = i2 - Integer.MIN_VALUE;
            } else {
                okHttpEngine$executeHttpRequest$1 = new OkHttpEngine$executeHttpRequest$1(this, continuationImpl);
            }
        } else {
            okHttpEngine$executeHttpRequest$1 = new OkHttpEngine$executeHttpRequest$1(this, continuationImpl);
        }
        Object obj = okHttpEngine$executeHttpRequest$1.f85853d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = okHttpEngine$executeHttpRequest$1.f85855f;
        if (i3 == 0) {
            l.b(obj);
            io.ktor.util.date.d dVarA = io.ktor.util.date.a.a(null);
            okHttpEngine$executeHttpRequest$1.f85851a = coroutineContext;
            okHttpEngine$executeHttpRequest$1.b = rVar2;
            okHttpEngine$executeHttpRequest$1.f85852c = dVarA;
            okHttpEngine$executeHttpRequest$1.f85855f = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(okHttpEngine$executeHttpRequest$1));
            mVar.t();
            Call callNewCall = okHttpClient == null ? okHttpClient.newCall(request) : OkHttp3Instrumentation.newCall(okHttpClient, request);
            CoroutineContext.Element element = coroutineContext.get(a0.b);
            element.getClass();
            ((g1) element).Q(new b0(callNewCall, 12), true, true);
            rVar2.getClass();
            com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
            bVar.f23455a = rVar2;
            bVar.b = mVar;
            callNewCall.enqueue(bVar);
            Object objS = mVar.s();
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
            dVar = dVarA;
            coroutineContext2 = coroutineContext;
            obj = objS;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            io.ktor.util.date.d dVar2 = okHttpEngine$executeHttpRequest$1.f85852c;
            rVar2 = okHttpEngine$executeHttpRequest$1.b;
            CoroutineContext coroutineContext3 = okHttpEngine$executeHttpRequest$1.f85851a;
            l.b(obj);
            dVar = dVar2;
            coroutineContext2 = coroutineContext3;
        }
        Response response = (Response) obj;
        ResponseBody body = response.getBody();
        n.r(coroutineContext2).E(new in.swiggy.dls.componentkit.orderitemcard.ui.c(body, 13));
        io.ktor.utils.io.h hVar = (io.ktor.utils.io.h) io.ktor.utils.io.r.b(b1.f87717a, coroutineContext2, new OkHttpEngineKt$toChannel$1(body.getSource(), coroutineContext2, rVar2, null), 2).b;
        u uVar = new u(response.getCode(), response.getMessage());
        Protocol protocol = response.getProtocol();
        protocol.getClass();
        int i4 = e.f85876a[protocol.ordinal()];
        t tVar = t.f86216e;
        switch (i4) {
            case 1:
                tVar = t.f86218g;
                break;
            case 2:
                tVar = t.f86217f;
                break;
            case 3:
                tVar = t.f86219h;
                break;
            case 4:
            case 5:
                break;
            case 6:
                tVar = t.f86220i;
                break;
            case 7:
                tVar = t.f86215d;
                break;
            default:
                p.j();
                return null;
        }
        t tVar2 = tVar;
        Headers headers = response.getHeaders();
        headers.getClass();
        f fVar = new f(headers);
        if (hVar == null || ((io.ktor.util.e) rVar2.f20127g).d(io.ktor.client.request.d.f86053a) == null) {
            return new io.ktor.client.request.f(uVar, dVar, fVar, tVar2, hVar, coroutineContext2);
        }
        defpackage.e.c();
        return null;
    }

    @Override // io.ktor.client.engine.c, kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f85873h;
    }
}

package coil.fetch;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.runtime.s0;
import coil.decode.DataSource;
import coil.network.HttpException;
import coil.request.n;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.mvvm.home.e1;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.m;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.ByteString;
import okio.e0;
import okio.i0;
import okio.k0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CacheControl f13200e = new CacheControl.Builder().noCache().noStore().build();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CacheControl f13201f = new CacheControl.Builder().noCache().onlyIfCached().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13202a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f13203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13204d;

    public k(String str, n nVar, Lazy lazy, Lazy lazy2) {
        this.f13202a = str;
        this.b = nVar;
        this.f13203c = lazy;
        this.f13204d = lazy2;
    }

    public static String d(String str, MediaType mediaType) {
        String strB;
        String mediaType2 = mediaType == null ? null : mediaType.getMediaType();
        if ((mediaType2 == null || x.x(mediaType2, "text/plain", false)) && (strB = coil.util.h.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (mediaType2 == null) {
            return null;
        }
        return StringsKt.n0(mediaType2, ';');
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c3 A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:84:0x01ba, B:86:0x01c3, B:88:0x01eb, B:90:0x01f0, B:89:0x01ee, B:94:0x01f9, B:95:0x01fe), top: B:117:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:84:0x01ba, B:86:0x01c3, B:88:0x01eb, B:90:0x01f0, B:89:0x01ee, B:94:0x01f9, B:95:0x01fe), top: B:117:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:84:0x01ba, B:86:0x01c3, B:88:0x01eb, B:90:0x01f0, B:89:0x01ee, B:94:0x01f9, B:95:0x01fe), top: B:117:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9 A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:84:0x01ba, B:86:0x01c3, B:88:0x01eb, B:90:0x01f0, B:89:0x01ee, B:94:0x01f9, B:95:0x01fe), top: B:117:0x01ba }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v16 */
    @Override // coil.fetch.h
    public final Object a(kotlin.coroutines.d dVar) throws Exception {
        HttpUriFetcher$fetch$1 httpUriFetcher$fetch$1;
        coil.disk.f fVar;
        coil.network.c cVarA;
        Object objB;
        coil.disk.g gVar;
        Exception e2;
        coil.disk.f fVar2;
        Response response;
        k kVar;
        Response response2;
        ResponseBody body;
        DataSource dataSource;
        if (dVar instanceof HttpUriFetcher$fetch$1) {
            httpUriFetcher$fetch$1 = (HttpUriFetcher$fetch$1) dVar;
            int i2 = httpUriFetcher$fetch$1.f13189f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$fetch$1.f13189f = i2 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, (ContinuationImpl) dVar);
            }
        } else {
            httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, (ContinuationImpl) dVar);
        }
        Object obj = httpUriFetcher$fetch$1.f13187d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r2 = httpUriFetcher$fetch$1.f13189f;
        MediaType mediaType = null;
        try {
            if (r2 == 0) {
                kotlin.l.b(obj);
                n nVar = this.b;
                boolean readEnabled = nVar.f13375m.getReadEnabled();
                String str = this.f13202a;
                if (!readEnabled || (gVar = (coil.disk.g) this.f13204d.getF87262a()) == null) {
                    fVar = null;
                } else {
                    String str2 = nVar.f13370h;
                    if (str2 == null) {
                        str2 = str;
                    }
                    coil.disk.d dVar2 = gVar.b;
                    ByteString byteString = ByteString.f88811d;
                    coil.disk.b bVarE = dVar2.e(com.moengage.core.internal.repository.e.d(str2).d("SHA-256").f());
                    if (bVarE == null) {
                        fVar = null;
                    } else {
                        fVar = new coil.disk.f(bVarE);
                    }
                }
                if (fVar != null) {
                    o oVarC = c();
                    coil.disk.b bVar = (coil.disk.b) fVar.b;
                    if (bVar.b) {
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long l2 = oVarC.metadata((e0) bVar.f13154a.f13147c.get(0)).f88885d;
                    if (l2 != null && l2.longValue() == 0) {
                        return new l(g(fVar), d(str, null), DataSource.DISK);
                    }
                    cVarA = new coil.network.b(e(), f(fVar)).a();
                    coil.network.a aVar = cVarA.b;
                    if (cVarA.f13316a == null && aVar != null) {
                        return new l(g(fVar), d(str, (MediaType) aVar.b.getF87262a()), DataSource.DISK);
                    }
                } else {
                    cVarA = new coil.network.b(e(), null).a();
                }
                Request request = cVarA.f13316a;
                request.getClass();
                httpUriFetcher$fetch$1.f13185a = this;
                httpUriFetcher$fetch$1.b = fVar;
                httpUriFetcher$fetch$1.f13186c = cVarA;
                httpUriFetcher$fetch$1.f13189f = 1;
                objB = b(request, httpUriFetcher$fetch$1);
                if (objB == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                response = (Response) httpUriFetcher$fetch$1.f13186c;
                fVar2 = httpUriFetcher$fetch$1.b;
                kVar = httpUriFetcher$fetch$1.f13185a;
                try {
                    kotlin.l.b(obj);
                    response2 = (Response) obj;
                    try {
                        kVar.getClass();
                        body = response2.getBody();
                        if (body != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        BufferedSource source = body.getSource();
                        Context context = kVar.b.f13364a;
                        Bitmap.Config[] configArr = coil.util.h.f13422a;
                        File cacheDir = context.getCacheDir();
                        cacheDir.mkdirs();
                        coil.decode.o oVar = new coil.decode.o(source, cacheDir, null);
                        String strD = d(kVar.f13202a, body.get$contentType());
                        if (response2.getNetworkResponse() != null) {
                            dataSource = DataSource.NETWORK;
                        } else {
                            dataSource = DataSource.DISK;
                        }
                        return new l(oVar, strD, dataSource);
                    } catch (Exception e3) {
                        e2 = e3;
                        response = response2;
                        try {
                            coil.util.h.a(response);
                            throw e2;
                        } catch (Exception e4) {
                            e = e4;
                            r2 = fVar2;
                            if (r2 != 0) {
                                coil.util.h.a(r2);
                            }
                            throw e;
                        }
                    }
                } catch (Exception e5) {
                    e2 = e5;
                    coil.util.h.a(response);
                    throw e2;
                }
            }
            coil.network.c cVar = (coil.network.c) httpUriFetcher$fetch$1.f13186c;
            fVar = httpUriFetcher$fetch$1.b;
            k kVar2 = httpUriFetcher$fetch$1.f13185a;
            kotlin.l.b(obj);
            cVarA = cVar;
            this = kVar2;
            objB = obj;
            Response response3 = (Response) objB;
            this.getClass();
            ResponseBody body2 = response3.getBody();
            if (body2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                String str3 = this.f13202a;
                try {
                    coil.disk.f fVarH = this.h(fVar, cVarA.f13316a, response3, cVarA.b);
                    try {
                        if (fVarH != null) {
                            coil.decode.l lVarG = this.g(fVarH);
                            coil.network.a aVarF = this.f(fVarH);
                            if (aVarF != null) {
                                mediaType = (MediaType) aVarF.b.getF87262a();
                            }
                            return new l(lVarG, d(str3, mediaType), DataSource.NETWORK);
                        }
                        if (body2.getContentLength() > 0) {
                            BufferedSource source2 = body2.getSource();
                            Context context2 = this.b.f13364a;
                            Bitmap.Config[] configArr2 = coil.util.h.f13422a;
                            File cacheDir2 = context2.getCacheDir();
                            cacheDir2.mkdirs();
                            return new l(new coil.decode.o(source2, cacheDir2, null), d(str3, body2.get$contentType()), response3.getNetworkResponse() != null ? DataSource.NETWORK : DataSource.DISK);
                        }
                        coil.util.h.a(response3);
                        Request requestE = this.e();
                        httpUriFetcher$fetch$1.f13185a = this;
                        httpUriFetcher$fetch$1.b = fVarH;
                        httpUriFetcher$fetch$1.f13186c = response3;
                        httpUriFetcher$fetch$1.f13189f = 2;
                        Object objB2 = this.b(requestE, httpUriFetcher$fetch$1);
                        if (objB2 != coroutineSingletons) {
                            fVar2 = fVarH;
                            obj = objB2;
                            kVar = this;
                            response = response3;
                            response2 = (Response) obj;
                            kVar.getClass();
                            body = response2.getBody();
                            if (body != null) {
                                throw new IllegalStateException("response body == null");
                            }
                            BufferedSource source3 = body.getSource();
                            Context context3 = kVar.b.f13364a;
                            Bitmap.Config[] configArr3 = coil.util.h.f13422a;
                            File cacheDir3 = context3.getCacheDir();
                            cacheDir3.mkdirs();
                            coil.decode.o oVar2 = new coil.decode.o(source3, cacheDir3, null);
                            String strD2 = d(kVar.f13202a, body.get$contentType());
                            if (response2.getNetworkResponse() != null) {
                                dataSource = DataSource.NETWORK;
                            } else {
                                dataSource = DataSource.DISK;
                            }
                            return new l(oVar2, strD2, dataSource);
                        }
                        return coroutineSingletons;
                    } catch (Exception e6) {
                        fVar2 = fVarH;
                        e2 = e6;
                        response = response3;
                        coil.util.h.a(response);
                        throw e2;
                    }
                } catch (Exception e7) {
                    e2 = e7;
                    fVar2 = fVar;
                    response = response3;
                    coil.util.h.a(response);
                    throw e2;
                }
            } catch (Exception e8) {
                e2 = e8;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Request request, ContinuationImpl continuationImpl) throws IOException {
        HttpUriFetcher$executeNetworkRequest$1 httpUriFetcher$executeNetworkRequest$1;
        Response responseExecute;
        if (continuationImpl instanceof HttpUriFetcher$executeNetworkRequest$1) {
            httpUriFetcher$executeNetworkRequest$1 = (HttpUriFetcher$executeNetworkRequest$1) continuationImpl;
            int i2 = httpUriFetcher$executeNetworkRequest$1.f13184c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$executeNetworkRequest$1.f13184c = i2 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
            }
        } else {
            httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
        }
        Object objS = httpUriFetcher$executeNetworkRequest$1.f13183a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpUriFetcher$executeNetworkRequest$1.f13184c;
        if (i3 == 0) {
            kotlin.l.b(objS);
            Bitmap.Config[] configArr = coil.util.h.f13422a;
            boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
            Lazy lazy = this.f13203c;
            if (!zE) {
                Call.Factory factory = (Call.Factory) lazy.getF87262a();
                Call callNewCall = !(factory instanceof OkHttpClient) ? factory.newCall(request) : OkHttp3Instrumentation.newCall((OkHttpClient) factory, request);
                httpUriFetcher$executeNetworkRequest$1.f13184c = 1;
                m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(httpUriFetcher$executeNetworkRequest$1));
                mVar.t();
                s0 s0Var = new s0(1, callNewCall, mVar);
                callNewCall.enqueue(s0Var);
                mVar.v(s0Var);
                objS = mVar.s();
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (this.b.n.getReadEnabled()) {
                    throw new NetworkOnMainThreadException();
                }
                Call.Factory factory2 = (Call.Factory) lazy.getF87262a();
                responseExecute = (!(factory2 instanceof OkHttpClient) ? factory2.newCall(request) : OkHttp3Instrumentation.newCall((OkHttpClient) factory2, request)).execute();
            }
            if (!responseExecute.getIsSuccessful() || responseExecute.getCode() == 304) {
                return responseExecute;
            }
            ResponseBody body = responseExecute.getBody();
            if (body != null) {
                coil.util.h.a(body);
            }
            throw new HttpException("HTTP " + responseExecute.getCode() + ComposeSessionReplayConstants.Formats.COLON_SPACE + responseExecute.getMessage());
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objS);
        responseExecute = (Response) objS;
        if (responseExecute.getIsSuccessful()) {
        }
        return responseExecute;
    }

    public final o c() {
        Object f87262a = this.f13204d.getF87262a();
        f87262a.getClass();
        return ((coil.disk.g) f87262a).f13170a;
    }

    public final Request e() {
        Request.Builder builderUrl = new Request.Builder().url(this.f13202a);
        n nVar = this.b;
        Request.Builder builderHeaders = builderUrl.headers(nVar.f13371i);
        for (Map.Entry entry : nVar.f13372j.f13385a.entrySet()) {
            builderHeaders.tag((Class<? super Object>) entry.getKey(), entry.getValue());
        }
        boolean readEnabled = nVar.f13375m.getReadEnabled();
        boolean readEnabled2 = nVar.n.getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            builderHeaders.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                builderHeaders.cacheControl(f13201f);
            }
        } else if (nVar.f13375m.getWriteEnabled()) {
            builderHeaders.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            builderHeaders.cacheControl(f13200e);
        }
        return builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
    }

    public final coil.network.a f(coil.disk.f fVar) throws Throwable {
        coil.network.a aVar;
        try {
            o oVarC = c();
            coil.disk.b bVar = (coil.disk.b) fVar.b;
            if (bVar.b) {
                throw new IllegalStateException("snapshot is closed");
            }
            k0 k0VarS = com.facebook.internal.x.s(oVarC.source((e0) bVar.f13154a.f13147c.get(0)));
            try {
                aVar = new coil.network.a(k0VarS);
                th = null;
            } catch (Throwable th) {
                th = th;
                aVar = null;
            }
            try {
                k0VarS.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    kotlin.e.a(th, th2);
                }
            }
            if (th != null) {
                throw th;
            }
            aVar.getClass();
            return aVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public final coil.decode.l g(coil.disk.f fVar) {
        coil.disk.b bVar = (coil.disk.b) fVar.b;
        if (bVar.b) {
            defpackage.e.f("snapshot is closed");
            return null;
        }
        e0 e0Var = (e0) bVar.f13154a.f13147c.get(1);
        o oVarC = c();
        String str = this.b.f13370h;
        if (str == null) {
            str = this.f13202a;
        }
        return new coil.decode.l(e0Var, oVarC, str, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    public final coil.disk.f h(coil.disk.f fVar, Request request, Response response, coil.network.a aVar) {
        e1 e1Var;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        r1 r1VarD;
        Throwable th = null;
        if (this.b.f13375m.getWriteEnabled() && !request.cacheControl().getNoStore() && !response.cacheControl().getNoStore() && !Intrinsics.e(response.getHeaders().get("Vary"), ComposeSessionReplayConstants.Masking.MASK_CHARACTER)) {
            if (fVar != null) {
                coil.disk.b bVar = (coil.disk.b) fVar.b;
                coil.disk.d dVar = bVar.f13155c;
                synchronized (dVar) {
                    bVar.close();
                    r1VarD = dVar.d(bVar.f13154a.f13146a);
                }
                if (r1VarD == null) {
                    e1Var = null;
                } else {
                    e1Var = new e1(r1VarD);
                }
            } else {
                coil.disk.g gVar = (coil.disk.g) this.f13204d.getF87262a();
                if (gVar != null) {
                    String str = this.b.f13370h;
                    if (str == null) {
                        str = this.f13202a;
                    }
                    coil.disk.d dVar2 = gVar.b;
                    ByteString byteString = ByteString.f88811d;
                    r1 r1VarD2 = dVar2.d(com.moengage.core.internal.repository.e.d(str).d("SHA-256").f());
                    if (r1VarD2 == null) {
                        e1Var = null;
                    } else {
                        e1Var = new e1(r1VarD2);
                    }
                } else {
                    e1Var = null;
                }
            }
            if (e1Var != null) {
                try {
                    try {
                        if (response.getCode() != 304 || aVar == null) {
                            i0 i0VarR = com.facebook.internal.x.r(c().sink(((r1) e1Var.f57568a).k(0), false));
                            try {
                                new coil.network.a(response).a(i0VarR);
                                unit = Unit.f87273a;
                                th = null;
                            } catch (Throwable th2) {
                                th = th2;
                                unit = null;
                            }
                            try {
                                i0VarR.close();
                            } catch (Throwable th3) {
                                if (th == null) {
                                    th = th3;
                                } else {
                                    kotlin.e.a(th, th3);
                                }
                            }
                            if (th != null) {
                                throw th;
                            }
                            unit.getClass();
                            i0 i0VarR2 = com.facebook.internal.x.r(c().sink(((r1) e1Var.f57568a).k(1), false));
                            try {
                                ResponseBody body = response.getBody();
                                body.getClass();
                                lValueOf = Long.valueOf(body.getSource().p1(i0VarR2));
                            } catch (Throwable th4) {
                                th = th4;
                                lValueOf = null;
                            }
                            try {
                                i0VarR2.close();
                            } catch (Throwable th5) {
                                if (th == null) {
                                    th = th5;
                                } else {
                                    kotlin.e.a(th, th5);
                                }
                            }
                            if (th != null) {
                                throw th;
                            }
                            lValueOf.getClass();
                        } else {
                            Response responseBuild = response.newBuilder().headers(b0.w(aVar.f13305f, response.getHeaders())).build();
                            i0 i0VarR3 = com.facebook.internal.x.r(c().sink(((r1) e1Var.f57568a).k(0), false));
                            try {
                                new coil.network.a(responseBuild).a(i0VarR3);
                                unit2 = Unit.f87273a;
                            } catch (Throwable th6) {
                                th = th6;
                                unit2 = null;
                            }
                            try {
                                i0VarR3.close();
                            } catch (Throwable th7) {
                                if (th == null) {
                                    th = th7;
                                } else {
                                    kotlin.e.a(th, th7);
                                }
                            }
                            if (th != null) {
                                throw th;
                            }
                            unit2.getClass();
                        }
                        coil.disk.f fVarR = e1Var.r();
                        coil.util.h.a(response);
                        return fVarR;
                    } catch (Throwable th8) {
                        coil.util.h.a(response);
                        throw th8;
                    }
                } catch (Exception e2) {
                    Bitmap.Config[] configArr = coil.util.h.f13422a;
                    try {
                        ((r1) e1Var.f57568a).i(false);
                    } catch (Exception unused) {
                    }
                    throw e2;
                }
            }
        } else if (fVar != null) {
            coil.util.h.a(fVar);
            return null;
        }
        return null;
    }
}

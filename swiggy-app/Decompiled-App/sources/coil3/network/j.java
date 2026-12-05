package coil3.network;

import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import androidx.compose.foundation.lazy.layout.r1;
import coil3.decode.DataSource;
import coil3.decode.p;
import coil3.request.CachePolicy;
import com.facebook.internal.x;
import defpackage.w;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.InitializedLazyImpl;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import okio.ByteString;
import okio.e0;
import okio.i0;
import okio.k0;
import okio.o;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements coil3.fetch.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13731a;
    public final coil3.request.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f13732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f13734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InitializedLazyImpl f13735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f13736g;

    public j(String str, coil3.request.l lVar, Lazy lazy, Lazy lazy2, Lazy lazy3, InitializedLazyImpl initializedLazyImpl, Lazy lazy4) {
        this.f13731a = str;
        this.b = lVar;
        this.f13732c = lazy;
        this.f13733d = lazy2;
        this.f13734e = lazy3;
        this.f13735f = initializedLazyImpl;
        this.f13736g = lazy4;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128 A[Catch: Exception -> 0x00ea, TryCatch #0 {Exception -> 0x00ea, blocks: (B:60:0x0122, B:62:0x0128, B:41:0x00a3, B:43:0x00aa, B:45:0x00b8, B:54:0x00ee, B:56:0x00fa, B:48:0x00cc, B:50:0x00d6, B:66:0x014a, B:67:0x0151), top: B:93:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x0194 A[Catch: Exception -> 0x0041, TryCatch #4 {Exception -> 0x0041, blocks: (B:15:0x003c, B:83:0x01b2, B:22:0x0050, B:78:0x0190, B:80:0x0194, B:68:0x0152, B:70:0x015a, B:73:0x0169, B:74:0x016e, B:75:0x016f), top: B:96:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:97:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01af, code lost:
    
        if (r0 == r8) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(j jVar, kotlin.coroutines.d dVar) throws Exception {
        NetworkFetcher$doFetch$1 networkFetcher$doFetch$1;
        coil3.disk.g gVar;
        Ref$ObjectRef ref$ObjectRefZ;
        coil3.disk.g gVar2;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        coil3.disk.h hVar;
        Ref$ObjectRef ref$ObjectRef3;
        a aVar;
        m mVar;
        coil3.fetch.k kVar;
        Lazy lazy = jVar.f13732c;
        Ref$ObjectRef ref$ObjectRef4 = jVar.f13731a;
        coil3.request.l lVar = jVar.b;
        if (dVar instanceof NetworkFetcher$doFetch$1) {
            networkFetcher$doFetch$1 = (NetworkFetcher$doFetch$1) dVar;
            int i2 = networkFetcher$doFetch$1.f13699e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                networkFetcher$doFetch$1.f13699e = i2 - Integer.MIN_VALUE;
            } else {
                networkFetcher$doFetch$1 = new NetworkFetcher$doFetch$1(jVar, dVar);
            }
        } else {
            networkFetcher$doFetch$1 = new NetworkFetcher$doFetch$1(jVar, dVar);
        }
        NetworkFetcher$doFetch$1 networkFetcher$doFetch$2 = networkFetcher$doFetch$1;
        Object objA = networkFetcher$doFetch$2.f13697c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = networkFetcher$doFetch$2.f13699e;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    Ref$ObjectRef ref$ObjectRef5 = networkFetcher$doFetch$2.b;
                    Ref$ObjectRef ref$ObjectRef6 = networkFetcher$doFetch$2.f13696a;
                    try {
                        kotlin.l.b(objA);
                        ref$ObjectRef2 = ref$ObjectRef5;
                        ref$ObjectRefZ = ref$ObjectRef6;
                        aVar = (a) objA;
                        mVar = aVar.f13717a;
                        if (mVar != null) {
                            h(mVar);
                            return new coil3.fetch.k(jVar.i((coil3.disk.g) ref$ObjectRefZ.f87429a), f(ref$ObjectRef4, aVar.f13717a.f13762d.a()), DataSource.DISK);
                        }
                        ref$ObjectRef = ref$ObjectRef2;
                    } catch (Exception e2) {
                        e = e2;
                        ref$ObjectRef4 = ref$ObjectRef6;
                        gVar = (coil3.disk.g) ref$ObjectRef4.f87429a;
                        if (gVar != null) {
                            try {
                                androidx.compose.ui.unit.a.t(gVar);
                            } catch (RuntimeException e3) {
                                throw e3;
                            } catch (Exception unused) {
                            }
                        }
                        throw e;
                    }
                } else if (i3 == 2) {
                    ref$ObjectRef3 = networkFetcher$doFetch$2.f13696a;
                    kotlin.l.b(objA);
                    kVar = (coil3.fetch.k) objA;
                    if (kVar == null) {
                        return kVar;
                    }
                    coil3.network.ktor3.internal.a aVar2 = (coil3.network.ktor3.internal.a) lazy.getF87262a();
                    l lVarG = jVar.g();
                    NetworkFetcher$doFetch$2 networkFetcher$doFetch$3 = new NetworkFetcher$doFetch$2(jVar, null);
                    networkFetcher$doFetch$2.f13696a = ref$ObjectRef3;
                    networkFetcher$doFetch$2.b = null;
                    networkFetcher$doFetch$2.f13699e = 3;
                    objA = coil3.network.ktor3.internal.a.a(aVar2.f13755a, lVarG, networkFetcher$doFetch$3, networkFetcher$doFetch$2);
                } else {
                    if (i3 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ref$ObjectRef ref$ObjectRef7 = networkFetcher$doFetch$2.f13696a;
                    kotlin.l.b(objA);
                }
                return (coil3.fetch.k) objA;
            }
            ref$ObjectRefZ = w.z(objA);
            if (!lVar.f13836h.getReadEnabled() || (hVar = (coil3.disk.h) jVar.f13733d.getF87262a()) == null) {
                gVar2 = null;
            } else {
                String str = lVar.f13833e;
                String str2 = str;
                if (str == null) {
                    str2 = ref$ObjectRef4;
                }
                coil3.disk.e eVar = hVar.b;
                ByteString byteString = ByteString.f88811d;
                coil3.disk.c cVarE = eVar.e(com.moengage.core.internal.repository.e.d(str2).d("SHA-256").f());
                if (cVarE != null) {
                    gVar2 = new coil3.disk.g(cVarE);
                } else {
                    gVar2 = null;
                }
            }
            ref$ObjectRefZ.f87429a = gVar2;
            try {
                ref$ObjectRef = new Ref$ObjectRef();
                if (gVar2 != null) {
                    o oVarE = jVar.e();
                    coil3.disk.c cVar = ((coil3.disk.g) ref$ObjectRefZ.f87429a).f13589a;
                    if (cVar.b) {
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long l2 = oVarE.metadata((e0) cVar.f13573a.f13566c.get(0)).f88885d;
                    if (l2 != null && l2.longValue() == 0) {
                        return new coil3.fetch.k(jVar.i((coil3.disk.g) ref$ObjectRefZ.f87429a), f(ref$ObjectRef4, null), DataSource.DISK);
                    }
                    m mVarJ = jVar.j((coil3.disk.g) ref$ObjectRefZ.f87429a);
                    ref$ObjectRef.f87429a = mVarJ;
                    if (mVarJ != null) {
                        c cVar2 = (c) jVar.f13734e.getF87262a();
                        m mVar2 = (m) ref$ObjectRef.f87429a;
                        jVar.g();
                        networkFetcher$doFetch$2.f13696a = ref$ObjectRefZ;
                        networkFetcher$doFetch$2.b = ref$ObjectRef;
                        networkFetcher$doFetch$2.f13699e = 1;
                        ((coil3.network.internal.a) cVar2).getClass();
                        a aVar3 = new a(mVar2);
                        if (aVar3 != coroutineSingletons) {
                            ref$ObjectRef2 = ref$ObjectRef;
                            objA = aVar3;
                            aVar = (a) objA;
                            mVar = aVar.f13717a;
                            if (mVar != null) {
                                h(mVar);
                                return new coil3.fetch.k(jVar.i((coil3.disk.g) ref$ObjectRefZ.f87429a), f(ref$ObjectRef4, aVar.f13717a.f13762d.a()), DataSource.DISK);
                            }
                            ref$ObjectRef = ref$ObjectRef2;
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Exception e4) {
                e = e4;
                ref$ObjectRef4 = ref$ObjectRefZ;
                gVar = (coil3.disk.g) ref$ObjectRef4.f87429a;
                if (gVar != null) {
                    androidx.compose.ui.unit.a.t(gVar);
                }
                throw e;
            }
            ref$ObjectRef3 = ref$ObjectRefZ;
            if (lVar.f13837i.getReadEnabled() && Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                throw new NetworkOnMainThreadException();
            }
            l lVarG2 = jVar.g();
            coil3.network.ktor3.internal.a aVar4 = (coil3.network.ktor3.internal.a) lazy.getF87262a();
            NetworkFetcher$doFetch$fetchResult$1 networkFetcher$doFetch$fetchResult$1 = new NetworkFetcher$doFetch$fetchResult$1(ref$ObjectRef3, jVar, ref$ObjectRef, lVarG2, null);
            networkFetcher$doFetch$2.f13696a = ref$ObjectRef3;
            networkFetcher$doFetch$2.b = null;
            networkFetcher$doFetch$2.f13699e = 2;
            objA = coil3.network.ktor3.internal.a.a(aVar4.f13755a, lVarG2, networkFetcher$doFetch$fetchResult$1, networkFetcher$doFetch$2);
            if (objA != coroutineSingletons) {
                kVar = (coil3.fetch.k) objA;
                if (kVar == null) {
                    return kVar;
                }
                coil3.network.ktor3.internal.a aVar5 = (coil3.network.ktor3.internal.a) lazy.getF87262a();
                l lVarG3 = jVar.g();
                NetworkFetcher$doFetch$2 networkFetcher$doFetch$4 = new NetworkFetcher$doFetch$2(jVar, null);
                networkFetcher$doFetch$2.f13696a = ref$ObjectRef3;
                networkFetcher$doFetch$2.b = null;
                networkFetcher$doFetch$2.f13699e = 3;
                objA = coil3.network.ktor3.internal.a.a(aVar5.f13755a, lVarG3, networkFetcher$doFetch$4, networkFetcher$doFetch$2);
            }
            return coroutineSingletons;
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(j jVar, coil3.network.ktor3.internal.c cVar, ContinuationImpl continuationImpl) {
        NetworkFetcher$toImageSource$1 networkFetcher$toImageSource$1;
        okio.f fVar;
        jVar.getClass();
        if (continuationImpl instanceof NetworkFetcher$toImageSource$1) {
            networkFetcher$toImageSource$1 = (NetworkFetcher$toImageSource$1) continuationImpl;
            int i2 = networkFetcher$toImageSource$1.f13710d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                networkFetcher$toImageSource$1.f13710d = i2 - Integer.MIN_VALUE;
            } else {
                networkFetcher$toImageSource$1 = new NetworkFetcher$toImageSource$1(jVar, continuationImpl);
            }
        } else {
            networkFetcher$toImageSource$1 = new NetworkFetcher$toImageSource$1(jVar, continuationImpl);
        }
        Object obj = networkFetcher$toImageSource$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = networkFetcher$toImageSource$1.f13710d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            okio.f fVar2 = new okio.f();
            networkFetcher$toImageSource$1.f13708a = fVar2;
            networkFetcher$toImageSource$1.f13710d = 1;
            if (coil3.network.ktor3.internal.e.a(cVar.f13756a, fVar2, networkFetcher$toImageSource$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVar2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar = networkFetcher$toImageSource$1.f13708a;
            kotlin.l.b(obj);
        }
        return new p(fVar, jVar.e(), null);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0217 A[Catch: Exception -> 0x0040, TryCatch #8 {Exception -> 0x0040, blocks: (B:13:0x003b, B:97:0x01f2, B:102:0x01fc, B:103:0x0206, B:105:0x0214, B:107:0x0217, B:111:0x0221, B:112:0x0222, B:104:0x0207), top: B:141:0x003b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x021e  */
    /* JADX WARN: Code duplicated, block: B:127:0x023f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.airbnb.lottie.network.d] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.airbnb.lottie.network.d] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.airbnb.lottie.network.d] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.airbnb.lottie.network.d] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    public static final Object d(j jVar, coil3.disk.g gVar, m mVar, m mVar2, ContinuationImpl continuationImpl) {
        NetworkFetcher$writeToDiskCache$1 networkFetcher$writeToDiskCache$1;
        m mVar3;
        ?? dVar;
        ?? r1;
        ?? th;
        ?? r2;
        r1 r1VarD;
        coil3.network.ktor3.internal.c cVar;
        coil3.network.ktor3.internal.c cVar2;
        r1 r1Var;
        coil3.disk.e eVar;
        coil3.disk.c cVarE;
        coil3.disk.g gVar2 = gVar;
        m mVar4 = mVar2;
        jVar.getClass();
        if (continuationImpl instanceof NetworkFetcher$writeToDiskCache$1) {
            networkFetcher$writeToDiskCache$1 = (NetworkFetcher$writeToDiskCache$1) continuationImpl;
            int i2 = networkFetcher$writeToDiskCache$1.f13716g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                networkFetcher$writeToDiskCache$1.f13716g = i2 - Integer.MIN_VALUE;
            } else {
                networkFetcher$writeToDiskCache$1 = new NetworkFetcher$writeToDiskCache$1(jVar, continuationImpl);
            }
        } else {
            networkFetcher$writeToDiskCache$1 = new NetworkFetcher$writeToDiskCache$1(jVar, continuationImpl);
        }
        Object bVar = networkFetcher$writeToDiskCache$1.f13714e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = networkFetcher$writeToDiskCache$1.f13716g;
        coil3.disk.g gVar3 = null;
        if (i3 == 0) {
            kotlin.l.b(bVar);
            if (!jVar.b.f13836h.getWriteEnabled()) {
                if (gVar2 == null) {
                    return null;
                }
                try {
                    androidx.compose.ui.unit.a.t(gVar2);
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception unused) {
                }
                return null;
            }
            c cVar3 = (c) jVar.f13734e.getF87262a();
            networkFetcher$writeToDiskCache$1.f13711a = gVar2;
            networkFetcher$writeToDiskCache$1.b = mVar4;
            networkFetcher$writeToDiskCache$1.f13716g = 1;
            ((coil3.network.internal.a) cVar3).getClass();
            int i4 = mVar4.f13760a;
            if (i4 != 304 || mVar == null) {
                bVar = ((200 > i4 || i4 >= 300) && !coil3.network.internal.a.b.contains(new Integer(i4))) ? b.b : new b(mVar4);
            } else {
                k kVar = mVar.f13762d;
                k kVar2 = mVar4.f13762d;
                kVar.getClass();
                Map map = kVar.f13737a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), CollectionsKt.G0((Collection) entry.getValue()));
                }
                for (Map.Entry entry2 : kVar2.f13737a.entrySet()) {
                    String str = (String) entry2.getKey();
                    List list = (List) entry2.getValue();
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    linkedHashMap.put(lowerCase, CollectionsKt.G0(list));
                }
                bVar = new b(new m(mVar4.f13760a, mVar4.b, mVar4.f13761c, new k(p0.o(linkedHashMap)), null, mVar4.f13764f));
            }
            if (bVar == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r1 = networkFetcher$writeToDiskCache$1.f13713d;
                mVar3 = networkFetcher$writeToDiskCache$1.f13712c;
                mVar4 = networkFetcher$writeToDiskCache$1.b;
                try {
                    kotlin.l.b(bVar);
                    r2 = r1;
                    r1 = r2;
                    r1Var = (r1) r1.b;
                    eVar = (coil3.disk.e) r1Var.f4071e;
                    synchronized (eVar.f13581h) {
                        r1Var.i(true);
                        cVarE = eVar.e(((coil3.disk.b) r1Var.f4069c).f13565a);
                    }
                    return cVarE != null ? new coil3.disk.g(cVarE) : gVar3;
                } catch (Exception e3) {
                    e = e3;
                    try {
                        ((r1) r1.b).i(false);
                    } catch (Exception unused2) {
                    }
                    cVar = mVar4.f13763e;
                    if (cVar != null) {
                        try {
                            androidx.compose.ui.unit.a.t(cVar);
                        } catch (RuntimeException e4) {
                            throw e4;
                        } catch (Exception unused3) {
                        }
                    }
                    cVar2 = mVar3.f13763e;
                    if (cVar2 != null) {
                        throw e;
                    }
                    try {
                        androidx.compose.ui.unit.a.t(cVar2);
                        throw e;
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Exception unused4) {
                        throw e;
                    }
                }
            }
            m mVar5 = networkFetcher$writeToDiskCache$1.b;
            coil3.disk.g gVar4 = networkFetcher$writeToDiskCache$1.f13711a;
            kotlin.l.b(bVar);
            mVar4 = mVar5;
            gVar2 = gVar4;
            gVar3 = null;
        }
        mVar3 = ((b) bVar).f13718a;
        if (mVar3 == null) {
            return gVar3;
        }
        if (gVar2 != null) {
            coil3.disk.c cVar4 = gVar2.f13589a;
            coil3.disk.e eVar2 = cVar4.f13574c;
            synchronized (eVar2.f13581h) {
                cVar4.close();
                r1VarD = eVar2.d(cVar4.f13573a.f13565a);
            }
            if (r1VarD != null) {
                dVar = new com.airbnb.lottie.network.d(r1VarD, 17);
            } else {
                dVar = gVar3;
            }
        } else {
            coil3.disk.h hVar = (coil3.disk.h) jVar.f13733d.getF87262a();
            if (hVar == null) {
                dVar = gVar3;
            } else {
                String str2 = jVar.b.f13833e;
                if (str2 == null) {
                    str2 = jVar.f13731a;
                }
                coil3.disk.e eVar3 = hVar.b;
                ByteString byteString = ByteString.f88811d;
                r1 r1VarD2 = eVar3.d(com.moengage.core.internal.repository.e.d(str2).d("SHA-256").f());
                if (r1VarD2 != null) {
                    dVar = new com.airbnb.lottie.network.d(r1VarD2, 17);
                } else {
                    dVar = gVar3;
                }
            }
        }
        if (dVar == 0) {
            return gVar3;
        }
        try {
            i0 i0VarR = x.r(jVar.e().sink(((r1) dVar.b).k(0), false));
            try {
                in.swiggy.android.nux.fragments.b.o0(mVar3, i0VarR);
                try {
                    i0VarR.close();
                    th = gVar3;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    i0VarR.close();
                } catch (Throwable th4) {
                    kotlin.e.a(th3, th4);
                }
                th = th3;
            }
            if (th != 0) {
                throw th;
            }
            coil3.network.ktor3.internal.c cVar5 = mVar3.f13763e;
            if (cVar5 != null) {
                o oVarE = jVar.e();
                e0 e0VarK = ((r1) dVar.b).k(1);
                gVar3 = gVar3;
                networkFetcher$writeToDiskCache$1.f13711a = gVar3;
                networkFetcher$writeToDiskCache$1.b = mVar4;
                networkFetcher$writeToDiskCache$1.f13712c = mVar3;
                networkFetcher$writeToDiskCache$1.f13713d = dVar;
                networkFetcher$writeToDiskCache$1.f13716g = 2;
                bVar = coil3.network.ktor3.internal.e.b(cVar5.f13756a, oVarE, e0VarK, networkFetcher$writeToDiskCache$1);
                if (bVar == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r2 = dVar;
                r1 = r2;
            } else {
                gVar3 = gVar3;
                r1 = dVar;
            }
            r1Var = (r1) r1.b;
            eVar = (coil3.disk.e) r1Var.f4071e;
            synchronized (eVar.f13581h) {
                r1Var.i(true);
                cVarE = eVar.e(((coil3.disk.b) r1Var.f4069c).f13565a);
                if (cVarE != null) {
                }
            }
        } catch (Exception e6) {
            e = e6;
            r1 = dVar;
            ((r1) r1.b).i(false);
            cVar = mVar4.f13763e;
            if (cVar != null) {
                androidx.compose.ui.unit.a.t(cVar);
            }
            cVar2 = mVar3.f13763e;
            if (cVar2 != null) {
                throw e;
            }
            androidx.compose.ui.unit.a.t(cVar2);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public static String f(String str, String str2) {
        String mimeTypeFromExtension;
        if (str2 == null || kotlin.text.x.x(str2, "text/plain", false)) {
            if (StringsKt.T(str)) {
                mimeTypeFromExtension = null;
            } else {
                String strO0 = StringsKt.o0(StringsKt.o0(str, '#'), '?');
                String strK0 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, strO0, strO0), "");
                if (StringsKt.T(strK0)) {
                    mimeTypeFromExtension = null;
                } else {
                    String lowerCase = strK0.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    mimeTypeFromExtension = (String) coil3.util.i.f13888a.get(lowerCase);
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                    }
                }
            }
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        if (str2 != null) {
            return StringsKt.n0(str2, ';');
        }
        return null;
    }

    public static void h(m mVar) {
        int i2 = mVar.f13760a;
        if ((200 > i2 || i2 >= 300) && i2 != 304) {
            throw new HttpException(androidx.camera.camera2.internal.l.i(i2, "HTTP "));
        }
    }

    @Override // coil3.fetch.i
    public final Object a(kotlin.coroutines.d dVar) {
        n nVar = (n) this.f13736g.getF87262a();
        String str = this.b.f13833e;
        NetworkFetcher$fetch$2 networkFetcher$fetch$2 = new NetworkFetcher$fetch$2(1, this, j.class, "doFetch", "doFetch(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        nVar.getClass();
        return networkFetcher$fetch$2.invoke(dVar);
    }

    public final o e() {
        o oVar;
        coil3.disk.h hVar = (coil3.disk.h) this.f13733d.getF87262a();
        return (hVar == null || (oVar = hVar.f13590a) == null) ? this.b.f13834f : oVar;
    }

    public final l g() {
        androidx.core.view.accessibility.d dVar = h.b;
        coil3.request.l lVar = this.b;
        k kVar = (k) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar);
        kVar.getClass();
        coil.request.o oVar = new coil.request.o(kVar);
        CachePolicy cachePolicy = lVar.f13836h;
        boolean readEnabled = cachePolicy.getReadEnabled();
        boolean z = lVar.f13837i.getReadEnabled() && ((e) this.f13735f.f87262a).d();
        if (!z && readEnabled) {
            oVar.a("only-if-cached, max-stale=2147483647");
        } else if (!z || readEnabled) {
            if (!z && !readEnabled) {
                oVar.a("no-cache, only-if-cached");
            }
        } else if (cachePolicy.getWriteEnabled()) {
            oVar.a("no-cache");
        } else {
            oVar.a("no-cache, no-store");
        }
        String str = (String) in.swiggy.android.feature.home.bookinghud.f.v(lVar, h.f13722a);
        k kVar2 = new k(p0.o(oVar.f13376a));
        if (in.swiggy.android.feature.home.bookinghud.f.v(lVar, h.f13723c) == null) {
            return new l(this.f13731a, str, kVar2, lVar.f13838j);
        }
        defpackage.e.c();
        return null;
    }

    public final coil3.decode.m i(coil3.disk.g gVar) {
        coil3.disk.c cVar = gVar.f13589a;
        if (cVar.b) {
            defpackage.e.f("snapshot is closed");
            return null;
        }
        e0 e0Var = (e0) cVar.f13573a.f13566c.get(1);
        o oVarE = e();
        String str = this.b.f13833e;
        if (str == null) {
            str = this.f13731a;
        }
        return in.swiggy.android.notificationkit.processors.b.d(e0Var, oVarE, str, gVar, 16);
    }

    public final m j(coil3.disk.g gVar) throws Throwable {
        Throwable th;
        m mVarB0;
        try {
            o oVarE = e();
            coil3.disk.c cVar = gVar.f13589a;
            if (cVar.b) {
                throw new IllegalStateException("snapshot is closed");
            }
            k0 k0VarS = x.s(oVarE.source((e0) cVar.f13573a.f13566c.get(0)));
            try {
                mVarB0 = in.swiggy.android.nux.fragments.b.b0(k0VarS);
                try {
                    k0VarS.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    k0VarS.close();
                } catch (Throwable th4) {
                    kotlin.e.a(th3, th4);
                }
                th = th3;
                mVarB0 = null;
            }
            if (th == null) {
                return mVarB0;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }
}

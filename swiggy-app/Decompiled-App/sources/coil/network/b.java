package coil.network;

import android.graphics.Bitmap;
import coil.util.h;
import coil.util.n;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.e;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import org.mobilenativefoundation.store.cache5.RemovalCause;
import org.mobilenativefoundation.store.cache5.j;
import org.mobilenativefoundation.store.cache5.l;
import org.mobilenativefoundation.store.cache5.m;
import org.mobilenativefoundation.store.cache5.r;
import org.mobilenativefoundation.store.cache5.s;
import org.mobilenativefoundation.store.cache5.t;
import org.mobilenativefoundation.store.cache5.u;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13306a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f13310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f13311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f13312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f13313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f13314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f13315k;

    public b(Request request, a aVar) {
        int i2;
        this.f13308d = request;
        this.f13309e = aVar;
        this.f13307c = -1;
        if (aVar != null) {
            this.f13306a = aVar.f13302c;
            this.b = aVar.f13303d;
            Headers headers = aVar.f13305f;
            int size = headers.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                String strName = headers.name(i3);
                String strValue = headers.value(i3);
                if (x.q(strName, PayU3DS2Constants.DATE, true)) {
                    this.f13310f = headers.getDate(PayU3DS2Constants.DATE);
                    this.f13313i = strValue;
                } else if (x.q(strName, "Expires", true)) {
                    this.f13312h = headers.getDate("Expires");
                } else if (x.q(strName, "Last-Modified", true)) {
                    this.f13311g = headers.getDate("Last-Modified");
                    this.f13314j = strValue;
                } else if (x.q(strName, "ETag", true)) {
                    this.f13315k = strValue;
                } else if (x.q(strName, "Age", true)) {
                    Bitmap.Config[] configArr = h.f13422a;
                    Long lT0 = StringsKt.t0(strValue);
                    if (lT0 == null) {
                        i2 = -1;
                    } else {
                        long jLongValue = lT0.longValue();
                        i2 = jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < 0 ? 0 : (int) jLongValue;
                    }
                    this.f13307c = i2;
                }
                i3 = i4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x0179  */
    /* JADX WARN: Code duplicated, block: B:82:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x017d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0185  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b5  */
    public c a() {
        long time;
        long j2;
        long millis;
        String str;
        Request.Builder builderHeaders;
        Request requestBuild;
        Date date = (Date) this.f13311g;
        long j3 = this.b;
        Date date2 = (Date) this.f13310f;
        a aVar = (a) this.f13309e;
        Request request = (Request) this.f13308d;
        if (aVar == null) {
            return new c(request, null);
        }
        Lazy lazy = aVar.f13301a;
        if (request.isHttps() && !aVar.f13304e) {
            return new c(request, null);
        }
        CacheControl cacheControl = (CacheControl) lazy.getF87262a();
        if (request.cacheControl().getNoStore() || ((CacheControl) lazy.getF87262a()).getNoStore() || Intrinsics.e(aVar.f13305f.get("Vary"), ComposeSessionReplayConstants.Masking.MASK_CHARACTER)) {
            return new c(request, null);
        }
        CacheControl cacheControl2 = request.cacheControl();
        if (!cacheControl2.getNoCache()) {
            String str2 = "If-Modified-Since";
            if (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) {
                long jMax = date2 != null ? Math.max(0L, j3 - date2.getTime()) : 0L;
                int i2 = this.f13307c;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (i2 != -1) {
                    jMax = Math.max(jMax, timeUnit.toMillis(i2));
                }
                long jLongValue = this.f13306a;
                long jA = jMax + (j3 - jLongValue) + (n.a() - j3);
                CacheControl cacheControl3 = (CacheControl) lazy.getF87262a();
                if (cacheControl3.getMaxAgeSeconds() != -1) {
                    time = timeUnit.toMillis(cacheControl3.getMaxAgeSeconds());
                } else {
                    Date date3 = (Date) this.f13312h;
                    if (date3 != null) {
                        Long lValueOf = date2 == null ? null : Long.valueOf(date2.getTime());
                        time = date3.getTime() - (lValueOf == null ? j3 : lValueOf.longValue());
                        if (time <= 0) {
                            time = 0;
                        }
                    } else if (date == null || request.getUrl().query() != null) {
                        time = 0;
                    } else {
                        Long lValueOf2 = date2 == null ? null : Long.valueOf(date2.getTime());
                        if (lValueOf2 != null) {
                            jLongValue = lValueOf2.longValue();
                        }
                        long time2 = jLongValue - date.getTime();
                        if (time2 > 0) {
                            time = time2 / 10;
                        } else {
                            time = 0;
                        }
                    }
                }
                if (cacheControl2.getMaxAgeSeconds() != -1) {
                    time = Math.min(time, timeUnit.toMillis(cacheControl2.getMaxAgeSeconds()));
                }
                long millis2 = cacheControl2.getMinFreshSeconds() != -1 ? timeUnit.toMillis(cacheControl2.getMinFreshSeconds()) : 0L;
                if (!cacheControl.getMustRevalidate()) {
                    j2 = time;
                    if (cacheControl2.getMaxStaleSeconds() != -1) {
                        millis = timeUnit.toMillis(cacheControl2.getMaxStaleSeconds());
                    }
                    if (cacheControl.getNoCache() && jA + millis2 < j2 + millis) {
                        return new c(null, aVar);
                    }
                    str = (String) this.f13315k;
                    if (str != null) {
                        str2 = "If-None-Match";
                    } else if (date != null) {
                        str = (String) this.f13314j;
                    } else {
                        if (date2 != null) {
                            return new c(request, null);
                        }
                        str = (String) this.f13313i;
                    }
                    Headers.Builder builderNewBuilder = request.getHeaders().newBuilder();
                    str.getClass();
                    builderNewBuilder.add(str2, str);
                    builderHeaders = request.newBuilder().headers(builderNewBuilder.build());
                    if (builderHeaders == null) {
                        requestBuild = builderHeaders.build();
                    } else {
                        requestBuild = OkHttp3Instrumentation.build(builderHeaders);
                    }
                    return new c(requestBuild, aVar);
                }
                j2 = time;
                millis = 0;
                if (cacheControl.getNoCache()) {
                }
                str = (String) this.f13315k;
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (date != null) {
                    str = (String) this.f13314j;
                } else {
                    if (date2 != null) {
                        return new c(request, null);
                    }
                    str = (String) this.f13313i;
                }
                Headers.Builder builderNewBuilder2 = request.getHeaders().newBuilder();
                str.getClass();
                builderNewBuilder2.add(str2, str);
                builderHeaders = request.newBuilder().headers(builderNewBuilder2.build());
                if (builderHeaders == null) {
                    requestBuild = builderHeaders.build();
                } else {
                    requestBuild = OkHttp3Instrumentation.build(builderHeaders);
                }
                return new c(requestBuild, aVar);
            }
        }
        return new c(request, null);
    }

    public m b(m mVar, m mVar2) {
        s sVarD = mVar.d();
        sVarD.getClass();
        if (sVarD.get() == null && sVarD.a()) {
            return null;
        }
        m mVarB = ((u) this.f13308d).f90427i.b(this, mVar, mVar2);
        mVarB.e(sVarD.c());
        return mVarB;
    }

    public void c() {
        j jVar = (j) this.f13315k;
        while (true) {
            m mVar = (m) ((l) this.f13312h).poll();
            if (mVar == null) {
                return;
            }
            if (jVar.contains(mVar)) {
                jVar.add(mVar);
            }
        }
    }

    public void d(s sVar) {
        if (sVar != null) {
            this.b -= (long) sVar.getWeight();
        }
    }

    public void e(m mVar) {
        m mVar2;
        s sVarD;
        if (((u) this.f13308d).b()) {
            c();
            s sVarD2 = mVar.d();
            sVarD2.getClass();
            long weight = sVarD2.getWeight();
            long j2 = this.f13306a;
            if (weight > j2) {
                int i2 = mVar.i();
                RemovalCause removalCause = RemovalCause.EXPLICIT;
                if (!j(i2, mVar)) {
                    kotlinx.io.a.a();
                    return;
                }
            }
            while (this.b > j2) {
                Iterator it = ((j) this.f13315k).iterator();
                do {
                    if (!it.hasNext()) {
                        kotlinx.io.a.a();
                        return;
                    } else {
                        mVar2 = (m) it.next();
                        sVarD = mVar2.d();
                        sVarD.getClass();
                    }
                } while (sVarD.getWeight() <= 0);
                int i3 = mVar2.i();
                RemovalCause removalCause2 = RemovalCause.EXPLICIT;
                if (!j(i3, mVar2)) {
                    kotlinx.io.a.a();
                    return;
                }
            }
        }
    }

    public void f() {
        org.mobilenativefoundation.store.cache5.n nVar = (org.mobilenativefoundation.store.cache5.n) ((kotlinx.atomicfu.c) this.f13311g).f87604a;
        int i2 = nVar.f90402a;
        if (i2 >= 1073741824) {
            return;
        }
        int i3 = ((kotlinx.atomicfu.a) this.f13310f).f87602a;
        int i4 = i2 << 1;
        org.mobilenativefoundation.store.cache5.n nVar2 = new org.mobilenativefoundation.store.cache5.n(i4);
        this.f13307c = (i4 * 3) / 4;
        int i5 = i4 - 1;
        for (int i6 = 0; i6 < i2; i6++) {
            m mVarA = nVar.a(i6);
            if (mVarA != null) {
                m mVarM = mVarA.m();
                int i7 = mVarA.i() & i5;
                if (mVarM != null) {
                    m mVar = mVarA;
                    while (mVarM != null) {
                        int i8 = mVarM.i() & i5;
                        if (i8 != i7) {
                            mVar = mVarM;
                            i7 = i8;
                        }
                        mVarM = mVarM.m();
                    }
                    nVar2.b(i7, mVar);
                    while (mVarA != mVar) {
                        int i9 = mVarA.i() & i5;
                        m mVarB = b(mVarA, nVar2.a(i9));
                        if (mVarB != null) {
                            nVar2.b(i9, mVarB);
                        } else {
                            RemovalCause removalCause = RemovalCause.EXPLICIT;
                            mVarA.getKey();
                            mVarA.i();
                            d(mVarA.d());
                            ((j) this.f13314j).remove(mVarA);
                            ((j) this.f13315k).remove(mVarA);
                            i3--;
                        }
                        mVarA = mVarA.m();
                        if (mVarA == null) {
                            break;
                        }
                    }
                } else {
                    nVar2.b(i7, mVarA);
                }
            }
        }
        ((kotlinx.atomicfu.c) this.f13311g).f87604a = nVar2;
        ((kotlinx.atomicfu.a) this.f13310f).f87602a = i3;
    }

    public void g(long j2) {
        m mVar;
        int i2;
        u uVar = (u) this.f13308d;
        c();
        while (true) {
            m mVar2 = (m) ((j) this.f13314j).peek();
            if (mVar2 == null) {
                break;
            }
            if (!u.a(uVar, mVar2, j2)) {
                mVar2 = null;
            }
            if (mVar2 == null) {
                break;
            }
            int i3 = mVar2.i();
            RemovalCause removalCause = RemovalCause.EXPLICIT;
            if (!j(i3, mVar2)) {
                kotlinx.io.a.a();
                return;
            }
        }
        do {
            mVar = (m) ((j) this.f13315k).peek();
            if (mVar == null) {
                return;
            }
            if (!u.a(uVar, mVar, j2)) {
                mVar = null;
            }
            if (mVar == null) {
                return;
            }
            i2 = mVar.i();
            RemovalCause removalCause2 = RemovalCause.EXPLICIT;
        } while (j(i2, mVar));
        kotlinx.io.a.a();
    }

    public m h(long j2, Object obj, int i2) {
        org.mobilenativefoundation.store.cache5.n nVar = (org.mobilenativefoundation.store.cache5.n) ((kotlinx.atomicfu.c) this.f13311g).f87604a;
        m mVarA = nVar.a((nVar.f90402a - 1) & i2);
        while (true) {
            if (mVarA == null) {
                mVarA = null;
                break;
            }
            if (mVarA.i() != i2) {
                mVarA = mVarA.m();
            } else {
                if (Intrinsics.e(obj, mVarA.getKey())) {
                    break;
                }
                mVarA = mVarA.m();
            }
        }
        if (mVarA != null) {
            if (!u.a((u) this.f13308d, mVarA, j2)) {
                return mVarA;
            }
            ReentrantLock reentrantLock = (ReentrantLock) this.f13309e;
            if (reentrantLock.tryLock()) {
                try {
                    g(j2);
                    return null;
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
        return null;
    }

    public void i() {
        kotlinx.atomicfu.a aVar = (kotlinx.atomicfu.a) this.f13313i;
        aVar.getClass();
        if ((kotlinx.atomicfu.a.b.incrementAndGet(aVar) & 63) == 0) {
            k(((Number) ((u) this.f13308d).f90426h.invoke()).longValue());
        }
    }

    public boolean j(int i2, m mVar) {
        org.mobilenativefoundation.store.cache5.n nVar = (org.mobilenativefoundation.store.cache5.n) ((kotlinx.atomicfu.c) this.f13311g).f87604a;
        int i3 = i2 & (nVar.f90402a - 1);
        m mVarA = nVar.a(i3);
        for (m mVarM = mVarA; mVarM != null; mVarM = mVarM.m()) {
            if (mVarM == mVar) {
                mVarA.getClass();
                mVarM.getKey();
                s sVarD = mVarM.d();
                sVarD.getClass();
                d(sVarD);
                ((j) this.f13314j).remove(mVarM);
                ((j) this.f13315k).remove(mVarM);
                int i4 = ((kotlinx.atomicfu.a) this.f13310f).f87602a;
                m mVarM2 = mVarM.m();
                while (mVarA != mVarM) {
                    m mVarB = b(mVarA, mVarM2);
                    if (mVarB != null) {
                        mVarM2 = mVarB;
                    } else {
                        RemovalCause removalCause = RemovalCause.EXPLICIT;
                        mVarA.getKey();
                        mVarA.i();
                        d(mVarA.d());
                        ((j) this.f13314j).remove(mVarA);
                        ((j) this.f13315k).remove(mVarA);
                        i4--;
                    }
                    mVarA = mVarA.m();
                    if (mVarA == null) {
                        break;
                    }
                }
                ((kotlinx.atomicfu.a) this.f13310f).f87602a = i4;
                int i5 = ((kotlinx.atomicfu.a) this.f13310f).f87602a - 1;
                nVar.b(i3, mVarM2);
                ((kotlinx.atomicfu.a) this.f13310f).f87602a = i5;
                return true;
            }
        }
        return false;
    }

    public void k(long j2) {
        ReentrantLock reentrantLock = (ReentrantLock) this.f13309e;
        if (reentrantLock.tryLock()) {
            try {
                g(j2);
                ((kotlinx.atomicfu.a) this.f13313i).f87602a = 0;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public void l(m mVar, Object obj, Object obj2, long j2) {
        mVar.getClass();
        obj.getClass();
        s sVarD = mVar.d();
        u uVar = (u) this.f13308d;
        int iIntValue = ((Number) uVar.f90423e.invoke(obj, obj2)).intValue();
        if (iIntValue < 0) {
            e.f("Weights must be non-negative");
            return;
        }
        mVar.e(iIntValue == 1 ? new r(obj2) : new t(obj2, iIntValue));
        c();
        this.b += (long) iIntValue;
        if (uVar.c()) {
            mVar.l(j2);
        }
        if (uVar.d()) {
            mVar.o(j2);
        }
        ((j) this.f13315k).add(mVar);
        ((j) this.f13314j).add(mVar);
        if (sVarD != null) {
            sVarD.b(obj2);
        }
    }

    public b(u uVar, int i2, long j2) {
        Object obj = u.f90419l;
        this.f13308d = uVar;
        this.f13306a = j2;
        this.f13309e = new ReentrantLock();
        kotlinx.atomicfu.a aVar = new kotlinx.atomicfu.a();
        aVar.f87602a = 0;
        this.f13310f = aVar;
        kotlinx.atomicfu.a aVar2 = new kotlinx.atomicfu.a();
        aVar2.f87602a = 0;
        this.f13313i = aVar2;
        int i3 = (i2 * 3) / 4;
        this.f13307c = i3;
        if (uVar.f90423e == u.f90417j && i3 == j2) {
            this.f13307c = i3 + 1;
        }
        this.f13311g = _COROUTINE.a.f(new org.mobilenativefoundation.store.cache5.n(i2));
        this.f13312h = uVar.e() ? new in.swiggy.android.mndutils.m(28) : obj;
        this.f13314j = uVar.d() ? new org.mobilenativefoundation.store.cache5.c(1) : obj;
        this.f13315k = uVar.e() ? new org.mobilenativefoundation.store.cache5.c(0) : obj;
    }
}

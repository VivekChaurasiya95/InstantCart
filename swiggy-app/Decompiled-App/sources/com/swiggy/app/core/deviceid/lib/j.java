package com.swiggy.app.core.deviceid.lib;

import android.content.Context;
import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.app.core.deviceid.lib.info.h1;
import in.swiggy.android.discovery.services.b0;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.k;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26583a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f26584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f26585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f26586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f26587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f26588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f26589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f26590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f26591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f26592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f26593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f26594m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public j(Context context, h1 h1Var, h1 h1Var2) {
        context.getClass();
        this.f26583a = context;
        this.b = h1Var;
        this.f26584c = h1Var2;
        this.f26585d = LazyKt.lazy(new e(this, 0));
        this.f26586e = LazyKt.lazy(new e(this, 2));
        int i2 = 6;
        this.f26587f = LazyKt.lazy(new e(this, i2));
        this.f26588g = LazyKt.lazy(new e(this, 7));
        this.f26589h = LazyKt.lazy(new e(this, 8));
        this.f26590i = LazyKt.lazy(new e(this, 9));
        this.f26591j = LazyKt.lazy(new e(this, 10));
        this.f26592k = LazyKt.lazy(new e(this, 12));
        this.f26593l = LazyKt.lazy(new e(this, 13));
        int i3 = 14;
        this.f26594m = LazyKt.lazy(new e(this, i3));
        this.n = LazyKt.lazy(new e(this, 11));
        this.o = LazyKt.lazy(new e(this, 22));
        int i4 = 3;
        this.p = LazyKt.lazy(new f(this, i4));
        this.q = LazyKt.lazy(new f(this, i3));
        this.r = LazyKt.lazy(new f(this, 25));
        this.s = LazyKt.lazy(new g(this, i2));
        this.t = LazyKt.lazy(new g(this, 17));
        this.u = LazyKt.lazy(new g(this, 28));
        int i5 = 4;
        this.v = LazyKt.lazy(new h(this, i5));
        this.w = LazyKt.lazy(new e(this, 1));
        this.x = LazyKt.lazy(new e(this, i4));
        this.y = LazyKt.lazy(new e(this, i5));
        this.z = LazyKt.lazy(new e(this, 5));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(Map map, Map map2, ContinuationImpl continuationImpl) throws Throwable {
        DeviceIdGenerator$generate$1 deviceIdGenerator$generate$1;
        Map mapS;
        Object obj;
        Map map3;
        Map map4;
        j jVar;
        Object objA;
        j jVar2 = this;
        if (continuationImpl instanceof DeviceIdGenerator$generate$1) {
            deviceIdGenerator$generate$1 = (DeviceIdGenerator$generate$1) continuationImpl;
            int i2 = deviceIdGenerator$generate$1.f26353f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceIdGenerator$generate$1.f26353f = i2 - Integer.MIN_VALUE;
            } else {
                deviceIdGenerator$generate$1 = new DeviceIdGenerator$generate$1(jVar2, continuationImpl);
            }
        } else {
            deviceIdGenerator$generate$1 = new DeviceIdGenerator$generate$1(jVar2, continuationImpl);
        }
        DeviceIdGenerator$generate$1 deviceIdGenerator$generate$2 = deviceIdGenerator$generate$1;
        Object obj2 = deviceIdGenerator$generate$2.f26351d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = deviceIdGenerator$generate$2.f26353f;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            mapS = p0.s(map2);
            deviceIdGenerator$generate$2.f26349a = jVar2;
            deviceIdGenerator$generate$2.b = map;
            deviceIdGenerator$generate$2.f26350c = mapS;
            deviceIdGenerator$generate$2.f26353f = 1;
            kotlin.coroutines.j jVar3 = new kotlin.coroutines.j(kotlin.coroutines.intrinsics.a.c(deviceIdGenerator$generate$2));
            final com.fingerprintjs.android.fingerprint.c cVar = (com.fingerprintjs.android.fingerprint.c) jVar2.f26585d.getF87262a();
            final Fingerprinter$Version fingerprinter$Version = Fingerprinter$Version.V_5;
            final i iVar = new i(jVar3, 0);
            cVar.getClass();
            fingerprinter$Version.getClass();
            Throwable thA = Result.a(in.swiggy.android.discovery.viewmodels.l.G(new Function0<Unit>() { // from class: com.fingerprintjs.android.fingerprint.Fingerprinter$getDeviceId$$inlined$runFingerprinterImplOnAnotherThread$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Object failure;
                    Object result = ((Result) cVar.b.getF87262a()).f87264a;
                    if (!(result instanceof Result.Failure)) {
                        k kVar = Result.b;
                        Fingerprinter$Version fingerprinter$Version2 = fingerprinter$Version;
                        com.fingerprintjs.android.fingerprint.device_id_signals.b bVar = ((e) result).b;
                        try {
                            failure = new a(bVar.a(fingerprinter$Version2).w(), ((com.fingerprintjs.android.fingerprint.device_id_signals.c) bVar.f16433d.getF87262a()).f16436j, ((com.fingerprintjs.android.fingerprint.device_id_signals.a) bVar.f16434e.getF87262a()).f16430j, ((com.fingerprintjs.android.fingerprint.device_id_signals.d) bVar.f16435f.getF87262a()).f16437j);
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        result = new Result(failure);
                    }
                    Object objG = b0.G(result);
                    Throwable thA2 = Result.a(objG);
                    if (thA2 == null) {
                        iVar.invoke(objG);
                    } else {
                        iVar.invoke(com.fingerprintjs.android.fingerprint.tools.a.f16463a);
                        LogInstrumentation.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thA2);
                    }
                    return Unit.f87273a;
                }
            }));
            if (thA != null) {
                iVar.invoke(com.fingerprintjs.android.fingerprint.tools.a.f16463a);
                LogInstrumentation.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thA);
            }
            Object objA2 = jVar3.a();
            if (objA2 != coroutineSingletons) {
                obj = objA2;
                map3 = map;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            Map map5 = deviceIdGenerator$generate$2.f26350c;
            map3 = deviceIdGenerator$generate$2.b;
            j jVar4 = deviceIdGenerator$generate$2.f26349a;
            kotlin.l.b(obj2);
            mapS = map5;
            jVar2 = jVar4;
            obj = obj2;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    kotlin.l.b(obj2);
                    return obj2;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Map map6 = deviceIdGenerator$generate$2.f26350c;
            map3 = deviceIdGenerator$generate$2.b;
            jVar = deviceIdGenerator$generate$2.f26349a;
            kotlin.l.b(obj2);
            map4 = map6;
        }
        map4.put("fjsFingerprint", (String) obj2);
        d dVar = (d) jVar.z.getF87262a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        deviceIdGenerator$generate$2.f26349a = null;
        deviceIdGenerator$generate$2.b = null;
        deviceIdGenerator$generate$2.f26350c = null;
        deviceIdGenerator$generate$2.f26353f = 3;
        objA = dVar.a(jCurrentTimeMillis, map3, map4, deviceIdGenerator$generate$2);
        if (objA != coroutineSingletons) {
            return coroutineSingletons;
        }
        return objA;
        com.fingerprintjs.android.fingerprint.a aVar = (com.fingerprintjs.android.fingerprint.a) obj;
        mapS.put("fjsDeviceId", aVar.f16424a);
        mapS.put("fjsAndroidId", aVar.f16425c);
        mapS.put("fjsGsfId", aVar.b);
        mapS.put("fjsMediaDrmId", aVar.f16426d);
        deviceIdGenerator$generate$2.f26349a = jVar2;
        deviceIdGenerator$generate$2.b = map3;
        deviceIdGenerator$generate$2.f26350c = mapS;
        deviceIdGenerator$generate$2.f26353f = 2;
        jVar2.getClass();
        kotlin.coroutines.j jVar5 = new kotlin.coroutines.j(kotlin.coroutines.intrinsics.a.c(deviceIdGenerator$generate$2));
        final com.fingerprintjs.android.fingerprint.c cVar2 = (com.fingerprintjs.android.fingerprint.c) jVar2.f26585d.getF87262a();
        final Fingerprinter$Version fingerprinter$Version2 = Fingerprinter$Version.V_5;
        final i iVar2 = new i(jVar5, 1);
        final StabilityLevel stabilityLevel = StabilityLevel.OPTIMAL;
        final com.moengage.core.internal.utils.a aVar2 = new com.moengage.core.internal.utils.a(23);
        cVar2.getClass();
        fingerprinter$Version2.getClass();
        stabilityLevel.getClass();
        Throwable thA2 = Result.a(in.swiggy.android.discovery.viewmodels.l.G(new Function0<Unit>() { // from class: com.fingerprintjs.android.fingerprint.Fingerprinter$getFingerprint$$inlined$runFingerprinterImplOnAnotherThread$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Result.Failure failure;
                Object objT;
                Object result = ((Result) cVar2.b.getF87262a()).f87264a;
                if (!(result instanceof Result.Failure)) {
                    k kVar = Result.b;
                    FingerprintingSignalsProvider fingerprintingSignalsProvider = ((e) result).f16438a;
                    Fingerprinter$Version.Companion.getClass();
                    Fingerprinter$Version fingerprinter$Version3 = Fingerprinter$Version.V_5;
                    Fingerprinter$Version fingerprinter$Version4 = fingerprinter$Version2;
                    int iCompareTo = fingerprinter$Version4.compareTo(fingerprinter$Version3);
                    StabilityLevel stabilityLevel2 = stabilityLevel;
                    com.moengage.core.internal.utils.a aVar3 = aVar2;
                    if (iCompareTo < 0) {
                        try {
                            objT = com.moengage.core.internal.utils.a.t(CollectionsKt.b0(a0.j(e.a(aVar3, com.fingerprintjs.android.fingerprint.tools.c.b(fingerprintingSignalsProvider, fingerprinter$Version4, stabilityLevel2)), e.a(aVar3, com.fingerprintjs.android.fingerprint.tools.c.d(fingerprintingSignalsProvider, fingerprinter$Version4, stabilityLevel2)), e.a(aVar3, com.fingerprintjs.android.fingerprint.tools.c.a(fingerprintingSignalsProvider, fingerprinter$Version4, stabilityLevel2)), e.a(aVar3, com.fingerprintjs.android.fingerprint.tools.c.c(fingerprintingSignalsProvider, fingerprinter$Version4, stabilityLevel2))), "", null, null, null, 62));
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                            objT = failure;
                        }
                    } else {
                        List<FingerprintingSignal<?>> signalsMatching = fingerprintingSignalsProvider.getSignalsMatching(fingerprinter$Version4, stabilityLevel2);
                        signalsMatching.getClass();
                        try {
                            objT = e.a(aVar3, signalsMatching);
                        } catch (Throwable th2) {
                            k kVar3 = Result.b;
                            failure = new Result.Failure(th2);
                            objT = failure;
                        }
                    }
                    result = new Result(objT);
                }
                Object objG = b0.G(result);
                Throwable thA3 = Result.a(objG);
                if (thA3 == null) {
                    iVar2.invoke(objG);
                } else {
                    iVar2.invoke("");
                    LogInstrumentation.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thA3);
                }
                return Unit.f87273a;
            }
        }));
        if (thA2 != null) {
            iVar2.invoke("");
            LogInstrumentation.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thA2);
        }
        Object objA3 = jVar5.a();
        if (objA3 != coroutineSingletons) {
            map4 = mapS;
            obj2 = objA3;
            jVar = jVar2;
            map4.put("fjsFingerprint", (String) obj2);
            d dVar2 = (d) jVar.z.getF87262a();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            deviceIdGenerator$generate$2.f26349a = null;
            deviceIdGenerator$generate$2.b = null;
            deviceIdGenerator$generate$2.f26350c = null;
            deviceIdGenerator$generate$2.f26353f = 3;
            objA = dVar2.a(jCurrentTimeMillis2, map3, map4, deviceIdGenerator$generate$2);
            if (objA != coroutineSingletons) {
                return objA;
            }
        }
        return coroutineSingletons;
    }

    public final l b() {
        return (l) this.f26587f.getF87262a();
    }

    public final FingerprintingSignalsProvider c() {
        return (FingerprintingSignalsProvider) this.f26586e.getF87262a();
    }
}

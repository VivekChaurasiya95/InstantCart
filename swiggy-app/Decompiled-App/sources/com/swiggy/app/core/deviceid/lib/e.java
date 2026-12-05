package com.swiggy.app.core.deviceid.lib;

import android.content.Context;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.app.core.deviceid.lib.infoproviders.m;
import com.swiggy.app.core.deviceid.lib.infoproviders.n;
import com.swiggy.app.core.deviceid.lib.infoproviders.o;
import com.swiggy.app.core.deviceid.lib.infoproviders.p;
import com.swiggy.app.core.deviceid.lib.infoproviders.q;
import com.swiggy.app.core.deviceid.lib.infoproviders.r;
import com.swiggy.app.core.deviceid.lib.infoproviders.s;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26379a;
    public final /* synthetic */ j b;

    public /* synthetic */ e(j jVar, int i2) {
        this.f26379a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f26379a;
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        int i6 = 29;
        int i7 = 3;
        int i8 = 18;
        int i9 = 27;
        int i10 = 26;
        int i11 = 25;
        j jVar = this.b;
        switch (i2) {
            case 0:
                Context applicationContext = jVar.f26583a.getApplicationContext();
                applicationContext.getClass();
                return com.fingerprintjs.android.fingerprint.d.a(applicationContext);
            case 1:
                return new o(LazyKt.lazy(new f(jVar, i6)), LazyKt.lazy(new g(jVar, i5)), LazyKt.lazy(new g(jVar, i4)), LazyKt.lazy(new g(jVar, i3)), LazyKt.lazy(new g(jVar, i7)), LazyKt.lazy(new g(jVar, 4)), LazyKt.lazy(new g(jVar, 5)), LazyKt.lazy(new g(jVar, 7)), LazyKt.lazy(new g(jVar, 8)), LazyKt.lazy(new g(jVar, 9)));
            case 2:
                return ((com.fingerprintjs.android.fingerprint.c) jVar.f26585d.getF87262a()).a();
            case 3:
                return new s(LazyKt.lazy(new g(jVar, i6)), LazyKt.lazy(new g(jVar, i9)), LazyKt.lazy(new h(jVar, i5)), LazyKt.lazy(new h(jVar, i4)), LazyKt.lazy(new h(jVar, i3)));
            case 4:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.h((com.fingerprintjs.android.fingerprint.c) jVar.f26585d.getF87262a());
            case 5:
                return new d((com.swiggy.app.core.deviceid.lib.infoproviders.a) jVar.f26588g.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.b) jVar.f26589h.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.c) jVar.f26590i.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.d) jVar.f26591j.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.e) jVar.f26592k.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.f) jVar.f26593l.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.g) jVar.f26594m.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.i) jVar.n.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.j) jVar.o.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.k) jVar.v.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.l) jVar.p.getF87262a(), (m) jVar.q.getF87262a(), (n) jVar.r.getF87262a(), (o) jVar.w.getF87262a(), (p) jVar.s.getF87262a(), (q) jVar.t.getF87262a(), (r) jVar.u.getF87262a(), (s) jVar.x.getF87262a(), (com.swiggy.app.core.deviceid.lib.infoproviders.h) jVar.y.getF87262a());
            case 6:
                Context applicationContext2 = jVar.f26583a.getApplicationContext();
                applicationContext2.getClass();
                return new l(applicationContext2);
            case 7:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.a(LazyKt.lazy(new g(jVar, 11)), LazyKt.lazy(new g(jVar, 12)), LazyKt.lazy(new g(jVar, 13)), LazyKt.lazy(new g(jVar, 14)));
            case 8:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.b(LazyKt.lazy(new g(jVar, 22)));
            case 9:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.c(LazyKt.lazy(new h(jVar, i7)));
            case 10:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.d(LazyKt.lazy(new g(jVar, 24)), LazyKt.lazy(new g(jVar, i11)), LazyKt.lazy(new g(jVar, i10)));
            case 11:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.i(LazyKt.lazy(new g(jVar, i8)));
            case 12:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.e(LazyKt.lazy(new f(jVar, 17)), LazyKt.lazy(new f(jVar, i8)), LazyKt.lazy(new f(jVar, 19)), LazyKt.lazy(new f(jVar, 20)), LazyKt.lazy(new f(jVar, 21)));
            case 13:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.f(LazyKt.lazy(new e(jVar, i11)), LazyKt.lazy(new e(jVar, i9)), LazyKt.lazy(new e(jVar, i10)));
            case 14:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.g(LazyKt.lazy(new g(jVar, 10)));
            case 15:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC = jVar.c();
                if (fingerprintingSignalsProviderC != null) {
                    return fingerprintingSignalsProviderC.getAndroidVersionSignal();
                }
                return null;
            case 16:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC2 = jVar.c();
                if (fingerprintingSignalsProviderC2 != null) {
                    return fingerprintingSignalsProviderC2.getModelNameSignal();
                }
                return null;
            case 17:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC3 = jVar.c();
                if (fingerprintingSignalsProviderC3 != null) {
                    return fingerprintingSignalsProviderC3.getManufacturerNameSignal();
                }
                return null;
            case 18:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC4 = jVar.c();
                if (fingerprintingSignalsProviderC4 != null) {
                    return fingerprintingSignalsProviderC4.getKernelVersionSignal();
                }
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC5 = jVar.c();
                if (fingerprintingSignalsProviderC5 != null) {
                    return fingerprintingSignalsProviderC5.getSdkVersionSignal();
                }
                return null;
            case 20:
                return (com.swiggy.app.core.deviceid.lib.signals.screen.a) jVar.b().f26606l.getF87262a();
            case 21:
                return (com.swiggy.app.core.deviceid.lib.signals.screen.c) jVar.b().f26607m.getF87262a();
            case 22:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.j(LazyKt.lazy(new g(jVar, 23)));
            case 23:
                return (com.swiggy.app.core.deviceid.lib.signals.screen.d) jVar.b().n.getF87262a();
            case 24:
                return (com.swiggy.app.core.deviceid.lib.signals.screen.b) jVar.b().o.getF87262a();
            case 25:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC6 = jVar.c();
                if (fingerprintingSignalsProviderC6 != null) {
                    return fingerprintingSignalsProviderC6.getEncryptionStatusSignal();
                }
                return null;
            case 26:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC7 = jVar.c();
                if (fingerprintingSignalsProviderC7 != null) {
                    return fingerprintingSignalsProviderC7.getSecurityProvidersSignal();
                }
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC8 = jVar.c();
                if (fingerprintingSignalsProviderC8 != null) {
                    return fingerprintingSignalsProviderC8.isPinSecurityEnabledSignal();
                }
                return null;
            case 28:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC9 = jVar.c();
                if (fingerprintingSignalsProviderC9 != null) {
                    return fingerprintingSignalsProviderC9.getAccessibilityEnabledSignal();
                }
                return null;
            default:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC10 = jVar.c();
                if (fingerprintingSignalsProviderC10 != null) {
                    return fingerprintingSignalsProviderC10.getTransitionAnimationScaleSignal();
                }
                return null;
        }
    }
}

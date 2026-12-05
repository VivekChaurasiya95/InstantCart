package com.swiggy.app.core.deviceid.lib;

import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.app.core.deviceid.lib.infoproviders.p;
import com.swiggy.app.core.deviceid.lib.infoproviders.q;
import com.swiggy.app.core.deviceid.lib.infoproviders.r;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26381a;
    public final /* synthetic */ j b;

    public /* synthetic */ g(j jVar, int i2) {
        this.f26381a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f26381a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                return (com.swiggy.app.core.deviceid.lib.signals.app.d) jVar.b().v.getF87262a();
            case 1:
                return (com.swiggy.app.core.deviceid.lib.signals.app.e) jVar.b().w.getF87262a();
            case 2:
                return (com.swiggy.app.core.deviceid.lib.signals.app.h) jVar.b().f26600f.getF87262a();
            case 3:
                return (com.swiggy.app.core.deviceid.lib.signals.app.a) jVar.b().s.getF87262a();
            case 4:
                return (com.swiggy.app.core.deviceid.lib.signals.app.b) jVar.b().t.getF87262a();
            case 5:
                return (com.swiggy.app.core.deviceid.lib.signals.app.f) jVar.b().f26599e.getF87262a();
            case 6:
                return new p(LazyKt.lazy(new e(jVar, 20)), LazyKt.lazy(new e(jVar, 21)), LazyKt.lazy(new e(jVar, 23)), LazyKt.lazy(new e(jVar, 24)));
            case 7:
                return (com.swiggy.app.core.deviceid.lib.signals.app.i) jVar.b().q.getF87262a();
            case 8:
                return (com.swiggy.app.core.deviceid.lib.signals.app.g) jVar.b().r.getF87262a();
            case 9:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC = jVar.c();
                if (fingerprintingSignalsProviderC != null) {
                    return fingerprintingSignalsProviderC.getApplicationsDetailedListSignal();
                }
                return null;
            case 10:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC2 = jVar.c();
                if (fingerprintingSignalsProviderC2 != null) {
                    return fingerprintingSignalsProviderC2.getFingerprintSensorStatusSignal();
                }
                return null;
            case 11:
                return (com.swiggy.app.core.deviceid.lib.signals.battery.b) jVar.b().f26597c.getF87262a();
            case 12:
                return (com.swiggy.app.core.deviceid.lib.signals.battery.a) jVar.b().f26598d.getF87262a();
            case 13:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC3 = jVar.c();
                if (fingerprintingSignalsProviderC3 != null) {
                    return fingerprintingSignalsProviderC3.getBatteryHealthSignal();
                }
                return null;
            case 14:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC4 = jVar.c();
                if (fingerprintingSignalsProviderC4 != null) {
                    return fingerprintingSignalsProviderC4.getBatteryFullCapacitySignal();
                }
                return null;
            case 15:
                return (com.swiggy.app.core.deviceid.lib.signals.sensor.a) jVar.b().p.getF87262a();
            case 16:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC5 = jVar.c();
                if (fingerprintingSignalsProviderC5 != null) {
                    return fingerprintingSignalsProviderC5.getSensorsSignal();
                }
                return null;
            case 17:
                return new q(LazyKt.lazy(new g(jVar, 15)), LazyKt.lazy(new g(jVar, 16)));
            case 18:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC6 = jVar.c();
                if (fingerprintingSignalsProviderC6 != null) {
                    return fingerprintingSignalsProviderC6.getGlesVersionSignal();
                }
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return (com.swiggy.app.core.deviceid.lib.signals.location.b) jVar.b().x.getF87262a();
            case 20:
                return (com.swiggy.app.core.deviceid.lib.signals.location.a) jVar.b().y.getF87262a();
            case 21:
                return (com.swiggy.app.core.deviceid.lib.signals.location.c) jVar.b().z.getF87262a();
            case 22:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC7 = jVar.c();
                if (fingerprintingSignalsProviderC7 != null) {
                    return fingerprintingSignalsProviderC7.getCameraListSignal();
                }
                return null;
            case 23:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC8 = jVar.c();
                if (fingerprintingSignalsProviderC8 != null) {
                    return fingerprintingSignalsProviderC8.getInputDevicesV2Signal();
                }
                return null;
            case 24:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC9 = jVar.c();
                if (fingerprintingSignalsProviderC9 != null) {
                    return fingerprintingSignalsProviderC9.getAbiTypeSignal();
                }
                return null;
            case 25:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC10 = jVar.c();
                if (fingerprintingSignalsProviderC10 != null) {
                    return fingerprintingSignalsProviderC10.getCoresCountSignal();
                }
                return null;
            case 26:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC11 = jVar.c();
                if (fingerprintingSignalsProviderC11 != null) {
                    return fingerprintingSignalsProviderC11.getProcCpuInfoV2Signal();
                }
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return (com.swiggy.app.core.deviceid.lib.signals.system.c) jVar.b().A.getF87262a();
            case 28:
                return new r(LazyKt.lazy(new e(jVar, 28)), LazyKt.lazy(new f(jVar, 1)), LazyKt.lazy(new f(jVar, 2)), LazyKt.lazy(new f(jVar, 4)), LazyKt.lazy(new f(jVar, 5)), LazyKt.lazy(new f(jVar, 6)), LazyKt.lazy(new f(jVar, 7)), LazyKt.lazy(new f(jVar, 8)), LazyKt.lazy(new f(jVar, 9)), LazyKt.lazy(new f(jVar, 10)), LazyKt.lazy(new e(jVar, 29)), LazyKt.lazy(new f(jVar, 0)));
            default:
                return (com.swiggy.app.core.deviceid.lib.signals.system.a) jVar.b().B.getF87262a();
        }
    }
}

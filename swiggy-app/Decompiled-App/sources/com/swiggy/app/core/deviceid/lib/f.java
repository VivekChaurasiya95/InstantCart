package com.swiggy.app.core.deviceid.lib;

import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.app.core.deviceid.lib.infoproviders.m;
import com.swiggy.app.core.deviceid.lib.infoproviders.n;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26380a;
    public final /* synthetic */ j b;

    public /* synthetic */ f(j jVar, int i2) {
        this.f26380a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f26380a;
        int i3 = 16;
        int i4 = 15;
        j jVar = this.b;
        switch (i2) {
            case 0:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC = jVar.c();
                if (fingerprintingSignalsProviderC != null) {
                    return fingerprintingSignalsProviderC.getWindowAnimationScaleSignal();
                }
                return null;
            case 1:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC2 = jVar.c();
                if (fingerprintingSignalsProviderC2 != null) {
                    return fingerprintingSignalsProviderC2.getAdbEnabledSignal();
                }
                return null;
            case 2:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC3 = jVar.c();
                if (fingerprintingSignalsProviderC3 != null) {
                    return fingerprintingSignalsProviderC3.getAlarmAlertPathSignal();
                }
                return null;
            case 3:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.l(LazyKt.lazy(new f(jVar, 11)), LazyKt.lazy(new f(jVar, 12)), LazyKt.lazy(new f(jVar, 13)), LazyKt.lazy(new f(jVar, i4)), LazyKt.lazy(new f(jVar, i3)));
            case 4:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC4 = jVar.c();
                if (fingerprintingSignalsProviderC4 != null) {
                    return fingerprintingSignalsProviderC4.getDateFormatSignal();
                }
                return null;
            case 5:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC5 = jVar.c();
                if (fingerprintingSignalsProviderC5 != null) {
                    return fingerprintingSignalsProviderC5.getDefaultInputMethodSignal();
                }
                return null;
            case 6:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC6 = jVar.c();
                if (fingerprintingSignalsProviderC6 != null) {
                    return fingerprintingSignalsProviderC6.getDevelopmentSettingsEnabledSignal();
                }
                return null;
            case 7:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC7 = jVar.c();
                if (fingerprintingSignalsProviderC7 != null) {
                    return fingerprintingSignalsProviderC7.getEndButtonBehaviourSignal();
                }
                return null;
            case 8:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC8 = jVar.c();
                if (fingerprintingSignalsProviderC8 != null) {
                    return fingerprintingSignalsProviderC8.getFontScaleSignal();
                }
                return null;
            case 9:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC9 = jVar.c();
                if (fingerprintingSignalsProviderC9 != null) {
                    return fingerprintingSignalsProviderC9.getScreenOffTimeoutSignal();
                }
                return null;
            case 10:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC10 = jVar.c();
                if (fingerprintingSignalsProviderC10 != null) {
                    return fingerprintingSignalsProviderC10.getTouchExplorationEnabledSignal();
                }
                return null;
            case 11:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC11 = jVar.c();
                if (fingerprintingSignalsProviderC11 != null) {
                    return fingerprintingSignalsProviderC11.getTotalRamSignal();
                }
                return null;
            case 12:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC12 = jVar.c();
                if (fingerprintingSignalsProviderC12 != null) {
                    return fingerprintingSignalsProviderC12.getTotalInternalStorageSpaceSignal();
                }
                return null;
            case 13:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC13 = jVar.c();
                if (fingerprintingSignalsProviderC13 != null) {
                    return fingerprintingSignalsProviderC13.getFreeInternalStorageSpaceSignal();
                }
                return null;
            case 14:
                return new m(LazyKt.lazy(new f(jVar, 22)), LazyKt.lazy(new f(jVar, 23)), LazyKt.lazy(new f(jVar, 24)), LazyKt.lazy(new f(jVar, 26)), LazyKt.lazy(new f(jVar, 27)), LazyKt.lazy(new f(jVar, 28)));
            case 15:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC14 = jVar.c();
                if (fingerprintingSignalsProviderC14 != null) {
                    return fingerprintingSignalsProviderC14.getTotalExternalStorageSpaceSignal();
                }
                return null;
            case 16:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC15 = jVar.c();
                if (fingerprintingSignalsProviderC15 != null) {
                    return fingerprintingSignalsProviderC15.getFreeExternalStorageSpaceSignal();
                }
                return null;
            case 17:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC16 = jVar.c();
                if (fingerprintingSignalsProviderC16 != null) {
                    return fingerprintingSignalsProviderC16.getAvailableLocalesSignal();
                }
                return null;
            case 18:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC17 = jVar.c();
                if (fingerprintingSignalsProviderC17 != null) {
                    return fingerprintingSignalsProviderC17.getRegionCountrySignal();
                }
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC18 = jVar.c();
                if (fingerprintingSignalsProviderC18 != null) {
                    return fingerprintingSignalsProviderC18.getDefaultLanguageSignal();
                }
                return null;
            case 20:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC19 = jVar.c();
                if (fingerprintingSignalsProviderC19 != null) {
                    return fingerprintingSignalsProviderC19.getRingtoneSourceSignal();
                }
                return null;
            case 21:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC20 = jVar.c();
                if (fingerprintingSignalsProviderC20 != null) {
                    return fingerprintingSignalsProviderC20.getTimezoneSignal();
                }
                return null;
            case 22:
                return (com.swiggy.app.core.deviceid.lib.signals.network.b) jVar.b().b.getF87262a();
            case 23:
                return (com.swiggy.app.core.deviceid.lib.signals.network.e) jVar.b().f26601g.getF87262a();
            case 24:
                return (com.swiggy.app.core.deviceid.lib.signals.network.c) jVar.b().f26602h.getF87262a();
            case 25:
                return new n(LazyKt.lazy(new e(jVar, i4)), LazyKt.lazy(new e(jVar, i3)), LazyKt.lazy(new e(jVar, 17)), LazyKt.lazy(new e(jVar, 18)), LazyKt.lazy(new e(jVar, 19)));
            case 26:
                return (com.swiggy.app.core.deviceid.lib.signals.network.d) jVar.b().f26603i.getF87262a();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return (com.swiggy.app.core.deviceid.lib.signals.network.f) jVar.b().f26604j.getF87262a();
            case 28:
                return (com.swiggy.app.core.deviceid.lib.signals.network.a) jVar.b().f26605k.getF87262a();
            default:
                return (com.swiggy.app.core.deviceid.lib.signals.app.c) jVar.b().u.getF87262a();
        }
    }
}

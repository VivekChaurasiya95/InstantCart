package com.swiggy.app.core.deviceid.lib;

import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26382a;
    public final /* synthetic */ j b;

    public /* synthetic */ h(j jVar, int i2) {
        this.f26382a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f26382a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                return (com.swiggy.app.core.deviceid.lib.signals.system.b) jVar.b().C.getF87262a();
            case 1:
                return (com.swiggy.app.core.deviceid.lib.signals.system.e) jVar.b().D.getF87262a();
            case 2:
                return (com.swiggy.app.core.deviceid.lib.signals.system.d) jVar.b().E.getF87262a();
            case 3:
                FingerprintingSignalsProvider fingerprintingSignalsProviderC = jVar.c();
                if (fingerprintingSignalsProviderC != null) {
                    return fingerprintingSignalsProviderC.getCodecListSignal();
                }
                return null;
            default:
                return new com.swiggy.app.core.deviceid.lib.infoproviders.k(jVar.b, jVar.f26584c, LazyKt.lazy(new g(jVar, 19)), LazyKt.lazy(new g(jVar, 20)), LazyKt.lazy(new g(jVar, 21)));
        }
    }
}

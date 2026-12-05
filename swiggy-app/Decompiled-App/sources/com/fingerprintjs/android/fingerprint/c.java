package com.fingerprintjs.android.fingerprint;

import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.k;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f16427a;
    public final Lazy b = LazyKt.lazy(new Function0<Result<? extends e>>() { // from class: com.fingerprintjs.android.fingerprint.Fingerprinter$impl$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object failure;
            c cVar = this.b;
            try {
                k kVar = Result.b;
                failure = (e) ((FingerprinterFactory$createFingerprinter$1) cVar.f16427a).invoke();
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            return new Result(failure);
        }
    });

    public c(Function0 function0) {
        this.f16427a = function0;
    }

    public final FingerprintingSignalsProvider a() {
        Object obj = ((Result) this.b.getF87262a()).f87264a;
        if (!(obj instanceof Result.Failure)) {
            k kVar = Result.b;
            obj = ((e) obj).f16438a;
        }
        Throwable thA = Result.a(obj);
        if (thA != null) {
            LogInstrumentation.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thA);
        }
        if (obj instanceof Result.Failure) {
            obj = null;
        }
        return (FingerprintingSignalsProvider) obj;
    }
}

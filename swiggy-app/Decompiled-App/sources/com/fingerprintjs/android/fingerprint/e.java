package com.fingerprintjs.android.fingerprint;

import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FingerprintingSignalsProvider f16438a;
    public final com.fingerprintjs.android.fingerprint.device_id_signals.b b;

    public e(FingerprintingSignalsProvider fingerprintingSignalsProvider, com.fingerprintjs.android.fingerprint.device_id_signals.b bVar) {
        this.f16438a = fingerprintingSignalsProvider;
        this.b = bVar;
    }

    public static String a(com.moengage.core.internal.utils.a aVar, List list) {
        String strB0 = CollectionsKt.b0(list, "", null, null, FingerprinterImpl$hash$joinedString$1.b, 30);
        aVar.getClass();
        return com.moengage.core.internal.utils.a.t(strB0);
    }
}

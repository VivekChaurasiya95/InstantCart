package com.fingerprintjs.android.fingerprint.device_id_signals;

import com.bumptech.glide.f;
import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fingerprintjs.android.fingerprint.device_id_providers.a f16431a;
    public final com.fingerprintjs.android.fingerprint.device_id_providers.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fingerprintjs.android.fingerprint.device_id_providers.b f16432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f16433d = LazyKt.lazy(new Function0<c>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$gsfIdSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String strB = this.b.f16431a.b();
            if (strB == null) {
                strB = "";
            }
            return new c(strB);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f16434e = LazyKt.lazy(new Function0<a>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$androidIdSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new a(this.b.b.a());
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f16435f = LazyKt.lazy(new Function0<d>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$mediaDrmIdSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String strA = this.b.f16432c.a();
            if (strA == null) {
                strA = "";
            }
            return new d(strA);
        }
    });

    public b(com.fingerprintjs.android.fingerprint.device_id_providers.a aVar, com.fingerprintjs.android.fingerprint.device_id_providers.a aVar2, com.fingerprintjs.android.fingerprint.device_id_providers.b bVar) {
        this.f16431a = aVar;
        this.b = aVar2;
        this.f16432c = bVar;
    }

    public final f a(Fingerprinter$Version fingerprinter$Version) {
        f fVar;
        Fingerprinter$Version fingerprinter$Version2 = Fingerprinter$Version.V_1;
        int iCompareTo = fingerprinter$Version.compareTo(Fingerprinter$Version.V_2);
        Lazy lazy = this.f16434e;
        Lazy lazy2 = this.f16433d;
        if (iCompareTo <= 0 && fingerprinter$Version.compareTo(fingerprinter$Version2) >= 0) {
            c cVar = (c) lazy2.getF87262a();
            fVar = cVar.f16436j.length() > 0 ? cVar : null;
            return fVar != null ? fVar : (a) lazy.getF87262a();
        }
        c cVar2 = (c) lazy2.getF87262a();
        if (cVar2.f16436j.length() <= 0) {
            cVar2 = null;
        }
        if (cVar2 != null) {
            return cVar2;
        }
        d dVar = (d) this.f16435f.getF87262a();
        fVar = dVar.f16437j.length() > 0 ? dVar : null;
        return fVar != null ? fVar : (a) lazy.getF87262a();
    }
}

package com.swiggy.app.core.deviceid.lib;

import android.os.Build;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AbiTypeSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AccessibilityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AdbEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AlarmAlertPathSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AndroidVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ApplicationsDetailedListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AvailableLocalesSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.BatteryFullCapacitySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.BatteryHealthSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CameraListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CodecListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CoresCountSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DateFormatSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DefaultInputMethodSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DefaultLanguageSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DevelopmentSettingsEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.EncryptionStatusSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.EndButtonBehaviourSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintSensorStatusSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FontScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FreeExternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FreeInternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.GlesVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.InputDevicesV2Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.IsPinSecurityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.KernelVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ManufacturerNameSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ModelNameSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ProcCpuInfoV2Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RegionCountrySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RingtoneSourceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ScreenOffTimeoutSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SdkVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SecurityProvidersSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SensorsSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TimezoneSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalExternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalInternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalRamSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TouchExplorationEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TransitionAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.WindowAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.info_providers.u;
import com.fingerprintjs.android.fingerprint.info_providers.x;
import com.swiggy.android.dw.schema.properties.a8;
import com.swiggy.app.core.deviceid.lib.info.a0;
import com.swiggy.app.core.deviceid.lib.info.b1;
import com.swiggy.app.core.deviceid.lib.info.c2;
import com.swiggy.app.core.deviceid.lib.info.d0;
import com.swiggy.app.core.deviceid.lib.info.e1;
import com.swiggy.app.core.deviceid.lib.info.f2;
import com.swiggy.app.core.deviceid.lib.info.g0;
import com.swiggy.app.core.deviceid.lib.info.i2;
import com.swiggy.app.core.deviceid.lib.info.j0;
import com.swiggy.app.core.deviceid.lib.info.k1;
import com.swiggy.app.core.deviceid.lib.info.l2;
import com.swiggy.app.core.deviceid.lib.info.m0;
import com.swiggy.app.core.deviceid.lib.info.n1;
import com.swiggy.app.core.deviceid.lib.info.p0;
import com.swiggy.app.core.deviceid.lib.info.q1;
import com.swiggy.app.core.deviceid.lib.info.t1;
import com.swiggy.app.core.deviceid.lib.info.v0;
import com.swiggy.app.core.deviceid.lib.info.w1;
import com.swiggy.app.core.deviceid.lib.info.y0;
import com.swiggy.app.core.deviceid.lib.info.z1;
import com.swiggy.app.core.deviceid.lib.infoproviders.m;
import com.swiggy.app.core.deviceid.lib.infoproviders.n;
import com.swiggy.app.core.deviceid.lib.infoproviders.o;
import com.swiggy.app.core.deviceid.lib.infoproviders.p;
import com.swiggy.app.core.deviceid.lib.infoproviders.q;
import com.swiggy.app.core.deviceid.lib.infoproviders.r;
import com.swiggy.app.core.deviceid.lib.infoproviders.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;
import kotlin.text.w;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.a f26367a;
    public final com.swiggy.app.core.deviceid.lib.infoproviders.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.c f26368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.d f26369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.e f26370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.f f26371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.g f26372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.i f26373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.j f26374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.k f26375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.swiggy.app.core.deviceid.lib.infoproviders.l f26376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f26377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f26378m;
    public final o n;
    public final p o;
    public final q p;
    public final r q;
    public final s r;
    public final com.swiggy.app.core.deviceid.lib.infoproviders.h s;
    public final Lazy t;

    public d(com.swiggy.app.core.deviceid.lib.infoproviders.a aVar, com.swiggy.app.core.deviceid.lib.infoproviders.b bVar, com.swiggy.app.core.deviceid.lib.infoproviders.c cVar, com.swiggy.app.core.deviceid.lib.infoproviders.d dVar, com.swiggy.app.core.deviceid.lib.infoproviders.e eVar, com.swiggy.app.core.deviceid.lib.infoproviders.f fVar, com.swiggy.app.core.deviceid.lib.infoproviders.g gVar, com.swiggy.app.core.deviceid.lib.infoproviders.i iVar, com.swiggy.app.core.deviceid.lib.infoproviders.j jVar, com.swiggy.app.core.deviceid.lib.infoproviders.k kVar, com.swiggy.app.core.deviceid.lib.infoproviders.l lVar, m mVar, n nVar, o oVar, p pVar, q qVar, r rVar, s sVar, com.swiggy.app.core.deviceid.lib.infoproviders.h hVar) {
        aVar.getClass();
        bVar.getClass();
        cVar.getClass();
        dVar.getClass();
        eVar.getClass();
        fVar.getClass();
        gVar.getClass();
        iVar.getClass();
        jVar.getClass();
        kVar.getClass();
        lVar.getClass();
        mVar.getClass();
        nVar.getClass();
        oVar.getClass();
        pVar.getClass();
        qVar.getClass();
        rVar.getClass();
        sVar.getClass();
        hVar.getClass();
        this.f26367a = aVar;
        this.b = bVar;
        this.f26368c = cVar;
        this.f26369d = dVar;
        this.f26370e = eVar;
        this.f26371f = fVar;
        this.f26372g = gVar;
        this.f26373h = iVar;
        this.f26374i = jVar;
        this.f26375j = kVar;
        this.f26376k = lVar;
        this.f26377l = mVar;
        this.f26378m = nVar;
        this.n = oVar;
        this.o = pVar;
        this.p = qVar;
        this.q = rVar;
        this.r = sVar;
        this.s = hVar;
        this.t = LazyKt.lazy(new a8(3));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0614  */
    /* JADX WARN: Code duplicated, block: B:109:0x064c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0659  */
    /* JADX WARN: Code duplicated, block: B:116:0x068e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0698  */
    /* JADX WARN: Code duplicated, block: B:123:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:124:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:127:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:128:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:131:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:132:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:135:0x06de  */
    /* JADX WARN: Code duplicated, block: B:136:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:140:0x06f0 A[PHI: r0 r1 r4 r6 r7 r8 r9 r10 r11
  0x06f0: PHI (r0v16 com.swiggy.app.core.deviceid.lib.info.g0) = (r0v14 com.swiggy.app.core.deviceid.lib.info.g0), (r0v17 com.swiggy.app.core.deviceid.lib.info.g0) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r1v38 java.lang.Object) = (r1v36 java.lang.Object), (r1v1 java.lang.Object) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r4v10 long) = (r4v8 long), (r4v11 long) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r6v18 com.swiggy.app.core.deviceid.lib.info.r) = (r6v15 com.swiggy.app.core.deviceid.lib.info.r), (r6v20 com.swiggy.app.core.deviceid.lib.info.r) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r7v23 com.swiggy.app.core.deviceid.lib.info.l) = (r7v20 com.swiggy.app.core.deviceid.lib.info.l), (r7v25 com.swiggy.app.core.deviceid.lib.info.l) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r8v22 com.swiggy.app.core.deviceid.lib.info.a0) = (r8v18 com.swiggy.app.core.deviceid.lib.info.a0), (r8v24 com.swiggy.app.core.deviceid.lib.info.a0) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r9v17 java.util.Map) = (r9v13 java.util.Map), (r9v20 java.util.Map) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r10v26 java.util.Map) = (r10v23 java.util.Map), (r10v29 java.util.Map) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]
  0x06f0: PHI (r11v30 com.swiggy.app.core.deviceid.lib.d) = (r11v28 com.swiggy.app.core.deviceid.lib.d), (r11v32 com.swiggy.app.core.deviceid.lib.d) binds: [B:138:0x06ec, B:30:0x0407] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x071e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0723  */
    /* JADX WARN: Code duplicated, block: B:146:0x072e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0733  */
    /* JADX WARN: Code duplicated, block: B:150:0x073e  */
    /* JADX WARN: Code duplicated, block: B:154:0x074c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0757  */
    /* JADX WARN: Code duplicated, block: B:161:0x078e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0793  */
    /* JADX WARN: Code duplicated, block: B:166:0x079b  */
    /* JADX WARN: Code duplicated, block: B:169:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:170:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:174:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:177:0x0818  */
    /* JADX WARN: Code duplicated, block: B:183:0x084c  */
    /* JADX WARN: Code duplicated, block: B:187:0x085b  */
    /* JADX WARN: Code duplicated, block: B:191:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:194:0x0922  */
    /* JADX WARN: Code duplicated, block: B:195:0x0929  */
    /* JADX WARN: Code duplicated, block: B:198:0x0935  */
    /* JADX WARN: Code duplicated, block: B:199:0x093c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0948  */
    /* JADX WARN: Code duplicated, block: B:203:0x094f  */
    /* JADX WARN: Code duplicated, block: B:206:0x095b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0962  */
    /* JADX WARN: Code duplicated, block: B:210:0x096e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0975  */
    /* JADX WARN: Code duplicated, block: B:215:0x0980  */
    /* JADX WARN: Code duplicated, block: B:218:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:220:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:223:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:226:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:229:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:230:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:234:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:237:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:238:0x0aa8  */
    /* JADX WARN: Code duplicated, block: B:241:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:242:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:245:0x0acb  */
    /* JADX WARN: Code duplicated, block: B:246:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:249:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:250:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:253:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:254:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:258:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:269:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:273:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:277:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:280:0x0d68  */
    /* JADX WARN: Code duplicated, block: B:286:0x0da0  */
    /* JADX WARN: Code duplicated, block: B:290:0x0db1  */
    /* JADX WARN: Code duplicated, block: B:293:0x0e1c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0e23  */
    /* JADX WARN: Code duplicated, block: B:297:0x0e2f  */
    /* JADX WARN: Code duplicated, block: B:298:0x0e36  */
    /* JADX WARN: Code duplicated, block: B:301:0x0e42  */
    /* JADX WARN: Code duplicated, block: B:302:0x0e49  */
    /* JADX WARN: Code duplicated, block: B:305:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:306:0x0e5c  */
    /* JADX WARN: Code duplicated, block: B:309:0x0e68  */
    /* JADX WARN: Code duplicated, block: B:310:0x0e6f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0e7b  */
    /* JADX WARN: Code duplicated, block: B:314:0x0e82  */
    /* JADX WARN: Code duplicated, block: B:317:0x0e8e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0e95  */
    /* JADX WARN: Code duplicated, block: B:321:0x0ea1  */
    /* JADX WARN: Code duplicated, block: B:324:0x0eae  */
    /* JADX WARN: Code duplicated, block: B:327:0x0eba  */
    /* JADX WARN: Code duplicated, block: B:330:0x0ec9  */
    /* JADX WARN: Code duplicated, block: B:333:0x0ed5  */
    /* JADX WARN: Code duplicated, block: B:334:0x0edc  */
    /* JADX WARN: Code duplicated, block: B:337:0x0ee8  */
    /* JADX WARN: Code duplicated, block: B:340:0x0ef5  */
    /* JADX WARN: Code duplicated, block: B:343:0x0f01  */
    /* JADX WARN: Code duplicated, block: B:346:0x0f0e  */
    /* JADX WARN: Code duplicated, block: B:350:0x0f1b  */
    /* JADX WARN: Code duplicated, block: B:354:0x0fd4  */
    /* JADX WARN: Code duplicated, block: B:358:0x104a  */
    /* JADX WARN: Code duplicated, block: B:367:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0512  */
    /* JADX WARN: Code duplicated, block: B:56:0x051d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0522  */
    /* JADX WARN: Code duplicated, block: B:60:0x052d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0534  */
    /* JADX WARN: Code duplicated, block: B:64:0x053f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0544  */
    /* JADX WARN: Code duplicated, block: B:69:0x054b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0574  */
    /* JADX WARN: Code duplicated, block: B:78:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x05b1 A[PHI: r0 r1 r4 r6 r7 r8 r9
  0x05b1: PHI (r0v8 com.swiggy.app.core.deviceid.lib.info.l) = (r0v6 com.swiggy.app.core.deviceid.lib.info.l), (r0v12 com.swiggy.app.core.deviceid.lib.info.l) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r1v28 java.lang.Object) = (r1v24 java.lang.Object), (r1v1 java.lang.Object) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r4v6 long) = (r4v4 long), (r4v7 long) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r6v12 com.swiggy.app.core.deviceid.lib.info.a0) = (r6v8 com.swiggy.app.core.deviceid.lib.info.a0), (r6v14 com.swiggy.app.core.deviceid.lib.info.a0) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r7v16 java.util.Map) = (r7v12 java.util.Map), (r7v19 java.util.Map) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r8v14 java.util.Map) = (r8v11 java.util.Map), (r8v17 java.util.Map) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r9v10 com.swiggy.app.core.deviceid.lib.d) = (r9v8 com.swiggy.app.core.deviceid.lib.d), (r9v12 com.swiggy.app.core.deviceid.lib.d) binds: [B:80:0x05ad, B:32:0x043d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:88:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:98:0x0608  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v27, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v60, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v61, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v63, types: [java.util.ArrayList] */
    public final Object a(long j2, Map map, Map map2, ContinuationImpl continuationImpl) {
        DeviceIdFactory$get$1 deviceIdFactory$get$1;
        long j3;
        ?? arrayList;
        Map map3;
        Object obj;
        Map map4;
        List<? extends com.fingerprintjs.android.fingerprint.info_providers.q> value;
        a0 a0Var;
        com.swiggy.app.core.deviceid.lib.info.l lVar;
        BatteryFullCapacitySignal batteryFullCapacitySignal;
        Integer intOrNull;
        BatteryHealthSignal batteryHealthSignal;
        String value2;
        com.swiggy.app.core.deviceid.lib.signals.battery.a aVar;
        Integer numValueOf;
        com.swiggy.app.core.deviceid.lib.signals.battery.b bVar;
        String str;
        Map map5;
        a0 a0Var2;
        Map map6;
        d dVar;
        String value3;
        com.swiggy.app.core.deviceid.lib.info.l lVar2;
        CameraListSignal cameraListSignal;
        ?? arrayList2;
        List<? extends com.fingerprintjs.android.fingerprint.info_providers.c> value4;
        com.swiggy.app.core.deviceid.lib.info.r rVar;
        AbiTypeSignal abiTypeSignal;
        String value5;
        CoresCountSignal coresCountSignal;
        Integer value6;
        ProcCpuInfoV2Signal procCpuInfoV2Signal;
        Map mapC;
        ProcCpuInfoV2Signal procCpuInfoV2Signal2;
        ?? arrayList3;
        g0 g0Var;
        Map map7;
        d dVar2;
        a0 a0Var3;
        Map map8;
        com.swiggy.app.core.deviceid.lib.info.l lVar3;
        com.swiggy.app.core.deviceid.lib.info.r rVar2;
        com.fingerprintjs.android.fingerprint.info_providers.g value7;
        List list;
        com.fingerprintjs.android.fingerprint.info_providers.g value8;
        List list2;
        g0 g0Var2;
        AvailableLocalesSignal availableLocalesSignal;
        List<? extends String> value9;
        DefaultLanguageSignal defaultLanguageSignal;
        String value10;
        RegionCountrySignal regionCountrySignal;
        String value11;
        RingtoneSourceSignal ringtoneSourceSignal;
        String value12;
        TimezoneSignal timezoneSignal;
        String value13;
        j0 j0Var;
        m0 m0Var;
        EncryptionStatusSignal encryptionStatusSignal;
        String value14;
        IsPinSecurityEnabledSignal isPinSecurityEnabledSignal;
        Boolean value15;
        SecurityProvidersSignal securityProvidersSignal;
        Map mapC2;
        Map map9;
        a0 a0Var4;
        com.swiggy.app.core.deviceid.lib.info.r rVar3;
        j0 j0Var2;
        d dVar3;
        Map map10;
        com.swiggy.app.core.deviceid.lib.info.l lVar4;
        g0 g0Var3;
        List<? extends Pair<? extends String, ? extends String>> value16;
        m0 m0Var2;
        p0 p0Var;
        FingerprintSensorStatusSignal fingerprintSensorStatusSignal;
        String value17;
        p0 p0Var2;
        y0 y0Var;
        GlesVersionSignal glesVersionSignal;
        String value18;
        Map map11;
        a0 a0Var5;
        com.swiggy.app.core.deviceid.lib.info.r rVar4;
        j0 j0Var3;
        p0 p0Var3;
        d dVar4;
        Map map12;
        com.swiggy.app.core.deviceid.lib.info.l lVar5;
        g0 g0Var4;
        m0 m0Var3;
        y0 y0Var2;
        Map map13;
        InputDevicesV2Signal inputDevicesV2Signal;
        ?? arrayList4;
        Map map14;
        y0 y0Var3;
        long j4;
        List<? extends com.fingerprintjs.android.fingerprint.info_providers.o> value19;
        e1 e1Var;
        Map map15;
        Map map16;
        k1 k1Var;
        y0 y0Var4;
        Map map17;
        Object obj2;
        d dVar5;
        Map map18;
        com.swiggy.app.core.deviceid.lib.info.r rVar5;
        com.swiggy.app.core.deviceid.lib.info.l lVar6;
        m0 m0Var4;
        j0 j0Var4;
        y0 y0Var5;
        e1 e1Var2;
        a0 a0Var6;
        g0 g0Var5;
        p0 p0Var4;
        long j5;
        k1 k1Var2;
        Map map19;
        d dVar6;
        n1 n1Var;
        TotalExternalStorageSpaceSignal totalExternalStorageSpaceSignal;
        Long value20;
        FreeExternalStorageSpaceSignal freeExternalStorageSpaceSignal;
        Long value21;
        TotalInternalStorageSpaceSignal totalInternalStorageSpaceSignal;
        Long value22;
        FreeInternalStorageSpaceSignal freeInternalStorageSpaceSignal;
        Long value23;
        TotalRamSignal totalRamSignal;
        Long value24;
        Map map20;
        Object obj3;
        com.swiggy.app.core.deviceid.lib.info.r rVar6;
        d dVar7;
        j0 j0Var5;
        p0 p0Var5;
        a0 a0Var7;
        com.swiggy.app.core.deviceid.lib.info.l lVar7;
        g0 g0Var6;
        m0 m0Var5;
        y0 y0Var6;
        long j6;
        e1 e1Var3;
        n1 n1Var2;
        d dVar8;
        com.swiggy.app.core.deviceid.lib.signals.network.b bVar2;
        List list3;
        q1 q1Var;
        com.swiggy.app.core.deviceid.lib.info.l lVar8;
        List list4;
        List list5;
        com.swiggy.app.core.deviceid.lib.signals.network.e eVar;
        Boolean boolValueOf;
        a0 a0Var8;
        com.swiggy.app.core.deviceid.lib.info.r rVar7;
        CoroutineSingletons coroutineSingletons;
        g0 g0Var7;
        j0 j0Var6;
        m0 m0Var6;
        p0 p0Var6;
        y0 y0Var7;
        e1 e1Var4;
        n1 n1Var3;
        k1 k1Var3;
        com.swiggy.app.core.deviceid.lib.info.l lVar9;
        Map map21;
        Object obj4;
        d dVar9;
        q1 q1Var2;
        long j7;
        d dVar10;
        t1 t1Var;
        ManufacturerNameSignal manufacturerNameSignal;
        String value25;
        ModelNameSignal modelNameSignal;
        String value26;
        AndroidVersionSignal androidVersionSignal;
        String value27;
        SdkVersionSignal sdkVersionSignal;
        String value28;
        KernelVersionSignal kernelVersionSignal;
        String value29;
        CoroutineSingletons coroutineSingletons2;
        CoroutineSingletons coroutineSingletons3;
        com.swiggy.app.core.deviceid.lib.info.l lVar10;
        com.swiggy.app.core.deviceid.lib.info.r rVar8;
        q1 q1Var3;
        Object obj5;
        j0 j0Var7;
        m0 m0Var7;
        p0 p0Var7;
        y0 y0Var8;
        e1 e1Var5;
        n1 n1Var4;
        k1 k1Var4;
        t1 t1Var2;
        d dVar11;
        com.swiggy.app.core.deviceid.lib.info.l lVar11;
        j0 j0Var8;
        ApplicationsDetailedListSignal applicationsDetailedListSignal;
        q1 q1Var4;
        com.swiggy.app.core.deviceid.lib.info.r rVar9;
        List list6;
        w1 w1Var;
        CoroutineSingletons coroutineSingletons4;
        CoroutineSingletons coroutineSingletons5;
        j0 j0Var9;
        y0 y0Var9;
        p0 p0Var8;
        m0 m0Var8;
        com.swiggy.app.core.deviceid.lib.info.l lVar12;
        n1 n1Var5;
        k1 k1Var5;
        e1 e1Var6;
        g0 g0Var8;
        q1 q1Var5;
        Object obj6;
        t1 t1Var3;
        d dVar12;
        com.swiggy.app.core.deviceid.lib.info.r rVar10;
        List<? extends u> value30;
        w1 w1Var2;
        d dVar13;
        j0 j0Var10;
        z1 z1Var;
        CoroutineSingletons coroutineSingletons6;
        w1 w1Var3;
        Object obj7;
        d dVar14;
        y0 y0Var10;
        e1 e1Var7;
        k1 k1Var6;
        n1 n1Var6;
        q1 q1Var6;
        t1 t1Var4;
        g0 g0Var9;
        p0 p0Var9;
        CoroutineSingletons coroutineSingletons7;
        m0 m0Var9;
        j0 j0Var11;
        z1 z1Var2;
        d dVar15;
        w1 w1Var4;
        m0 m0Var10;
        SensorsSignal sensorsSignal;
        ?? arrayList5;
        f2 f2Var;
        CoroutineSingletons coroutineSingletons8;
        CoroutineSingletons coroutineSingletons9;
        q1 q1Var7;
        n1 n1Var7;
        k1 k1Var7;
        e1 e1Var8;
        p0 p0Var10;
        t1 t1Var5;
        m0 m0Var11;
        y0 y0Var11;
        z1 z1Var3;
        Object obj8;
        d dVar16;
        w1 w1Var5;
        List<? extends x> value31;
        f2 f2Var2;
        d dVar17;
        w1 w1Var6;
        e1 e1Var9;
        i2 i2Var;
        AccessibilityEnabledSignal accessibilityEnabledSignal;
        String value32;
        AdbEnabledSignal adbEnabledSignal;
        String value33;
        AlarmAlertPathSignal alarmAlertPathSignal;
        String value34;
        DateFormatSignal dateFormatSignal;
        String value35;
        DefaultInputMethodSignal defaultInputMethodSignal;
        String value36;
        DevelopmentSettingsEnabledSignal developmentSettingsEnabledSignal;
        String value37;
        EndButtonBehaviourSignal endButtonBehaviourSignal;
        String value38;
        FontScaleSignal fontScaleSignal;
        Float fG;
        ScreenOffTimeoutSignal screenOffTimeoutSignal;
        Long lS0;
        TouchExplorationEnabledSignal touchExplorationEnabledSignal;
        String value39;
        TransitionAnimationScaleSignal transitionAnimationScaleSignal;
        Float fG2;
        WindowAnimationScaleSignal windowAnimationScaleSignal;
        Float fG3;
        CoroutineSingletons coroutineSingletons10;
        long j8;
        z1 z1Var4;
        f2 f2Var3;
        CoroutineSingletons coroutineSingletons11;
        Object obj9;
        k1 k1Var8;
        m0 m0Var12;
        p0 p0Var11;
        d dVar18;
        n1 n1Var8;
        y0 y0Var12;
        e1 e1Var10;
        w1 w1Var7;
        q1 q1Var8;
        t1 t1Var6;
        String value40;
        String value41;
        String value42;
        String value43;
        long j9;
        i2 i2Var2;
        d dVar19;
        k1 k1Var9;
        w1 w1Var8;
        CoroutineSingletons coroutineSingletons12;
        Map map22;
        Map map23;
        p0 p0Var12;
        n1 n1Var9;
        k1 k1Var10;
        f2 f2Var4;
        i2 i2Var3;
        CoroutineSingletons coroutineSingletons13;
        q1 q1Var9;
        d dVar20;
        z1 z1Var5;
        long j10;
        l2 l2Var;
        d dVar21;
        w1 w1Var9;
        q1 q1Var10;
        t1 t1Var7;
        long j11;
        CoroutineSingletons coroutineSingletons14;
        Map map24;
        l2 l2Var2;
        com.swiggy.app.core.deviceid.lib.info.l lVar13;
        com.swiggy.app.core.deviceid.lib.info.r rVar11;
        n1 n1Var10;
        k1 k1Var11;
        j0 j0Var12;
        g0 g0Var10;
        e1 e1Var11;
        y0 y0Var13;
        m0 m0Var13;
        p0 p0Var13;
        a0 a0Var9;
        i2 i2Var4;
        Map map25;
        f2 f2Var5;
        z1 z1Var6;
        q1 q1Var11;
        d dVar22;
        t1 t1Var8;
        w1 w1Var10;
        d dVar23 = this;
        if (continuationImpl instanceof DeviceIdFactory$get$1) {
            deviceIdFactory$get$1 = (DeviceIdFactory$get$1) continuationImpl;
            int i2 = deviceIdFactory$get$1.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceIdFactory$get$1.y = i2 - Integer.MIN_VALUE;
            } else {
                deviceIdFactory$get$1 = new DeviceIdFactory$get$1(dVar23, continuationImpl);
            }
        } else {
            deviceIdFactory$get$1 = new DeviceIdFactory$get$1(dVar23, continuationImpl);
        }
        Object rVar12 = deviceIdFactory$get$1.w;
        CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (deviceIdFactory$get$1.y) {
            case 0:
                kotlin.l.b(rVar12);
                deviceIdFactory$get$1.f26337a = dVar23;
                deviceIdFactory$get$1.b = map;
                deviceIdFactory$get$1.f26338c = map2;
                j3 = j2;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 1;
                CodecListSignal codecListSignal = (CodecListSignal) dVar23.f26368c.f26525a.getF87262a();
                if (codecListSignal == null || (value = codecListSignal.getValue()) == null) {
                    arrayList = EmptyList.f87280a;
                } else {
                    List<? extends com.fingerprintjs.android.fingerprint.info_providers.q> list7 = value;
                    arrayList = new ArrayList(b0.q(list7, 10));
                    for (com.fingerprintjs.android.fingerprint.info_providers.q qVar : list7) {
                        arrayList.add(new com.swiggy.app.core.deviceid.lib.info.x(qVar.f16451a, qVar.b));
                    }
                }
                a0 a0Var10 = new a0(arrayList);
                if (a0Var10 != coroutineSingletons15) {
                    map3 = map;
                    obj = a0Var10;
                    map4 = map2;
                    a0Var = (a0) obj;
                    com.swiggy.app.core.deviceid.lib.infoproviders.a aVar2 = dVar23.f26367a;
                    deviceIdFactory$get$1.f26337a = dVar23;
                    deviceIdFactory$get$1.b = map3;
                    deviceIdFactory$get$1.f26338c = map4;
                    deviceIdFactory$get$1.f26339d = a0Var;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 2;
                    batteryFullCapacitySignal = (BatteryFullCapacitySignal) aVar2.f26523d.getF87262a();
                    if (batteryFullCapacitySignal != null || (value3 = batteryFullCapacitySignal.getValue()) == null) {
                        intOrNull = null;
                    } else {
                        intOrNull = StringsKt.toIntOrNull(value3);
                    }
                    batteryHealthSignal = (BatteryHealthSignal) aVar2.f26522c.getF87262a();
                    if (batteryHealthSignal != null) {
                        value2 = batteryHealthSignal.getValue();
                    } else {
                        value2 = null;
                    }
                    aVar = (com.swiggy.app.core.deviceid.lib.signals.battery.a) aVar2.b.getF87262a();
                    if (aVar != null) {
                        numValueOf = Integer.valueOf(aVar.f26619a);
                    } else {
                        numValueOf = null;
                    }
                    bVar = (com.swiggy.app.core.deviceid.lib.signals.battery.b) aVar2.f26521a.getF87262a();
                    if (bVar != null) {
                        str = bVar.f26620a.f26429a;
                    } else {
                        str = null;
                    }
                    lVar = new com.swiggy.app.core.deviceid.lib.info.l(intOrNull, value2, numValueOf, str);
                    if (lVar != coroutineSingletons15) {
                        map5 = map3;
                        a0Var2 = a0Var;
                        map6 = map4;
                        rVar12 = lVar;
                        dVar = dVar23;
                        lVar2 = (com.swiggy.app.core.deviceid.lib.info.l) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.b bVar3 = dVar.b;
                        deviceIdFactory$get$1.f26337a = dVar;
                        deviceIdFactory$get$1.b = map5;
                        deviceIdFactory$get$1.f26338c = map6;
                        deviceIdFactory$get$1.f26339d = a0Var2;
                        deviceIdFactory$get$1.f26340e = lVar2;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 3;
                        cameraListSignal = (CameraListSignal) bVar3.f26524a.getF87262a();
                        if (cameraListSignal != null || (value4 = cameraListSignal.getValue()) == null) {
                            arrayList2 = EmptyList.f87280a;
                        } else {
                            List<? extends com.fingerprintjs.android.fingerprint.info_providers.c> list8 = value4;
                            arrayList2 = new ArrayList(b0.q(list8, 10));
                            for (com.fingerprintjs.android.fingerprint.info_providers.c cVar : list8) {
                                arrayList2.add(new com.swiggy.app.core.deviceid.lib.info.o(cVar.b, cVar.f16444c, cVar.f16443a));
                            }
                        }
                        rVar12 = new com.swiggy.app.core.deviceid.lib.info.r(arrayList2);
                        if (rVar12 != coroutineSingletons15) {
                            rVar = (com.swiggy.app.core.deviceid.lib.info.r) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.d dVar24 = dVar.f26369d;
                            deviceIdFactory$get$1.f26337a = dVar;
                            deviceIdFactory$get$1.b = map5;
                            deviceIdFactory$get$1.f26338c = map6;
                            deviceIdFactory$get$1.f26339d = a0Var2;
                            deviceIdFactory$get$1.f26340e = lVar2;
                            deviceIdFactory$get$1.f26341f = rVar;
                            deviceIdFactory$get$1.v = j3;
                            deviceIdFactory$get$1.y = 4;
                            Lazy lazy = dVar24.f26527c;
                            abiTypeSignal = (AbiTypeSignal) dVar24.f26526a.getF87262a();
                            if (abiTypeSignal != null) {
                                value5 = abiTypeSignal.getValue();
                            } else {
                                value5 = null;
                            }
                            coresCountSignal = (CoresCountSignal) dVar24.b.getF87262a();
                            if (coresCountSignal != null) {
                                value6 = coresCountSignal.getValue();
                            } else {
                                value6 = null;
                            }
                            procCpuInfoV2Signal = (ProcCpuInfoV2Signal) lazy.getF87262a();
                            if (procCpuInfoV2Signal != null || (value8 = procCpuInfoV2Signal.getValue()) == null || (list2 = value8.f16446a) == null || (mapC = kotlin.collections.p0.n(list2)) == null) {
                                mapC = kotlin.collections.p0.c();
                            }
                            procCpuInfoV2Signal2 = (ProcCpuInfoV2Signal) lazy.getF87262a();
                            if (procCpuInfoV2Signal2 != null || (value7 = procCpuInfoV2Signal2.getValue()) == null || (list = value7.b) == null) {
                                arrayList3 = EmptyList.f87280a;
                            } else {
                                List list9 = list;
                                arrayList3 = new ArrayList(b0.q(list9, 10));
                                Iterator it = list9.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(new d0(kotlin.collections.p0.n((List) it.next())));
                                }
                            }
                            g0Var = new g0(value5, value6, mapC, arrayList3);
                            if (g0Var != coroutineSingletons15) {
                                map7 = map5;
                                dVar2 = dVar;
                                a0Var3 = a0Var2;
                                map8 = map6;
                                lVar3 = lVar2;
                                rVar2 = rVar;
                                rVar12 = g0Var;
                                g0Var2 = (g0) rVar12;
                                com.swiggy.app.core.deviceid.lib.infoproviders.e eVar2 = dVar2.f26370e;
                                deviceIdFactory$get$1.f26337a = dVar2;
                                deviceIdFactory$get$1.b = map7;
                                deviceIdFactory$get$1.f26338c = map8;
                                deviceIdFactory$get$1.f26339d = a0Var3;
                                deviceIdFactory$get$1.f26340e = lVar3;
                                deviceIdFactory$get$1.f26341f = rVar2;
                                deviceIdFactory$get$1.f26342g = g0Var2;
                                deviceIdFactory$get$1.v = j3;
                                deviceIdFactory$get$1.y = 5;
                                eVar2.getClass();
                                availableLocalesSignal = (AvailableLocalesSignal) eVar2.f26528a.getF87262a();
                                if (availableLocalesSignal != null || (value9 = availableLocalesSignal.getValue()) == null) {
                                    value9 = EmptyList.f87280a;
                                }
                                List<? extends String> list10 = value9;
                                defaultLanguageSignal = (DefaultLanguageSignal) eVar2.f26529c.getF87262a();
                                if (defaultLanguageSignal != null) {
                                    value10 = defaultLanguageSignal.getValue();
                                } else {
                                    value10 = null;
                                }
                                regionCountrySignal = (RegionCountrySignal) eVar2.b.getF87262a();
                                if (regionCountrySignal != null) {
                                    value11 = regionCountrySignal.getValue();
                                } else {
                                    value11 = null;
                                }
                                ringtoneSourceSignal = (RingtoneSourceSignal) eVar2.f26530d.getF87262a();
                                if (ringtoneSourceSignal != null) {
                                    value12 = ringtoneSourceSignal.getValue();
                                } else {
                                    value12 = null;
                                }
                                timezoneSignal = (TimezoneSignal) eVar2.f26531e.getF87262a();
                                if (timezoneSignal != null) {
                                    value13 = timezoneSignal.getValue();
                                } else {
                                    value13 = null;
                                }
                                rVar12 = new j0(list10, value10, value11, value12, value13);
                                if (rVar12 != coroutineSingletons15) {
                                    j0Var = (j0) rVar12;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.f fVar = dVar2.f26371f;
                                    deviceIdFactory$get$1.f26337a = dVar2;
                                    deviceIdFactory$get$1.b = map7;
                                    deviceIdFactory$get$1.f26338c = map8;
                                    deviceIdFactory$get$1.f26339d = a0Var3;
                                    deviceIdFactory$get$1.f26340e = lVar3;
                                    deviceIdFactory$get$1.f26341f = rVar2;
                                    deviceIdFactory$get$1.f26342g = g0Var2;
                                    deviceIdFactory$get$1.f26343h = j0Var;
                                    deviceIdFactory$get$1.v = j3;
                                    deviceIdFactory$get$1.y = 6;
                                    fVar.getClass();
                                    encryptionStatusSignal = (EncryptionStatusSignal) fVar.f26532a.getF87262a();
                                    if (encryptionStatusSignal != null) {
                                        value14 = encryptionStatusSignal.getValue();
                                    } else {
                                        value14 = null;
                                    }
                                    isPinSecurityEnabledSignal = (IsPinSecurityEnabledSignal) fVar.b.getF87262a();
                                    if (isPinSecurityEnabledSignal != null) {
                                        value15 = isPinSecurityEnabledSignal.getValue();
                                    } else {
                                        value15 = null;
                                    }
                                    securityProvidersSignal = (SecurityProvidersSignal) fVar.f26533c.getF87262a();
                                    if (securityProvidersSignal != null || (value16 = securityProvidersSignal.getValue()) == null || (mapC2 = kotlin.collections.p0.n(value16)) == null) {
                                        mapC2 = kotlin.collections.p0.c();
                                    }
                                    m0Var = new m0(value14, value15, mapC2);
                                    if (m0Var != coroutineSingletons15) {
                                        map9 = map7;
                                        a0Var4 = a0Var3;
                                        rVar3 = rVar2;
                                        j0Var2 = j0Var;
                                        rVar12 = m0Var;
                                        dVar3 = dVar2;
                                        map10 = map8;
                                        lVar4 = lVar3;
                                        g0Var3 = g0Var2;
                                        m0Var2 = (m0) rVar12;
                                        com.swiggy.app.core.deviceid.lib.infoproviders.g gVar = dVar3.f26372g;
                                        deviceIdFactory$get$1.f26337a = dVar3;
                                        deviceIdFactory$get$1.b = map9;
                                        deviceIdFactory$get$1.f26338c = map10;
                                        deviceIdFactory$get$1.f26339d = a0Var4;
                                        deviceIdFactory$get$1.f26340e = lVar4;
                                        deviceIdFactory$get$1.f26341f = rVar3;
                                        deviceIdFactory$get$1.f26342g = g0Var3;
                                        deviceIdFactory$get$1.f26343h = j0Var2;
                                        deviceIdFactory$get$1.f26344i = m0Var2;
                                        deviceIdFactory$get$1.v = j3;
                                        deviceIdFactory$get$1.y = 7;
                                        fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar.f26534a.getF87262a();
                                        if (fingerprintSensorStatusSignal != null) {
                                            value17 = fingerprintSensorStatusSignal.getValue();
                                        } else {
                                            value17 = null;
                                        }
                                        p0Var = new p0(value17);
                                        if (p0Var != coroutineSingletons15) {
                                            rVar12 = p0Var;
                                            p0Var2 = (p0) rVar12;
                                            com.swiggy.app.core.deviceid.lib.infoproviders.i iVar = dVar3.f26373h;
                                            deviceIdFactory$get$1.f26337a = dVar3;
                                            deviceIdFactory$get$1.b = map9;
                                            deviceIdFactory$get$1.f26338c = map10;
                                            deviceIdFactory$get$1.f26339d = a0Var4;
                                            deviceIdFactory$get$1.f26340e = lVar4;
                                            deviceIdFactory$get$1.f26341f = rVar3;
                                            deviceIdFactory$get$1.f26342g = g0Var3;
                                            deviceIdFactory$get$1.f26343h = j0Var2;
                                            deviceIdFactory$get$1.f26344i = m0Var2;
                                            deviceIdFactory$get$1.f26345j = p0Var2;
                                            deviceIdFactory$get$1.v = j3;
                                            deviceIdFactory$get$1.y = 8;
                                            glesVersionSignal = (GlesVersionSignal) iVar.f26536a.getF87262a();
                                            if (glesVersionSignal != null) {
                                                value18 = glesVersionSignal.getValue();
                                            } else {
                                                value18 = null;
                                            }
                                            y0Var = new y0(value18);
                                            if (y0Var != coroutineSingletons15) {
                                                map11 = map9;
                                                a0Var5 = a0Var4;
                                                rVar4 = rVar3;
                                                j0Var3 = j0Var2;
                                                p0Var3 = p0Var2;
                                                rVar12 = y0Var;
                                                dVar4 = dVar3;
                                                map12 = map10;
                                                lVar5 = lVar4;
                                                g0Var4 = g0Var3;
                                                m0Var3 = m0Var2;
                                                y0Var2 = (y0) rVar12;
                                                com.swiggy.app.core.deviceid.lib.infoproviders.j jVar = dVar4.f26374i;
                                                deviceIdFactory$get$1.f26337a = dVar4;
                                                map13 = map12;
                                                deviceIdFactory$get$1.b = map11;
                                                deviceIdFactory$get$1.f26338c = map13;
                                                deviceIdFactory$get$1.f26339d = a0Var5;
                                                deviceIdFactory$get$1.f26340e = lVar5;
                                                deviceIdFactory$get$1.f26341f = rVar4;
                                                deviceIdFactory$get$1.f26342g = g0Var4;
                                                deviceIdFactory$get$1.f26343h = j0Var3;
                                                deviceIdFactory$get$1.f26344i = m0Var3;
                                                deviceIdFactory$get$1.f26345j = p0Var3;
                                                deviceIdFactory$get$1.f26346k = y0Var2;
                                                deviceIdFactory$get$1.v = j3;
                                                deviceIdFactory$get$1.y = 9;
                                                inputDevicesV2Signal = (InputDevicesV2Signal) jVar.f26537a.getF87262a();
                                                if (inputDevicesV2Signal != null || (value19 = inputDevicesV2Signal.getValue()) == null) {
                                                    arrayList4 = EmptyList.f87280a;
                                                } else {
                                                    List<? extends com.fingerprintjs.android.fingerprint.info_providers.o> list11 = value19;
                                                    arrayList4 = new ArrayList(b0.q(list11, 10));
                                                    for (com.fingerprintjs.android.fingerprint.info_providers.o oVar : list11) {
                                                        arrayList4.add(new b1(oVar.f16450a, oVar.b));
                                                    }
                                                }
                                                rVar12 = new e1(arrayList4);
                                                if (rVar12 != coroutineSingletons15) {
                                                    map14 = map13;
                                                    y0Var3 = y0Var2;
                                                    j4 = j3;
                                                    e1Var = (e1) rVar12;
                                                    map15 = map14;
                                                    com.swiggy.app.core.deviceid.lib.infoproviders.k kVar = dVar4.f26375j;
                                                    deviceIdFactory$get$1.f26337a = dVar4;
                                                    map16 = map11;
                                                    deviceIdFactory$get$1.b = map16;
                                                    deviceIdFactory$get$1.f26338c = map15;
                                                    deviceIdFactory$get$1.f26339d = a0Var5;
                                                    deviceIdFactory$get$1.f26340e = lVar5;
                                                    deviceIdFactory$get$1.f26341f = rVar4;
                                                    deviceIdFactory$get$1.f26342g = g0Var4;
                                                    deviceIdFactory$get$1.f26343h = j0Var3;
                                                    deviceIdFactory$get$1.f26344i = m0Var3;
                                                    deviceIdFactory$get$1.f26345j = p0Var3;
                                                    deviceIdFactory$get$1.f26346k = y0Var3;
                                                    deviceIdFactory$get$1.f26347l = e1Var;
                                                    deviceIdFactory$get$1.v = j4;
                                                    deviceIdFactory$get$1.y = 10;
                                                    y0Var4 = y0Var3;
                                                    k1Var = new k1(kVar.f26538a, kVar.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar.f26541e.getF87262a()).f26623a));
                                                    if (k1Var != coroutineSingletons15) {
                                                        map17 = map15;
                                                        obj2 = k1Var;
                                                        dVar5 = dVar4;
                                                        map18 = map16;
                                                        rVar5 = rVar4;
                                                        lVar6 = lVar5;
                                                        m0Var4 = m0Var3;
                                                        j0Var4 = j0Var3;
                                                        y0Var5 = y0Var4;
                                                        long j12 = j4;
                                                        e1Var2 = e1Var;
                                                        a0Var6 = a0Var5;
                                                        g0Var5 = g0Var4;
                                                        p0Var4 = p0Var3;
                                                        j5 = j12;
                                                        k1Var2 = (k1) obj2;
                                                        map19 = map18;
                                                        com.swiggy.app.core.deviceid.lib.infoproviders.l lVar14 = dVar5.f26376k;
                                                        deviceIdFactory$get$1.f26337a = dVar5;
                                                        dVar6 = dVar5;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map17;
                                                        deviceIdFactory$get$1.f26339d = a0Var6;
                                                        deviceIdFactory$get$1.f26340e = lVar6;
                                                        deviceIdFactory$get$1.f26341f = rVar5;
                                                        deviceIdFactory$get$1.f26342g = g0Var5;
                                                        deviceIdFactory$get$1.f26343h = j0Var4;
                                                        deviceIdFactory$get$1.f26344i = m0Var4;
                                                        deviceIdFactory$get$1.f26345j = p0Var4;
                                                        deviceIdFactory$get$1.f26346k = y0Var5;
                                                        deviceIdFactory$get$1.f26347l = e1Var2;
                                                        deviceIdFactory$get$1.f26348m = k1Var2;
                                                        deviceIdFactory$get$1.v = j5;
                                                        deviceIdFactory$get$1.y = 11;
                                                        totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar14.f26544d.getF87262a();
                                                        if (totalExternalStorageSpaceSignal != null) {
                                                            value20 = totalExternalStorageSpaceSignal.getValue();
                                                        } else {
                                                            value20 = null;
                                                        }
                                                        freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar14.f26545e.getF87262a();
                                                        if (freeExternalStorageSpaceSignal != null) {
                                                            value21 = freeExternalStorageSpaceSignal.getValue();
                                                        } else {
                                                            value21 = null;
                                                        }
                                                        totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar14.b.getF87262a();
                                                        if (totalInternalStorageSpaceSignal != null) {
                                                            value22 = totalInternalStorageSpaceSignal.getValue();
                                                        } else {
                                                            value22 = null;
                                                        }
                                                        freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar14.f26543c.getF87262a();
                                                        if (freeInternalStorageSpaceSignal != null) {
                                                            value23 = freeInternalStorageSpaceSignal.getValue();
                                                        } else {
                                                            value23 = null;
                                                        }
                                                        totalRamSignal = (TotalRamSignal) lVar14.f26542a.getF87262a();
                                                        if (totalRamSignal != null) {
                                                            value24 = totalRamSignal.getValue();
                                                        } else {
                                                            value24 = null;
                                                        }
                                                        n1Var = new n1(value20, value21, value22, value23, value24);
                                                        if (n1Var != coroutineSingletons15) {
                                                            map20 = map17;
                                                            obj3 = n1Var;
                                                            rVar6 = rVar5;
                                                            dVar7 = dVar6;
                                                            j0Var5 = j0Var4;
                                                            p0Var5 = p0Var4;
                                                            e1 e1Var12 = e1Var2;
                                                            a0Var7 = a0Var6;
                                                            lVar7 = lVar6;
                                                            g0Var6 = g0Var5;
                                                            m0Var5 = m0Var4;
                                                            y0Var6 = y0Var5;
                                                            j6 = j5;
                                                            e1Var3 = e1Var12;
                                                            n1Var2 = (n1) obj3;
                                                            m mVar = dVar7.f26377l;
                                                            deviceIdFactory$get$1.f26337a = dVar7;
                                                            dVar8 = dVar7;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map20;
                                                            deviceIdFactory$get$1.f26339d = a0Var7;
                                                            deviceIdFactory$get$1.f26340e = lVar7;
                                                            deviceIdFactory$get$1.f26341f = rVar6;
                                                            deviceIdFactory$get$1.f26342g = g0Var6;
                                                            deviceIdFactory$get$1.f26343h = j0Var5;
                                                            deviceIdFactory$get$1.f26344i = m0Var5;
                                                            deviceIdFactory$get$1.f26345j = p0Var5;
                                                            deviceIdFactory$get$1.f26346k = y0Var6;
                                                            deviceIdFactory$get$1.f26347l = e1Var3;
                                                            deviceIdFactory$get$1.f26348m = k1Var2;
                                                            deviceIdFactory$get$1.n = n1Var2;
                                                            deviceIdFactory$get$1.v = j6;
                                                            deviceIdFactory$get$1.y = 12;
                                                            bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar.f26546a.getF87262a();
                                                            if (bVar2 != null || (list3 = bVar2.f26625a) == null) {
                                                                list3 = EmptyList.f87280a;
                                                            }
                                                            lVar8 = lVar7;
                                                            list4 = (List) CollectionsKt.W(0, list3);
                                                            if (list4 == null) {
                                                                list4 = EmptyList.f87280a;
                                                            }
                                                            List list12 = list4;
                                                            list5 = (List) CollectionsKt.W(1, list3);
                                                            if (list5 == null) {
                                                                list5 = EmptyList.f87280a;
                                                            }
                                                            List list13 = list5;
                                                            eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar.b.getF87262a();
                                                            if (eVar != null) {
                                                                boolValueOf = Boolean.valueOf(eVar.f26628a);
                                                            } else {
                                                                boolValueOf = null;
                                                            }
                                                            q1Var = new q1(list12, list13, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar.f26550f.getF87262a()).f26624a);
                                                            if (q1Var == coroutineSingletons15) {
                                                                return coroutineSingletons15;
                                                            }
                                                            com.swiggy.app.core.deviceid.lib.info.r rVar13 = rVar6;
                                                            a0Var8 = a0Var7;
                                                            rVar7 = rVar13;
                                                            coroutineSingletons = coroutineSingletons15;
                                                            g0Var7 = g0Var6;
                                                            j0Var6 = j0Var5;
                                                            m0Var6 = m0Var5;
                                                            p0Var6 = p0Var5;
                                                            y0Var7 = y0Var6;
                                                            e1Var4 = e1Var3;
                                                            n1Var3 = n1Var2;
                                                            k1Var3 = k1Var2;
                                                            lVar9 = lVar8;
                                                            map21 = map20;
                                                            obj4 = q1Var;
                                                            dVar9 = dVar8;
                                                            q1Var2 = (q1) obj4;
                                                            j7 = j6;
                                                            n nVar = dVar9.f26378m;
                                                            deviceIdFactory$get$1.f26337a = dVar9;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map21;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar9;
                                                            deviceIdFactory$get$1.f26341f = rVar7;
                                                            deviceIdFactory$get$1.f26342g = g0Var7;
                                                            deviceIdFactory$get$1.f26343h = j0Var6;
                                                            deviceIdFactory$get$1.f26344i = m0Var6;
                                                            deviceIdFactory$get$1.f26345j = p0Var6;
                                                            deviceIdFactory$get$1.f26346k = y0Var7;
                                                            deviceIdFactory$get$1.f26347l = e1Var4;
                                                            deviceIdFactory$get$1.f26348m = k1Var3;
                                                            deviceIdFactory$get$1.n = n1Var3;
                                                            deviceIdFactory$get$1.o = q1Var2;
                                                            dVar10 = dVar9;
                                                            deviceIdFactory$get$1.v = j7;
                                                            deviceIdFactory$get$1.y = 13;
                                                            manufacturerNameSignal = (ManufacturerNameSignal) nVar.f26552c.getF87262a();
                                                            if (manufacturerNameSignal != null) {
                                                                value25 = manufacturerNameSignal.getValue();
                                                            } else {
                                                                value25 = null;
                                                            }
                                                            modelNameSignal = (ModelNameSignal) nVar.b.getF87262a();
                                                            if (modelNameSignal != null) {
                                                                value26 = modelNameSignal.getValue();
                                                            } else {
                                                                value26 = null;
                                                            }
                                                            String str2 = Build.PRODUCT;
                                                            String str3 = Build.BRAND;
                                                            androidVersionSignal = (AndroidVersionSignal) nVar.f26551a.getF87262a();
                                                            if (androidVersionSignal != null) {
                                                                value27 = androidVersionSignal.getValue();
                                                            } else {
                                                                value27 = null;
                                                            }
                                                            sdkVersionSignal = (SdkVersionSignal) nVar.f26554e.getF87262a();
                                                            if (sdkVersionSignal != null) {
                                                                value28 = sdkVersionSignal.getValue();
                                                            } else {
                                                                value28 = null;
                                                            }
                                                            String str4 = Build.BOARD;
                                                            String str5 = Build.DEVICE;
                                                            String str6 = Build.FINGERPRINT;
                                                            kernelVersionSignal = (KernelVersionSignal) nVar.f26553d.getF87262a();
                                                            if (kernelVersionSignal != null) {
                                                                value29 = kernelVersionSignal.getValue();
                                                            } else {
                                                                value29 = null;
                                                            }
                                                            String str7 = Build.ID;
                                                            t1Var = new t1(value25, value26, value27, value28, value29);
                                                            coroutineSingletons2 = coroutineSingletons;
                                                            if (t1Var == coroutineSingletons2) {
                                                                return coroutineSingletons2;
                                                            }
                                                            coroutineSingletons3 = coroutineSingletons2;
                                                            lVar10 = lVar9;
                                                            rVar8 = rVar7;
                                                            q1Var3 = q1Var2;
                                                            obj5 = t1Var;
                                                            j0Var7 = j0Var6;
                                                            m0Var7 = m0Var6;
                                                            p0Var7 = p0Var6;
                                                            y0Var8 = y0Var7;
                                                            e1Var5 = e1Var4;
                                                            n1Var4 = n1Var3;
                                                            k1Var4 = k1Var3;
                                                            t1Var2 = (t1) obj5;
                                                            o oVar2 = dVar10.n;
                                                            deviceIdFactory$get$1.f26337a = dVar10;
                                                            dVar11 = dVar10;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map21;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar10;
                                                            deviceIdFactory$get$1.f26341f = rVar8;
                                                            deviceIdFactory$get$1.f26342g = g0Var7;
                                                            deviceIdFactory$get$1.f26343h = j0Var7;
                                                            deviceIdFactory$get$1.f26344i = m0Var7;
                                                            deviceIdFactory$get$1.f26345j = p0Var7;
                                                            deviceIdFactory$get$1.f26346k = y0Var8;
                                                            deviceIdFactory$get$1.f26347l = e1Var5;
                                                            deviceIdFactory$get$1.f26348m = k1Var4;
                                                            deviceIdFactory$get$1.n = n1Var4;
                                                            deviceIdFactory$get$1.o = q1Var3;
                                                            deviceIdFactory$get$1.p = t1Var2;
                                                            lVar11 = lVar10;
                                                            j0Var8 = j0Var7;
                                                            deviceIdFactory$get$1.v = j7;
                                                            deviceIdFactory$get$1.y = 14;
                                                            String str8 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar2.f26555a.getF87262a()).f26612a;
                                                            String str9 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar2.f26557d.getF87262a()).f26617a;
                                                            int i3 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar2.b.getF87262a()).f26613a;
                                                            String str10 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar2.f26556c.getF87262a()).f26614a;
                                                            boolean z = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar2.f26558e.getF87262a()).f26610a;
                                                            long j13 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar2.f26559f.getF87262a()).f26611a;
                                                            String str11 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar2.f26560g.getF87262a()).f26615a;
                                                            String str12 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar2.f26562i.getF87262a()).f26616a;
                                                            String str13 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar2.f26561h.getF87262a()).f26618a;
                                                            applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar2.f26563j.getF87262a();
                                                            if (applicationsDetailedListSignal != null || (value30 = applicationsDetailedListSignal.getValue()) == null) {
                                                                q1Var4 = q1Var3;
                                                                rVar9 = rVar8;
                                                                list6 = EmptyList.f87280a;
                                                            } else {
                                                                List<? extends u> list14 = value30;
                                                                ArrayList arrayList6 = new ArrayList(b0.q(list14, 10));
                                                                Iterator it2 = list14.iterator();
                                                                while (it2.hasNext()) {
                                                                    u uVar = (u) it2.next();
                                                                    arrayList6.add(new com.swiggy.app.core.deviceid.lib.info.c(uVar.f16453a, uVar.b, uVar.f16454c, uVar.f16455d, uVar.f16456e, uVar.f16457f, uVar.f16458g, uVar.f16459h));
                                                                    it2 = it2;
                                                                    q1Var3 = q1Var3;
                                                                    rVar8 = rVar8;
                                                                }
                                                                q1Var4 = q1Var3;
                                                                rVar9 = rVar8;
                                                                list6 = arrayList6;
                                                            }
                                                            w1Var = new w1(str8, str9, str10, i3, z, j13, str11, str12, str13, list6);
                                                            coroutineSingletons4 = coroutineSingletons3;
                                                            if (w1Var == coroutineSingletons4) {
                                                                return coroutineSingletons4;
                                                            }
                                                            coroutineSingletons5 = coroutineSingletons4;
                                                            j0Var9 = j0Var8;
                                                            y0Var9 = y0Var8;
                                                            p0Var8 = p0Var7;
                                                            m0Var8 = m0Var7;
                                                            lVar12 = lVar11;
                                                            n1Var5 = n1Var4;
                                                            k1Var5 = k1Var4;
                                                            e1Var6 = e1Var5;
                                                            g0Var8 = g0Var7;
                                                            q1Var5 = q1Var4;
                                                            obj6 = w1Var;
                                                            t1Var3 = t1Var2;
                                                            dVar12 = dVar11;
                                                            rVar10 = rVar9;
                                                            w1Var2 = (w1) obj6;
                                                            p pVar = dVar12.o;
                                                            deviceIdFactory$get$1.f26337a = dVar12;
                                                            dVar13 = dVar12;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map21;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar12;
                                                            deviceIdFactory$get$1.f26341f = rVar10;
                                                            deviceIdFactory$get$1.f26342g = g0Var8;
                                                            deviceIdFactory$get$1.f26343h = j0Var9;
                                                            deviceIdFactory$get$1.f26344i = m0Var8;
                                                            deviceIdFactory$get$1.f26345j = p0Var8;
                                                            deviceIdFactory$get$1.f26346k = y0Var9;
                                                            deviceIdFactory$get$1.f26347l = e1Var6;
                                                            deviceIdFactory$get$1.f26348m = k1Var5;
                                                            deviceIdFactory$get$1.n = n1Var5;
                                                            deviceIdFactory$get$1.o = q1Var5;
                                                            deviceIdFactory$get$1.p = t1Var3;
                                                            deviceIdFactory$get$1.q = w1Var2;
                                                            j0Var10 = j0Var9;
                                                            deviceIdFactory$get$1.v = j7;
                                                            deviceIdFactory$get$1.y = 15;
                                                            Float fValueOf = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar.b.getF87262a()).f26632a);
                                                            Integer numValueOf2 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar.f26566d.getF87262a()).f26631a);
                                                            Lazy lazy2 = pVar.f26565c;
                                                            z1Var = new z1(fValueOf, numValueOf2, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy2.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy2.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar.f26564a.getF87262a()).f26630a));
                                                            coroutineSingletons6 = coroutineSingletons5;
                                                            if (z1Var == coroutineSingletons6) {
                                                                return coroutineSingletons6;
                                                            }
                                                            w1Var3 = w1Var2;
                                                            obj7 = z1Var;
                                                            dVar14 = dVar13;
                                                            p0 p0Var14 = p0Var8;
                                                            y0Var10 = y0Var9;
                                                            e1Var7 = e1Var6;
                                                            k1Var6 = k1Var5;
                                                            n1Var6 = n1Var5;
                                                            q1Var6 = q1Var5;
                                                            t1Var4 = t1Var3;
                                                            g0Var9 = g0Var8;
                                                            p0Var9 = p0Var14;
                                                            coroutineSingletons7 = coroutineSingletons6;
                                                            m0Var9 = m0Var8;
                                                            j0Var11 = j0Var10;
                                                            z1Var2 = (z1) obj7;
                                                            q qVar2 = dVar14.p;
                                                            deviceIdFactory$get$1.f26337a = dVar14;
                                                            dVar15 = dVar14;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map21;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar12;
                                                            deviceIdFactory$get$1.f26341f = rVar10;
                                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                                            deviceIdFactory$get$1.f26344i = m0Var9;
                                                            deviceIdFactory$get$1.f26345j = p0Var9;
                                                            deviceIdFactory$get$1.f26346k = y0Var10;
                                                            deviceIdFactory$get$1.f26347l = e1Var7;
                                                            deviceIdFactory$get$1.f26348m = k1Var6;
                                                            deviceIdFactory$get$1.n = n1Var6;
                                                            deviceIdFactory$get$1.o = q1Var6;
                                                            deviceIdFactory$get$1.p = t1Var4;
                                                            w1Var4 = w1Var3;
                                                            deviceIdFactory$get$1.q = w1Var4;
                                                            m0Var10 = m0Var9;
                                                            deviceIdFactory$get$1.r = z1Var2;
                                                            deviceIdFactory$get$1.v = j7;
                                                            deviceIdFactory$get$1.y = 16;
                                                            Boolean boolValueOf2 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar2.f26567a.getF87262a()).f26634a);
                                                            sensorsSignal = (SensorsSignal) qVar2.b.getF87262a();
                                                            if (sensorsSignal != null || (value31 = sensorsSignal.getValue()) == null) {
                                                                arrayList5 = EmptyList.f87280a;
                                                            } else {
                                                                List<? extends x> list15 = value31;
                                                                arrayList5 = new ArrayList(b0.q(list15, 10));
                                                                for (Iterator it3 = list15.iterator(); it3.hasNext(); it3 = it3) {
                                                                    x xVar = (x) it3.next();
                                                                    arrayList5.add(new c2(xVar.f16461a, xVar.b));
                                                                }
                                                            }
                                                            f2Var = new f2(boolValueOf2, arrayList5);
                                                            coroutineSingletons8 = coroutineSingletons7;
                                                            if (f2Var == coroutineSingletons8) {
                                                                return coroutineSingletons8;
                                                            }
                                                            coroutineSingletons9 = coroutineSingletons8;
                                                            q1Var7 = q1Var6;
                                                            n1Var7 = n1Var6;
                                                            k1Var7 = k1Var6;
                                                            e1Var8 = e1Var7;
                                                            p0Var10 = p0Var9;
                                                            t1Var5 = t1Var4;
                                                            m0Var11 = m0Var10;
                                                            y0Var11 = y0Var10;
                                                            z1Var3 = z1Var2;
                                                            obj8 = f2Var;
                                                            dVar16 = dVar15;
                                                            w1Var5 = w1Var4;
                                                            f2Var2 = (f2) obj8;
                                                            r rVar14 = dVar16.q;
                                                            deviceIdFactory$get$1.f26337a = dVar16;
                                                            dVar17 = dVar16;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map21;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar12;
                                                            deviceIdFactory$get$1.f26341f = rVar10;
                                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                                            deviceIdFactory$get$1.f26344i = m0Var11;
                                                            deviceIdFactory$get$1.f26345j = p0Var10;
                                                            deviceIdFactory$get$1.f26346k = y0Var11;
                                                            deviceIdFactory$get$1.f26347l = e1Var8;
                                                            deviceIdFactory$get$1.f26348m = k1Var7;
                                                            deviceIdFactory$get$1.n = n1Var7;
                                                            deviceIdFactory$get$1.o = q1Var7;
                                                            deviceIdFactory$get$1.p = t1Var5;
                                                            w1Var6 = w1Var5;
                                                            deviceIdFactory$get$1.q = w1Var6;
                                                            e1Var9 = e1Var8;
                                                            deviceIdFactory$get$1.r = z1Var3;
                                                            deviceIdFactory$get$1.s = f2Var2;
                                                            deviceIdFactory$get$1.v = j7;
                                                            deviceIdFactory$get$1.y = 17;
                                                            accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar14.f26568a.getF87262a();
                                                            if (accessibilityEnabledSignal != null) {
                                                                value32 = accessibilityEnabledSignal.getValue();
                                                            } else {
                                                                value32 = null;
                                                            }
                                                            adbEnabledSignal = (AdbEnabledSignal) rVar14.b.getF87262a();
                                                            if (adbEnabledSignal != null) {
                                                                value33 = adbEnabledSignal.getValue();
                                                            } else {
                                                                value33 = null;
                                                            }
                                                            alarmAlertPathSignal = (AlarmAlertPathSignal) rVar14.f26569c.getF87262a();
                                                            if (alarmAlertPathSignal != null) {
                                                                value34 = alarmAlertPathSignal.getValue();
                                                            } else {
                                                                value34 = null;
                                                            }
                                                            dateFormatSignal = (DateFormatSignal) rVar14.f26570d.getF87262a();
                                                            if (dateFormatSignal != null) {
                                                                value35 = dateFormatSignal.getValue();
                                                            } else {
                                                                value35 = null;
                                                            }
                                                            defaultInputMethodSignal = (DefaultInputMethodSignal) rVar14.f26571e.getF87262a();
                                                            if (defaultInputMethodSignal != null) {
                                                                value36 = defaultInputMethodSignal.getValue();
                                                            } else {
                                                                value36 = null;
                                                            }
                                                            developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar14.f26572f.getF87262a();
                                                            if (developmentSettingsEnabledSignal != null) {
                                                                value37 = developmentSettingsEnabledSignal.getValue();
                                                            } else {
                                                                value37 = null;
                                                            }
                                                            endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar14.f26573g.getF87262a();
                                                            if (endButtonBehaviourSignal != null) {
                                                                value38 = endButtonBehaviourSignal.getValue();
                                                            } else {
                                                                value38 = null;
                                                            }
                                                            fontScaleSignal = (FontScaleSignal) rVar14.f26574h.getF87262a();
                                                            if (fontScaleSignal != null || (value43 = fontScaleSignal.getValue()) == null) {
                                                                fG = null;
                                                            } else {
                                                                fG = w.g(value43);
                                                            }
                                                            screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar14.f26575i.getF87262a();
                                                            if (screenOffTimeoutSignal != null || (value42 = screenOffTimeoutSignal.getValue()) == null) {
                                                                lS0 = null;
                                                            } else {
                                                                lS0 = StringsKt.s0(10, value42);
                                                            }
                                                            touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar14.f26576j.getF87262a();
                                                            if (touchExplorationEnabledSignal != null) {
                                                                value39 = touchExplorationEnabledSignal.getValue();
                                                            } else {
                                                                value39 = null;
                                                            }
                                                            transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar14.f26577k.getF87262a();
                                                            if (transitionAnimationScaleSignal != null || (value41 = transitionAnimationScaleSignal.getValue()) == null) {
                                                                fG2 = null;
                                                            } else {
                                                                fG2 = w.g(value41);
                                                            }
                                                            windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar14.f26578l.getF87262a();
                                                            if (windowAnimationScaleSignal != null || (value40 = windowAnimationScaleSignal.getValue()) == null) {
                                                                fG3 = null;
                                                            } else {
                                                                fG3 = w.g(value40);
                                                            }
                                                            i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                                            coroutineSingletons10 = coroutineSingletons9;
                                                            if (i2Var == coroutineSingletons10) {
                                                                return coroutineSingletons10;
                                                            }
                                                            j8 = j7;
                                                            z1Var4 = z1Var3;
                                                            f2Var3 = f2Var2;
                                                            coroutineSingletons11 = coroutineSingletons10;
                                                            obj9 = i2Var;
                                                            k1Var8 = k1Var7;
                                                            m0Var12 = m0Var11;
                                                            p0Var11 = p0Var10;
                                                            dVar18 = dVar17;
                                                            n1Var8 = n1Var7;
                                                            y0Var12 = y0Var11;
                                                            e1Var10 = e1Var9;
                                                            w1Var7 = w1Var6;
                                                            q1Var8 = q1Var7;
                                                            t1Var6 = t1Var5;
                                                            j9 = j8;
                                                            i2Var2 = (i2) obj9;
                                                            s sVar = dVar18.r;
                                                            deviceIdFactory$get$1.f26337a = dVar18;
                                                            dVar19 = dVar18;
                                                            deviceIdFactory$get$1.b = map19;
                                                            deviceIdFactory$get$1.f26338c = map21;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar12;
                                                            deviceIdFactory$get$1.f26341f = rVar10;
                                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                                            deviceIdFactory$get$1.f26344i = m0Var12;
                                                            deviceIdFactory$get$1.f26345j = p0Var11;
                                                            deviceIdFactory$get$1.f26346k = y0Var12;
                                                            deviceIdFactory$get$1.f26347l = e1Var10;
                                                            deviceIdFactory$get$1.f26348m = k1Var8;
                                                            deviceIdFactory$get$1.n = n1Var8;
                                                            deviceIdFactory$get$1.o = q1Var8;
                                                            deviceIdFactory$get$1.p = t1Var6;
                                                            w1 w1Var11 = w1Var7;
                                                            deviceIdFactory$get$1.q = w1Var11;
                                                            k1Var9 = k1Var8;
                                                            deviceIdFactory$get$1.r = z1Var4;
                                                            deviceIdFactory$get$1.s = f2Var3;
                                                            deviceIdFactory$get$1.t = i2Var2;
                                                            w1Var8 = w1Var11;
                                                            deviceIdFactory$get$1.v = j9;
                                                            deviceIdFactory$get$1.y = 18;
                                                            sVar.getClass();
                                                            coroutineSingletons12 = coroutineSingletons11;
                                                            rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar.f26582e.getF87262a()).f26638a);
                                                            if (rVar12 == coroutineSingletons12) {
                                                                return coroutineSingletons12;
                                                            }
                                                            map22 = map19;
                                                            map23 = map21;
                                                            p0Var12 = p0Var11;
                                                            n1Var9 = n1Var8;
                                                            k1Var10 = k1Var9;
                                                            f2Var4 = f2Var3;
                                                            i2Var3 = i2Var2;
                                                            coroutineSingletons13 = coroutineSingletons12;
                                                            q1Var9 = q1Var8;
                                                            dVar20 = dVar19;
                                                            z1Var5 = z1Var4;
                                                            j10 = j9;
                                                            l2Var = (l2) rVar12;
                                                            com.swiggy.app.core.deviceid.lib.infoproviders.h hVar = dVar20.s;
                                                            deviceIdFactory$get$1.f26337a = dVar20;
                                                            dVar21 = dVar20;
                                                            deviceIdFactory$get$1.b = map22;
                                                            deviceIdFactory$get$1.f26338c = map23;
                                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                                            deviceIdFactory$get$1.f26340e = lVar12;
                                                            deviceIdFactory$get$1.f26341f = rVar10;
                                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                                            deviceIdFactory$get$1.f26344i = m0Var12;
                                                            deviceIdFactory$get$1.f26345j = p0Var12;
                                                            deviceIdFactory$get$1.f26346k = y0Var12;
                                                            deviceIdFactory$get$1.f26347l = e1Var10;
                                                            deviceIdFactory$get$1.f26348m = k1Var10;
                                                            deviceIdFactory$get$1.n = n1Var9;
                                                            deviceIdFactory$get$1.o = q1Var9;
                                                            deviceIdFactory$get$1.p = t1Var6;
                                                            w1Var9 = w1Var8;
                                                            deviceIdFactory$get$1.q = w1Var9;
                                                            q1Var10 = q1Var9;
                                                            deviceIdFactory$get$1.r = z1Var5;
                                                            deviceIdFactory$get$1.s = f2Var4;
                                                            deviceIdFactory$get$1.t = i2Var3;
                                                            deviceIdFactory$get$1.u = l2Var;
                                                            t1Var7 = t1Var6;
                                                            j11 = j10;
                                                            deviceIdFactory$get$1.v = j11;
                                                            deviceIdFactory$get$1.y = 19;
                                                            rVar12 = hVar.a(deviceIdFactory$get$1);
                                                            coroutineSingletons14 = coroutineSingletons13;
                                                            if (rVar12 == coroutineSingletons14) {
                                                                return coroutineSingletons14;
                                                            }
                                                            map24 = map23;
                                                            l2Var2 = l2Var;
                                                            lVar13 = lVar12;
                                                            rVar11 = rVar10;
                                                            n1Var10 = n1Var9;
                                                            k1Var11 = k1Var10;
                                                            j0Var12 = j0Var11;
                                                            g0Var10 = g0Var9;
                                                            e1Var11 = e1Var10;
                                                            y0Var13 = y0Var12;
                                                            m0Var13 = m0Var12;
                                                            p0Var13 = p0Var12;
                                                            a0Var9 = a0Var8;
                                                            i2Var4 = i2Var3;
                                                            map25 = map22;
                                                            f2Var5 = f2Var4;
                                                            z1Var6 = z1Var5;
                                                            q1Var11 = q1Var10;
                                                            dVar22 = dVar21;
                                                            t1Var8 = t1Var7;
                                                            w1Var10 = w1Var9;
                                                            return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 1:
                j3 = deviceIdFactory$get$1.v;
                Map map26 = deviceIdFactory$get$1.f26338c;
                map3 = deviceIdFactory$get$1.b;
                d dVar25 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                map4 = map26;
                dVar23 = dVar25;
                obj = rVar12;
                a0Var = (a0) obj;
                com.swiggy.app.core.deviceid.lib.infoproviders.a aVar3 = dVar23.f26367a;
                deviceIdFactory$get$1.f26337a = dVar23;
                deviceIdFactory$get$1.b = map3;
                deviceIdFactory$get$1.f26338c = map4;
                deviceIdFactory$get$1.f26339d = a0Var;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 2;
                batteryFullCapacitySignal = (BatteryFullCapacitySignal) aVar3.f26523d.getF87262a();
                if (batteryFullCapacitySignal != null) {
                    intOrNull = null;
                } else {
                    intOrNull = null;
                }
                batteryHealthSignal = (BatteryHealthSignal) aVar3.f26522c.getF87262a();
                if (batteryHealthSignal != null) {
                    value2 = batteryHealthSignal.getValue();
                } else {
                    value2 = null;
                }
                aVar = (com.swiggy.app.core.deviceid.lib.signals.battery.a) aVar3.b.getF87262a();
                if (aVar != null) {
                    numValueOf = Integer.valueOf(aVar.f26619a);
                } else {
                    numValueOf = null;
                }
                bVar = (com.swiggy.app.core.deviceid.lib.signals.battery.b) aVar3.f26521a.getF87262a();
                if (bVar != null) {
                    str = bVar.f26620a.f26429a;
                } else {
                    str = null;
                }
                lVar = new com.swiggy.app.core.deviceid.lib.info.l(intOrNull, value2, numValueOf, str);
                if (lVar != coroutineSingletons15) {
                    map5 = map3;
                    a0Var2 = a0Var;
                    map6 = map4;
                    rVar12 = lVar;
                    dVar = dVar23;
                    lVar2 = (com.swiggy.app.core.deviceid.lib.info.l) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.b bVar4 = dVar.b;
                    deviceIdFactory$get$1.f26337a = dVar;
                    deviceIdFactory$get$1.b = map5;
                    deviceIdFactory$get$1.f26338c = map6;
                    deviceIdFactory$get$1.f26339d = a0Var2;
                    deviceIdFactory$get$1.f26340e = lVar2;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 3;
                    cameraListSignal = (CameraListSignal) bVar4.f26524a.getF87262a();
                    if (cameraListSignal != null) {
                        arrayList2 = EmptyList.f87280a;
                    } else {
                        arrayList2 = EmptyList.f87280a;
                    }
                    rVar12 = new com.swiggy.app.core.deviceid.lib.info.r(arrayList2);
                    if (rVar12 != coroutineSingletons15) {
                        rVar = (com.swiggy.app.core.deviceid.lib.info.r) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.d dVar26 = dVar.f26369d;
                        deviceIdFactory$get$1.f26337a = dVar;
                        deviceIdFactory$get$1.b = map5;
                        deviceIdFactory$get$1.f26338c = map6;
                        deviceIdFactory$get$1.f26339d = a0Var2;
                        deviceIdFactory$get$1.f26340e = lVar2;
                        deviceIdFactory$get$1.f26341f = rVar;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 4;
                        Lazy lazy3 = dVar26.f26527c;
                        abiTypeSignal = (AbiTypeSignal) dVar26.f26526a.getF87262a();
                        if (abiTypeSignal != null) {
                            value5 = abiTypeSignal.getValue();
                        } else {
                            value5 = null;
                        }
                        coresCountSignal = (CoresCountSignal) dVar26.b.getF87262a();
                        if (coresCountSignal != null) {
                            value6 = coresCountSignal.getValue();
                        } else {
                            value6 = null;
                        }
                        procCpuInfoV2Signal = (ProcCpuInfoV2Signal) lazy3.getF87262a();
                        if (procCpuInfoV2Signal != null) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = kotlin.collections.p0.c();
                        }
                        procCpuInfoV2Signal2 = (ProcCpuInfoV2Signal) lazy3.getF87262a();
                        if (procCpuInfoV2Signal2 != null) {
                            arrayList3 = EmptyList.f87280a;
                        } else {
                            arrayList3 = EmptyList.f87280a;
                        }
                        g0Var = new g0(value5, value6, mapC, arrayList3);
                        if (g0Var != coroutineSingletons15) {
                            map7 = map5;
                            dVar2 = dVar;
                            a0Var3 = a0Var2;
                            map8 = map6;
                            lVar3 = lVar2;
                            rVar2 = rVar;
                            rVar12 = g0Var;
                            g0Var2 = (g0) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.e eVar3 = dVar2.f26370e;
                            deviceIdFactory$get$1.f26337a = dVar2;
                            deviceIdFactory$get$1.b = map7;
                            deviceIdFactory$get$1.f26338c = map8;
                            deviceIdFactory$get$1.f26339d = a0Var3;
                            deviceIdFactory$get$1.f26340e = lVar3;
                            deviceIdFactory$get$1.f26341f = rVar2;
                            deviceIdFactory$get$1.f26342g = g0Var2;
                            deviceIdFactory$get$1.v = j3;
                            deviceIdFactory$get$1.y = 5;
                            eVar3.getClass();
                            availableLocalesSignal = (AvailableLocalesSignal) eVar3.f26528a.getF87262a();
                            if (availableLocalesSignal != null) {
                                value9 = EmptyList.f87280a;
                            } else {
                                value9 = EmptyList.f87280a;
                            }
                            List<? extends String> list16 = value9;
                            defaultLanguageSignal = (DefaultLanguageSignal) eVar3.f26529c.getF87262a();
                            if (defaultLanguageSignal != null) {
                                value10 = defaultLanguageSignal.getValue();
                            } else {
                                value10 = null;
                            }
                            regionCountrySignal = (RegionCountrySignal) eVar3.b.getF87262a();
                            if (regionCountrySignal != null) {
                                value11 = regionCountrySignal.getValue();
                            } else {
                                value11 = null;
                            }
                            ringtoneSourceSignal = (RingtoneSourceSignal) eVar3.f26530d.getF87262a();
                            if (ringtoneSourceSignal != null) {
                                value12 = ringtoneSourceSignal.getValue();
                            } else {
                                value12 = null;
                            }
                            timezoneSignal = (TimezoneSignal) eVar3.f26531e.getF87262a();
                            if (timezoneSignal != null) {
                                value13 = timezoneSignal.getValue();
                            } else {
                                value13 = null;
                            }
                            rVar12 = new j0(list16, value10, value11, value12, value13);
                            if (rVar12 != coroutineSingletons15) {
                                j0Var = (j0) rVar12;
                                com.swiggy.app.core.deviceid.lib.infoproviders.f fVar2 = dVar2.f26371f;
                                deviceIdFactory$get$1.f26337a = dVar2;
                                deviceIdFactory$get$1.b = map7;
                                deviceIdFactory$get$1.f26338c = map8;
                                deviceIdFactory$get$1.f26339d = a0Var3;
                                deviceIdFactory$get$1.f26340e = lVar3;
                                deviceIdFactory$get$1.f26341f = rVar2;
                                deviceIdFactory$get$1.f26342g = g0Var2;
                                deviceIdFactory$get$1.f26343h = j0Var;
                                deviceIdFactory$get$1.v = j3;
                                deviceIdFactory$get$1.y = 6;
                                fVar2.getClass();
                                encryptionStatusSignal = (EncryptionStatusSignal) fVar2.f26532a.getF87262a();
                                if (encryptionStatusSignal != null) {
                                    value14 = encryptionStatusSignal.getValue();
                                } else {
                                    value14 = null;
                                }
                                isPinSecurityEnabledSignal = (IsPinSecurityEnabledSignal) fVar2.b.getF87262a();
                                if (isPinSecurityEnabledSignal != null) {
                                    value15 = isPinSecurityEnabledSignal.getValue();
                                } else {
                                    value15 = null;
                                }
                                securityProvidersSignal = (SecurityProvidersSignal) fVar2.f26533c.getF87262a();
                                if (securityProvidersSignal != null) {
                                    mapC2 = kotlin.collections.p0.c();
                                } else {
                                    mapC2 = kotlin.collections.p0.c();
                                }
                                m0Var = new m0(value14, value15, mapC2);
                                if (m0Var != coroutineSingletons15) {
                                    map9 = map7;
                                    a0Var4 = a0Var3;
                                    rVar3 = rVar2;
                                    j0Var2 = j0Var;
                                    rVar12 = m0Var;
                                    dVar3 = dVar2;
                                    map10 = map8;
                                    lVar4 = lVar3;
                                    g0Var3 = g0Var2;
                                    m0Var2 = (m0) rVar12;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.g gVar2 = dVar3.f26372g;
                                    deviceIdFactory$get$1.f26337a = dVar3;
                                    deviceIdFactory$get$1.b = map9;
                                    deviceIdFactory$get$1.f26338c = map10;
                                    deviceIdFactory$get$1.f26339d = a0Var4;
                                    deviceIdFactory$get$1.f26340e = lVar4;
                                    deviceIdFactory$get$1.f26341f = rVar3;
                                    deviceIdFactory$get$1.f26342g = g0Var3;
                                    deviceIdFactory$get$1.f26343h = j0Var2;
                                    deviceIdFactory$get$1.f26344i = m0Var2;
                                    deviceIdFactory$get$1.v = j3;
                                    deviceIdFactory$get$1.y = 7;
                                    fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar2.f26534a.getF87262a();
                                    if (fingerprintSensorStatusSignal != null) {
                                        value17 = fingerprintSensorStatusSignal.getValue();
                                    } else {
                                        value17 = null;
                                    }
                                    p0Var = new p0(value17);
                                    if (p0Var != coroutineSingletons15) {
                                        rVar12 = p0Var;
                                        p0Var2 = (p0) rVar12;
                                        com.swiggy.app.core.deviceid.lib.infoproviders.i iVar2 = dVar3.f26373h;
                                        deviceIdFactory$get$1.f26337a = dVar3;
                                        deviceIdFactory$get$1.b = map9;
                                        deviceIdFactory$get$1.f26338c = map10;
                                        deviceIdFactory$get$1.f26339d = a0Var4;
                                        deviceIdFactory$get$1.f26340e = lVar4;
                                        deviceIdFactory$get$1.f26341f = rVar3;
                                        deviceIdFactory$get$1.f26342g = g0Var3;
                                        deviceIdFactory$get$1.f26343h = j0Var2;
                                        deviceIdFactory$get$1.f26344i = m0Var2;
                                        deviceIdFactory$get$1.f26345j = p0Var2;
                                        deviceIdFactory$get$1.v = j3;
                                        deviceIdFactory$get$1.y = 8;
                                        glesVersionSignal = (GlesVersionSignal) iVar2.f26536a.getF87262a();
                                        if (glesVersionSignal != null) {
                                            value18 = glesVersionSignal.getValue();
                                        } else {
                                            value18 = null;
                                        }
                                        y0Var = new y0(value18);
                                        if (y0Var != coroutineSingletons15) {
                                            map11 = map9;
                                            a0Var5 = a0Var4;
                                            rVar4 = rVar3;
                                            j0Var3 = j0Var2;
                                            p0Var3 = p0Var2;
                                            rVar12 = y0Var;
                                            dVar4 = dVar3;
                                            map12 = map10;
                                            lVar5 = lVar4;
                                            g0Var4 = g0Var3;
                                            m0Var3 = m0Var2;
                                            y0Var2 = (y0) rVar12;
                                            com.swiggy.app.core.deviceid.lib.infoproviders.j jVar2 = dVar4.f26374i;
                                            deviceIdFactory$get$1.f26337a = dVar4;
                                            map13 = map12;
                                            deviceIdFactory$get$1.b = map11;
                                            deviceIdFactory$get$1.f26338c = map13;
                                            deviceIdFactory$get$1.f26339d = a0Var5;
                                            deviceIdFactory$get$1.f26340e = lVar5;
                                            deviceIdFactory$get$1.f26341f = rVar4;
                                            deviceIdFactory$get$1.f26342g = g0Var4;
                                            deviceIdFactory$get$1.f26343h = j0Var3;
                                            deviceIdFactory$get$1.f26344i = m0Var3;
                                            deviceIdFactory$get$1.f26345j = p0Var3;
                                            deviceIdFactory$get$1.f26346k = y0Var2;
                                            deviceIdFactory$get$1.v = j3;
                                            deviceIdFactory$get$1.y = 9;
                                            inputDevicesV2Signal = (InputDevicesV2Signal) jVar2.f26537a.getF87262a();
                                            if (inputDevicesV2Signal != null) {
                                                arrayList4 = EmptyList.f87280a;
                                            } else {
                                                arrayList4 = EmptyList.f87280a;
                                            }
                                            rVar12 = new e1(arrayList4);
                                            if (rVar12 != coroutineSingletons15) {
                                                map14 = map13;
                                                y0Var3 = y0Var2;
                                                j4 = j3;
                                                e1Var = (e1) rVar12;
                                                map15 = map14;
                                                com.swiggy.app.core.deviceid.lib.infoproviders.k kVar2 = dVar4.f26375j;
                                                deviceIdFactory$get$1.f26337a = dVar4;
                                                map16 = map11;
                                                deviceIdFactory$get$1.b = map16;
                                                deviceIdFactory$get$1.f26338c = map15;
                                                deviceIdFactory$get$1.f26339d = a0Var5;
                                                deviceIdFactory$get$1.f26340e = lVar5;
                                                deviceIdFactory$get$1.f26341f = rVar4;
                                                deviceIdFactory$get$1.f26342g = g0Var4;
                                                deviceIdFactory$get$1.f26343h = j0Var3;
                                                deviceIdFactory$get$1.f26344i = m0Var3;
                                                deviceIdFactory$get$1.f26345j = p0Var3;
                                                deviceIdFactory$get$1.f26346k = y0Var3;
                                                deviceIdFactory$get$1.f26347l = e1Var;
                                                deviceIdFactory$get$1.v = j4;
                                                deviceIdFactory$get$1.y = 10;
                                                y0Var4 = y0Var3;
                                                k1Var = new k1(kVar2.f26538a, kVar2.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar2.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar2.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar2.f26541e.getF87262a()).f26623a));
                                                if (k1Var != coroutineSingletons15) {
                                                    map17 = map15;
                                                    obj2 = k1Var;
                                                    dVar5 = dVar4;
                                                    map18 = map16;
                                                    rVar5 = rVar4;
                                                    lVar6 = lVar5;
                                                    m0Var4 = m0Var3;
                                                    j0Var4 = j0Var3;
                                                    y0Var5 = y0Var4;
                                                    long j14 = j4;
                                                    e1Var2 = e1Var;
                                                    a0Var6 = a0Var5;
                                                    g0Var5 = g0Var4;
                                                    p0Var4 = p0Var3;
                                                    j5 = j14;
                                                    k1Var2 = (k1) obj2;
                                                    map19 = map18;
                                                    com.swiggy.app.core.deviceid.lib.infoproviders.l lVar15 = dVar5.f26376k;
                                                    deviceIdFactory$get$1.f26337a = dVar5;
                                                    dVar6 = dVar5;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map17;
                                                    deviceIdFactory$get$1.f26339d = a0Var6;
                                                    deviceIdFactory$get$1.f26340e = lVar6;
                                                    deviceIdFactory$get$1.f26341f = rVar5;
                                                    deviceIdFactory$get$1.f26342g = g0Var5;
                                                    deviceIdFactory$get$1.f26343h = j0Var4;
                                                    deviceIdFactory$get$1.f26344i = m0Var4;
                                                    deviceIdFactory$get$1.f26345j = p0Var4;
                                                    deviceIdFactory$get$1.f26346k = y0Var5;
                                                    deviceIdFactory$get$1.f26347l = e1Var2;
                                                    deviceIdFactory$get$1.f26348m = k1Var2;
                                                    deviceIdFactory$get$1.v = j5;
                                                    deviceIdFactory$get$1.y = 11;
                                                    totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar15.f26544d.getF87262a();
                                                    if (totalExternalStorageSpaceSignal != null) {
                                                        value20 = totalExternalStorageSpaceSignal.getValue();
                                                    } else {
                                                        value20 = null;
                                                    }
                                                    freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar15.f26545e.getF87262a();
                                                    if (freeExternalStorageSpaceSignal != null) {
                                                        value21 = freeExternalStorageSpaceSignal.getValue();
                                                    } else {
                                                        value21 = null;
                                                    }
                                                    totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar15.b.getF87262a();
                                                    if (totalInternalStorageSpaceSignal != null) {
                                                        value22 = totalInternalStorageSpaceSignal.getValue();
                                                    } else {
                                                        value22 = null;
                                                    }
                                                    freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar15.f26543c.getF87262a();
                                                    if (freeInternalStorageSpaceSignal != null) {
                                                        value23 = freeInternalStorageSpaceSignal.getValue();
                                                    } else {
                                                        value23 = null;
                                                    }
                                                    totalRamSignal = (TotalRamSignal) lVar15.f26542a.getF87262a();
                                                    if (totalRamSignal != null) {
                                                        value24 = totalRamSignal.getValue();
                                                    } else {
                                                        value24 = null;
                                                    }
                                                    n1Var = new n1(value20, value21, value22, value23, value24);
                                                    if (n1Var != coroutineSingletons15) {
                                                        map20 = map17;
                                                        obj3 = n1Var;
                                                        rVar6 = rVar5;
                                                        dVar7 = dVar6;
                                                        j0Var5 = j0Var4;
                                                        p0Var5 = p0Var4;
                                                        e1 e1Var13 = e1Var2;
                                                        a0Var7 = a0Var6;
                                                        lVar7 = lVar6;
                                                        g0Var6 = g0Var5;
                                                        m0Var5 = m0Var4;
                                                        y0Var6 = y0Var5;
                                                        j6 = j5;
                                                        e1Var3 = e1Var13;
                                                        n1Var2 = (n1) obj3;
                                                        m mVar2 = dVar7.f26377l;
                                                        deviceIdFactory$get$1.f26337a = dVar7;
                                                        dVar8 = dVar7;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map20;
                                                        deviceIdFactory$get$1.f26339d = a0Var7;
                                                        deviceIdFactory$get$1.f26340e = lVar7;
                                                        deviceIdFactory$get$1.f26341f = rVar6;
                                                        deviceIdFactory$get$1.f26342g = g0Var6;
                                                        deviceIdFactory$get$1.f26343h = j0Var5;
                                                        deviceIdFactory$get$1.f26344i = m0Var5;
                                                        deviceIdFactory$get$1.f26345j = p0Var5;
                                                        deviceIdFactory$get$1.f26346k = y0Var6;
                                                        deviceIdFactory$get$1.f26347l = e1Var3;
                                                        deviceIdFactory$get$1.f26348m = k1Var2;
                                                        deviceIdFactory$get$1.n = n1Var2;
                                                        deviceIdFactory$get$1.v = j6;
                                                        deviceIdFactory$get$1.y = 12;
                                                        bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar2.f26546a.getF87262a();
                                                        if (bVar2 != null) {
                                                            list3 = EmptyList.f87280a;
                                                        } else {
                                                            list3 = EmptyList.f87280a;
                                                        }
                                                        lVar8 = lVar7;
                                                        list4 = (List) CollectionsKt.W(0, list3);
                                                        if (list4 == null) {
                                                            list4 = EmptyList.f87280a;
                                                        }
                                                        List list17 = list4;
                                                        list5 = (List) CollectionsKt.W(1, list3);
                                                        if (list5 == null) {
                                                            list5 = EmptyList.f87280a;
                                                        }
                                                        List list18 = list5;
                                                        eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar2.b.getF87262a();
                                                        if (eVar != null) {
                                                            boolValueOf = Boolean.valueOf(eVar.f26628a);
                                                        } else {
                                                            boolValueOf = null;
                                                        }
                                                        q1Var = new q1(list17, list18, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar2.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar2.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar2.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar2.f26550f.getF87262a()).f26624a);
                                                        if (q1Var == coroutineSingletons15) {
                                                            return coroutineSingletons15;
                                                        }
                                                        com.swiggy.app.core.deviceid.lib.info.r rVar15 = rVar6;
                                                        a0Var8 = a0Var7;
                                                        rVar7 = rVar15;
                                                        coroutineSingletons = coroutineSingletons15;
                                                        g0Var7 = g0Var6;
                                                        j0Var6 = j0Var5;
                                                        m0Var6 = m0Var5;
                                                        p0Var6 = p0Var5;
                                                        y0Var7 = y0Var6;
                                                        e1Var4 = e1Var3;
                                                        n1Var3 = n1Var2;
                                                        k1Var3 = k1Var2;
                                                        lVar9 = lVar8;
                                                        map21 = map20;
                                                        obj4 = q1Var;
                                                        dVar9 = dVar8;
                                                        q1Var2 = (q1) obj4;
                                                        j7 = j6;
                                                        n nVar2 = dVar9.f26378m;
                                                        deviceIdFactory$get$1.f26337a = dVar9;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map21;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar9;
                                                        deviceIdFactory$get$1.f26341f = rVar7;
                                                        deviceIdFactory$get$1.f26342g = g0Var7;
                                                        deviceIdFactory$get$1.f26343h = j0Var6;
                                                        deviceIdFactory$get$1.f26344i = m0Var6;
                                                        deviceIdFactory$get$1.f26345j = p0Var6;
                                                        deviceIdFactory$get$1.f26346k = y0Var7;
                                                        deviceIdFactory$get$1.f26347l = e1Var4;
                                                        deviceIdFactory$get$1.f26348m = k1Var3;
                                                        deviceIdFactory$get$1.n = n1Var3;
                                                        deviceIdFactory$get$1.o = q1Var2;
                                                        dVar10 = dVar9;
                                                        deviceIdFactory$get$1.v = j7;
                                                        deviceIdFactory$get$1.y = 13;
                                                        manufacturerNameSignal = (ManufacturerNameSignal) nVar2.f26552c.getF87262a();
                                                        if (manufacturerNameSignal != null) {
                                                            value25 = manufacturerNameSignal.getValue();
                                                        } else {
                                                            value25 = null;
                                                        }
                                                        modelNameSignal = (ModelNameSignal) nVar2.b.getF87262a();
                                                        if (modelNameSignal != null) {
                                                            value26 = modelNameSignal.getValue();
                                                        } else {
                                                            value26 = null;
                                                        }
                                                        String str14 = Build.PRODUCT;
                                                        String str15 = Build.BRAND;
                                                        androidVersionSignal = (AndroidVersionSignal) nVar2.f26551a.getF87262a();
                                                        if (androidVersionSignal != null) {
                                                            value27 = androidVersionSignal.getValue();
                                                        } else {
                                                            value27 = null;
                                                        }
                                                        sdkVersionSignal = (SdkVersionSignal) nVar2.f26554e.getF87262a();
                                                        if (sdkVersionSignal != null) {
                                                            value28 = sdkVersionSignal.getValue();
                                                        } else {
                                                            value28 = null;
                                                        }
                                                        String str16 = Build.BOARD;
                                                        String str17 = Build.DEVICE;
                                                        String str18 = Build.FINGERPRINT;
                                                        kernelVersionSignal = (KernelVersionSignal) nVar2.f26553d.getF87262a();
                                                        if (kernelVersionSignal != null) {
                                                            value29 = kernelVersionSignal.getValue();
                                                        } else {
                                                            value29 = null;
                                                        }
                                                        String str19 = Build.ID;
                                                        t1Var = new t1(value25, value26, value27, value28, value29);
                                                        coroutineSingletons2 = coroutineSingletons;
                                                        if (t1Var == coroutineSingletons2) {
                                                            return coroutineSingletons2;
                                                        }
                                                        coroutineSingletons3 = coroutineSingletons2;
                                                        lVar10 = lVar9;
                                                        rVar8 = rVar7;
                                                        q1Var3 = q1Var2;
                                                        obj5 = t1Var;
                                                        j0Var7 = j0Var6;
                                                        m0Var7 = m0Var6;
                                                        p0Var7 = p0Var6;
                                                        y0Var8 = y0Var7;
                                                        e1Var5 = e1Var4;
                                                        n1Var4 = n1Var3;
                                                        k1Var4 = k1Var3;
                                                        t1Var2 = (t1) obj5;
                                                        o oVar3 = dVar10.n;
                                                        deviceIdFactory$get$1.f26337a = dVar10;
                                                        dVar11 = dVar10;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map21;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar10;
                                                        deviceIdFactory$get$1.f26341f = rVar8;
                                                        deviceIdFactory$get$1.f26342g = g0Var7;
                                                        deviceIdFactory$get$1.f26343h = j0Var7;
                                                        deviceIdFactory$get$1.f26344i = m0Var7;
                                                        deviceIdFactory$get$1.f26345j = p0Var7;
                                                        deviceIdFactory$get$1.f26346k = y0Var8;
                                                        deviceIdFactory$get$1.f26347l = e1Var5;
                                                        deviceIdFactory$get$1.f26348m = k1Var4;
                                                        deviceIdFactory$get$1.n = n1Var4;
                                                        deviceIdFactory$get$1.o = q1Var3;
                                                        deviceIdFactory$get$1.p = t1Var2;
                                                        lVar11 = lVar10;
                                                        j0Var8 = j0Var7;
                                                        deviceIdFactory$get$1.v = j7;
                                                        deviceIdFactory$get$1.y = 14;
                                                        String str20 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar3.f26555a.getF87262a()).f26612a;
                                                        String str21 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar3.f26557d.getF87262a()).f26617a;
                                                        int i4 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar3.b.getF87262a()).f26613a;
                                                        String str110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar3.f26556c.getF87262a()).f26614a;
                                                        boolean z2 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar3.f26558e.getF87262a()).f26610a;
                                                        long j15 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar3.f26559f.getF87262a()).f26611a;
                                                        String str111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar3.f26560g.getF87262a()).f26615a;
                                                        String str112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar3.f26562i.getF87262a()).f26616a;
                                                        String str113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar3.f26561h.getF87262a()).f26618a;
                                                        applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar3.f26563j.getF87262a();
                                                        if (applicationsDetailedListSignal != null) {
                                                            q1Var4 = q1Var3;
                                                            rVar9 = rVar8;
                                                            list6 = EmptyList.f87280a;
                                                        } else {
                                                            q1Var4 = q1Var3;
                                                            rVar9 = rVar8;
                                                            list6 = EmptyList.f87280a;
                                                        }
                                                        w1Var = new w1(str20, str21, str110, i4, z2, j15, str111, str112, str113, list6);
                                                        coroutineSingletons4 = coroutineSingletons3;
                                                        if (w1Var == coroutineSingletons4) {
                                                            return coroutineSingletons4;
                                                        }
                                                        coroutineSingletons5 = coroutineSingletons4;
                                                        j0Var9 = j0Var8;
                                                        y0Var9 = y0Var8;
                                                        p0Var8 = p0Var7;
                                                        m0Var8 = m0Var7;
                                                        lVar12 = lVar11;
                                                        n1Var5 = n1Var4;
                                                        k1Var5 = k1Var4;
                                                        e1Var6 = e1Var5;
                                                        g0Var8 = g0Var7;
                                                        q1Var5 = q1Var4;
                                                        obj6 = w1Var;
                                                        t1Var3 = t1Var2;
                                                        dVar12 = dVar11;
                                                        rVar10 = rVar9;
                                                        w1Var2 = (w1) obj6;
                                                        p pVar2 = dVar12.o;
                                                        deviceIdFactory$get$1.f26337a = dVar12;
                                                        dVar13 = dVar12;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map21;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar12;
                                                        deviceIdFactory$get$1.f26341f = rVar10;
                                                        deviceIdFactory$get$1.f26342g = g0Var8;
                                                        deviceIdFactory$get$1.f26343h = j0Var9;
                                                        deviceIdFactory$get$1.f26344i = m0Var8;
                                                        deviceIdFactory$get$1.f26345j = p0Var8;
                                                        deviceIdFactory$get$1.f26346k = y0Var9;
                                                        deviceIdFactory$get$1.f26347l = e1Var6;
                                                        deviceIdFactory$get$1.f26348m = k1Var5;
                                                        deviceIdFactory$get$1.n = n1Var5;
                                                        deviceIdFactory$get$1.o = q1Var5;
                                                        deviceIdFactory$get$1.p = t1Var3;
                                                        deviceIdFactory$get$1.q = w1Var2;
                                                        j0Var10 = j0Var9;
                                                        deviceIdFactory$get$1.v = j7;
                                                        deviceIdFactory$get$1.y = 15;
                                                        Float fValueOf2 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar2.b.getF87262a()).f26632a);
                                                        Integer numValueOf3 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar2.f26566d.getF87262a()).f26631a);
                                                        Lazy lazy4 = pVar2.f26565c;
                                                        z1Var = new z1(fValueOf2, numValueOf3, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy4.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy4.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar2.f26564a.getF87262a()).f26630a));
                                                        coroutineSingletons6 = coroutineSingletons5;
                                                        if (z1Var == coroutineSingletons6) {
                                                            return coroutineSingletons6;
                                                        }
                                                        w1Var3 = w1Var2;
                                                        obj7 = z1Var;
                                                        dVar14 = dVar13;
                                                        p0 p0Var15 = p0Var8;
                                                        y0Var10 = y0Var9;
                                                        e1Var7 = e1Var6;
                                                        k1Var6 = k1Var5;
                                                        n1Var6 = n1Var5;
                                                        q1Var6 = q1Var5;
                                                        t1Var4 = t1Var3;
                                                        g0Var9 = g0Var8;
                                                        p0Var9 = p0Var15;
                                                        coroutineSingletons7 = coroutineSingletons6;
                                                        m0Var9 = m0Var8;
                                                        j0Var11 = j0Var10;
                                                        z1Var2 = (z1) obj7;
                                                        q qVar3 = dVar14.p;
                                                        deviceIdFactory$get$1.f26337a = dVar14;
                                                        dVar15 = dVar14;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map21;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar12;
                                                        deviceIdFactory$get$1.f26341f = rVar10;
                                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                                        deviceIdFactory$get$1.f26344i = m0Var9;
                                                        deviceIdFactory$get$1.f26345j = p0Var9;
                                                        deviceIdFactory$get$1.f26346k = y0Var10;
                                                        deviceIdFactory$get$1.f26347l = e1Var7;
                                                        deviceIdFactory$get$1.f26348m = k1Var6;
                                                        deviceIdFactory$get$1.n = n1Var6;
                                                        deviceIdFactory$get$1.o = q1Var6;
                                                        deviceIdFactory$get$1.p = t1Var4;
                                                        w1Var4 = w1Var3;
                                                        deviceIdFactory$get$1.q = w1Var4;
                                                        m0Var10 = m0Var9;
                                                        deviceIdFactory$get$1.r = z1Var2;
                                                        deviceIdFactory$get$1.v = j7;
                                                        deviceIdFactory$get$1.y = 16;
                                                        Boolean boolValueOf3 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar3.f26567a.getF87262a()).f26634a);
                                                        sensorsSignal = (SensorsSignal) qVar3.b.getF87262a();
                                                        if (sensorsSignal != null) {
                                                            arrayList5 = EmptyList.f87280a;
                                                        } else {
                                                            arrayList5 = EmptyList.f87280a;
                                                        }
                                                        f2Var = new f2(boolValueOf3, arrayList5);
                                                        coroutineSingletons8 = coroutineSingletons7;
                                                        if (f2Var == coroutineSingletons8) {
                                                            return coroutineSingletons8;
                                                        }
                                                        coroutineSingletons9 = coroutineSingletons8;
                                                        q1Var7 = q1Var6;
                                                        n1Var7 = n1Var6;
                                                        k1Var7 = k1Var6;
                                                        e1Var8 = e1Var7;
                                                        p0Var10 = p0Var9;
                                                        t1Var5 = t1Var4;
                                                        m0Var11 = m0Var10;
                                                        y0Var11 = y0Var10;
                                                        z1Var3 = z1Var2;
                                                        obj8 = f2Var;
                                                        dVar16 = dVar15;
                                                        w1Var5 = w1Var4;
                                                        f2Var2 = (f2) obj8;
                                                        r rVar16 = dVar16.q;
                                                        deviceIdFactory$get$1.f26337a = dVar16;
                                                        dVar17 = dVar16;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map21;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar12;
                                                        deviceIdFactory$get$1.f26341f = rVar10;
                                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                                        deviceIdFactory$get$1.f26344i = m0Var11;
                                                        deviceIdFactory$get$1.f26345j = p0Var10;
                                                        deviceIdFactory$get$1.f26346k = y0Var11;
                                                        deviceIdFactory$get$1.f26347l = e1Var8;
                                                        deviceIdFactory$get$1.f26348m = k1Var7;
                                                        deviceIdFactory$get$1.n = n1Var7;
                                                        deviceIdFactory$get$1.o = q1Var7;
                                                        deviceIdFactory$get$1.p = t1Var5;
                                                        w1Var6 = w1Var5;
                                                        deviceIdFactory$get$1.q = w1Var6;
                                                        e1Var9 = e1Var8;
                                                        deviceIdFactory$get$1.r = z1Var3;
                                                        deviceIdFactory$get$1.s = f2Var2;
                                                        deviceIdFactory$get$1.v = j7;
                                                        deviceIdFactory$get$1.y = 17;
                                                        accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar16.f26568a.getF87262a();
                                                        if (accessibilityEnabledSignal != null) {
                                                            value32 = accessibilityEnabledSignal.getValue();
                                                        } else {
                                                            value32 = null;
                                                        }
                                                        adbEnabledSignal = (AdbEnabledSignal) rVar16.b.getF87262a();
                                                        if (adbEnabledSignal != null) {
                                                            value33 = adbEnabledSignal.getValue();
                                                        } else {
                                                            value33 = null;
                                                        }
                                                        alarmAlertPathSignal = (AlarmAlertPathSignal) rVar16.f26569c.getF87262a();
                                                        if (alarmAlertPathSignal != null) {
                                                            value34 = alarmAlertPathSignal.getValue();
                                                        } else {
                                                            value34 = null;
                                                        }
                                                        dateFormatSignal = (DateFormatSignal) rVar16.f26570d.getF87262a();
                                                        if (dateFormatSignal != null) {
                                                            value35 = dateFormatSignal.getValue();
                                                        } else {
                                                            value35 = null;
                                                        }
                                                        defaultInputMethodSignal = (DefaultInputMethodSignal) rVar16.f26571e.getF87262a();
                                                        if (defaultInputMethodSignal != null) {
                                                            value36 = defaultInputMethodSignal.getValue();
                                                        } else {
                                                            value36 = null;
                                                        }
                                                        developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar16.f26572f.getF87262a();
                                                        if (developmentSettingsEnabledSignal != null) {
                                                            value37 = developmentSettingsEnabledSignal.getValue();
                                                        } else {
                                                            value37 = null;
                                                        }
                                                        endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar16.f26573g.getF87262a();
                                                        if (endButtonBehaviourSignal != null) {
                                                            value38 = endButtonBehaviourSignal.getValue();
                                                        } else {
                                                            value38 = null;
                                                        }
                                                        fontScaleSignal = (FontScaleSignal) rVar16.f26574h.getF87262a();
                                                        if (fontScaleSignal != null) {
                                                            fG = null;
                                                        } else {
                                                            fG = null;
                                                        }
                                                        screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar16.f26575i.getF87262a();
                                                        if (screenOffTimeoutSignal != null) {
                                                            lS0 = null;
                                                        } else {
                                                            lS0 = null;
                                                        }
                                                        touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar16.f26576j.getF87262a();
                                                        if (touchExplorationEnabledSignal != null) {
                                                            value39 = touchExplorationEnabledSignal.getValue();
                                                        } else {
                                                            value39 = null;
                                                        }
                                                        transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar16.f26577k.getF87262a();
                                                        if (transitionAnimationScaleSignal != null) {
                                                            fG2 = null;
                                                        } else {
                                                            fG2 = null;
                                                        }
                                                        windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar16.f26578l.getF87262a();
                                                        if (windowAnimationScaleSignal != null) {
                                                            fG3 = null;
                                                        } else {
                                                            fG3 = null;
                                                        }
                                                        i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                                        coroutineSingletons10 = coroutineSingletons9;
                                                        if (i2Var == coroutineSingletons10) {
                                                            return coroutineSingletons10;
                                                        }
                                                        j8 = j7;
                                                        z1Var4 = z1Var3;
                                                        f2Var3 = f2Var2;
                                                        coroutineSingletons11 = coroutineSingletons10;
                                                        obj9 = i2Var;
                                                        k1Var8 = k1Var7;
                                                        m0Var12 = m0Var11;
                                                        p0Var11 = p0Var10;
                                                        dVar18 = dVar17;
                                                        n1Var8 = n1Var7;
                                                        y0Var12 = y0Var11;
                                                        e1Var10 = e1Var9;
                                                        w1Var7 = w1Var6;
                                                        q1Var8 = q1Var7;
                                                        t1Var6 = t1Var5;
                                                        j9 = j8;
                                                        i2Var2 = (i2) obj9;
                                                        s sVar2 = dVar18.r;
                                                        deviceIdFactory$get$1.f26337a = dVar18;
                                                        dVar19 = dVar18;
                                                        deviceIdFactory$get$1.b = map19;
                                                        deviceIdFactory$get$1.f26338c = map21;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar12;
                                                        deviceIdFactory$get$1.f26341f = rVar10;
                                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                                        deviceIdFactory$get$1.f26344i = m0Var12;
                                                        deviceIdFactory$get$1.f26345j = p0Var11;
                                                        deviceIdFactory$get$1.f26346k = y0Var12;
                                                        deviceIdFactory$get$1.f26347l = e1Var10;
                                                        deviceIdFactory$get$1.f26348m = k1Var8;
                                                        deviceIdFactory$get$1.n = n1Var8;
                                                        deviceIdFactory$get$1.o = q1Var8;
                                                        deviceIdFactory$get$1.p = t1Var6;
                                                        w1 w1Var12 = w1Var7;
                                                        deviceIdFactory$get$1.q = w1Var12;
                                                        k1Var9 = k1Var8;
                                                        deviceIdFactory$get$1.r = z1Var4;
                                                        deviceIdFactory$get$1.s = f2Var3;
                                                        deviceIdFactory$get$1.t = i2Var2;
                                                        w1Var8 = w1Var12;
                                                        deviceIdFactory$get$1.v = j9;
                                                        deviceIdFactory$get$1.y = 18;
                                                        sVar2.getClass();
                                                        coroutineSingletons12 = coroutineSingletons11;
                                                        rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar2.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar2.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar2.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar2.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar2.f26582e.getF87262a()).f26638a);
                                                        if (rVar12 == coroutineSingletons12) {
                                                            return coroutineSingletons12;
                                                        }
                                                        map22 = map19;
                                                        map23 = map21;
                                                        p0Var12 = p0Var11;
                                                        n1Var9 = n1Var8;
                                                        k1Var10 = k1Var9;
                                                        f2Var4 = f2Var3;
                                                        i2Var3 = i2Var2;
                                                        coroutineSingletons13 = coroutineSingletons12;
                                                        q1Var9 = q1Var8;
                                                        dVar20 = dVar19;
                                                        z1Var5 = z1Var4;
                                                        j10 = j9;
                                                        l2Var = (l2) rVar12;
                                                        com.swiggy.app.core.deviceid.lib.infoproviders.h hVar2 = dVar20.s;
                                                        deviceIdFactory$get$1.f26337a = dVar20;
                                                        dVar21 = dVar20;
                                                        deviceIdFactory$get$1.b = map22;
                                                        deviceIdFactory$get$1.f26338c = map23;
                                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                                        deviceIdFactory$get$1.f26340e = lVar12;
                                                        deviceIdFactory$get$1.f26341f = rVar10;
                                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                                        deviceIdFactory$get$1.f26344i = m0Var12;
                                                        deviceIdFactory$get$1.f26345j = p0Var12;
                                                        deviceIdFactory$get$1.f26346k = y0Var12;
                                                        deviceIdFactory$get$1.f26347l = e1Var10;
                                                        deviceIdFactory$get$1.f26348m = k1Var10;
                                                        deviceIdFactory$get$1.n = n1Var9;
                                                        deviceIdFactory$get$1.o = q1Var9;
                                                        deviceIdFactory$get$1.p = t1Var6;
                                                        w1Var9 = w1Var8;
                                                        deviceIdFactory$get$1.q = w1Var9;
                                                        q1Var10 = q1Var9;
                                                        deviceIdFactory$get$1.r = z1Var5;
                                                        deviceIdFactory$get$1.s = f2Var4;
                                                        deviceIdFactory$get$1.t = i2Var3;
                                                        deviceIdFactory$get$1.u = l2Var;
                                                        t1Var7 = t1Var6;
                                                        j11 = j10;
                                                        deviceIdFactory$get$1.v = j11;
                                                        deviceIdFactory$get$1.y = 19;
                                                        rVar12 = hVar2.a(deviceIdFactory$get$1);
                                                        coroutineSingletons14 = coroutineSingletons13;
                                                        if (rVar12 == coroutineSingletons14) {
                                                            return coroutineSingletons14;
                                                        }
                                                        map24 = map23;
                                                        l2Var2 = l2Var;
                                                        lVar13 = lVar12;
                                                        rVar11 = rVar10;
                                                        n1Var10 = n1Var9;
                                                        k1Var11 = k1Var10;
                                                        j0Var12 = j0Var11;
                                                        g0Var10 = g0Var9;
                                                        e1Var11 = e1Var10;
                                                        y0Var13 = y0Var12;
                                                        m0Var13 = m0Var12;
                                                        p0Var13 = p0Var12;
                                                        a0Var9 = a0Var8;
                                                        i2Var4 = i2Var3;
                                                        map25 = map22;
                                                        f2Var5 = f2Var4;
                                                        z1Var6 = z1Var5;
                                                        q1Var11 = q1Var10;
                                                        dVar22 = dVar21;
                                                        t1Var8 = t1Var7;
                                                        w1Var10 = w1Var9;
                                                        return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 2:
                j3 = deviceIdFactory$get$1.v;
                a0 a0Var11 = deviceIdFactory$get$1.f26339d;
                Map map27 = deviceIdFactory$get$1.f26338c;
                Map map28 = deviceIdFactory$get$1.b;
                d dVar27 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                dVar = dVar27;
                map5 = map28;
                map6 = map27;
                a0Var2 = a0Var11;
                lVar2 = (com.swiggy.app.core.deviceid.lib.info.l) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.b bVar5 = dVar.b;
                deviceIdFactory$get$1.f26337a = dVar;
                deviceIdFactory$get$1.b = map5;
                deviceIdFactory$get$1.f26338c = map6;
                deviceIdFactory$get$1.f26339d = a0Var2;
                deviceIdFactory$get$1.f26340e = lVar2;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 3;
                cameraListSignal = (CameraListSignal) bVar5.f26524a.getF87262a();
                if (cameraListSignal != null) {
                    arrayList2 = EmptyList.f87280a;
                } else {
                    arrayList2 = EmptyList.f87280a;
                }
                rVar12 = new com.swiggy.app.core.deviceid.lib.info.r(arrayList2);
                if (rVar12 != coroutineSingletons15) {
                    rVar = (com.swiggy.app.core.deviceid.lib.info.r) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.d dVar28 = dVar.f26369d;
                    deviceIdFactory$get$1.f26337a = dVar;
                    deviceIdFactory$get$1.b = map5;
                    deviceIdFactory$get$1.f26338c = map6;
                    deviceIdFactory$get$1.f26339d = a0Var2;
                    deviceIdFactory$get$1.f26340e = lVar2;
                    deviceIdFactory$get$1.f26341f = rVar;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 4;
                    Lazy lazy5 = dVar28.f26527c;
                    abiTypeSignal = (AbiTypeSignal) dVar28.f26526a.getF87262a();
                    if (abiTypeSignal != null) {
                        value5 = abiTypeSignal.getValue();
                    } else {
                        value5 = null;
                    }
                    coresCountSignal = (CoresCountSignal) dVar28.b.getF87262a();
                    if (coresCountSignal != null) {
                        value6 = coresCountSignal.getValue();
                    } else {
                        value6 = null;
                    }
                    procCpuInfoV2Signal = (ProcCpuInfoV2Signal) lazy5.getF87262a();
                    if (procCpuInfoV2Signal != null) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = kotlin.collections.p0.c();
                    }
                    procCpuInfoV2Signal2 = (ProcCpuInfoV2Signal) lazy5.getF87262a();
                    if (procCpuInfoV2Signal2 != null) {
                        arrayList3 = EmptyList.f87280a;
                    } else {
                        arrayList3 = EmptyList.f87280a;
                    }
                    g0Var = new g0(value5, value6, mapC, arrayList3);
                    if (g0Var != coroutineSingletons15) {
                        map7 = map5;
                        dVar2 = dVar;
                        a0Var3 = a0Var2;
                        map8 = map6;
                        lVar3 = lVar2;
                        rVar2 = rVar;
                        rVar12 = g0Var;
                        g0Var2 = (g0) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.e eVar4 = dVar2.f26370e;
                        deviceIdFactory$get$1.f26337a = dVar2;
                        deviceIdFactory$get$1.b = map7;
                        deviceIdFactory$get$1.f26338c = map8;
                        deviceIdFactory$get$1.f26339d = a0Var3;
                        deviceIdFactory$get$1.f26340e = lVar3;
                        deviceIdFactory$get$1.f26341f = rVar2;
                        deviceIdFactory$get$1.f26342g = g0Var2;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 5;
                        eVar4.getClass();
                        availableLocalesSignal = (AvailableLocalesSignal) eVar4.f26528a.getF87262a();
                        if (availableLocalesSignal != null) {
                            value9 = EmptyList.f87280a;
                        } else {
                            value9 = EmptyList.f87280a;
                        }
                        List<? extends String> list19 = value9;
                        defaultLanguageSignal = (DefaultLanguageSignal) eVar4.f26529c.getF87262a();
                        if (defaultLanguageSignal != null) {
                            value10 = defaultLanguageSignal.getValue();
                        } else {
                            value10 = null;
                        }
                        regionCountrySignal = (RegionCountrySignal) eVar4.b.getF87262a();
                        if (regionCountrySignal != null) {
                            value11 = regionCountrySignal.getValue();
                        } else {
                            value11 = null;
                        }
                        ringtoneSourceSignal = (RingtoneSourceSignal) eVar4.f26530d.getF87262a();
                        if (ringtoneSourceSignal != null) {
                            value12 = ringtoneSourceSignal.getValue();
                        } else {
                            value12 = null;
                        }
                        timezoneSignal = (TimezoneSignal) eVar4.f26531e.getF87262a();
                        if (timezoneSignal != null) {
                            value13 = timezoneSignal.getValue();
                        } else {
                            value13 = null;
                        }
                        rVar12 = new j0(list19, value10, value11, value12, value13);
                        if (rVar12 != coroutineSingletons15) {
                            j0Var = (j0) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.f fVar3 = dVar2.f26371f;
                            deviceIdFactory$get$1.f26337a = dVar2;
                            deviceIdFactory$get$1.b = map7;
                            deviceIdFactory$get$1.f26338c = map8;
                            deviceIdFactory$get$1.f26339d = a0Var3;
                            deviceIdFactory$get$1.f26340e = lVar3;
                            deviceIdFactory$get$1.f26341f = rVar2;
                            deviceIdFactory$get$1.f26342g = g0Var2;
                            deviceIdFactory$get$1.f26343h = j0Var;
                            deviceIdFactory$get$1.v = j3;
                            deviceIdFactory$get$1.y = 6;
                            fVar3.getClass();
                            encryptionStatusSignal = (EncryptionStatusSignal) fVar3.f26532a.getF87262a();
                            if (encryptionStatusSignal != null) {
                                value14 = encryptionStatusSignal.getValue();
                            } else {
                                value14 = null;
                            }
                            isPinSecurityEnabledSignal = (IsPinSecurityEnabledSignal) fVar3.b.getF87262a();
                            if (isPinSecurityEnabledSignal != null) {
                                value15 = isPinSecurityEnabledSignal.getValue();
                            } else {
                                value15 = null;
                            }
                            securityProvidersSignal = (SecurityProvidersSignal) fVar3.f26533c.getF87262a();
                            if (securityProvidersSignal != null) {
                                mapC2 = kotlin.collections.p0.c();
                            } else {
                                mapC2 = kotlin.collections.p0.c();
                            }
                            m0Var = new m0(value14, value15, mapC2);
                            if (m0Var != coroutineSingletons15) {
                                map9 = map7;
                                a0Var4 = a0Var3;
                                rVar3 = rVar2;
                                j0Var2 = j0Var;
                                rVar12 = m0Var;
                                dVar3 = dVar2;
                                map10 = map8;
                                lVar4 = lVar3;
                                g0Var3 = g0Var2;
                                m0Var2 = (m0) rVar12;
                                com.swiggy.app.core.deviceid.lib.infoproviders.g gVar3 = dVar3.f26372g;
                                deviceIdFactory$get$1.f26337a = dVar3;
                                deviceIdFactory$get$1.b = map9;
                                deviceIdFactory$get$1.f26338c = map10;
                                deviceIdFactory$get$1.f26339d = a0Var4;
                                deviceIdFactory$get$1.f26340e = lVar4;
                                deviceIdFactory$get$1.f26341f = rVar3;
                                deviceIdFactory$get$1.f26342g = g0Var3;
                                deviceIdFactory$get$1.f26343h = j0Var2;
                                deviceIdFactory$get$1.f26344i = m0Var2;
                                deviceIdFactory$get$1.v = j3;
                                deviceIdFactory$get$1.y = 7;
                                fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar3.f26534a.getF87262a();
                                if (fingerprintSensorStatusSignal != null) {
                                    value17 = fingerprintSensorStatusSignal.getValue();
                                } else {
                                    value17 = null;
                                }
                                p0Var = new p0(value17);
                                if (p0Var != coroutineSingletons15) {
                                    rVar12 = p0Var;
                                    p0Var2 = (p0) rVar12;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.i iVar3 = dVar3.f26373h;
                                    deviceIdFactory$get$1.f26337a = dVar3;
                                    deviceIdFactory$get$1.b = map9;
                                    deviceIdFactory$get$1.f26338c = map10;
                                    deviceIdFactory$get$1.f26339d = a0Var4;
                                    deviceIdFactory$get$1.f26340e = lVar4;
                                    deviceIdFactory$get$1.f26341f = rVar3;
                                    deviceIdFactory$get$1.f26342g = g0Var3;
                                    deviceIdFactory$get$1.f26343h = j0Var2;
                                    deviceIdFactory$get$1.f26344i = m0Var2;
                                    deviceIdFactory$get$1.f26345j = p0Var2;
                                    deviceIdFactory$get$1.v = j3;
                                    deviceIdFactory$get$1.y = 8;
                                    glesVersionSignal = (GlesVersionSignal) iVar3.f26536a.getF87262a();
                                    if (glesVersionSignal != null) {
                                        value18 = glesVersionSignal.getValue();
                                    } else {
                                        value18 = null;
                                    }
                                    y0Var = new y0(value18);
                                    if (y0Var != coroutineSingletons15) {
                                        map11 = map9;
                                        a0Var5 = a0Var4;
                                        rVar4 = rVar3;
                                        j0Var3 = j0Var2;
                                        p0Var3 = p0Var2;
                                        rVar12 = y0Var;
                                        dVar4 = dVar3;
                                        map12 = map10;
                                        lVar5 = lVar4;
                                        g0Var4 = g0Var3;
                                        m0Var3 = m0Var2;
                                        y0Var2 = (y0) rVar12;
                                        com.swiggy.app.core.deviceid.lib.infoproviders.j jVar3 = dVar4.f26374i;
                                        deviceIdFactory$get$1.f26337a = dVar4;
                                        map13 = map12;
                                        deviceIdFactory$get$1.b = map11;
                                        deviceIdFactory$get$1.f26338c = map13;
                                        deviceIdFactory$get$1.f26339d = a0Var5;
                                        deviceIdFactory$get$1.f26340e = lVar5;
                                        deviceIdFactory$get$1.f26341f = rVar4;
                                        deviceIdFactory$get$1.f26342g = g0Var4;
                                        deviceIdFactory$get$1.f26343h = j0Var3;
                                        deviceIdFactory$get$1.f26344i = m0Var3;
                                        deviceIdFactory$get$1.f26345j = p0Var3;
                                        deviceIdFactory$get$1.f26346k = y0Var2;
                                        deviceIdFactory$get$1.v = j3;
                                        deviceIdFactory$get$1.y = 9;
                                        inputDevicesV2Signal = (InputDevicesV2Signal) jVar3.f26537a.getF87262a();
                                        if (inputDevicesV2Signal != null) {
                                            arrayList4 = EmptyList.f87280a;
                                        } else {
                                            arrayList4 = EmptyList.f87280a;
                                        }
                                        rVar12 = new e1(arrayList4);
                                        if (rVar12 != coroutineSingletons15) {
                                            map14 = map13;
                                            y0Var3 = y0Var2;
                                            j4 = j3;
                                            e1Var = (e1) rVar12;
                                            map15 = map14;
                                            com.swiggy.app.core.deviceid.lib.infoproviders.k kVar3 = dVar4.f26375j;
                                            deviceIdFactory$get$1.f26337a = dVar4;
                                            map16 = map11;
                                            deviceIdFactory$get$1.b = map16;
                                            deviceIdFactory$get$1.f26338c = map15;
                                            deviceIdFactory$get$1.f26339d = a0Var5;
                                            deviceIdFactory$get$1.f26340e = lVar5;
                                            deviceIdFactory$get$1.f26341f = rVar4;
                                            deviceIdFactory$get$1.f26342g = g0Var4;
                                            deviceIdFactory$get$1.f26343h = j0Var3;
                                            deviceIdFactory$get$1.f26344i = m0Var3;
                                            deviceIdFactory$get$1.f26345j = p0Var3;
                                            deviceIdFactory$get$1.f26346k = y0Var3;
                                            deviceIdFactory$get$1.f26347l = e1Var;
                                            deviceIdFactory$get$1.v = j4;
                                            deviceIdFactory$get$1.y = 10;
                                            y0Var4 = y0Var3;
                                            k1Var = new k1(kVar3.f26538a, kVar3.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar3.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar3.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar3.f26541e.getF87262a()).f26623a));
                                            if (k1Var != coroutineSingletons15) {
                                                map17 = map15;
                                                obj2 = k1Var;
                                                dVar5 = dVar4;
                                                map18 = map16;
                                                rVar5 = rVar4;
                                                lVar6 = lVar5;
                                                m0Var4 = m0Var3;
                                                j0Var4 = j0Var3;
                                                y0Var5 = y0Var4;
                                                long j16 = j4;
                                                e1Var2 = e1Var;
                                                a0Var6 = a0Var5;
                                                g0Var5 = g0Var4;
                                                p0Var4 = p0Var3;
                                                j5 = j16;
                                                k1Var2 = (k1) obj2;
                                                map19 = map18;
                                                com.swiggy.app.core.deviceid.lib.infoproviders.l lVar16 = dVar5.f26376k;
                                                deviceIdFactory$get$1.f26337a = dVar5;
                                                dVar6 = dVar5;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map17;
                                                deviceIdFactory$get$1.f26339d = a0Var6;
                                                deviceIdFactory$get$1.f26340e = lVar6;
                                                deviceIdFactory$get$1.f26341f = rVar5;
                                                deviceIdFactory$get$1.f26342g = g0Var5;
                                                deviceIdFactory$get$1.f26343h = j0Var4;
                                                deviceIdFactory$get$1.f26344i = m0Var4;
                                                deviceIdFactory$get$1.f26345j = p0Var4;
                                                deviceIdFactory$get$1.f26346k = y0Var5;
                                                deviceIdFactory$get$1.f26347l = e1Var2;
                                                deviceIdFactory$get$1.f26348m = k1Var2;
                                                deviceIdFactory$get$1.v = j5;
                                                deviceIdFactory$get$1.y = 11;
                                                totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar16.f26544d.getF87262a();
                                                if (totalExternalStorageSpaceSignal != null) {
                                                    value20 = totalExternalStorageSpaceSignal.getValue();
                                                } else {
                                                    value20 = null;
                                                }
                                                freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar16.f26545e.getF87262a();
                                                if (freeExternalStorageSpaceSignal != null) {
                                                    value21 = freeExternalStorageSpaceSignal.getValue();
                                                } else {
                                                    value21 = null;
                                                }
                                                totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar16.b.getF87262a();
                                                if (totalInternalStorageSpaceSignal != null) {
                                                    value22 = totalInternalStorageSpaceSignal.getValue();
                                                } else {
                                                    value22 = null;
                                                }
                                                freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar16.f26543c.getF87262a();
                                                if (freeInternalStorageSpaceSignal != null) {
                                                    value23 = freeInternalStorageSpaceSignal.getValue();
                                                } else {
                                                    value23 = null;
                                                }
                                                totalRamSignal = (TotalRamSignal) lVar16.f26542a.getF87262a();
                                                if (totalRamSignal != null) {
                                                    value24 = totalRamSignal.getValue();
                                                } else {
                                                    value24 = null;
                                                }
                                                n1Var = new n1(value20, value21, value22, value23, value24);
                                                if (n1Var != coroutineSingletons15) {
                                                    map20 = map17;
                                                    obj3 = n1Var;
                                                    rVar6 = rVar5;
                                                    dVar7 = dVar6;
                                                    j0Var5 = j0Var4;
                                                    p0Var5 = p0Var4;
                                                    e1 e1Var14 = e1Var2;
                                                    a0Var7 = a0Var6;
                                                    lVar7 = lVar6;
                                                    g0Var6 = g0Var5;
                                                    m0Var5 = m0Var4;
                                                    y0Var6 = y0Var5;
                                                    j6 = j5;
                                                    e1Var3 = e1Var14;
                                                    n1Var2 = (n1) obj3;
                                                    m mVar3 = dVar7.f26377l;
                                                    deviceIdFactory$get$1.f26337a = dVar7;
                                                    dVar8 = dVar7;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map20;
                                                    deviceIdFactory$get$1.f26339d = a0Var7;
                                                    deviceIdFactory$get$1.f26340e = lVar7;
                                                    deviceIdFactory$get$1.f26341f = rVar6;
                                                    deviceIdFactory$get$1.f26342g = g0Var6;
                                                    deviceIdFactory$get$1.f26343h = j0Var5;
                                                    deviceIdFactory$get$1.f26344i = m0Var5;
                                                    deviceIdFactory$get$1.f26345j = p0Var5;
                                                    deviceIdFactory$get$1.f26346k = y0Var6;
                                                    deviceIdFactory$get$1.f26347l = e1Var3;
                                                    deviceIdFactory$get$1.f26348m = k1Var2;
                                                    deviceIdFactory$get$1.n = n1Var2;
                                                    deviceIdFactory$get$1.v = j6;
                                                    deviceIdFactory$get$1.y = 12;
                                                    bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar3.f26546a.getF87262a();
                                                    if (bVar2 != null) {
                                                        list3 = EmptyList.f87280a;
                                                    } else {
                                                        list3 = EmptyList.f87280a;
                                                    }
                                                    lVar8 = lVar7;
                                                    list4 = (List) CollectionsKt.W(0, list3);
                                                    if (list4 == null) {
                                                        list4 = EmptyList.f87280a;
                                                    }
                                                    List list110 = list4;
                                                    list5 = (List) CollectionsKt.W(1, list3);
                                                    if (list5 == null) {
                                                        list5 = EmptyList.f87280a;
                                                    }
                                                    List list111 = list5;
                                                    eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar3.b.getF87262a();
                                                    if (eVar != null) {
                                                        boolValueOf = Boolean.valueOf(eVar.f26628a);
                                                    } else {
                                                        boolValueOf = null;
                                                    }
                                                    q1Var = new q1(list110, list111, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar3.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar3.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar3.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar3.f26550f.getF87262a()).f26624a);
                                                    if (q1Var == coroutineSingletons15) {
                                                        return coroutineSingletons15;
                                                    }
                                                    com.swiggy.app.core.deviceid.lib.info.r rVar17 = rVar6;
                                                    a0Var8 = a0Var7;
                                                    rVar7 = rVar17;
                                                    coroutineSingletons = coroutineSingletons15;
                                                    g0Var7 = g0Var6;
                                                    j0Var6 = j0Var5;
                                                    m0Var6 = m0Var5;
                                                    p0Var6 = p0Var5;
                                                    y0Var7 = y0Var6;
                                                    e1Var4 = e1Var3;
                                                    n1Var3 = n1Var2;
                                                    k1Var3 = k1Var2;
                                                    lVar9 = lVar8;
                                                    map21 = map20;
                                                    obj4 = q1Var;
                                                    dVar9 = dVar8;
                                                    q1Var2 = (q1) obj4;
                                                    j7 = j6;
                                                    n nVar3 = dVar9.f26378m;
                                                    deviceIdFactory$get$1.f26337a = dVar9;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map21;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar9;
                                                    deviceIdFactory$get$1.f26341f = rVar7;
                                                    deviceIdFactory$get$1.f26342g = g0Var7;
                                                    deviceIdFactory$get$1.f26343h = j0Var6;
                                                    deviceIdFactory$get$1.f26344i = m0Var6;
                                                    deviceIdFactory$get$1.f26345j = p0Var6;
                                                    deviceIdFactory$get$1.f26346k = y0Var7;
                                                    deviceIdFactory$get$1.f26347l = e1Var4;
                                                    deviceIdFactory$get$1.f26348m = k1Var3;
                                                    deviceIdFactory$get$1.n = n1Var3;
                                                    deviceIdFactory$get$1.o = q1Var2;
                                                    dVar10 = dVar9;
                                                    deviceIdFactory$get$1.v = j7;
                                                    deviceIdFactory$get$1.y = 13;
                                                    manufacturerNameSignal = (ManufacturerNameSignal) nVar3.f26552c.getF87262a();
                                                    if (manufacturerNameSignal != null) {
                                                        value25 = manufacturerNameSignal.getValue();
                                                    } else {
                                                        value25 = null;
                                                    }
                                                    modelNameSignal = (ModelNameSignal) nVar3.b.getF87262a();
                                                    if (modelNameSignal != null) {
                                                        value26 = modelNameSignal.getValue();
                                                    } else {
                                                        value26 = null;
                                                    }
                                                    String str114 = Build.PRODUCT;
                                                    String str115 = Build.BRAND;
                                                    androidVersionSignal = (AndroidVersionSignal) nVar3.f26551a.getF87262a();
                                                    if (androidVersionSignal != null) {
                                                        value27 = androidVersionSignal.getValue();
                                                    } else {
                                                        value27 = null;
                                                    }
                                                    sdkVersionSignal = (SdkVersionSignal) nVar3.f26554e.getF87262a();
                                                    if (sdkVersionSignal != null) {
                                                        value28 = sdkVersionSignal.getValue();
                                                    } else {
                                                        value28 = null;
                                                    }
                                                    String str116 = Build.BOARD;
                                                    String str117 = Build.DEVICE;
                                                    String str118 = Build.FINGERPRINT;
                                                    kernelVersionSignal = (KernelVersionSignal) nVar3.f26553d.getF87262a();
                                                    if (kernelVersionSignal != null) {
                                                        value29 = kernelVersionSignal.getValue();
                                                    } else {
                                                        value29 = null;
                                                    }
                                                    String str119 = Build.ID;
                                                    t1Var = new t1(value25, value26, value27, value28, value29);
                                                    coroutineSingletons2 = coroutineSingletons;
                                                    if (t1Var == coroutineSingletons2) {
                                                        return coroutineSingletons2;
                                                    }
                                                    coroutineSingletons3 = coroutineSingletons2;
                                                    lVar10 = lVar9;
                                                    rVar8 = rVar7;
                                                    q1Var3 = q1Var2;
                                                    obj5 = t1Var;
                                                    j0Var7 = j0Var6;
                                                    m0Var7 = m0Var6;
                                                    p0Var7 = p0Var6;
                                                    y0Var8 = y0Var7;
                                                    e1Var5 = e1Var4;
                                                    n1Var4 = n1Var3;
                                                    k1Var4 = k1Var3;
                                                    t1Var2 = (t1) obj5;
                                                    o oVar4 = dVar10.n;
                                                    deviceIdFactory$get$1.f26337a = dVar10;
                                                    dVar11 = dVar10;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map21;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar10;
                                                    deviceIdFactory$get$1.f26341f = rVar8;
                                                    deviceIdFactory$get$1.f26342g = g0Var7;
                                                    deviceIdFactory$get$1.f26343h = j0Var7;
                                                    deviceIdFactory$get$1.f26344i = m0Var7;
                                                    deviceIdFactory$get$1.f26345j = p0Var7;
                                                    deviceIdFactory$get$1.f26346k = y0Var8;
                                                    deviceIdFactory$get$1.f26347l = e1Var5;
                                                    deviceIdFactory$get$1.f26348m = k1Var4;
                                                    deviceIdFactory$get$1.n = n1Var4;
                                                    deviceIdFactory$get$1.o = q1Var3;
                                                    deviceIdFactory$get$1.p = t1Var2;
                                                    lVar11 = lVar10;
                                                    j0Var8 = j0Var7;
                                                    deviceIdFactory$get$1.v = j7;
                                                    deviceIdFactory$get$1.y = 14;
                                                    String str22 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar4.f26555a.getF87262a()).f26612a;
                                                    String str23 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar4.f26557d.getF87262a()).f26617a;
                                                    int i5 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar4.b.getF87262a()).f26613a;
                                                    String str1110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar4.f26556c.getF87262a()).f26614a;
                                                    boolean z3 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar4.f26558e.getF87262a()).f26610a;
                                                    long j17 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar4.f26559f.getF87262a()).f26611a;
                                                    String str1111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar4.f26560g.getF87262a()).f26615a;
                                                    String str1112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar4.f26562i.getF87262a()).f26616a;
                                                    String str1113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar4.f26561h.getF87262a()).f26618a;
                                                    applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar4.f26563j.getF87262a();
                                                    if (applicationsDetailedListSignal != null) {
                                                        q1Var4 = q1Var3;
                                                        rVar9 = rVar8;
                                                        list6 = EmptyList.f87280a;
                                                    } else {
                                                        q1Var4 = q1Var3;
                                                        rVar9 = rVar8;
                                                        list6 = EmptyList.f87280a;
                                                    }
                                                    w1Var = new w1(str22, str23, str1110, i5, z3, j17, str1111, str1112, str1113, list6);
                                                    coroutineSingletons4 = coroutineSingletons3;
                                                    if (w1Var == coroutineSingletons4) {
                                                        return coroutineSingletons4;
                                                    }
                                                    coroutineSingletons5 = coroutineSingletons4;
                                                    j0Var9 = j0Var8;
                                                    y0Var9 = y0Var8;
                                                    p0Var8 = p0Var7;
                                                    m0Var8 = m0Var7;
                                                    lVar12 = lVar11;
                                                    n1Var5 = n1Var4;
                                                    k1Var5 = k1Var4;
                                                    e1Var6 = e1Var5;
                                                    g0Var8 = g0Var7;
                                                    q1Var5 = q1Var4;
                                                    obj6 = w1Var;
                                                    t1Var3 = t1Var2;
                                                    dVar12 = dVar11;
                                                    rVar10 = rVar9;
                                                    w1Var2 = (w1) obj6;
                                                    p pVar3 = dVar12.o;
                                                    deviceIdFactory$get$1.f26337a = dVar12;
                                                    dVar13 = dVar12;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map21;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar12;
                                                    deviceIdFactory$get$1.f26341f = rVar10;
                                                    deviceIdFactory$get$1.f26342g = g0Var8;
                                                    deviceIdFactory$get$1.f26343h = j0Var9;
                                                    deviceIdFactory$get$1.f26344i = m0Var8;
                                                    deviceIdFactory$get$1.f26345j = p0Var8;
                                                    deviceIdFactory$get$1.f26346k = y0Var9;
                                                    deviceIdFactory$get$1.f26347l = e1Var6;
                                                    deviceIdFactory$get$1.f26348m = k1Var5;
                                                    deviceIdFactory$get$1.n = n1Var5;
                                                    deviceIdFactory$get$1.o = q1Var5;
                                                    deviceIdFactory$get$1.p = t1Var3;
                                                    deviceIdFactory$get$1.q = w1Var2;
                                                    j0Var10 = j0Var9;
                                                    deviceIdFactory$get$1.v = j7;
                                                    deviceIdFactory$get$1.y = 15;
                                                    Float fValueOf3 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar3.b.getF87262a()).f26632a);
                                                    Integer numValueOf4 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar3.f26566d.getF87262a()).f26631a);
                                                    Lazy lazy6 = pVar3.f26565c;
                                                    z1Var = new z1(fValueOf3, numValueOf4, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy6.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy6.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar3.f26564a.getF87262a()).f26630a));
                                                    coroutineSingletons6 = coroutineSingletons5;
                                                    if (z1Var == coroutineSingletons6) {
                                                        return coroutineSingletons6;
                                                    }
                                                    w1Var3 = w1Var2;
                                                    obj7 = z1Var;
                                                    dVar14 = dVar13;
                                                    p0 p0Var16 = p0Var8;
                                                    y0Var10 = y0Var9;
                                                    e1Var7 = e1Var6;
                                                    k1Var6 = k1Var5;
                                                    n1Var6 = n1Var5;
                                                    q1Var6 = q1Var5;
                                                    t1Var4 = t1Var3;
                                                    g0Var9 = g0Var8;
                                                    p0Var9 = p0Var16;
                                                    coroutineSingletons7 = coroutineSingletons6;
                                                    m0Var9 = m0Var8;
                                                    j0Var11 = j0Var10;
                                                    z1Var2 = (z1) obj7;
                                                    q qVar4 = dVar14.p;
                                                    deviceIdFactory$get$1.f26337a = dVar14;
                                                    dVar15 = dVar14;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map21;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar12;
                                                    deviceIdFactory$get$1.f26341f = rVar10;
                                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                                    deviceIdFactory$get$1.f26344i = m0Var9;
                                                    deviceIdFactory$get$1.f26345j = p0Var9;
                                                    deviceIdFactory$get$1.f26346k = y0Var10;
                                                    deviceIdFactory$get$1.f26347l = e1Var7;
                                                    deviceIdFactory$get$1.f26348m = k1Var6;
                                                    deviceIdFactory$get$1.n = n1Var6;
                                                    deviceIdFactory$get$1.o = q1Var6;
                                                    deviceIdFactory$get$1.p = t1Var4;
                                                    w1Var4 = w1Var3;
                                                    deviceIdFactory$get$1.q = w1Var4;
                                                    m0Var10 = m0Var9;
                                                    deviceIdFactory$get$1.r = z1Var2;
                                                    deviceIdFactory$get$1.v = j7;
                                                    deviceIdFactory$get$1.y = 16;
                                                    Boolean boolValueOf4 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar4.f26567a.getF87262a()).f26634a);
                                                    sensorsSignal = (SensorsSignal) qVar4.b.getF87262a();
                                                    if (sensorsSignal != null) {
                                                        arrayList5 = EmptyList.f87280a;
                                                    } else {
                                                        arrayList5 = EmptyList.f87280a;
                                                    }
                                                    f2Var = new f2(boolValueOf4, arrayList5);
                                                    coroutineSingletons8 = coroutineSingletons7;
                                                    if (f2Var == coroutineSingletons8) {
                                                        return coroutineSingletons8;
                                                    }
                                                    coroutineSingletons9 = coroutineSingletons8;
                                                    q1Var7 = q1Var6;
                                                    n1Var7 = n1Var6;
                                                    k1Var7 = k1Var6;
                                                    e1Var8 = e1Var7;
                                                    p0Var10 = p0Var9;
                                                    t1Var5 = t1Var4;
                                                    m0Var11 = m0Var10;
                                                    y0Var11 = y0Var10;
                                                    z1Var3 = z1Var2;
                                                    obj8 = f2Var;
                                                    dVar16 = dVar15;
                                                    w1Var5 = w1Var4;
                                                    f2Var2 = (f2) obj8;
                                                    r rVar18 = dVar16.q;
                                                    deviceIdFactory$get$1.f26337a = dVar16;
                                                    dVar17 = dVar16;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map21;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar12;
                                                    deviceIdFactory$get$1.f26341f = rVar10;
                                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                                    deviceIdFactory$get$1.f26344i = m0Var11;
                                                    deviceIdFactory$get$1.f26345j = p0Var10;
                                                    deviceIdFactory$get$1.f26346k = y0Var11;
                                                    deviceIdFactory$get$1.f26347l = e1Var8;
                                                    deviceIdFactory$get$1.f26348m = k1Var7;
                                                    deviceIdFactory$get$1.n = n1Var7;
                                                    deviceIdFactory$get$1.o = q1Var7;
                                                    deviceIdFactory$get$1.p = t1Var5;
                                                    w1Var6 = w1Var5;
                                                    deviceIdFactory$get$1.q = w1Var6;
                                                    e1Var9 = e1Var8;
                                                    deviceIdFactory$get$1.r = z1Var3;
                                                    deviceIdFactory$get$1.s = f2Var2;
                                                    deviceIdFactory$get$1.v = j7;
                                                    deviceIdFactory$get$1.y = 17;
                                                    accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar18.f26568a.getF87262a();
                                                    if (accessibilityEnabledSignal != null) {
                                                        value32 = accessibilityEnabledSignal.getValue();
                                                    } else {
                                                        value32 = null;
                                                    }
                                                    adbEnabledSignal = (AdbEnabledSignal) rVar18.b.getF87262a();
                                                    if (adbEnabledSignal != null) {
                                                        value33 = adbEnabledSignal.getValue();
                                                    } else {
                                                        value33 = null;
                                                    }
                                                    alarmAlertPathSignal = (AlarmAlertPathSignal) rVar18.f26569c.getF87262a();
                                                    if (alarmAlertPathSignal != null) {
                                                        value34 = alarmAlertPathSignal.getValue();
                                                    } else {
                                                        value34 = null;
                                                    }
                                                    dateFormatSignal = (DateFormatSignal) rVar18.f26570d.getF87262a();
                                                    if (dateFormatSignal != null) {
                                                        value35 = dateFormatSignal.getValue();
                                                    } else {
                                                        value35 = null;
                                                    }
                                                    defaultInputMethodSignal = (DefaultInputMethodSignal) rVar18.f26571e.getF87262a();
                                                    if (defaultInputMethodSignal != null) {
                                                        value36 = defaultInputMethodSignal.getValue();
                                                    } else {
                                                        value36 = null;
                                                    }
                                                    developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar18.f26572f.getF87262a();
                                                    if (developmentSettingsEnabledSignal != null) {
                                                        value37 = developmentSettingsEnabledSignal.getValue();
                                                    } else {
                                                        value37 = null;
                                                    }
                                                    endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar18.f26573g.getF87262a();
                                                    if (endButtonBehaviourSignal != null) {
                                                        value38 = endButtonBehaviourSignal.getValue();
                                                    } else {
                                                        value38 = null;
                                                    }
                                                    fontScaleSignal = (FontScaleSignal) rVar18.f26574h.getF87262a();
                                                    if (fontScaleSignal != null) {
                                                        fG = null;
                                                    } else {
                                                        fG = null;
                                                    }
                                                    screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar18.f26575i.getF87262a();
                                                    if (screenOffTimeoutSignal != null) {
                                                        lS0 = null;
                                                    } else {
                                                        lS0 = null;
                                                    }
                                                    touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar18.f26576j.getF87262a();
                                                    if (touchExplorationEnabledSignal != null) {
                                                        value39 = touchExplorationEnabledSignal.getValue();
                                                    } else {
                                                        value39 = null;
                                                    }
                                                    transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar18.f26577k.getF87262a();
                                                    if (transitionAnimationScaleSignal != null) {
                                                        fG2 = null;
                                                    } else {
                                                        fG2 = null;
                                                    }
                                                    windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar18.f26578l.getF87262a();
                                                    if (windowAnimationScaleSignal != null) {
                                                        fG3 = null;
                                                    } else {
                                                        fG3 = null;
                                                    }
                                                    i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                                    coroutineSingletons10 = coroutineSingletons9;
                                                    if (i2Var == coroutineSingletons10) {
                                                        return coroutineSingletons10;
                                                    }
                                                    j8 = j7;
                                                    z1Var4 = z1Var3;
                                                    f2Var3 = f2Var2;
                                                    coroutineSingletons11 = coroutineSingletons10;
                                                    obj9 = i2Var;
                                                    k1Var8 = k1Var7;
                                                    m0Var12 = m0Var11;
                                                    p0Var11 = p0Var10;
                                                    dVar18 = dVar17;
                                                    n1Var8 = n1Var7;
                                                    y0Var12 = y0Var11;
                                                    e1Var10 = e1Var9;
                                                    w1Var7 = w1Var6;
                                                    q1Var8 = q1Var7;
                                                    t1Var6 = t1Var5;
                                                    j9 = j8;
                                                    i2Var2 = (i2) obj9;
                                                    s sVar3 = dVar18.r;
                                                    deviceIdFactory$get$1.f26337a = dVar18;
                                                    dVar19 = dVar18;
                                                    deviceIdFactory$get$1.b = map19;
                                                    deviceIdFactory$get$1.f26338c = map21;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar12;
                                                    deviceIdFactory$get$1.f26341f = rVar10;
                                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                                    deviceIdFactory$get$1.f26344i = m0Var12;
                                                    deviceIdFactory$get$1.f26345j = p0Var11;
                                                    deviceIdFactory$get$1.f26346k = y0Var12;
                                                    deviceIdFactory$get$1.f26347l = e1Var10;
                                                    deviceIdFactory$get$1.f26348m = k1Var8;
                                                    deviceIdFactory$get$1.n = n1Var8;
                                                    deviceIdFactory$get$1.o = q1Var8;
                                                    deviceIdFactory$get$1.p = t1Var6;
                                                    w1 w1Var13 = w1Var7;
                                                    deviceIdFactory$get$1.q = w1Var13;
                                                    k1Var9 = k1Var8;
                                                    deviceIdFactory$get$1.r = z1Var4;
                                                    deviceIdFactory$get$1.s = f2Var3;
                                                    deviceIdFactory$get$1.t = i2Var2;
                                                    w1Var8 = w1Var13;
                                                    deviceIdFactory$get$1.v = j9;
                                                    deviceIdFactory$get$1.y = 18;
                                                    sVar3.getClass();
                                                    coroutineSingletons12 = coroutineSingletons11;
                                                    rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar3.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar3.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar3.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar3.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar3.f26582e.getF87262a()).f26638a);
                                                    if (rVar12 == coroutineSingletons12) {
                                                        return coroutineSingletons12;
                                                    }
                                                    map22 = map19;
                                                    map23 = map21;
                                                    p0Var12 = p0Var11;
                                                    n1Var9 = n1Var8;
                                                    k1Var10 = k1Var9;
                                                    f2Var4 = f2Var3;
                                                    i2Var3 = i2Var2;
                                                    coroutineSingletons13 = coroutineSingletons12;
                                                    q1Var9 = q1Var8;
                                                    dVar20 = dVar19;
                                                    z1Var5 = z1Var4;
                                                    j10 = j9;
                                                    l2Var = (l2) rVar12;
                                                    com.swiggy.app.core.deviceid.lib.infoproviders.h hVar3 = dVar20.s;
                                                    deviceIdFactory$get$1.f26337a = dVar20;
                                                    dVar21 = dVar20;
                                                    deviceIdFactory$get$1.b = map22;
                                                    deviceIdFactory$get$1.f26338c = map23;
                                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                                    deviceIdFactory$get$1.f26340e = lVar12;
                                                    deviceIdFactory$get$1.f26341f = rVar10;
                                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                                    deviceIdFactory$get$1.f26344i = m0Var12;
                                                    deviceIdFactory$get$1.f26345j = p0Var12;
                                                    deviceIdFactory$get$1.f26346k = y0Var12;
                                                    deviceIdFactory$get$1.f26347l = e1Var10;
                                                    deviceIdFactory$get$1.f26348m = k1Var10;
                                                    deviceIdFactory$get$1.n = n1Var9;
                                                    deviceIdFactory$get$1.o = q1Var9;
                                                    deviceIdFactory$get$1.p = t1Var6;
                                                    w1Var9 = w1Var8;
                                                    deviceIdFactory$get$1.q = w1Var9;
                                                    q1Var10 = q1Var9;
                                                    deviceIdFactory$get$1.r = z1Var5;
                                                    deviceIdFactory$get$1.s = f2Var4;
                                                    deviceIdFactory$get$1.t = i2Var3;
                                                    deviceIdFactory$get$1.u = l2Var;
                                                    t1Var7 = t1Var6;
                                                    j11 = j10;
                                                    deviceIdFactory$get$1.v = j11;
                                                    deviceIdFactory$get$1.y = 19;
                                                    rVar12 = hVar3.a(deviceIdFactory$get$1);
                                                    coroutineSingletons14 = coroutineSingletons13;
                                                    if (rVar12 == coroutineSingletons14) {
                                                        return coroutineSingletons14;
                                                    }
                                                    map24 = map23;
                                                    l2Var2 = l2Var;
                                                    lVar13 = lVar12;
                                                    rVar11 = rVar10;
                                                    n1Var10 = n1Var9;
                                                    k1Var11 = k1Var10;
                                                    j0Var12 = j0Var11;
                                                    g0Var10 = g0Var9;
                                                    e1Var11 = e1Var10;
                                                    y0Var13 = y0Var12;
                                                    m0Var13 = m0Var12;
                                                    p0Var13 = p0Var12;
                                                    a0Var9 = a0Var8;
                                                    i2Var4 = i2Var3;
                                                    map25 = map22;
                                                    f2Var5 = f2Var4;
                                                    z1Var6 = z1Var5;
                                                    q1Var11 = q1Var10;
                                                    dVar22 = dVar21;
                                                    t1Var8 = t1Var7;
                                                    w1Var10 = w1Var9;
                                                    return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 3:
                j3 = deviceIdFactory$get$1.v;
                lVar2 = deviceIdFactory$get$1.f26340e;
                a0Var2 = deviceIdFactory$get$1.f26339d;
                map6 = deviceIdFactory$get$1.f26338c;
                map5 = deviceIdFactory$get$1.b;
                dVar = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                rVar = (com.swiggy.app.core.deviceid.lib.info.r) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.d dVar29 = dVar.f26369d;
                deviceIdFactory$get$1.f26337a = dVar;
                deviceIdFactory$get$1.b = map5;
                deviceIdFactory$get$1.f26338c = map6;
                deviceIdFactory$get$1.f26339d = a0Var2;
                deviceIdFactory$get$1.f26340e = lVar2;
                deviceIdFactory$get$1.f26341f = rVar;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 4;
                Lazy lazy7 = dVar29.f26527c;
                abiTypeSignal = (AbiTypeSignal) dVar29.f26526a.getF87262a();
                if (abiTypeSignal != null) {
                    value5 = abiTypeSignal.getValue();
                } else {
                    value5 = null;
                }
                coresCountSignal = (CoresCountSignal) dVar29.b.getF87262a();
                if (coresCountSignal != null) {
                    value6 = coresCountSignal.getValue();
                } else {
                    value6 = null;
                }
                procCpuInfoV2Signal = (ProcCpuInfoV2Signal) lazy7.getF87262a();
                if (procCpuInfoV2Signal != null) {
                    mapC = kotlin.collections.p0.c();
                } else {
                    mapC = kotlin.collections.p0.c();
                }
                procCpuInfoV2Signal2 = (ProcCpuInfoV2Signal) lazy7.getF87262a();
                if (procCpuInfoV2Signal2 != null) {
                    arrayList3 = EmptyList.f87280a;
                } else {
                    arrayList3 = EmptyList.f87280a;
                }
                g0Var = new g0(value5, value6, mapC, arrayList3);
                if (g0Var != coroutineSingletons15) {
                    map7 = map5;
                    dVar2 = dVar;
                    a0Var3 = a0Var2;
                    map8 = map6;
                    lVar3 = lVar2;
                    rVar2 = rVar;
                    rVar12 = g0Var;
                    g0Var2 = (g0) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.e eVar5 = dVar2.f26370e;
                    deviceIdFactory$get$1.f26337a = dVar2;
                    deviceIdFactory$get$1.b = map7;
                    deviceIdFactory$get$1.f26338c = map8;
                    deviceIdFactory$get$1.f26339d = a0Var3;
                    deviceIdFactory$get$1.f26340e = lVar3;
                    deviceIdFactory$get$1.f26341f = rVar2;
                    deviceIdFactory$get$1.f26342g = g0Var2;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 5;
                    eVar5.getClass();
                    availableLocalesSignal = (AvailableLocalesSignal) eVar5.f26528a.getF87262a();
                    if (availableLocalesSignal != null) {
                        value9 = EmptyList.f87280a;
                    } else {
                        value9 = EmptyList.f87280a;
                    }
                    List<? extends String> list112 = value9;
                    defaultLanguageSignal = (DefaultLanguageSignal) eVar5.f26529c.getF87262a();
                    if (defaultLanguageSignal != null) {
                        value10 = defaultLanguageSignal.getValue();
                    } else {
                        value10 = null;
                    }
                    regionCountrySignal = (RegionCountrySignal) eVar5.b.getF87262a();
                    if (regionCountrySignal != null) {
                        value11 = regionCountrySignal.getValue();
                    } else {
                        value11 = null;
                    }
                    ringtoneSourceSignal = (RingtoneSourceSignal) eVar5.f26530d.getF87262a();
                    if (ringtoneSourceSignal != null) {
                        value12 = ringtoneSourceSignal.getValue();
                    } else {
                        value12 = null;
                    }
                    timezoneSignal = (TimezoneSignal) eVar5.f26531e.getF87262a();
                    if (timezoneSignal != null) {
                        value13 = timezoneSignal.getValue();
                    } else {
                        value13 = null;
                    }
                    rVar12 = new j0(list112, value10, value11, value12, value13);
                    if (rVar12 != coroutineSingletons15) {
                        j0Var = (j0) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.f fVar4 = dVar2.f26371f;
                        deviceIdFactory$get$1.f26337a = dVar2;
                        deviceIdFactory$get$1.b = map7;
                        deviceIdFactory$get$1.f26338c = map8;
                        deviceIdFactory$get$1.f26339d = a0Var3;
                        deviceIdFactory$get$1.f26340e = lVar3;
                        deviceIdFactory$get$1.f26341f = rVar2;
                        deviceIdFactory$get$1.f26342g = g0Var2;
                        deviceIdFactory$get$1.f26343h = j0Var;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 6;
                        fVar4.getClass();
                        encryptionStatusSignal = (EncryptionStatusSignal) fVar4.f26532a.getF87262a();
                        if (encryptionStatusSignal != null) {
                            value14 = encryptionStatusSignal.getValue();
                        } else {
                            value14 = null;
                        }
                        isPinSecurityEnabledSignal = (IsPinSecurityEnabledSignal) fVar4.b.getF87262a();
                        if (isPinSecurityEnabledSignal != null) {
                            value15 = isPinSecurityEnabledSignal.getValue();
                        } else {
                            value15 = null;
                        }
                        securityProvidersSignal = (SecurityProvidersSignal) fVar4.f26533c.getF87262a();
                        if (securityProvidersSignal != null) {
                            mapC2 = kotlin.collections.p0.c();
                        } else {
                            mapC2 = kotlin.collections.p0.c();
                        }
                        m0Var = new m0(value14, value15, mapC2);
                        if (m0Var != coroutineSingletons15) {
                            map9 = map7;
                            a0Var4 = a0Var3;
                            rVar3 = rVar2;
                            j0Var2 = j0Var;
                            rVar12 = m0Var;
                            dVar3 = dVar2;
                            map10 = map8;
                            lVar4 = lVar3;
                            g0Var3 = g0Var2;
                            m0Var2 = (m0) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.g gVar4 = dVar3.f26372g;
                            deviceIdFactory$get$1.f26337a = dVar3;
                            deviceIdFactory$get$1.b = map9;
                            deviceIdFactory$get$1.f26338c = map10;
                            deviceIdFactory$get$1.f26339d = a0Var4;
                            deviceIdFactory$get$1.f26340e = lVar4;
                            deviceIdFactory$get$1.f26341f = rVar3;
                            deviceIdFactory$get$1.f26342g = g0Var3;
                            deviceIdFactory$get$1.f26343h = j0Var2;
                            deviceIdFactory$get$1.f26344i = m0Var2;
                            deviceIdFactory$get$1.v = j3;
                            deviceIdFactory$get$1.y = 7;
                            fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar4.f26534a.getF87262a();
                            if (fingerprintSensorStatusSignal != null) {
                                value17 = fingerprintSensorStatusSignal.getValue();
                            } else {
                                value17 = null;
                            }
                            p0Var = new p0(value17);
                            if (p0Var != coroutineSingletons15) {
                                rVar12 = p0Var;
                                p0Var2 = (p0) rVar12;
                                com.swiggy.app.core.deviceid.lib.infoproviders.i iVar4 = dVar3.f26373h;
                                deviceIdFactory$get$1.f26337a = dVar3;
                                deviceIdFactory$get$1.b = map9;
                                deviceIdFactory$get$1.f26338c = map10;
                                deviceIdFactory$get$1.f26339d = a0Var4;
                                deviceIdFactory$get$1.f26340e = lVar4;
                                deviceIdFactory$get$1.f26341f = rVar3;
                                deviceIdFactory$get$1.f26342g = g0Var3;
                                deviceIdFactory$get$1.f26343h = j0Var2;
                                deviceIdFactory$get$1.f26344i = m0Var2;
                                deviceIdFactory$get$1.f26345j = p0Var2;
                                deviceIdFactory$get$1.v = j3;
                                deviceIdFactory$get$1.y = 8;
                                glesVersionSignal = (GlesVersionSignal) iVar4.f26536a.getF87262a();
                                if (glesVersionSignal != null) {
                                    value18 = glesVersionSignal.getValue();
                                } else {
                                    value18 = null;
                                }
                                y0Var = new y0(value18);
                                if (y0Var != coroutineSingletons15) {
                                    map11 = map9;
                                    a0Var5 = a0Var4;
                                    rVar4 = rVar3;
                                    j0Var3 = j0Var2;
                                    p0Var3 = p0Var2;
                                    rVar12 = y0Var;
                                    dVar4 = dVar3;
                                    map12 = map10;
                                    lVar5 = lVar4;
                                    g0Var4 = g0Var3;
                                    m0Var3 = m0Var2;
                                    y0Var2 = (y0) rVar12;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.j jVar4 = dVar4.f26374i;
                                    deviceIdFactory$get$1.f26337a = dVar4;
                                    map13 = map12;
                                    deviceIdFactory$get$1.b = map11;
                                    deviceIdFactory$get$1.f26338c = map13;
                                    deviceIdFactory$get$1.f26339d = a0Var5;
                                    deviceIdFactory$get$1.f26340e = lVar5;
                                    deviceIdFactory$get$1.f26341f = rVar4;
                                    deviceIdFactory$get$1.f26342g = g0Var4;
                                    deviceIdFactory$get$1.f26343h = j0Var3;
                                    deviceIdFactory$get$1.f26344i = m0Var3;
                                    deviceIdFactory$get$1.f26345j = p0Var3;
                                    deviceIdFactory$get$1.f26346k = y0Var2;
                                    deviceIdFactory$get$1.v = j3;
                                    deviceIdFactory$get$1.y = 9;
                                    inputDevicesV2Signal = (InputDevicesV2Signal) jVar4.f26537a.getF87262a();
                                    if (inputDevicesV2Signal != null) {
                                        arrayList4 = EmptyList.f87280a;
                                    } else {
                                        arrayList4 = EmptyList.f87280a;
                                    }
                                    rVar12 = new e1(arrayList4);
                                    if (rVar12 != coroutineSingletons15) {
                                        map14 = map13;
                                        y0Var3 = y0Var2;
                                        j4 = j3;
                                        e1Var = (e1) rVar12;
                                        map15 = map14;
                                        com.swiggy.app.core.deviceid.lib.infoproviders.k kVar4 = dVar4.f26375j;
                                        deviceIdFactory$get$1.f26337a = dVar4;
                                        map16 = map11;
                                        deviceIdFactory$get$1.b = map16;
                                        deviceIdFactory$get$1.f26338c = map15;
                                        deviceIdFactory$get$1.f26339d = a0Var5;
                                        deviceIdFactory$get$1.f26340e = lVar5;
                                        deviceIdFactory$get$1.f26341f = rVar4;
                                        deviceIdFactory$get$1.f26342g = g0Var4;
                                        deviceIdFactory$get$1.f26343h = j0Var3;
                                        deviceIdFactory$get$1.f26344i = m0Var3;
                                        deviceIdFactory$get$1.f26345j = p0Var3;
                                        deviceIdFactory$get$1.f26346k = y0Var3;
                                        deviceIdFactory$get$1.f26347l = e1Var;
                                        deviceIdFactory$get$1.v = j4;
                                        deviceIdFactory$get$1.y = 10;
                                        y0Var4 = y0Var3;
                                        k1Var = new k1(kVar4.f26538a, kVar4.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar4.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar4.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar4.f26541e.getF87262a()).f26623a));
                                        if (k1Var != coroutineSingletons15) {
                                            map17 = map15;
                                            obj2 = k1Var;
                                            dVar5 = dVar4;
                                            map18 = map16;
                                            rVar5 = rVar4;
                                            lVar6 = lVar5;
                                            m0Var4 = m0Var3;
                                            j0Var4 = j0Var3;
                                            y0Var5 = y0Var4;
                                            long j18 = j4;
                                            e1Var2 = e1Var;
                                            a0Var6 = a0Var5;
                                            g0Var5 = g0Var4;
                                            p0Var4 = p0Var3;
                                            j5 = j18;
                                            k1Var2 = (k1) obj2;
                                            map19 = map18;
                                            com.swiggy.app.core.deviceid.lib.infoproviders.l lVar17 = dVar5.f26376k;
                                            deviceIdFactory$get$1.f26337a = dVar5;
                                            dVar6 = dVar5;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map17;
                                            deviceIdFactory$get$1.f26339d = a0Var6;
                                            deviceIdFactory$get$1.f26340e = lVar6;
                                            deviceIdFactory$get$1.f26341f = rVar5;
                                            deviceIdFactory$get$1.f26342g = g0Var5;
                                            deviceIdFactory$get$1.f26343h = j0Var4;
                                            deviceIdFactory$get$1.f26344i = m0Var4;
                                            deviceIdFactory$get$1.f26345j = p0Var4;
                                            deviceIdFactory$get$1.f26346k = y0Var5;
                                            deviceIdFactory$get$1.f26347l = e1Var2;
                                            deviceIdFactory$get$1.f26348m = k1Var2;
                                            deviceIdFactory$get$1.v = j5;
                                            deviceIdFactory$get$1.y = 11;
                                            totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar17.f26544d.getF87262a();
                                            if (totalExternalStorageSpaceSignal != null) {
                                                value20 = totalExternalStorageSpaceSignal.getValue();
                                            } else {
                                                value20 = null;
                                            }
                                            freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar17.f26545e.getF87262a();
                                            if (freeExternalStorageSpaceSignal != null) {
                                                value21 = freeExternalStorageSpaceSignal.getValue();
                                            } else {
                                                value21 = null;
                                            }
                                            totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar17.b.getF87262a();
                                            if (totalInternalStorageSpaceSignal != null) {
                                                value22 = totalInternalStorageSpaceSignal.getValue();
                                            } else {
                                                value22 = null;
                                            }
                                            freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar17.f26543c.getF87262a();
                                            if (freeInternalStorageSpaceSignal != null) {
                                                value23 = freeInternalStorageSpaceSignal.getValue();
                                            } else {
                                                value23 = null;
                                            }
                                            totalRamSignal = (TotalRamSignal) lVar17.f26542a.getF87262a();
                                            if (totalRamSignal != null) {
                                                value24 = totalRamSignal.getValue();
                                            } else {
                                                value24 = null;
                                            }
                                            n1Var = new n1(value20, value21, value22, value23, value24);
                                            if (n1Var != coroutineSingletons15) {
                                                map20 = map17;
                                                obj3 = n1Var;
                                                rVar6 = rVar5;
                                                dVar7 = dVar6;
                                                j0Var5 = j0Var4;
                                                p0Var5 = p0Var4;
                                                e1 e1Var15 = e1Var2;
                                                a0Var7 = a0Var6;
                                                lVar7 = lVar6;
                                                g0Var6 = g0Var5;
                                                m0Var5 = m0Var4;
                                                y0Var6 = y0Var5;
                                                j6 = j5;
                                                e1Var3 = e1Var15;
                                                n1Var2 = (n1) obj3;
                                                m mVar4 = dVar7.f26377l;
                                                deviceIdFactory$get$1.f26337a = dVar7;
                                                dVar8 = dVar7;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map20;
                                                deviceIdFactory$get$1.f26339d = a0Var7;
                                                deviceIdFactory$get$1.f26340e = lVar7;
                                                deviceIdFactory$get$1.f26341f = rVar6;
                                                deviceIdFactory$get$1.f26342g = g0Var6;
                                                deviceIdFactory$get$1.f26343h = j0Var5;
                                                deviceIdFactory$get$1.f26344i = m0Var5;
                                                deviceIdFactory$get$1.f26345j = p0Var5;
                                                deviceIdFactory$get$1.f26346k = y0Var6;
                                                deviceIdFactory$get$1.f26347l = e1Var3;
                                                deviceIdFactory$get$1.f26348m = k1Var2;
                                                deviceIdFactory$get$1.n = n1Var2;
                                                deviceIdFactory$get$1.v = j6;
                                                deviceIdFactory$get$1.y = 12;
                                                bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar4.f26546a.getF87262a();
                                                if (bVar2 != null) {
                                                    list3 = EmptyList.f87280a;
                                                } else {
                                                    list3 = EmptyList.f87280a;
                                                }
                                                lVar8 = lVar7;
                                                list4 = (List) CollectionsKt.W(0, list3);
                                                if (list4 == null) {
                                                    list4 = EmptyList.f87280a;
                                                }
                                                List list113 = list4;
                                                list5 = (List) CollectionsKt.W(1, list3);
                                                if (list5 == null) {
                                                    list5 = EmptyList.f87280a;
                                                }
                                                List list114 = list5;
                                                eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar4.b.getF87262a();
                                                if (eVar != null) {
                                                    boolValueOf = Boolean.valueOf(eVar.f26628a);
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                q1Var = new q1(list113, list114, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar4.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar4.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar4.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar4.f26550f.getF87262a()).f26624a);
                                                if (q1Var == coroutineSingletons15) {
                                                    return coroutineSingletons15;
                                                }
                                                com.swiggy.app.core.deviceid.lib.info.r rVar19 = rVar6;
                                                a0Var8 = a0Var7;
                                                rVar7 = rVar19;
                                                coroutineSingletons = coroutineSingletons15;
                                                g0Var7 = g0Var6;
                                                j0Var6 = j0Var5;
                                                m0Var6 = m0Var5;
                                                p0Var6 = p0Var5;
                                                y0Var7 = y0Var6;
                                                e1Var4 = e1Var3;
                                                n1Var3 = n1Var2;
                                                k1Var3 = k1Var2;
                                                lVar9 = lVar8;
                                                map21 = map20;
                                                obj4 = q1Var;
                                                dVar9 = dVar8;
                                                q1Var2 = (q1) obj4;
                                                j7 = j6;
                                                n nVar4 = dVar9.f26378m;
                                                deviceIdFactory$get$1.f26337a = dVar9;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map21;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar9;
                                                deviceIdFactory$get$1.f26341f = rVar7;
                                                deviceIdFactory$get$1.f26342g = g0Var7;
                                                deviceIdFactory$get$1.f26343h = j0Var6;
                                                deviceIdFactory$get$1.f26344i = m0Var6;
                                                deviceIdFactory$get$1.f26345j = p0Var6;
                                                deviceIdFactory$get$1.f26346k = y0Var7;
                                                deviceIdFactory$get$1.f26347l = e1Var4;
                                                deviceIdFactory$get$1.f26348m = k1Var3;
                                                deviceIdFactory$get$1.n = n1Var3;
                                                deviceIdFactory$get$1.o = q1Var2;
                                                dVar10 = dVar9;
                                                deviceIdFactory$get$1.v = j7;
                                                deviceIdFactory$get$1.y = 13;
                                                manufacturerNameSignal = (ManufacturerNameSignal) nVar4.f26552c.getF87262a();
                                                if (manufacturerNameSignal != null) {
                                                    value25 = manufacturerNameSignal.getValue();
                                                } else {
                                                    value25 = null;
                                                }
                                                modelNameSignal = (ModelNameSignal) nVar4.b.getF87262a();
                                                if (modelNameSignal != null) {
                                                    value26 = modelNameSignal.getValue();
                                                } else {
                                                    value26 = null;
                                                }
                                                String str1114 = Build.PRODUCT;
                                                String str1115 = Build.BRAND;
                                                androidVersionSignal = (AndroidVersionSignal) nVar4.f26551a.getF87262a();
                                                if (androidVersionSignal != null) {
                                                    value27 = androidVersionSignal.getValue();
                                                } else {
                                                    value27 = null;
                                                }
                                                sdkVersionSignal = (SdkVersionSignal) nVar4.f26554e.getF87262a();
                                                if (sdkVersionSignal != null) {
                                                    value28 = sdkVersionSignal.getValue();
                                                } else {
                                                    value28 = null;
                                                }
                                                String str1116 = Build.BOARD;
                                                String str1117 = Build.DEVICE;
                                                String str1118 = Build.FINGERPRINT;
                                                kernelVersionSignal = (KernelVersionSignal) nVar4.f26553d.getF87262a();
                                                if (kernelVersionSignal != null) {
                                                    value29 = kernelVersionSignal.getValue();
                                                } else {
                                                    value29 = null;
                                                }
                                                String str1119 = Build.ID;
                                                t1Var = new t1(value25, value26, value27, value28, value29);
                                                coroutineSingletons2 = coroutineSingletons;
                                                if (t1Var == coroutineSingletons2) {
                                                    return coroutineSingletons2;
                                                }
                                                coroutineSingletons3 = coroutineSingletons2;
                                                lVar10 = lVar9;
                                                rVar8 = rVar7;
                                                q1Var3 = q1Var2;
                                                obj5 = t1Var;
                                                j0Var7 = j0Var6;
                                                m0Var7 = m0Var6;
                                                p0Var7 = p0Var6;
                                                y0Var8 = y0Var7;
                                                e1Var5 = e1Var4;
                                                n1Var4 = n1Var3;
                                                k1Var4 = k1Var3;
                                                t1Var2 = (t1) obj5;
                                                o oVar5 = dVar10.n;
                                                deviceIdFactory$get$1.f26337a = dVar10;
                                                dVar11 = dVar10;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map21;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar10;
                                                deviceIdFactory$get$1.f26341f = rVar8;
                                                deviceIdFactory$get$1.f26342g = g0Var7;
                                                deviceIdFactory$get$1.f26343h = j0Var7;
                                                deviceIdFactory$get$1.f26344i = m0Var7;
                                                deviceIdFactory$get$1.f26345j = p0Var7;
                                                deviceIdFactory$get$1.f26346k = y0Var8;
                                                deviceIdFactory$get$1.f26347l = e1Var5;
                                                deviceIdFactory$get$1.f26348m = k1Var4;
                                                deviceIdFactory$get$1.n = n1Var4;
                                                deviceIdFactory$get$1.o = q1Var3;
                                                deviceIdFactory$get$1.p = t1Var2;
                                                lVar11 = lVar10;
                                                j0Var8 = j0Var7;
                                                deviceIdFactory$get$1.v = j7;
                                                deviceIdFactory$get$1.y = 14;
                                                String str24 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar5.f26555a.getF87262a()).f26612a;
                                                String str25 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar5.f26557d.getF87262a()).f26617a;
                                                int i6 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar5.b.getF87262a()).f26613a;
                                                String str11110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar5.f26556c.getF87262a()).f26614a;
                                                boolean z4 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar5.f26558e.getF87262a()).f26610a;
                                                long j19 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar5.f26559f.getF87262a()).f26611a;
                                                String str11111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar5.f26560g.getF87262a()).f26615a;
                                                String str11112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar5.f26562i.getF87262a()).f26616a;
                                                String str11113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar5.f26561h.getF87262a()).f26618a;
                                                applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar5.f26563j.getF87262a();
                                                if (applicationsDetailedListSignal != null) {
                                                    q1Var4 = q1Var3;
                                                    rVar9 = rVar8;
                                                    list6 = EmptyList.f87280a;
                                                } else {
                                                    q1Var4 = q1Var3;
                                                    rVar9 = rVar8;
                                                    list6 = EmptyList.f87280a;
                                                }
                                                w1Var = new w1(str24, str25, str11110, i6, z4, j19, str11111, str11112, str11113, list6);
                                                coroutineSingletons4 = coroutineSingletons3;
                                                if (w1Var == coroutineSingletons4) {
                                                    return coroutineSingletons4;
                                                }
                                                coroutineSingletons5 = coroutineSingletons4;
                                                j0Var9 = j0Var8;
                                                y0Var9 = y0Var8;
                                                p0Var8 = p0Var7;
                                                m0Var8 = m0Var7;
                                                lVar12 = lVar11;
                                                n1Var5 = n1Var4;
                                                k1Var5 = k1Var4;
                                                e1Var6 = e1Var5;
                                                g0Var8 = g0Var7;
                                                q1Var5 = q1Var4;
                                                obj6 = w1Var;
                                                t1Var3 = t1Var2;
                                                dVar12 = dVar11;
                                                rVar10 = rVar9;
                                                w1Var2 = (w1) obj6;
                                                p pVar4 = dVar12.o;
                                                deviceIdFactory$get$1.f26337a = dVar12;
                                                dVar13 = dVar12;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map21;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar12;
                                                deviceIdFactory$get$1.f26341f = rVar10;
                                                deviceIdFactory$get$1.f26342g = g0Var8;
                                                deviceIdFactory$get$1.f26343h = j0Var9;
                                                deviceIdFactory$get$1.f26344i = m0Var8;
                                                deviceIdFactory$get$1.f26345j = p0Var8;
                                                deviceIdFactory$get$1.f26346k = y0Var9;
                                                deviceIdFactory$get$1.f26347l = e1Var6;
                                                deviceIdFactory$get$1.f26348m = k1Var5;
                                                deviceIdFactory$get$1.n = n1Var5;
                                                deviceIdFactory$get$1.o = q1Var5;
                                                deviceIdFactory$get$1.p = t1Var3;
                                                deviceIdFactory$get$1.q = w1Var2;
                                                j0Var10 = j0Var9;
                                                deviceIdFactory$get$1.v = j7;
                                                deviceIdFactory$get$1.y = 15;
                                                Float fValueOf4 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar4.b.getF87262a()).f26632a);
                                                Integer numValueOf5 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar4.f26566d.getF87262a()).f26631a);
                                                Lazy lazy8 = pVar4.f26565c;
                                                z1Var = new z1(fValueOf4, numValueOf5, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy8.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy8.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar4.f26564a.getF87262a()).f26630a));
                                                coroutineSingletons6 = coroutineSingletons5;
                                                if (z1Var == coroutineSingletons6) {
                                                    return coroutineSingletons6;
                                                }
                                                w1Var3 = w1Var2;
                                                obj7 = z1Var;
                                                dVar14 = dVar13;
                                                p0 p0Var17 = p0Var8;
                                                y0Var10 = y0Var9;
                                                e1Var7 = e1Var6;
                                                k1Var6 = k1Var5;
                                                n1Var6 = n1Var5;
                                                q1Var6 = q1Var5;
                                                t1Var4 = t1Var3;
                                                g0Var9 = g0Var8;
                                                p0Var9 = p0Var17;
                                                coroutineSingletons7 = coroutineSingletons6;
                                                m0Var9 = m0Var8;
                                                j0Var11 = j0Var10;
                                                z1Var2 = (z1) obj7;
                                                q qVar5 = dVar14.p;
                                                deviceIdFactory$get$1.f26337a = dVar14;
                                                dVar15 = dVar14;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map21;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar12;
                                                deviceIdFactory$get$1.f26341f = rVar10;
                                                deviceIdFactory$get$1.f26342g = g0Var9;
                                                deviceIdFactory$get$1.f26343h = j0Var11;
                                                deviceIdFactory$get$1.f26344i = m0Var9;
                                                deviceIdFactory$get$1.f26345j = p0Var9;
                                                deviceIdFactory$get$1.f26346k = y0Var10;
                                                deviceIdFactory$get$1.f26347l = e1Var7;
                                                deviceIdFactory$get$1.f26348m = k1Var6;
                                                deviceIdFactory$get$1.n = n1Var6;
                                                deviceIdFactory$get$1.o = q1Var6;
                                                deviceIdFactory$get$1.p = t1Var4;
                                                w1Var4 = w1Var3;
                                                deviceIdFactory$get$1.q = w1Var4;
                                                m0Var10 = m0Var9;
                                                deviceIdFactory$get$1.r = z1Var2;
                                                deviceIdFactory$get$1.v = j7;
                                                deviceIdFactory$get$1.y = 16;
                                                Boolean boolValueOf5 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar5.f26567a.getF87262a()).f26634a);
                                                sensorsSignal = (SensorsSignal) qVar5.b.getF87262a();
                                                if (sensorsSignal != null) {
                                                    arrayList5 = EmptyList.f87280a;
                                                } else {
                                                    arrayList5 = EmptyList.f87280a;
                                                }
                                                f2Var = new f2(boolValueOf5, arrayList5);
                                                coroutineSingletons8 = coroutineSingletons7;
                                                if (f2Var == coroutineSingletons8) {
                                                    return coroutineSingletons8;
                                                }
                                                coroutineSingletons9 = coroutineSingletons8;
                                                q1Var7 = q1Var6;
                                                n1Var7 = n1Var6;
                                                k1Var7 = k1Var6;
                                                e1Var8 = e1Var7;
                                                p0Var10 = p0Var9;
                                                t1Var5 = t1Var4;
                                                m0Var11 = m0Var10;
                                                y0Var11 = y0Var10;
                                                z1Var3 = z1Var2;
                                                obj8 = f2Var;
                                                dVar16 = dVar15;
                                                w1Var5 = w1Var4;
                                                f2Var2 = (f2) obj8;
                                                r rVar110 = dVar16.q;
                                                deviceIdFactory$get$1.f26337a = dVar16;
                                                dVar17 = dVar16;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map21;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar12;
                                                deviceIdFactory$get$1.f26341f = rVar10;
                                                deviceIdFactory$get$1.f26342g = g0Var9;
                                                deviceIdFactory$get$1.f26343h = j0Var11;
                                                deviceIdFactory$get$1.f26344i = m0Var11;
                                                deviceIdFactory$get$1.f26345j = p0Var10;
                                                deviceIdFactory$get$1.f26346k = y0Var11;
                                                deviceIdFactory$get$1.f26347l = e1Var8;
                                                deviceIdFactory$get$1.f26348m = k1Var7;
                                                deviceIdFactory$get$1.n = n1Var7;
                                                deviceIdFactory$get$1.o = q1Var7;
                                                deviceIdFactory$get$1.p = t1Var5;
                                                w1Var6 = w1Var5;
                                                deviceIdFactory$get$1.q = w1Var6;
                                                e1Var9 = e1Var8;
                                                deviceIdFactory$get$1.r = z1Var3;
                                                deviceIdFactory$get$1.s = f2Var2;
                                                deviceIdFactory$get$1.v = j7;
                                                deviceIdFactory$get$1.y = 17;
                                                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar110.f26568a.getF87262a();
                                                if (accessibilityEnabledSignal != null) {
                                                    value32 = accessibilityEnabledSignal.getValue();
                                                } else {
                                                    value32 = null;
                                                }
                                                adbEnabledSignal = (AdbEnabledSignal) rVar110.b.getF87262a();
                                                if (adbEnabledSignal != null) {
                                                    value33 = adbEnabledSignal.getValue();
                                                } else {
                                                    value33 = null;
                                                }
                                                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar110.f26569c.getF87262a();
                                                if (alarmAlertPathSignal != null) {
                                                    value34 = alarmAlertPathSignal.getValue();
                                                } else {
                                                    value34 = null;
                                                }
                                                dateFormatSignal = (DateFormatSignal) rVar110.f26570d.getF87262a();
                                                if (dateFormatSignal != null) {
                                                    value35 = dateFormatSignal.getValue();
                                                } else {
                                                    value35 = null;
                                                }
                                                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar110.f26571e.getF87262a();
                                                if (defaultInputMethodSignal != null) {
                                                    value36 = defaultInputMethodSignal.getValue();
                                                } else {
                                                    value36 = null;
                                                }
                                                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar110.f26572f.getF87262a();
                                                if (developmentSettingsEnabledSignal != null) {
                                                    value37 = developmentSettingsEnabledSignal.getValue();
                                                } else {
                                                    value37 = null;
                                                }
                                                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar110.f26573g.getF87262a();
                                                if (endButtonBehaviourSignal != null) {
                                                    value38 = endButtonBehaviourSignal.getValue();
                                                } else {
                                                    value38 = null;
                                                }
                                                fontScaleSignal = (FontScaleSignal) rVar110.f26574h.getF87262a();
                                                if (fontScaleSignal != null) {
                                                    fG = null;
                                                } else {
                                                    fG = null;
                                                }
                                                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar110.f26575i.getF87262a();
                                                if (screenOffTimeoutSignal != null) {
                                                    lS0 = null;
                                                } else {
                                                    lS0 = null;
                                                }
                                                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar110.f26576j.getF87262a();
                                                if (touchExplorationEnabledSignal != null) {
                                                    value39 = touchExplorationEnabledSignal.getValue();
                                                } else {
                                                    value39 = null;
                                                }
                                                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar110.f26577k.getF87262a();
                                                if (transitionAnimationScaleSignal != null) {
                                                    fG2 = null;
                                                } else {
                                                    fG2 = null;
                                                }
                                                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar110.f26578l.getF87262a();
                                                if (windowAnimationScaleSignal != null) {
                                                    fG3 = null;
                                                } else {
                                                    fG3 = null;
                                                }
                                                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                                coroutineSingletons10 = coroutineSingletons9;
                                                if (i2Var == coroutineSingletons10) {
                                                    return coroutineSingletons10;
                                                }
                                                j8 = j7;
                                                z1Var4 = z1Var3;
                                                f2Var3 = f2Var2;
                                                coroutineSingletons11 = coroutineSingletons10;
                                                obj9 = i2Var;
                                                k1Var8 = k1Var7;
                                                m0Var12 = m0Var11;
                                                p0Var11 = p0Var10;
                                                dVar18 = dVar17;
                                                n1Var8 = n1Var7;
                                                y0Var12 = y0Var11;
                                                e1Var10 = e1Var9;
                                                w1Var7 = w1Var6;
                                                q1Var8 = q1Var7;
                                                t1Var6 = t1Var5;
                                                j9 = j8;
                                                i2Var2 = (i2) obj9;
                                                s sVar4 = dVar18.r;
                                                deviceIdFactory$get$1.f26337a = dVar18;
                                                dVar19 = dVar18;
                                                deviceIdFactory$get$1.b = map19;
                                                deviceIdFactory$get$1.f26338c = map21;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar12;
                                                deviceIdFactory$get$1.f26341f = rVar10;
                                                deviceIdFactory$get$1.f26342g = g0Var9;
                                                deviceIdFactory$get$1.f26343h = j0Var11;
                                                deviceIdFactory$get$1.f26344i = m0Var12;
                                                deviceIdFactory$get$1.f26345j = p0Var11;
                                                deviceIdFactory$get$1.f26346k = y0Var12;
                                                deviceIdFactory$get$1.f26347l = e1Var10;
                                                deviceIdFactory$get$1.f26348m = k1Var8;
                                                deviceIdFactory$get$1.n = n1Var8;
                                                deviceIdFactory$get$1.o = q1Var8;
                                                deviceIdFactory$get$1.p = t1Var6;
                                                w1 w1Var14 = w1Var7;
                                                deviceIdFactory$get$1.q = w1Var14;
                                                k1Var9 = k1Var8;
                                                deviceIdFactory$get$1.r = z1Var4;
                                                deviceIdFactory$get$1.s = f2Var3;
                                                deviceIdFactory$get$1.t = i2Var2;
                                                w1Var8 = w1Var14;
                                                deviceIdFactory$get$1.v = j9;
                                                deviceIdFactory$get$1.y = 18;
                                                sVar4.getClass();
                                                coroutineSingletons12 = coroutineSingletons11;
                                                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar4.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar4.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar4.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar4.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar4.f26582e.getF87262a()).f26638a);
                                                if (rVar12 == coroutineSingletons12) {
                                                    return coroutineSingletons12;
                                                }
                                                map22 = map19;
                                                map23 = map21;
                                                p0Var12 = p0Var11;
                                                n1Var9 = n1Var8;
                                                k1Var10 = k1Var9;
                                                f2Var4 = f2Var3;
                                                i2Var3 = i2Var2;
                                                coroutineSingletons13 = coroutineSingletons12;
                                                q1Var9 = q1Var8;
                                                dVar20 = dVar19;
                                                z1Var5 = z1Var4;
                                                j10 = j9;
                                                l2Var = (l2) rVar12;
                                                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar4 = dVar20.s;
                                                deviceIdFactory$get$1.f26337a = dVar20;
                                                dVar21 = dVar20;
                                                deviceIdFactory$get$1.b = map22;
                                                deviceIdFactory$get$1.f26338c = map23;
                                                deviceIdFactory$get$1.f26339d = a0Var8;
                                                deviceIdFactory$get$1.f26340e = lVar12;
                                                deviceIdFactory$get$1.f26341f = rVar10;
                                                deviceIdFactory$get$1.f26342g = g0Var9;
                                                deviceIdFactory$get$1.f26343h = j0Var11;
                                                deviceIdFactory$get$1.f26344i = m0Var12;
                                                deviceIdFactory$get$1.f26345j = p0Var12;
                                                deviceIdFactory$get$1.f26346k = y0Var12;
                                                deviceIdFactory$get$1.f26347l = e1Var10;
                                                deviceIdFactory$get$1.f26348m = k1Var10;
                                                deviceIdFactory$get$1.n = n1Var9;
                                                deviceIdFactory$get$1.o = q1Var9;
                                                deviceIdFactory$get$1.p = t1Var6;
                                                w1Var9 = w1Var8;
                                                deviceIdFactory$get$1.q = w1Var9;
                                                q1Var10 = q1Var9;
                                                deviceIdFactory$get$1.r = z1Var5;
                                                deviceIdFactory$get$1.s = f2Var4;
                                                deviceIdFactory$get$1.t = i2Var3;
                                                deviceIdFactory$get$1.u = l2Var;
                                                t1Var7 = t1Var6;
                                                j11 = j10;
                                                deviceIdFactory$get$1.v = j11;
                                                deviceIdFactory$get$1.y = 19;
                                                rVar12 = hVar4.a(deviceIdFactory$get$1);
                                                coroutineSingletons14 = coroutineSingletons13;
                                                if (rVar12 == coroutineSingletons14) {
                                                    return coroutineSingletons14;
                                                }
                                                map24 = map23;
                                                l2Var2 = l2Var;
                                                lVar13 = lVar12;
                                                rVar11 = rVar10;
                                                n1Var10 = n1Var9;
                                                k1Var11 = k1Var10;
                                                j0Var12 = j0Var11;
                                                g0Var10 = g0Var9;
                                                e1Var11 = e1Var10;
                                                y0Var13 = y0Var12;
                                                m0Var13 = m0Var12;
                                                p0Var13 = p0Var12;
                                                a0Var9 = a0Var8;
                                                i2Var4 = i2Var3;
                                                map25 = map22;
                                                f2Var5 = f2Var4;
                                                z1Var6 = z1Var5;
                                                q1Var11 = q1Var10;
                                                dVar22 = dVar21;
                                                t1Var8 = t1Var7;
                                                w1Var10 = w1Var9;
                                                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 4:
                j3 = deviceIdFactory$get$1.v;
                com.swiggy.app.core.deviceid.lib.info.r rVar20 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar18 = deviceIdFactory$get$1.f26340e;
                a0 a0Var12 = deviceIdFactory$get$1.f26339d;
                Map map29 = deviceIdFactory$get$1.f26338c;
                Map map30 = deviceIdFactory$get$1.b;
                d dVar30 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                dVar2 = dVar30;
                map7 = map30;
                map8 = map29;
                a0Var3 = a0Var12;
                lVar3 = lVar18;
                rVar2 = rVar20;
                g0Var2 = (g0) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.e eVar6 = dVar2.f26370e;
                deviceIdFactory$get$1.f26337a = dVar2;
                deviceIdFactory$get$1.b = map7;
                deviceIdFactory$get$1.f26338c = map8;
                deviceIdFactory$get$1.f26339d = a0Var3;
                deviceIdFactory$get$1.f26340e = lVar3;
                deviceIdFactory$get$1.f26341f = rVar2;
                deviceIdFactory$get$1.f26342g = g0Var2;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 5;
                eVar6.getClass();
                availableLocalesSignal = (AvailableLocalesSignal) eVar6.f26528a.getF87262a();
                if (availableLocalesSignal != null) {
                    value9 = EmptyList.f87280a;
                } else {
                    value9 = EmptyList.f87280a;
                }
                List<? extends String> list115 = value9;
                defaultLanguageSignal = (DefaultLanguageSignal) eVar6.f26529c.getF87262a();
                if (defaultLanguageSignal != null) {
                    value10 = defaultLanguageSignal.getValue();
                } else {
                    value10 = null;
                }
                regionCountrySignal = (RegionCountrySignal) eVar6.b.getF87262a();
                if (regionCountrySignal != null) {
                    value11 = regionCountrySignal.getValue();
                } else {
                    value11 = null;
                }
                ringtoneSourceSignal = (RingtoneSourceSignal) eVar6.f26530d.getF87262a();
                if (ringtoneSourceSignal != null) {
                    value12 = ringtoneSourceSignal.getValue();
                } else {
                    value12 = null;
                }
                timezoneSignal = (TimezoneSignal) eVar6.f26531e.getF87262a();
                if (timezoneSignal != null) {
                    value13 = timezoneSignal.getValue();
                } else {
                    value13 = null;
                }
                rVar12 = new j0(list115, value10, value11, value12, value13);
                if (rVar12 != coroutineSingletons15) {
                    j0Var = (j0) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.f fVar5 = dVar2.f26371f;
                    deviceIdFactory$get$1.f26337a = dVar2;
                    deviceIdFactory$get$1.b = map7;
                    deviceIdFactory$get$1.f26338c = map8;
                    deviceIdFactory$get$1.f26339d = a0Var3;
                    deviceIdFactory$get$1.f26340e = lVar3;
                    deviceIdFactory$get$1.f26341f = rVar2;
                    deviceIdFactory$get$1.f26342g = g0Var2;
                    deviceIdFactory$get$1.f26343h = j0Var;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 6;
                    fVar5.getClass();
                    encryptionStatusSignal = (EncryptionStatusSignal) fVar5.f26532a.getF87262a();
                    if (encryptionStatusSignal != null) {
                        value14 = encryptionStatusSignal.getValue();
                    } else {
                        value14 = null;
                    }
                    isPinSecurityEnabledSignal = (IsPinSecurityEnabledSignal) fVar5.b.getF87262a();
                    if (isPinSecurityEnabledSignal != null) {
                        value15 = isPinSecurityEnabledSignal.getValue();
                    } else {
                        value15 = null;
                    }
                    securityProvidersSignal = (SecurityProvidersSignal) fVar5.f26533c.getF87262a();
                    if (securityProvidersSignal != null) {
                        mapC2 = kotlin.collections.p0.c();
                    } else {
                        mapC2 = kotlin.collections.p0.c();
                    }
                    m0Var = new m0(value14, value15, mapC2);
                    if (m0Var != coroutineSingletons15) {
                        map9 = map7;
                        a0Var4 = a0Var3;
                        rVar3 = rVar2;
                        j0Var2 = j0Var;
                        rVar12 = m0Var;
                        dVar3 = dVar2;
                        map10 = map8;
                        lVar4 = lVar3;
                        g0Var3 = g0Var2;
                        m0Var2 = (m0) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.g gVar5 = dVar3.f26372g;
                        deviceIdFactory$get$1.f26337a = dVar3;
                        deviceIdFactory$get$1.b = map9;
                        deviceIdFactory$get$1.f26338c = map10;
                        deviceIdFactory$get$1.f26339d = a0Var4;
                        deviceIdFactory$get$1.f26340e = lVar4;
                        deviceIdFactory$get$1.f26341f = rVar3;
                        deviceIdFactory$get$1.f26342g = g0Var3;
                        deviceIdFactory$get$1.f26343h = j0Var2;
                        deviceIdFactory$get$1.f26344i = m0Var2;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 7;
                        fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar5.f26534a.getF87262a();
                        if (fingerprintSensorStatusSignal != null) {
                            value17 = fingerprintSensorStatusSignal.getValue();
                        } else {
                            value17 = null;
                        }
                        p0Var = new p0(value17);
                        if (p0Var != coroutineSingletons15) {
                            rVar12 = p0Var;
                            p0Var2 = (p0) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.i iVar5 = dVar3.f26373h;
                            deviceIdFactory$get$1.f26337a = dVar3;
                            deviceIdFactory$get$1.b = map9;
                            deviceIdFactory$get$1.f26338c = map10;
                            deviceIdFactory$get$1.f26339d = a0Var4;
                            deviceIdFactory$get$1.f26340e = lVar4;
                            deviceIdFactory$get$1.f26341f = rVar3;
                            deviceIdFactory$get$1.f26342g = g0Var3;
                            deviceIdFactory$get$1.f26343h = j0Var2;
                            deviceIdFactory$get$1.f26344i = m0Var2;
                            deviceIdFactory$get$1.f26345j = p0Var2;
                            deviceIdFactory$get$1.v = j3;
                            deviceIdFactory$get$1.y = 8;
                            glesVersionSignal = (GlesVersionSignal) iVar5.f26536a.getF87262a();
                            if (glesVersionSignal != null) {
                                value18 = glesVersionSignal.getValue();
                            } else {
                                value18 = null;
                            }
                            y0Var = new y0(value18);
                            if (y0Var != coroutineSingletons15) {
                                map11 = map9;
                                a0Var5 = a0Var4;
                                rVar4 = rVar3;
                                j0Var3 = j0Var2;
                                p0Var3 = p0Var2;
                                rVar12 = y0Var;
                                dVar4 = dVar3;
                                map12 = map10;
                                lVar5 = lVar4;
                                g0Var4 = g0Var3;
                                m0Var3 = m0Var2;
                                y0Var2 = (y0) rVar12;
                                com.swiggy.app.core.deviceid.lib.infoproviders.j jVar5 = dVar4.f26374i;
                                deviceIdFactory$get$1.f26337a = dVar4;
                                map13 = map12;
                                deviceIdFactory$get$1.b = map11;
                                deviceIdFactory$get$1.f26338c = map13;
                                deviceIdFactory$get$1.f26339d = a0Var5;
                                deviceIdFactory$get$1.f26340e = lVar5;
                                deviceIdFactory$get$1.f26341f = rVar4;
                                deviceIdFactory$get$1.f26342g = g0Var4;
                                deviceIdFactory$get$1.f26343h = j0Var3;
                                deviceIdFactory$get$1.f26344i = m0Var3;
                                deviceIdFactory$get$1.f26345j = p0Var3;
                                deviceIdFactory$get$1.f26346k = y0Var2;
                                deviceIdFactory$get$1.v = j3;
                                deviceIdFactory$get$1.y = 9;
                                inputDevicesV2Signal = (InputDevicesV2Signal) jVar5.f26537a.getF87262a();
                                if (inputDevicesV2Signal != null) {
                                    arrayList4 = EmptyList.f87280a;
                                } else {
                                    arrayList4 = EmptyList.f87280a;
                                }
                                rVar12 = new e1(arrayList4);
                                if (rVar12 != coroutineSingletons15) {
                                    map14 = map13;
                                    y0Var3 = y0Var2;
                                    j4 = j3;
                                    e1Var = (e1) rVar12;
                                    map15 = map14;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.k kVar5 = dVar4.f26375j;
                                    deviceIdFactory$get$1.f26337a = dVar4;
                                    map16 = map11;
                                    deviceIdFactory$get$1.b = map16;
                                    deviceIdFactory$get$1.f26338c = map15;
                                    deviceIdFactory$get$1.f26339d = a0Var5;
                                    deviceIdFactory$get$1.f26340e = lVar5;
                                    deviceIdFactory$get$1.f26341f = rVar4;
                                    deviceIdFactory$get$1.f26342g = g0Var4;
                                    deviceIdFactory$get$1.f26343h = j0Var3;
                                    deviceIdFactory$get$1.f26344i = m0Var3;
                                    deviceIdFactory$get$1.f26345j = p0Var3;
                                    deviceIdFactory$get$1.f26346k = y0Var3;
                                    deviceIdFactory$get$1.f26347l = e1Var;
                                    deviceIdFactory$get$1.v = j4;
                                    deviceIdFactory$get$1.y = 10;
                                    y0Var4 = y0Var3;
                                    k1Var = new k1(kVar5.f26538a, kVar5.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar5.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar5.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar5.f26541e.getF87262a()).f26623a));
                                    if (k1Var != coroutineSingletons15) {
                                        map17 = map15;
                                        obj2 = k1Var;
                                        dVar5 = dVar4;
                                        map18 = map16;
                                        rVar5 = rVar4;
                                        lVar6 = lVar5;
                                        m0Var4 = m0Var3;
                                        j0Var4 = j0Var3;
                                        y0Var5 = y0Var4;
                                        long j110 = j4;
                                        e1Var2 = e1Var;
                                        a0Var6 = a0Var5;
                                        g0Var5 = g0Var4;
                                        p0Var4 = p0Var3;
                                        j5 = j110;
                                        k1Var2 = (k1) obj2;
                                        map19 = map18;
                                        com.swiggy.app.core.deviceid.lib.infoproviders.l lVar19 = dVar5.f26376k;
                                        deviceIdFactory$get$1.f26337a = dVar5;
                                        dVar6 = dVar5;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map17;
                                        deviceIdFactory$get$1.f26339d = a0Var6;
                                        deviceIdFactory$get$1.f26340e = lVar6;
                                        deviceIdFactory$get$1.f26341f = rVar5;
                                        deviceIdFactory$get$1.f26342g = g0Var5;
                                        deviceIdFactory$get$1.f26343h = j0Var4;
                                        deviceIdFactory$get$1.f26344i = m0Var4;
                                        deviceIdFactory$get$1.f26345j = p0Var4;
                                        deviceIdFactory$get$1.f26346k = y0Var5;
                                        deviceIdFactory$get$1.f26347l = e1Var2;
                                        deviceIdFactory$get$1.f26348m = k1Var2;
                                        deviceIdFactory$get$1.v = j5;
                                        deviceIdFactory$get$1.y = 11;
                                        totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar19.f26544d.getF87262a();
                                        if (totalExternalStorageSpaceSignal != null) {
                                            value20 = totalExternalStorageSpaceSignal.getValue();
                                        } else {
                                            value20 = null;
                                        }
                                        freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar19.f26545e.getF87262a();
                                        if (freeExternalStorageSpaceSignal != null) {
                                            value21 = freeExternalStorageSpaceSignal.getValue();
                                        } else {
                                            value21 = null;
                                        }
                                        totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar19.b.getF87262a();
                                        if (totalInternalStorageSpaceSignal != null) {
                                            value22 = totalInternalStorageSpaceSignal.getValue();
                                        } else {
                                            value22 = null;
                                        }
                                        freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar19.f26543c.getF87262a();
                                        if (freeInternalStorageSpaceSignal != null) {
                                            value23 = freeInternalStorageSpaceSignal.getValue();
                                        } else {
                                            value23 = null;
                                        }
                                        totalRamSignal = (TotalRamSignal) lVar19.f26542a.getF87262a();
                                        if (totalRamSignal != null) {
                                            value24 = totalRamSignal.getValue();
                                        } else {
                                            value24 = null;
                                        }
                                        n1Var = new n1(value20, value21, value22, value23, value24);
                                        if (n1Var != coroutineSingletons15) {
                                            map20 = map17;
                                            obj3 = n1Var;
                                            rVar6 = rVar5;
                                            dVar7 = dVar6;
                                            j0Var5 = j0Var4;
                                            p0Var5 = p0Var4;
                                            e1 e1Var16 = e1Var2;
                                            a0Var7 = a0Var6;
                                            lVar7 = lVar6;
                                            g0Var6 = g0Var5;
                                            m0Var5 = m0Var4;
                                            y0Var6 = y0Var5;
                                            j6 = j5;
                                            e1Var3 = e1Var16;
                                            n1Var2 = (n1) obj3;
                                            m mVar5 = dVar7.f26377l;
                                            deviceIdFactory$get$1.f26337a = dVar7;
                                            dVar8 = dVar7;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map20;
                                            deviceIdFactory$get$1.f26339d = a0Var7;
                                            deviceIdFactory$get$1.f26340e = lVar7;
                                            deviceIdFactory$get$1.f26341f = rVar6;
                                            deviceIdFactory$get$1.f26342g = g0Var6;
                                            deviceIdFactory$get$1.f26343h = j0Var5;
                                            deviceIdFactory$get$1.f26344i = m0Var5;
                                            deviceIdFactory$get$1.f26345j = p0Var5;
                                            deviceIdFactory$get$1.f26346k = y0Var6;
                                            deviceIdFactory$get$1.f26347l = e1Var3;
                                            deviceIdFactory$get$1.f26348m = k1Var2;
                                            deviceIdFactory$get$1.n = n1Var2;
                                            deviceIdFactory$get$1.v = j6;
                                            deviceIdFactory$get$1.y = 12;
                                            bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar5.f26546a.getF87262a();
                                            if (bVar2 != null) {
                                                list3 = EmptyList.f87280a;
                                            } else {
                                                list3 = EmptyList.f87280a;
                                            }
                                            lVar8 = lVar7;
                                            list4 = (List) CollectionsKt.W(0, list3);
                                            if (list4 == null) {
                                                list4 = EmptyList.f87280a;
                                            }
                                            List list116 = list4;
                                            list5 = (List) CollectionsKt.W(1, list3);
                                            if (list5 == null) {
                                                list5 = EmptyList.f87280a;
                                            }
                                            List list117 = list5;
                                            eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar5.b.getF87262a();
                                            if (eVar != null) {
                                                boolValueOf = Boolean.valueOf(eVar.f26628a);
                                            } else {
                                                boolValueOf = null;
                                            }
                                            q1Var = new q1(list116, list117, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar5.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar5.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar5.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar5.f26550f.getF87262a()).f26624a);
                                            if (q1Var == coroutineSingletons15) {
                                                return coroutineSingletons15;
                                            }
                                            com.swiggy.app.core.deviceid.lib.info.r rVar111 = rVar6;
                                            a0Var8 = a0Var7;
                                            rVar7 = rVar111;
                                            coroutineSingletons = coroutineSingletons15;
                                            g0Var7 = g0Var6;
                                            j0Var6 = j0Var5;
                                            m0Var6 = m0Var5;
                                            p0Var6 = p0Var5;
                                            y0Var7 = y0Var6;
                                            e1Var4 = e1Var3;
                                            n1Var3 = n1Var2;
                                            k1Var3 = k1Var2;
                                            lVar9 = lVar8;
                                            map21 = map20;
                                            obj4 = q1Var;
                                            dVar9 = dVar8;
                                            q1Var2 = (q1) obj4;
                                            j7 = j6;
                                            n nVar5 = dVar9.f26378m;
                                            deviceIdFactory$get$1.f26337a = dVar9;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map21;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar9;
                                            deviceIdFactory$get$1.f26341f = rVar7;
                                            deviceIdFactory$get$1.f26342g = g0Var7;
                                            deviceIdFactory$get$1.f26343h = j0Var6;
                                            deviceIdFactory$get$1.f26344i = m0Var6;
                                            deviceIdFactory$get$1.f26345j = p0Var6;
                                            deviceIdFactory$get$1.f26346k = y0Var7;
                                            deviceIdFactory$get$1.f26347l = e1Var4;
                                            deviceIdFactory$get$1.f26348m = k1Var3;
                                            deviceIdFactory$get$1.n = n1Var3;
                                            deviceIdFactory$get$1.o = q1Var2;
                                            dVar10 = dVar9;
                                            deviceIdFactory$get$1.v = j7;
                                            deviceIdFactory$get$1.y = 13;
                                            manufacturerNameSignal = (ManufacturerNameSignal) nVar5.f26552c.getF87262a();
                                            if (manufacturerNameSignal != null) {
                                                value25 = manufacturerNameSignal.getValue();
                                            } else {
                                                value25 = null;
                                            }
                                            modelNameSignal = (ModelNameSignal) nVar5.b.getF87262a();
                                            if (modelNameSignal != null) {
                                                value26 = modelNameSignal.getValue();
                                            } else {
                                                value26 = null;
                                            }
                                            String str11114 = Build.PRODUCT;
                                            String str11115 = Build.BRAND;
                                            androidVersionSignal = (AndroidVersionSignal) nVar5.f26551a.getF87262a();
                                            if (androidVersionSignal != null) {
                                                value27 = androidVersionSignal.getValue();
                                            } else {
                                                value27 = null;
                                            }
                                            sdkVersionSignal = (SdkVersionSignal) nVar5.f26554e.getF87262a();
                                            if (sdkVersionSignal != null) {
                                                value28 = sdkVersionSignal.getValue();
                                            } else {
                                                value28 = null;
                                            }
                                            String str11116 = Build.BOARD;
                                            String str11117 = Build.DEVICE;
                                            String str11118 = Build.FINGERPRINT;
                                            kernelVersionSignal = (KernelVersionSignal) nVar5.f26553d.getF87262a();
                                            if (kernelVersionSignal != null) {
                                                value29 = kernelVersionSignal.getValue();
                                            } else {
                                                value29 = null;
                                            }
                                            String str11119 = Build.ID;
                                            t1Var = new t1(value25, value26, value27, value28, value29);
                                            coroutineSingletons2 = coroutineSingletons;
                                            if (t1Var == coroutineSingletons2) {
                                                return coroutineSingletons2;
                                            }
                                            coroutineSingletons3 = coroutineSingletons2;
                                            lVar10 = lVar9;
                                            rVar8 = rVar7;
                                            q1Var3 = q1Var2;
                                            obj5 = t1Var;
                                            j0Var7 = j0Var6;
                                            m0Var7 = m0Var6;
                                            p0Var7 = p0Var6;
                                            y0Var8 = y0Var7;
                                            e1Var5 = e1Var4;
                                            n1Var4 = n1Var3;
                                            k1Var4 = k1Var3;
                                            t1Var2 = (t1) obj5;
                                            o oVar6 = dVar10.n;
                                            deviceIdFactory$get$1.f26337a = dVar10;
                                            dVar11 = dVar10;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map21;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar10;
                                            deviceIdFactory$get$1.f26341f = rVar8;
                                            deviceIdFactory$get$1.f26342g = g0Var7;
                                            deviceIdFactory$get$1.f26343h = j0Var7;
                                            deviceIdFactory$get$1.f26344i = m0Var7;
                                            deviceIdFactory$get$1.f26345j = p0Var7;
                                            deviceIdFactory$get$1.f26346k = y0Var8;
                                            deviceIdFactory$get$1.f26347l = e1Var5;
                                            deviceIdFactory$get$1.f26348m = k1Var4;
                                            deviceIdFactory$get$1.n = n1Var4;
                                            deviceIdFactory$get$1.o = q1Var3;
                                            deviceIdFactory$get$1.p = t1Var2;
                                            lVar11 = lVar10;
                                            j0Var8 = j0Var7;
                                            deviceIdFactory$get$1.v = j7;
                                            deviceIdFactory$get$1.y = 14;
                                            String str26 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar6.f26555a.getF87262a()).f26612a;
                                            String str27 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar6.f26557d.getF87262a()).f26617a;
                                            int i7 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar6.b.getF87262a()).f26613a;
                                            String str111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar6.f26556c.getF87262a()).f26614a;
                                            boolean z5 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar6.f26558e.getF87262a()).f26610a;
                                            long j111 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar6.f26559f.getF87262a()).f26611a;
                                            String str111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar6.f26560g.getF87262a()).f26615a;
                                            String str111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar6.f26562i.getF87262a()).f26616a;
                                            String str111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar6.f26561h.getF87262a()).f26618a;
                                            applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar6.f26563j.getF87262a();
                                            if (applicationsDetailedListSignal != null) {
                                                q1Var4 = q1Var3;
                                                rVar9 = rVar8;
                                                list6 = EmptyList.f87280a;
                                            } else {
                                                q1Var4 = q1Var3;
                                                rVar9 = rVar8;
                                                list6 = EmptyList.f87280a;
                                            }
                                            w1Var = new w1(str26, str27, str111110, i7, z5, j111, str111111, str111112, str111113, list6);
                                            coroutineSingletons4 = coroutineSingletons3;
                                            if (w1Var == coroutineSingletons4) {
                                                return coroutineSingletons4;
                                            }
                                            coroutineSingletons5 = coroutineSingletons4;
                                            j0Var9 = j0Var8;
                                            y0Var9 = y0Var8;
                                            p0Var8 = p0Var7;
                                            m0Var8 = m0Var7;
                                            lVar12 = lVar11;
                                            n1Var5 = n1Var4;
                                            k1Var5 = k1Var4;
                                            e1Var6 = e1Var5;
                                            g0Var8 = g0Var7;
                                            q1Var5 = q1Var4;
                                            obj6 = w1Var;
                                            t1Var3 = t1Var2;
                                            dVar12 = dVar11;
                                            rVar10 = rVar9;
                                            w1Var2 = (w1) obj6;
                                            p pVar5 = dVar12.o;
                                            deviceIdFactory$get$1.f26337a = dVar12;
                                            dVar13 = dVar12;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map21;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar12;
                                            deviceIdFactory$get$1.f26341f = rVar10;
                                            deviceIdFactory$get$1.f26342g = g0Var8;
                                            deviceIdFactory$get$1.f26343h = j0Var9;
                                            deviceIdFactory$get$1.f26344i = m0Var8;
                                            deviceIdFactory$get$1.f26345j = p0Var8;
                                            deviceIdFactory$get$1.f26346k = y0Var9;
                                            deviceIdFactory$get$1.f26347l = e1Var6;
                                            deviceIdFactory$get$1.f26348m = k1Var5;
                                            deviceIdFactory$get$1.n = n1Var5;
                                            deviceIdFactory$get$1.o = q1Var5;
                                            deviceIdFactory$get$1.p = t1Var3;
                                            deviceIdFactory$get$1.q = w1Var2;
                                            j0Var10 = j0Var9;
                                            deviceIdFactory$get$1.v = j7;
                                            deviceIdFactory$get$1.y = 15;
                                            Float fValueOf5 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar5.b.getF87262a()).f26632a);
                                            Integer numValueOf6 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar5.f26566d.getF87262a()).f26631a);
                                            Lazy lazy9 = pVar5.f26565c;
                                            z1Var = new z1(fValueOf5, numValueOf6, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy9.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy9.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar5.f26564a.getF87262a()).f26630a));
                                            coroutineSingletons6 = coroutineSingletons5;
                                            if (z1Var == coroutineSingletons6) {
                                                return coroutineSingletons6;
                                            }
                                            w1Var3 = w1Var2;
                                            obj7 = z1Var;
                                            dVar14 = dVar13;
                                            p0 p0Var18 = p0Var8;
                                            y0Var10 = y0Var9;
                                            e1Var7 = e1Var6;
                                            k1Var6 = k1Var5;
                                            n1Var6 = n1Var5;
                                            q1Var6 = q1Var5;
                                            t1Var4 = t1Var3;
                                            g0Var9 = g0Var8;
                                            p0Var9 = p0Var18;
                                            coroutineSingletons7 = coroutineSingletons6;
                                            m0Var9 = m0Var8;
                                            j0Var11 = j0Var10;
                                            z1Var2 = (z1) obj7;
                                            q qVar6 = dVar14.p;
                                            deviceIdFactory$get$1.f26337a = dVar14;
                                            dVar15 = dVar14;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map21;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar12;
                                            deviceIdFactory$get$1.f26341f = rVar10;
                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                            deviceIdFactory$get$1.f26344i = m0Var9;
                                            deviceIdFactory$get$1.f26345j = p0Var9;
                                            deviceIdFactory$get$1.f26346k = y0Var10;
                                            deviceIdFactory$get$1.f26347l = e1Var7;
                                            deviceIdFactory$get$1.f26348m = k1Var6;
                                            deviceIdFactory$get$1.n = n1Var6;
                                            deviceIdFactory$get$1.o = q1Var6;
                                            deviceIdFactory$get$1.p = t1Var4;
                                            w1Var4 = w1Var3;
                                            deviceIdFactory$get$1.q = w1Var4;
                                            m0Var10 = m0Var9;
                                            deviceIdFactory$get$1.r = z1Var2;
                                            deviceIdFactory$get$1.v = j7;
                                            deviceIdFactory$get$1.y = 16;
                                            Boolean boolValueOf6 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar6.f26567a.getF87262a()).f26634a);
                                            sensorsSignal = (SensorsSignal) qVar6.b.getF87262a();
                                            if (sensorsSignal != null) {
                                                arrayList5 = EmptyList.f87280a;
                                            } else {
                                                arrayList5 = EmptyList.f87280a;
                                            }
                                            f2Var = new f2(boolValueOf6, arrayList5);
                                            coroutineSingletons8 = coroutineSingletons7;
                                            if (f2Var == coroutineSingletons8) {
                                                return coroutineSingletons8;
                                            }
                                            coroutineSingletons9 = coroutineSingletons8;
                                            q1Var7 = q1Var6;
                                            n1Var7 = n1Var6;
                                            k1Var7 = k1Var6;
                                            e1Var8 = e1Var7;
                                            p0Var10 = p0Var9;
                                            t1Var5 = t1Var4;
                                            m0Var11 = m0Var10;
                                            y0Var11 = y0Var10;
                                            z1Var3 = z1Var2;
                                            obj8 = f2Var;
                                            dVar16 = dVar15;
                                            w1Var5 = w1Var4;
                                            f2Var2 = (f2) obj8;
                                            r rVar112 = dVar16.q;
                                            deviceIdFactory$get$1.f26337a = dVar16;
                                            dVar17 = dVar16;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map21;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar12;
                                            deviceIdFactory$get$1.f26341f = rVar10;
                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                            deviceIdFactory$get$1.f26344i = m0Var11;
                                            deviceIdFactory$get$1.f26345j = p0Var10;
                                            deviceIdFactory$get$1.f26346k = y0Var11;
                                            deviceIdFactory$get$1.f26347l = e1Var8;
                                            deviceIdFactory$get$1.f26348m = k1Var7;
                                            deviceIdFactory$get$1.n = n1Var7;
                                            deviceIdFactory$get$1.o = q1Var7;
                                            deviceIdFactory$get$1.p = t1Var5;
                                            w1Var6 = w1Var5;
                                            deviceIdFactory$get$1.q = w1Var6;
                                            e1Var9 = e1Var8;
                                            deviceIdFactory$get$1.r = z1Var3;
                                            deviceIdFactory$get$1.s = f2Var2;
                                            deviceIdFactory$get$1.v = j7;
                                            deviceIdFactory$get$1.y = 17;
                                            accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar112.f26568a.getF87262a();
                                            if (accessibilityEnabledSignal != null) {
                                                value32 = accessibilityEnabledSignal.getValue();
                                            } else {
                                                value32 = null;
                                            }
                                            adbEnabledSignal = (AdbEnabledSignal) rVar112.b.getF87262a();
                                            if (adbEnabledSignal != null) {
                                                value33 = adbEnabledSignal.getValue();
                                            } else {
                                                value33 = null;
                                            }
                                            alarmAlertPathSignal = (AlarmAlertPathSignal) rVar112.f26569c.getF87262a();
                                            if (alarmAlertPathSignal != null) {
                                                value34 = alarmAlertPathSignal.getValue();
                                            } else {
                                                value34 = null;
                                            }
                                            dateFormatSignal = (DateFormatSignal) rVar112.f26570d.getF87262a();
                                            if (dateFormatSignal != null) {
                                                value35 = dateFormatSignal.getValue();
                                            } else {
                                                value35 = null;
                                            }
                                            defaultInputMethodSignal = (DefaultInputMethodSignal) rVar112.f26571e.getF87262a();
                                            if (defaultInputMethodSignal != null) {
                                                value36 = defaultInputMethodSignal.getValue();
                                            } else {
                                                value36 = null;
                                            }
                                            developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar112.f26572f.getF87262a();
                                            if (developmentSettingsEnabledSignal != null) {
                                                value37 = developmentSettingsEnabledSignal.getValue();
                                            } else {
                                                value37 = null;
                                            }
                                            endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar112.f26573g.getF87262a();
                                            if (endButtonBehaviourSignal != null) {
                                                value38 = endButtonBehaviourSignal.getValue();
                                            } else {
                                                value38 = null;
                                            }
                                            fontScaleSignal = (FontScaleSignal) rVar112.f26574h.getF87262a();
                                            if (fontScaleSignal != null) {
                                                fG = null;
                                            } else {
                                                fG = null;
                                            }
                                            screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar112.f26575i.getF87262a();
                                            if (screenOffTimeoutSignal != null) {
                                                lS0 = null;
                                            } else {
                                                lS0 = null;
                                            }
                                            touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar112.f26576j.getF87262a();
                                            if (touchExplorationEnabledSignal != null) {
                                                value39 = touchExplorationEnabledSignal.getValue();
                                            } else {
                                                value39 = null;
                                            }
                                            transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar112.f26577k.getF87262a();
                                            if (transitionAnimationScaleSignal != null) {
                                                fG2 = null;
                                            } else {
                                                fG2 = null;
                                            }
                                            windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar112.f26578l.getF87262a();
                                            if (windowAnimationScaleSignal != null) {
                                                fG3 = null;
                                            } else {
                                                fG3 = null;
                                            }
                                            i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                            coroutineSingletons10 = coroutineSingletons9;
                                            if (i2Var == coroutineSingletons10) {
                                                return coroutineSingletons10;
                                            }
                                            j8 = j7;
                                            z1Var4 = z1Var3;
                                            f2Var3 = f2Var2;
                                            coroutineSingletons11 = coroutineSingletons10;
                                            obj9 = i2Var;
                                            k1Var8 = k1Var7;
                                            m0Var12 = m0Var11;
                                            p0Var11 = p0Var10;
                                            dVar18 = dVar17;
                                            n1Var8 = n1Var7;
                                            y0Var12 = y0Var11;
                                            e1Var10 = e1Var9;
                                            w1Var7 = w1Var6;
                                            q1Var8 = q1Var7;
                                            t1Var6 = t1Var5;
                                            j9 = j8;
                                            i2Var2 = (i2) obj9;
                                            s sVar5 = dVar18.r;
                                            deviceIdFactory$get$1.f26337a = dVar18;
                                            dVar19 = dVar18;
                                            deviceIdFactory$get$1.b = map19;
                                            deviceIdFactory$get$1.f26338c = map21;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar12;
                                            deviceIdFactory$get$1.f26341f = rVar10;
                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                            deviceIdFactory$get$1.f26344i = m0Var12;
                                            deviceIdFactory$get$1.f26345j = p0Var11;
                                            deviceIdFactory$get$1.f26346k = y0Var12;
                                            deviceIdFactory$get$1.f26347l = e1Var10;
                                            deviceIdFactory$get$1.f26348m = k1Var8;
                                            deviceIdFactory$get$1.n = n1Var8;
                                            deviceIdFactory$get$1.o = q1Var8;
                                            deviceIdFactory$get$1.p = t1Var6;
                                            w1 w1Var15 = w1Var7;
                                            deviceIdFactory$get$1.q = w1Var15;
                                            k1Var9 = k1Var8;
                                            deviceIdFactory$get$1.r = z1Var4;
                                            deviceIdFactory$get$1.s = f2Var3;
                                            deviceIdFactory$get$1.t = i2Var2;
                                            w1Var8 = w1Var15;
                                            deviceIdFactory$get$1.v = j9;
                                            deviceIdFactory$get$1.y = 18;
                                            sVar5.getClass();
                                            coroutineSingletons12 = coroutineSingletons11;
                                            rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar5.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar5.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar5.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar5.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar5.f26582e.getF87262a()).f26638a);
                                            if (rVar12 == coroutineSingletons12) {
                                                return coroutineSingletons12;
                                            }
                                            map22 = map19;
                                            map23 = map21;
                                            p0Var12 = p0Var11;
                                            n1Var9 = n1Var8;
                                            k1Var10 = k1Var9;
                                            f2Var4 = f2Var3;
                                            i2Var3 = i2Var2;
                                            coroutineSingletons13 = coroutineSingletons12;
                                            q1Var9 = q1Var8;
                                            dVar20 = dVar19;
                                            z1Var5 = z1Var4;
                                            j10 = j9;
                                            l2Var = (l2) rVar12;
                                            com.swiggy.app.core.deviceid.lib.infoproviders.h hVar5 = dVar20.s;
                                            deviceIdFactory$get$1.f26337a = dVar20;
                                            dVar21 = dVar20;
                                            deviceIdFactory$get$1.b = map22;
                                            deviceIdFactory$get$1.f26338c = map23;
                                            deviceIdFactory$get$1.f26339d = a0Var8;
                                            deviceIdFactory$get$1.f26340e = lVar12;
                                            deviceIdFactory$get$1.f26341f = rVar10;
                                            deviceIdFactory$get$1.f26342g = g0Var9;
                                            deviceIdFactory$get$1.f26343h = j0Var11;
                                            deviceIdFactory$get$1.f26344i = m0Var12;
                                            deviceIdFactory$get$1.f26345j = p0Var12;
                                            deviceIdFactory$get$1.f26346k = y0Var12;
                                            deviceIdFactory$get$1.f26347l = e1Var10;
                                            deviceIdFactory$get$1.f26348m = k1Var10;
                                            deviceIdFactory$get$1.n = n1Var9;
                                            deviceIdFactory$get$1.o = q1Var9;
                                            deviceIdFactory$get$1.p = t1Var6;
                                            w1Var9 = w1Var8;
                                            deviceIdFactory$get$1.q = w1Var9;
                                            q1Var10 = q1Var9;
                                            deviceIdFactory$get$1.r = z1Var5;
                                            deviceIdFactory$get$1.s = f2Var4;
                                            deviceIdFactory$get$1.t = i2Var3;
                                            deviceIdFactory$get$1.u = l2Var;
                                            t1Var7 = t1Var6;
                                            j11 = j10;
                                            deviceIdFactory$get$1.v = j11;
                                            deviceIdFactory$get$1.y = 19;
                                            rVar12 = hVar5.a(deviceIdFactory$get$1);
                                            coroutineSingletons14 = coroutineSingletons13;
                                            if (rVar12 == coroutineSingletons14) {
                                                return coroutineSingletons14;
                                            }
                                            map24 = map23;
                                            l2Var2 = l2Var;
                                            lVar13 = lVar12;
                                            rVar11 = rVar10;
                                            n1Var10 = n1Var9;
                                            k1Var11 = k1Var10;
                                            j0Var12 = j0Var11;
                                            g0Var10 = g0Var9;
                                            e1Var11 = e1Var10;
                                            y0Var13 = y0Var12;
                                            m0Var13 = m0Var12;
                                            p0Var13 = p0Var12;
                                            a0Var9 = a0Var8;
                                            i2Var4 = i2Var3;
                                            map25 = map22;
                                            f2Var5 = f2Var4;
                                            z1Var6 = z1Var5;
                                            q1Var11 = q1Var10;
                                            dVar22 = dVar21;
                                            t1Var8 = t1Var7;
                                            w1Var10 = w1Var9;
                                            return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 5:
                j3 = deviceIdFactory$get$1.v;
                g0Var2 = deviceIdFactory$get$1.f26342g;
                rVar2 = deviceIdFactory$get$1.f26341f;
                lVar3 = deviceIdFactory$get$1.f26340e;
                a0Var3 = deviceIdFactory$get$1.f26339d;
                map8 = deviceIdFactory$get$1.f26338c;
                map7 = deviceIdFactory$get$1.b;
                dVar2 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                j0Var = (j0) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.f fVar6 = dVar2.f26371f;
                deviceIdFactory$get$1.f26337a = dVar2;
                deviceIdFactory$get$1.b = map7;
                deviceIdFactory$get$1.f26338c = map8;
                deviceIdFactory$get$1.f26339d = a0Var3;
                deviceIdFactory$get$1.f26340e = lVar3;
                deviceIdFactory$get$1.f26341f = rVar2;
                deviceIdFactory$get$1.f26342g = g0Var2;
                deviceIdFactory$get$1.f26343h = j0Var;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 6;
                fVar6.getClass();
                encryptionStatusSignal = (EncryptionStatusSignal) fVar6.f26532a.getF87262a();
                if (encryptionStatusSignal != null) {
                    value14 = encryptionStatusSignal.getValue();
                } else {
                    value14 = null;
                }
                isPinSecurityEnabledSignal = (IsPinSecurityEnabledSignal) fVar6.b.getF87262a();
                if (isPinSecurityEnabledSignal != null) {
                    value15 = isPinSecurityEnabledSignal.getValue();
                } else {
                    value15 = null;
                }
                securityProvidersSignal = (SecurityProvidersSignal) fVar6.f26533c.getF87262a();
                if (securityProvidersSignal != null) {
                    mapC2 = kotlin.collections.p0.c();
                } else {
                    mapC2 = kotlin.collections.p0.c();
                }
                m0Var = new m0(value14, value15, mapC2);
                if (m0Var != coroutineSingletons15) {
                    map9 = map7;
                    a0Var4 = a0Var3;
                    rVar3 = rVar2;
                    j0Var2 = j0Var;
                    rVar12 = m0Var;
                    dVar3 = dVar2;
                    map10 = map8;
                    lVar4 = lVar3;
                    g0Var3 = g0Var2;
                    m0Var2 = (m0) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.g gVar6 = dVar3.f26372g;
                    deviceIdFactory$get$1.f26337a = dVar3;
                    deviceIdFactory$get$1.b = map9;
                    deviceIdFactory$get$1.f26338c = map10;
                    deviceIdFactory$get$1.f26339d = a0Var4;
                    deviceIdFactory$get$1.f26340e = lVar4;
                    deviceIdFactory$get$1.f26341f = rVar3;
                    deviceIdFactory$get$1.f26342g = g0Var3;
                    deviceIdFactory$get$1.f26343h = j0Var2;
                    deviceIdFactory$get$1.f26344i = m0Var2;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 7;
                    fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar6.f26534a.getF87262a();
                    if (fingerprintSensorStatusSignal != null) {
                        value17 = fingerprintSensorStatusSignal.getValue();
                    } else {
                        value17 = null;
                    }
                    p0Var = new p0(value17);
                    if (p0Var != coroutineSingletons15) {
                        rVar12 = p0Var;
                        p0Var2 = (p0) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.i iVar6 = dVar3.f26373h;
                        deviceIdFactory$get$1.f26337a = dVar3;
                        deviceIdFactory$get$1.b = map9;
                        deviceIdFactory$get$1.f26338c = map10;
                        deviceIdFactory$get$1.f26339d = a0Var4;
                        deviceIdFactory$get$1.f26340e = lVar4;
                        deviceIdFactory$get$1.f26341f = rVar3;
                        deviceIdFactory$get$1.f26342g = g0Var3;
                        deviceIdFactory$get$1.f26343h = j0Var2;
                        deviceIdFactory$get$1.f26344i = m0Var2;
                        deviceIdFactory$get$1.f26345j = p0Var2;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 8;
                        glesVersionSignal = (GlesVersionSignal) iVar6.f26536a.getF87262a();
                        if (glesVersionSignal != null) {
                            value18 = glesVersionSignal.getValue();
                        } else {
                            value18 = null;
                        }
                        y0Var = new y0(value18);
                        if (y0Var != coroutineSingletons15) {
                            map11 = map9;
                            a0Var5 = a0Var4;
                            rVar4 = rVar3;
                            j0Var3 = j0Var2;
                            p0Var3 = p0Var2;
                            rVar12 = y0Var;
                            dVar4 = dVar3;
                            map12 = map10;
                            lVar5 = lVar4;
                            g0Var4 = g0Var3;
                            m0Var3 = m0Var2;
                            y0Var2 = (y0) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.j jVar6 = dVar4.f26374i;
                            deviceIdFactory$get$1.f26337a = dVar4;
                            map13 = map12;
                            deviceIdFactory$get$1.b = map11;
                            deviceIdFactory$get$1.f26338c = map13;
                            deviceIdFactory$get$1.f26339d = a0Var5;
                            deviceIdFactory$get$1.f26340e = lVar5;
                            deviceIdFactory$get$1.f26341f = rVar4;
                            deviceIdFactory$get$1.f26342g = g0Var4;
                            deviceIdFactory$get$1.f26343h = j0Var3;
                            deviceIdFactory$get$1.f26344i = m0Var3;
                            deviceIdFactory$get$1.f26345j = p0Var3;
                            deviceIdFactory$get$1.f26346k = y0Var2;
                            deviceIdFactory$get$1.v = j3;
                            deviceIdFactory$get$1.y = 9;
                            inputDevicesV2Signal = (InputDevicesV2Signal) jVar6.f26537a.getF87262a();
                            if (inputDevicesV2Signal != null) {
                                arrayList4 = EmptyList.f87280a;
                            } else {
                                arrayList4 = EmptyList.f87280a;
                            }
                            rVar12 = new e1(arrayList4);
                            if (rVar12 != coroutineSingletons15) {
                                map14 = map13;
                                y0Var3 = y0Var2;
                                j4 = j3;
                                e1Var = (e1) rVar12;
                                map15 = map14;
                                com.swiggy.app.core.deviceid.lib.infoproviders.k kVar6 = dVar4.f26375j;
                                deviceIdFactory$get$1.f26337a = dVar4;
                                map16 = map11;
                                deviceIdFactory$get$1.b = map16;
                                deviceIdFactory$get$1.f26338c = map15;
                                deviceIdFactory$get$1.f26339d = a0Var5;
                                deviceIdFactory$get$1.f26340e = lVar5;
                                deviceIdFactory$get$1.f26341f = rVar4;
                                deviceIdFactory$get$1.f26342g = g0Var4;
                                deviceIdFactory$get$1.f26343h = j0Var3;
                                deviceIdFactory$get$1.f26344i = m0Var3;
                                deviceIdFactory$get$1.f26345j = p0Var3;
                                deviceIdFactory$get$1.f26346k = y0Var3;
                                deviceIdFactory$get$1.f26347l = e1Var;
                                deviceIdFactory$get$1.v = j4;
                                deviceIdFactory$get$1.y = 10;
                                y0Var4 = y0Var3;
                                k1Var = new k1(kVar6.f26538a, kVar6.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar6.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar6.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar6.f26541e.getF87262a()).f26623a));
                                if (k1Var != coroutineSingletons15) {
                                    map17 = map15;
                                    obj2 = k1Var;
                                    dVar5 = dVar4;
                                    map18 = map16;
                                    rVar5 = rVar4;
                                    lVar6 = lVar5;
                                    m0Var4 = m0Var3;
                                    j0Var4 = j0Var3;
                                    y0Var5 = y0Var4;
                                    long j112 = j4;
                                    e1Var2 = e1Var;
                                    a0Var6 = a0Var5;
                                    g0Var5 = g0Var4;
                                    p0Var4 = p0Var3;
                                    j5 = j112;
                                    k1Var2 = (k1) obj2;
                                    map19 = map18;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.l lVar110 = dVar5.f26376k;
                                    deviceIdFactory$get$1.f26337a = dVar5;
                                    dVar6 = dVar5;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map17;
                                    deviceIdFactory$get$1.f26339d = a0Var6;
                                    deviceIdFactory$get$1.f26340e = lVar6;
                                    deviceIdFactory$get$1.f26341f = rVar5;
                                    deviceIdFactory$get$1.f26342g = g0Var5;
                                    deviceIdFactory$get$1.f26343h = j0Var4;
                                    deviceIdFactory$get$1.f26344i = m0Var4;
                                    deviceIdFactory$get$1.f26345j = p0Var4;
                                    deviceIdFactory$get$1.f26346k = y0Var5;
                                    deviceIdFactory$get$1.f26347l = e1Var2;
                                    deviceIdFactory$get$1.f26348m = k1Var2;
                                    deviceIdFactory$get$1.v = j5;
                                    deviceIdFactory$get$1.y = 11;
                                    totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar110.f26544d.getF87262a();
                                    if (totalExternalStorageSpaceSignal != null) {
                                        value20 = totalExternalStorageSpaceSignal.getValue();
                                    } else {
                                        value20 = null;
                                    }
                                    freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar110.f26545e.getF87262a();
                                    if (freeExternalStorageSpaceSignal != null) {
                                        value21 = freeExternalStorageSpaceSignal.getValue();
                                    } else {
                                        value21 = null;
                                    }
                                    totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar110.b.getF87262a();
                                    if (totalInternalStorageSpaceSignal != null) {
                                        value22 = totalInternalStorageSpaceSignal.getValue();
                                    } else {
                                        value22 = null;
                                    }
                                    freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar110.f26543c.getF87262a();
                                    if (freeInternalStorageSpaceSignal != null) {
                                        value23 = freeInternalStorageSpaceSignal.getValue();
                                    } else {
                                        value23 = null;
                                    }
                                    totalRamSignal = (TotalRamSignal) lVar110.f26542a.getF87262a();
                                    if (totalRamSignal != null) {
                                        value24 = totalRamSignal.getValue();
                                    } else {
                                        value24 = null;
                                    }
                                    n1Var = new n1(value20, value21, value22, value23, value24);
                                    if (n1Var != coroutineSingletons15) {
                                        map20 = map17;
                                        obj3 = n1Var;
                                        rVar6 = rVar5;
                                        dVar7 = dVar6;
                                        j0Var5 = j0Var4;
                                        p0Var5 = p0Var4;
                                        e1 e1Var17 = e1Var2;
                                        a0Var7 = a0Var6;
                                        lVar7 = lVar6;
                                        g0Var6 = g0Var5;
                                        m0Var5 = m0Var4;
                                        y0Var6 = y0Var5;
                                        j6 = j5;
                                        e1Var3 = e1Var17;
                                        n1Var2 = (n1) obj3;
                                        m mVar6 = dVar7.f26377l;
                                        deviceIdFactory$get$1.f26337a = dVar7;
                                        dVar8 = dVar7;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map20;
                                        deviceIdFactory$get$1.f26339d = a0Var7;
                                        deviceIdFactory$get$1.f26340e = lVar7;
                                        deviceIdFactory$get$1.f26341f = rVar6;
                                        deviceIdFactory$get$1.f26342g = g0Var6;
                                        deviceIdFactory$get$1.f26343h = j0Var5;
                                        deviceIdFactory$get$1.f26344i = m0Var5;
                                        deviceIdFactory$get$1.f26345j = p0Var5;
                                        deviceIdFactory$get$1.f26346k = y0Var6;
                                        deviceIdFactory$get$1.f26347l = e1Var3;
                                        deviceIdFactory$get$1.f26348m = k1Var2;
                                        deviceIdFactory$get$1.n = n1Var2;
                                        deviceIdFactory$get$1.v = j6;
                                        deviceIdFactory$get$1.y = 12;
                                        bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar6.f26546a.getF87262a();
                                        if (bVar2 != null) {
                                            list3 = EmptyList.f87280a;
                                        } else {
                                            list3 = EmptyList.f87280a;
                                        }
                                        lVar8 = lVar7;
                                        list4 = (List) CollectionsKt.W(0, list3);
                                        if (list4 == null) {
                                            list4 = EmptyList.f87280a;
                                        }
                                        List list118 = list4;
                                        list5 = (List) CollectionsKt.W(1, list3);
                                        if (list5 == null) {
                                            list5 = EmptyList.f87280a;
                                        }
                                        List list119 = list5;
                                        eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar6.b.getF87262a();
                                        if (eVar != null) {
                                            boolValueOf = Boolean.valueOf(eVar.f26628a);
                                        } else {
                                            boolValueOf = null;
                                        }
                                        q1Var = new q1(list118, list119, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar6.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar6.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar6.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar6.f26550f.getF87262a()).f26624a);
                                        if (q1Var == coroutineSingletons15) {
                                            return coroutineSingletons15;
                                        }
                                        com.swiggy.app.core.deviceid.lib.info.r rVar113 = rVar6;
                                        a0Var8 = a0Var7;
                                        rVar7 = rVar113;
                                        coroutineSingletons = coroutineSingletons15;
                                        g0Var7 = g0Var6;
                                        j0Var6 = j0Var5;
                                        m0Var6 = m0Var5;
                                        p0Var6 = p0Var5;
                                        y0Var7 = y0Var6;
                                        e1Var4 = e1Var3;
                                        n1Var3 = n1Var2;
                                        k1Var3 = k1Var2;
                                        lVar9 = lVar8;
                                        map21 = map20;
                                        obj4 = q1Var;
                                        dVar9 = dVar8;
                                        q1Var2 = (q1) obj4;
                                        j7 = j6;
                                        n nVar6 = dVar9.f26378m;
                                        deviceIdFactory$get$1.f26337a = dVar9;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map21;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar9;
                                        deviceIdFactory$get$1.f26341f = rVar7;
                                        deviceIdFactory$get$1.f26342g = g0Var7;
                                        deviceIdFactory$get$1.f26343h = j0Var6;
                                        deviceIdFactory$get$1.f26344i = m0Var6;
                                        deviceIdFactory$get$1.f26345j = p0Var6;
                                        deviceIdFactory$get$1.f26346k = y0Var7;
                                        deviceIdFactory$get$1.f26347l = e1Var4;
                                        deviceIdFactory$get$1.f26348m = k1Var3;
                                        deviceIdFactory$get$1.n = n1Var3;
                                        deviceIdFactory$get$1.o = q1Var2;
                                        dVar10 = dVar9;
                                        deviceIdFactory$get$1.v = j7;
                                        deviceIdFactory$get$1.y = 13;
                                        manufacturerNameSignal = (ManufacturerNameSignal) nVar6.f26552c.getF87262a();
                                        if (manufacturerNameSignal != null) {
                                            value25 = manufacturerNameSignal.getValue();
                                        } else {
                                            value25 = null;
                                        }
                                        modelNameSignal = (ModelNameSignal) nVar6.b.getF87262a();
                                        if (modelNameSignal != null) {
                                            value26 = modelNameSignal.getValue();
                                        } else {
                                            value26 = null;
                                        }
                                        String str111114 = Build.PRODUCT;
                                        String str111115 = Build.BRAND;
                                        androidVersionSignal = (AndroidVersionSignal) nVar6.f26551a.getF87262a();
                                        if (androidVersionSignal != null) {
                                            value27 = androidVersionSignal.getValue();
                                        } else {
                                            value27 = null;
                                        }
                                        sdkVersionSignal = (SdkVersionSignal) nVar6.f26554e.getF87262a();
                                        if (sdkVersionSignal != null) {
                                            value28 = sdkVersionSignal.getValue();
                                        } else {
                                            value28 = null;
                                        }
                                        String str111116 = Build.BOARD;
                                        String str111117 = Build.DEVICE;
                                        String str111118 = Build.FINGERPRINT;
                                        kernelVersionSignal = (KernelVersionSignal) nVar6.f26553d.getF87262a();
                                        if (kernelVersionSignal != null) {
                                            value29 = kernelVersionSignal.getValue();
                                        } else {
                                            value29 = null;
                                        }
                                        String str111119 = Build.ID;
                                        t1Var = new t1(value25, value26, value27, value28, value29);
                                        coroutineSingletons2 = coroutineSingletons;
                                        if (t1Var == coroutineSingletons2) {
                                            return coroutineSingletons2;
                                        }
                                        coroutineSingletons3 = coroutineSingletons2;
                                        lVar10 = lVar9;
                                        rVar8 = rVar7;
                                        q1Var3 = q1Var2;
                                        obj5 = t1Var;
                                        j0Var7 = j0Var6;
                                        m0Var7 = m0Var6;
                                        p0Var7 = p0Var6;
                                        y0Var8 = y0Var7;
                                        e1Var5 = e1Var4;
                                        n1Var4 = n1Var3;
                                        k1Var4 = k1Var3;
                                        t1Var2 = (t1) obj5;
                                        o oVar7 = dVar10.n;
                                        deviceIdFactory$get$1.f26337a = dVar10;
                                        dVar11 = dVar10;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map21;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar10;
                                        deviceIdFactory$get$1.f26341f = rVar8;
                                        deviceIdFactory$get$1.f26342g = g0Var7;
                                        deviceIdFactory$get$1.f26343h = j0Var7;
                                        deviceIdFactory$get$1.f26344i = m0Var7;
                                        deviceIdFactory$get$1.f26345j = p0Var7;
                                        deviceIdFactory$get$1.f26346k = y0Var8;
                                        deviceIdFactory$get$1.f26347l = e1Var5;
                                        deviceIdFactory$get$1.f26348m = k1Var4;
                                        deviceIdFactory$get$1.n = n1Var4;
                                        deviceIdFactory$get$1.o = q1Var3;
                                        deviceIdFactory$get$1.p = t1Var2;
                                        lVar11 = lVar10;
                                        j0Var8 = j0Var7;
                                        deviceIdFactory$get$1.v = j7;
                                        deviceIdFactory$get$1.y = 14;
                                        String str28 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar7.f26555a.getF87262a()).f26612a;
                                        String str29 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar7.f26557d.getF87262a()).f26617a;
                                        int i8 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar7.b.getF87262a()).f26613a;
                                        String str1111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar7.f26556c.getF87262a()).f26614a;
                                        boolean z6 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar7.f26558e.getF87262a()).f26610a;
                                        long j113 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar7.f26559f.getF87262a()).f26611a;
                                        String str1111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar7.f26560g.getF87262a()).f26615a;
                                        String str1111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar7.f26562i.getF87262a()).f26616a;
                                        String str1111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar7.f26561h.getF87262a()).f26618a;
                                        applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar7.f26563j.getF87262a();
                                        if (applicationsDetailedListSignal != null) {
                                            q1Var4 = q1Var3;
                                            rVar9 = rVar8;
                                            list6 = EmptyList.f87280a;
                                        } else {
                                            q1Var4 = q1Var3;
                                            rVar9 = rVar8;
                                            list6 = EmptyList.f87280a;
                                        }
                                        w1Var = new w1(str28, str29, str1111110, i8, z6, j113, str1111111, str1111112, str1111113, list6);
                                        coroutineSingletons4 = coroutineSingletons3;
                                        if (w1Var == coroutineSingletons4) {
                                            return coroutineSingletons4;
                                        }
                                        coroutineSingletons5 = coroutineSingletons4;
                                        j0Var9 = j0Var8;
                                        y0Var9 = y0Var8;
                                        p0Var8 = p0Var7;
                                        m0Var8 = m0Var7;
                                        lVar12 = lVar11;
                                        n1Var5 = n1Var4;
                                        k1Var5 = k1Var4;
                                        e1Var6 = e1Var5;
                                        g0Var8 = g0Var7;
                                        q1Var5 = q1Var4;
                                        obj6 = w1Var;
                                        t1Var3 = t1Var2;
                                        dVar12 = dVar11;
                                        rVar10 = rVar9;
                                        w1Var2 = (w1) obj6;
                                        p pVar6 = dVar12.o;
                                        deviceIdFactory$get$1.f26337a = dVar12;
                                        dVar13 = dVar12;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map21;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar12;
                                        deviceIdFactory$get$1.f26341f = rVar10;
                                        deviceIdFactory$get$1.f26342g = g0Var8;
                                        deviceIdFactory$get$1.f26343h = j0Var9;
                                        deviceIdFactory$get$1.f26344i = m0Var8;
                                        deviceIdFactory$get$1.f26345j = p0Var8;
                                        deviceIdFactory$get$1.f26346k = y0Var9;
                                        deviceIdFactory$get$1.f26347l = e1Var6;
                                        deviceIdFactory$get$1.f26348m = k1Var5;
                                        deviceIdFactory$get$1.n = n1Var5;
                                        deviceIdFactory$get$1.o = q1Var5;
                                        deviceIdFactory$get$1.p = t1Var3;
                                        deviceIdFactory$get$1.q = w1Var2;
                                        j0Var10 = j0Var9;
                                        deviceIdFactory$get$1.v = j7;
                                        deviceIdFactory$get$1.y = 15;
                                        Float fValueOf6 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar6.b.getF87262a()).f26632a);
                                        Integer numValueOf7 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar6.f26566d.getF87262a()).f26631a);
                                        Lazy lazy10 = pVar6.f26565c;
                                        z1Var = new z1(fValueOf6, numValueOf7, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy10.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy10.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar6.f26564a.getF87262a()).f26630a));
                                        coroutineSingletons6 = coroutineSingletons5;
                                        if (z1Var == coroutineSingletons6) {
                                            return coroutineSingletons6;
                                        }
                                        w1Var3 = w1Var2;
                                        obj7 = z1Var;
                                        dVar14 = dVar13;
                                        p0 p0Var19 = p0Var8;
                                        y0Var10 = y0Var9;
                                        e1Var7 = e1Var6;
                                        k1Var6 = k1Var5;
                                        n1Var6 = n1Var5;
                                        q1Var6 = q1Var5;
                                        t1Var4 = t1Var3;
                                        g0Var9 = g0Var8;
                                        p0Var9 = p0Var19;
                                        coroutineSingletons7 = coroutineSingletons6;
                                        m0Var9 = m0Var8;
                                        j0Var11 = j0Var10;
                                        z1Var2 = (z1) obj7;
                                        q qVar7 = dVar14.p;
                                        deviceIdFactory$get$1.f26337a = dVar14;
                                        dVar15 = dVar14;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map21;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar12;
                                        deviceIdFactory$get$1.f26341f = rVar10;
                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                        deviceIdFactory$get$1.f26344i = m0Var9;
                                        deviceIdFactory$get$1.f26345j = p0Var9;
                                        deviceIdFactory$get$1.f26346k = y0Var10;
                                        deviceIdFactory$get$1.f26347l = e1Var7;
                                        deviceIdFactory$get$1.f26348m = k1Var6;
                                        deviceIdFactory$get$1.n = n1Var6;
                                        deviceIdFactory$get$1.o = q1Var6;
                                        deviceIdFactory$get$1.p = t1Var4;
                                        w1Var4 = w1Var3;
                                        deviceIdFactory$get$1.q = w1Var4;
                                        m0Var10 = m0Var9;
                                        deviceIdFactory$get$1.r = z1Var2;
                                        deviceIdFactory$get$1.v = j7;
                                        deviceIdFactory$get$1.y = 16;
                                        Boolean boolValueOf7 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar7.f26567a.getF87262a()).f26634a);
                                        sensorsSignal = (SensorsSignal) qVar7.b.getF87262a();
                                        if (sensorsSignal != null) {
                                            arrayList5 = EmptyList.f87280a;
                                        } else {
                                            arrayList5 = EmptyList.f87280a;
                                        }
                                        f2Var = new f2(boolValueOf7, arrayList5);
                                        coroutineSingletons8 = coroutineSingletons7;
                                        if (f2Var == coroutineSingletons8) {
                                            return coroutineSingletons8;
                                        }
                                        coroutineSingletons9 = coroutineSingletons8;
                                        q1Var7 = q1Var6;
                                        n1Var7 = n1Var6;
                                        k1Var7 = k1Var6;
                                        e1Var8 = e1Var7;
                                        p0Var10 = p0Var9;
                                        t1Var5 = t1Var4;
                                        m0Var11 = m0Var10;
                                        y0Var11 = y0Var10;
                                        z1Var3 = z1Var2;
                                        obj8 = f2Var;
                                        dVar16 = dVar15;
                                        w1Var5 = w1Var4;
                                        f2Var2 = (f2) obj8;
                                        r rVar114 = dVar16.q;
                                        deviceIdFactory$get$1.f26337a = dVar16;
                                        dVar17 = dVar16;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map21;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar12;
                                        deviceIdFactory$get$1.f26341f = rVar10;
                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                        deviceIdFactory$get$1.f26344i = m0Var11;
                                        deviceIdFactory$get$1.f26345j = p0Var10;
                                        deviceIdFactory$get$1.f26346k = y0Var11;
                                        deviceIdFactory$get$1.f26347l = e1Var8;
                                        deviceIdFactory$get$1.f26348m = k1Var7;
                                        deviceIdFactory$get$1.n = n1Var7;
                                        deviceIdFactory$get$1.o = q1Var7;
                                        deviceIdFactory$get$1.p = t1Var5;
                                        w1Var6 = w1Var5;
                                        deviceIdFactory$get$1.q = w1Var6;
                                        e1Var9 = e1Var8;
                                        deviceIdFactory$get$1.r = z1Var3;
                                        deviceIdFactory$get$1.s = f2Var2;
                                        deviceIdFactory$get$1.v = j7;
                                        deviceIdFactory$get$1.y = 17;
                                        accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar114.f26568a.getF87262a();
                                        if (accessibilityEnabledSignal != null) {
                                            value32 = accessibilityEnabledSignal.getValue();
                                        } else {
                                            value32 = null;
                                        }
                                        adbEnabledSignal = (AdbEnabledSignal) rVar114.b.getF87262a();
                                        if (adbEnabledSignal != null) {
                                            value33 = adbEnabledSignal.getValue();
                                        } else {
                                            value33 = null;
                                        }
                                        alarmAlertPathSignal = (AlarmAlertPathSignal) rVar114.f26569c.getF87262a();
                                        if (alarmAlertPathSignal != null) {
                                            value34 = alarmAlertPathSignal.getValue();
                                        } else {
                                            value34 = null;
                                        }
                                        dateFormatSignal = (DateFormatSignal) rVar114.f26570d.getF87262a();
                                        if (dateFormatSignal != null) {
                                            value35 = dateFormatSignal.getValue();
                                        } else {
                                            value35 = null;
                                        }
                                        defaultInputMethodSignal = (DefaultInputMethodSignal) rVar114.f26571e.getF87262a();
                                        if (defaultInputMethodSignal != null) {
                                            value36 = defaultInputMethodSignal.getValue();
                                        } else {
                                            value36 = null;
                                        }
                                        developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar114.f26572f.getF87262a();
                                        if (developmentSettingsEnabledSignal != null) {
                                            value37 = developmentSettingsEnabledSignal.getValue();
                                        } else {
                                            value37 = null;
                                        }
                                        endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar114.f26573g.getF87262a();
                                        if (endButtonBehaviourSignal != null) {
                                            value38 = endButtonBehaviourSignal.getValue();
                                        } else {
                                            value38 = null;
                                        }
                                        fontScaleSignal = (FontScaleSignal) rVar114.f26574h.getF87262a();
                                        if (fontScaleSignal != null) {
                                            fG = null;
                                        } else {
                                            fG = null;
                                        }
                                        screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar114.f26575i.getF87262a();
                                        if (screenOffTimeoutSignal != null) {
                                            lS0 = null;
                                        } else {
                                            lS0 = null;
                                        }
                                        touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar114.f26576j.getF87262a();
                                        if (touchExplorationEnabledSignal != null) {
                                            value39 = touchExplorationEnabledSignal.getValue();
                                        } else {
                                            value39 = null;
                                        }
                                        transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar114.f26577k.getF87262a();
                                        if (transitionAnimationScaleSignal != null) {
                                            fG2 = null;
                                        } else {
                                            fG2 = null;
                                        }
                                        windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar114.f26578l.getF87262a();
                                        if (windowAnimationScaleSignal != null) {
                                            fG3 = null;
                                        } else {
                                            fG3 = null;
                                        }
                                        i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                        coroutineSingletons10 = coroutineSingletons9;
                                        if (i2Var == coroutineSingletons10) {
                                            return coroutineSingletons10;
                                        }
                                        j8 = j7;
                                        z1Var4 = z1Var3;
                                        f2Var3 = f2Var2;
                                        coroutineSingletons11 = coroutineSingletons10;
                                        obj9 = i2Var;
                                        k1Var8 = k1Var7;
                                        m0Var12 = m0Var11;
                                        p0Var11 = p0Var10;
                                        dVar18 = dVar17;
                                        n1Var8 = n1Var7;
                                        y0Var12 = y0Var11;
                                        e1Var10 = e1Var9;
                                        w1Var7 = w1Var6;
                                        q1Var8 = q1Var7;
                                        t1Var6 = t1Var5;
                                        j9 = j8;
                                        i2Var2 = (i2) obj9;
                                        s sVar6 = dVar18.r;
                                        deviceIdFactory$get$1.f26337a = dVar18;
                                        dVar19 = dVar18;
                                        deviceIdFactory$get$1.b = map19;
                                        deviceIdFactory$get$1.f26338c = map21;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar12;
                                        deviceIdFactory$get$1.f26341f = rVar10;
                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                        deviceIdFactory$get$1.f26344i = m0Var12;
                                        deviceIdFactory$get$1.f26345j = p0Var11;
                                        deviceIdFactory$get$1.f26346k = y0Var12;
                                        deviceIdFactory$get$1.f26347l = e1Var10;
                                        deviceIdFactory$get$1.f26348m = k1Var8;
                                        deviceIdFactory$get$1.n = n1Var8;
                                        deviceIdFactory$get$1.o = q1Var8;
                                        deviceIdFactory$get$1.p = t1Var6;
                                        w1 w1Var16 = w1Var7;
                                        deviceIdFactory$get$1.q = w1Var16;
                                        k1Var9 = k1Var8;
                                        deviceIdFactory$get$1.r = z1Var4;
                                        deviceIdFactory$get$1.s = f2Var3;
                                        deviceIdFactory$get$1.t = i2Var2;
                                        w1Var8 = w1Var16;
                                        deviceIdFactory$get$1.v = j9;
                                        deviceIdFactory$get$1.y = 18;
                                        sVar6.getClass();
                                        coroutineSingletons12 = coroutineSingletons11;
                                        rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar6.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar6.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar6.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar6.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar6.f26582e.getF87262a()).f26638a);
                                        if (rVar12 == coroutineSingletons12) {
                                            return coroutineSingletons12;
                                        }
                                        map22 = map19;
                                        map23 = map21;
                                        p0Var12 = p0Var11;
                                        n1Var9 = n1Var8;
                                        k1Var10 = k1Var9;
                                        f2Var4 = f2Var3;
                                        i2Var3 = i2Var2;
                                        coroutineSingletons13 = coroutineSingletons12;
                                        q1Var9 = q1Var8;
                                        dVar20 = dVar19;
                                        z1Var5 = z1Var4;
                                        j10 = j9;
                                        l2Var = (l2) rVar12;
                                        com.swiggy.app.core.deviceid.lib.infoproviders.h hVar6 = dVar20.s;
                                        deviceIdFactory$get$1.f26337a = dVar20;
                                        dVar21 = dVar20;
                                        deviceIdFactory$get$1.b = map22;
                                        deviceIdFactory$get$1.f26338c = map23;
                                        deviceIdFactory$get$1.f26339d = a0Var8;
                                        deviceIdFactory$get$1.f26340e = lVar12;
                                        deviceIdFactory$get$1.f26341f = rVar10;
                                        deviceIdFactory$get$1.f26342g = g0Var9;
                                        deviceIdFactory$get$1.f26343h = j0Var11;
                                        deviceIdFactory$get$1.f26344i = m0Var12;
                                        deviceIdFactory$get$1.f26345j = p0Var12;
                                        deviceIdFactory$get$1.f26346k = y0Var12;
                                        deviceIdFactory$get$1.f26347l = e1Var10;
                                        deviceIdFactory$get$1.f26348m = k1Var10;
                                        deviceIdFactory$get$1.n = n1Var9;
                                        deviceIdFactory$get$1.o = q1Var9;
                                        deviceIdFactory$get$1.p = t1Var6;
                                        w1Var9 = w1Var8;
                                        deviceIdFactory$get$1.q = w1Var9;
                                        q1Var10 = q1Var9;
                                        deviceIdFactory$get$1.r = z1Var5;
                                        deviceIdFactory$get$1.s = f2Var4;
                                        deviceIdFactory$get$1.t = i2Var3;
                                        deviceIdFactory$get$1.u = l2Var;
                                        t1Var7 = t1Var6;
                                        j11 = j10;
                                        deviceIdFactory$get$1.v = j11;
                                        deviceIdFactory$get$1.y = 19;
                                        rVar12 = hVar6.a(deviceIdFactory$get$1);
                                        coroutineSingletons14 = coroutineSingletons13;
                                        if (rVar12 == coroutineSingletons14) {
                                            return coroutineSingletons14;
                                        }
                                        map24 = map23;
                                        l2Var2 = l2Var;
                                        lVar13 = lVar12;
                                        rVar11 = rVar10;
                                        n1Var10 = n1Var9;
                                        k1Var11 = k1Var10;
                                        j0Var12 = j0Var11;
                                        g0Var10 = g0Var9;
                                        e1Var11 = e1Var10;
                                        y0Var13 = y0Var12;
                                        m0Var13 = m0Var12;
                                        p0Var13 = p0Var12;
                                        a0Var9 = a0Var8;
                                        i2Var4 = i2Var3;
                                        map25 = map22;
                                        f2Var5 = f2Var4;
                                        z1Var6 = z1Var5;
                                        q1Var11 = q1Var10;
                                        dVar22 = dVar21;
                                        t1Var8 = t1Var7;
                                        w1Var10 = w1Var9;
                                        return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 6:
                j3 = deviceIdFactory$get$1.v;
                j0 j0Var13 = deviceIdFactory$get$1.f26343h;
                g0 g0Var11 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar21 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar20 = deviceIdFactory$get$1.f26340e;
                a0 a0Var13 = deviceIdFactory$get$1.f26339d;
                Map map31 = deviceIdFactory$get$1.f26338c;
                Map map32 = deviceIdFactory$get$1.b;
                d dVar31 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                dVar3 = dVar31;
                map9 = map32;
                map10 = map31;
                a0Var4 = a0Var13;
                lVar4 = lVar20;
                rVar3 = rVar21;
                g0Var3 = g0Var11;
                j0Var2 = j0Var13;
                m0Var2 = (m0) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.g gVar7 = dVar3.f26372g;
                deviceIdFactory$get$1.f26337a = dVar3;
                deviceIdFactory$get$1.b = map9;
                deviceIdFactory$get$1.f26338c = map10;
                deviceIdFactory$get$1.f26339d = a0Var4;
                deviceIdFactory$get$1.f26340e = lVar4;
                deviceIdFactory$get$1.f26341f = rVar3;
                deviceIdFactory$get$1.f26342g = g0Var3;
                deviceIdFactory$get$1.f26343h = j0Var2;
                deviceIdFactory$get$1.f26344i = m0Var2;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 7;
                fingerprintSensorStatusSignal = (FingerprintSensorStatusSignal) gVar7.f26534a.getF87262a();
                if (fingerprintSensorStatusSignal != null) {
                    value17 = fingerprintSensorStatusSignal.getValue();
                } else {
                    value17 = null;
                }
                p0Var = new p0(value17);
                if (p0Var != coroutineSingletons15) {
                    rVar12 = p0Var;
                    p0Var2 = (p0) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.i iVar7 = dVar3.f26373h;
                    deviceIdFactory$get$1.f26337a = dVar3;
                    deviceIdFactory$get$1.b = map9;
                    deviceIdFactory$get$1.f26338c = map10;
                    deviceIdFactory$get$1.f26339d = a0Var4;
                    deviceIdFactory$get$1.f26340e = lVar4;
                    deviceIdFactory$get$1.f26341f = rVar3;
                    deviceIdFactory$get$1.f26342g = g0Var3;
                    deviceIdFactory$get$1.f26343h = j0Var2;
                    deviceIdFactory$get$1.f26344i = m0Var2;
                    deviceIdFactory$get$1.f26345j = p0Var2;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 8;
                    glesVersionSignal = (GlesVersionSignal) iVar7.f26536a.getF87262a();
                    if (glesVersionSignal != null) {
                        value18 = glesVersionSignal.getValue();
                    } else {
                        value18 = null;
                    }
                    y0Var = new y0(value18);
                    if (y0Var != coroutineSingletons15) {
                        map11 = map9;
                        a0Var5 = a0Var4;
                        rVar4 = rVar3;
                        j0Var3 = j0Var2;
                        p0Var3 = p0Var2;
                        rVar12 = y0Var;
                        dVar4 = dVar3;
                        map12 = map10;
                        lVar5 = lVar4;
                        g0Var4 = g0Var3;
                        m0Var3 = m0Var2;
                        y0Var2 = (y0) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.j jVar7 = dVar4.f26374i;
                        deviceIdFactory$get$1.f26337a = dVar4;
                        map13 = map12;
                        deviceIdFactory$get$1.b = map11;
                        deviceIdFactory$get$1.f26338c = map13;
                        deviceIdFactory$get$1.f26339d = a0Var5;
                        deviceIdFactory$get$1.f26340e = lVar5;
                        deviceIdFactory$get$1.f26341f = rVar4;
                        deviceIdFactory$get$1.f26342g = g0Var4;
                        deviceIdFactory$get$1.f26343h = j0Var3;
                        deviceIdFactory$get$1.f26344i = m0Var3;
                        deviceIdFactory$get$1.f26345j = p0Var3;
                        deviceIdFactory$get$1.f26346k = y0Var2;
                        deviceIdFactory$get$1.v = j3;
                        deviceIdFactory$get$1.y = 9;
                        inputDevicesV2Signal = (InputDevicesV2Signal) jVar7.f26537a.getF87262a();
                        if (inputDevicesV2Signal != null) {
                            arrayList4 = EmptyList.f87280a;
                        } else {
                            arrayList4 = EmptyList.f87280a;
                        }
                        rVar12 = new e1(arrayList4);
                        if (rVar12 != coroutineSingletons15) {
                            map14 = map13;
                            y0Var3 = y0Var2;
                            j4 = j3;
                            e1Var = (e1) rVar12;
                            map15 = map14;
                            com.swiggy.app.core.deviceid.lib.infoproviders.k kVar7 = dVar4.f26375j;
                            deviceIdFactory$get$1.f26337a = dVar4;
                            map16 = map11;
                            deviceIdFactory$get$1.b = map16;
                            deviceIdFactory$get$1.f26338c = map15;
                            deviceIdFactory$get$1.f26339d = a0Var5;
                            deviceIdFactory$get$1.f26340e = lVar5;
                            deviceIdFactory$get$1.f26341f = rVar4;
                            deviceIdFactory$get$1.f26342g = g0Var4;
                            deviceIdFactory$get$1.f26343h = j0Var3;
                            deviceIdFactory$get$1.f26344i = m0Var3;
                            deviceIdFactory$get$1.f26345j = p0Var3;
                            deviceIdFactory$get$1.f26346k = y0Var3;
                            deviceIdFactory$get$1.f26347l = e1Var;
                            deviceIdFactory$get$1.v = j4;
                            deviceIdFactory$get$1.y = 10;
                            y0Var4 = y0Var3;
                            k1Var = new k1(kVar7.f26538a, kVar7.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar7.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar7.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar7.f26541e.getF87262a()).f26623a));
                            if (k1Var != coroutineSingletons15) {
                                map17 = map15;
                                obj2 = k1Var;
                                dVar5 = dVar4;
                                map18 = map16;
                                rVar5 = rVar4;
                                lVar6 = lVar5;
                                m0Var4 = m0Var3;
                                j0Var4 = j0Var3;
                                y0Var5 = y0Var4;
                                long j114 = j4;
                                e1Var2 = e1Var;
                                a0Var6 = a0Var5;
                                g0Var5 = g0Var4;
                                p0Var4 = p0Var3;
                                j5 = j114;
                                k1Var2 = (k1) obj2;
                                map19 = map18;
                                com.swiggy.app.core.deviceid.lib.infoproviders.l lVar111 = dVar5.f26376k;
                                deviceIdFactory$get$1.f26337a = dVar5;
                                dVar6 = dVar5;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map17;
                                deviceIdFactory$get$1.f26339d = a0Var6;
                                deviceIdFactory$get$1.f26340e = lVar6;
                                deviceIdFactory$get$1.f26341f = rVar5;
                                deviceIdFactory$get$1.f26342g = g0Var5;
                                deviceIdFactory$get$1.f26343h = j0Var4;
                                deviceIdFactory$get$1.f26344i = m0Var4;
                                deviceIdFactory$get$1.f26345j = p0Var4;
                                deviceIdFactory$get$1.f26346k = y0Var5;
                                deviceIdFactory$get$1.f26347l = e1Var2;
                                deviceIdFactory$get$1.f26348m = k1Var2;
                                deviceIdFactory$get$1.v = j5;
                                deviceIdFactory$get$1.y = 11;
                                totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar111.f26544d.getF87262a();
                                if (totalExternalStorageSpaceSignal != null) {
                                    value20 = totalExternalStorageSpaceSignal.getValue();
                                } else {
                                    value20 = null;
                                }
                                freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar111.f26545e.getF87262a();
                                if (freeExternalStorageSpaceSignal != null) {
                                    value21 = freeExternalStorageSpaceSignal.getValue();
                                } else {
                                    value21 = null;
                                }
                                totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar111.b.getF87262a();
                                if (totalInternalStorageSpaceSignal != null) {
                                    value22 = totalInternalStorageSpaceSignal.getValue();
                                } else {
                                    value22 = null;
                                }
                                freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar111.f26543c.getF87262a();
                                if (freeInternalStorageSpaceSignal != null) {
                                    value23 = freeInternalStorageSpaceSignal.getValue();
                                } else {
                                    value23 = null;
                                }
                                totalRamSignal = (TotalRamSignal) lVar111.f26542a.getF87262a();
                                if (totalRamSignal != null) {
                                    value24 = totalRamSignal.getValue();
                                } else {
                                    value24 = null;
                                }
                                n1Var = new n1(value20, value21, value22, value23, value24);
                                if (n1Var != coroutineSingletons15) {
                                    map20 = map17;
                                    obj3 = n1Var;
                                    rVar6 = rVar5;
                                    dVar7 = dVar6;
                                    j0Var5 = j0Var4;
                                    p0Var5 = p0Var4;
                                    e1 e1Var18 = e1Var2;
                                    a0Var7 = a0Var6;
                                    lVar7 = lVar6;
                                    g0Var6 = g0Var5;
                                    m0Var5 = m0Var4;
                                    y0Var6 = y0Var5;
                                    j6 = j5;
                                    e1Var3 = e1Var18;
                                    n1Var2 = (n1) obj3;
                                    m mVar7 = dVar7.f26377l;
                                    deviceIdFactory$get$1.f26337a = dVar7;
                                    dVar8 = dVar7;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map20;
                                    deviceIdFactory$get$1.f26339d = a0Var7;
                                    deviceIdFactory$get$1.f26340e = lVar7;
                                    deviceIdFactory$get$1.f26341f = rVar6;
                                    deviceIdFactory$get$1.f26342g = g0Var6;
                                    deviceIdFactory$get$1.f26343h = j0Var5;
                                    deviceIdFactory$get$1.f26344i = m0Var5;
                                    deviceIdFactory$get$1.f26345j = p0Var5;
                                    deviceIdFactory$get$1.f26346k = y0Var6;
                                    deviceIdFactory$get$1.f26347l = e1Var3;
                                    deviceIdFactory$get$1.f26348m = k1Var2;
                                    deviceIdFactory$get$1.n = n1Var2;
                                    deviceIdFactory$get$1.v = j6;
                                    deviceIdFactory$get$1.y = 12;
                                    bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar7.f26546a.getF87262a();
                                    if (bVar2 != null) {
                                        list3 = EmptyList.f87280a;
                                    } else {
                                        list3 = EmptyList.f87280a;
                                    }
                                    lVar8 = lVar7;
                                    list4 = (List) CollectionsKt.W(0, list3);
                                    if (list4 == null) {
                                        list4 = EmptyList.f87280a;
                                    }
                                    List list1110 = list4;
                                    list5 = (List) CollectionsKt.W(1, list3);
                                    if (list5 == null) {
                                        list5 = EmptyList.f87280a;
                                    }
                                    List list1111 = list5;
                                    eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar7.b.getF87262a();
                                    if (eVar != null) {
                                        boolValueOf = Boolean.valueOf(eVar.f26628a);
                                    } else {
                                        boolValueOf = null;
                                    }
                                    q1Var = new q1(list1110, list1111, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar7.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar7.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar7.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar7.f26550f.getF87262a()).f26624a);
                                    if (q1Var == coroutineSingletons15) {
                                        return coroutineSingletons15;
                                    }
                                    com.swiggy.app.core.deviceid.lib.info.r rVar115 = rVar6;
                                    a0Var8 = a0Var7;
                                    rVar7 = rVar115;
                                    coroutineSingletons = coroutineSingletons15;
                                    g0Var7 = g0Var6;
                                    j0Var6 = j0Var5;
                                    m0Var6 = m0Var5;
                                    p0Var6 = p0Var5;
                                    y0Var7 = y0Var6;
                                    e1Var4 = e1Var3;
                                    n1Var3 = n1Var2;
                                    k1Var3 = k1Var2;
                                    lVar9 = lVar8;
                                    map21 = map20;
                                    obj4 = q1Var;
                                    dVar9 = dVar8;
                                    q1Var2 = (q1) obj4;
                                    j7 = j6;
                                    n nVar7 = dVar9.f26378m;
                                    deviceIdFactory$get$1.f26337a = dVar9;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map21;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar9;
                                    deviceIdFactory$get$1.f26341f = rVar7;
                                    deviceIdFactory$get$1.f26342g = g0Var7;
                                    deviceIdFactory$get$1.f26343h = j0Var6;
                                    deviceIdFactory$get$1.f26344i = m0Var6;
                                    deviceIdFactory$get$1.f26345j = p0Var6;
                                    deviceIdFactory$get$1.f26346k = y0Var7;
                                    deviceIdFactory$get$1.f26347l = e1Var4;
                                    deviceIdFactory$get$1.f26348m = k1Var3;
                                    deviceIdFactory$get$1.n = n1Var3;
                                    deviceIdFactory$get$1.o = q1Var2;
                                    dVar10 = dVar9;
                                    deviceIdFactory$get$1.v = j7;
                                    deviceIdFactory$get$1.y = 13;
                                    manufacturerNameSignal = (ManufacturerNameSignal) nVar7.f26552c.getF87262a();
                                    if (manufacturerNameSignal != null) {
                                        value25 = manufacturerNameSignal.getValue();
                                    } else {
                                        value25 = null;
                                    }
                                    modelNameSignal = (ModelNameSignal) nVar7.b.getF87262a();
                                    if (modelNameSignal != null) {
                                        value26 = modelNameSignal.getValue();
                                    } else {
                                        value26 = null;
                                    }
                                    String str1111114 = Build.PRODUCT;
                                    String str1111115 = Build.BRAND;
                                    androidVersionSignal = (AndroidVersionSignal) nVar7.f26551a.getF87262a();
                                    if (androidVersionSignal != null) {
                                        value27 = androidVersionSignal.getValue();
                                    } else {
                                        value27 = null;
                                    }
                                    sdkVersionSignal = (SdkVersionSignal) nVar7.f26554e.getF87262a();
                                    if (sdkVersionSignal != null) {
                                        value28 = sdkVersionSignal.getValue();
                                    } else {
                                        value28 = null;
                                    }
                                    String str1111116 = Build.BOARD;
                                    String str1111117 = Build.DEVICE;
                                    String str1111118 = Build.FINGERPRINT;
                                    kernelVersionSignal = (KernelVersionSignal) nVar7.f26553d.getF87262a();
                                    if (kernelVersionSignal != null) {
                                        value29 = kernelVersionSignal.getValue();
                                    } else {
                                        value29 = null;
                                    }
                                    String str1111119 = Build.ID;
                                    t1Var = new t1(value25, value26, value27, value28, value29);
                                    coroutineSingletons2 = coroutineSingletons;
                                    if (t1Var == coroutineSingletons2) {
                                        return coroutineSingletons2;
                                    }
                                    coroutineSingletons3 = coroutineSingletons2;
                                    lVar10 = lVar9;
                                    rVar8 = rVar7;
                                    q1Var3 = q1Var2;
                                    obj5 = t1Var;
                                    j0Var7 = j0Var6;
                                    m0Var7 = m0Var6;
                                    p0Var7 = p0Var6;
                                    y0Var8 = y0Var7;
                                    e1Var5 = e1Var4;
                                    n1Var4 = n1Var3;
                                    k1Var4 = k1Var3;
                                    t1Var2 = (t1) obj5;
                                    o oVar8 = dVar10.n;
                                    deviceIdFactory$get$1.f26337a = dVar10;
                                    dVar11 = dVar10;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map21;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar10;
                                    deviceIdFactory$get$1.f26341f = rVar8;
                                    deviceIdFactory$get$1.f26342g = g0Var7;
                                    deviceIdFactory$get$1.f26343h = j0Var7;
                                    deviceIdFactory$get$1.f26344i = m0Var7;
                                    deviceIdFactory$get$1.f26345j = p0Var7;
                                    deviceIdFactory$get$1.f26346k = y0Var8;
                                    deviceIdFactory$get$1.f26347l = e1Var5;
                                    deviceIdFactory$get$1.f26348m = k1Var4;
                                    deviceIdFactory$get$1.n = n1Var4;
                                    deviceIdFactory$get$1.o = q1Var3;
                                    deviceIdFactory$get$1.p = t1Var2;
                                    lVar11 = lVar10;
                                    j0Var8 = j0Var7;
                                    deviceIdFactory$get$1.v = j7;
                                    deviceIdFactory$get$1.y = 14;
                                    String str210 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar8.f26555a.getF87262a()).f26612a;
                                    String str211 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar8.f26557d.getF87262a()).f26617a;
                                    int i9 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar8.b.getF87262a()).f26613a;
                                    String str11111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar8.f26556c.getF87262a()).f26614a;
                                    boolean z7 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar8.f26558e.getF87262a()).f26610a;
                                    long j115 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar8.f26559f.getF87262a()).f26611a;
                                    String str11111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar8.f26560g.getF87262a()).f26615a;
                                    String str11111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar8.f26562i.getF87262a()).f26616a;
                                    String str11111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar8.f26561h.getF87262a()).f26618a;
                                    applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar8.f26563j.getF87262a();
                                    if (applicationsDetailedListSignal != null) {
                                        q1Var4 = q1Var3;
                                        rVar9 = rVar8;
                                        list6 = EmptyList.f87280a;
                                    } else {
                                        q1Var4 = q1Var3;
                                        rVar9 = rVar8;
                                        list6 = EmptyList.f87280a;
                                    }
                                    w1Var = new w1(str210, str211, str11111110, i9, z7, j115, str11111111, str11111112, str11111113, list6);
                                    coroutineSingletons4 = coroutineSingletons3;
                                    if (w1Var == coroutineSingletons4) {
                                        return coroutineSingletons4;
                                    }
                                    coroutineSingletons5 = coroutineSingletons4;
                                    j0Var9 = j0Var8;
                                    y0Var9 = y0Var8;
                                    p0Var8 = p0Var7;
                                    m0Var8 = m0Var7;
                                    lVar12 = lVar11;
                                    n1Var5 = n1Var4;
                                    k1Var5 = k1Var4;
                                    e1Var6 = e1Var5;
                                    g0Var8 = g0Var7;
                                    q1Var5 = q1Var4;
                                    obj6 = w1Var;
                                    t1Var3 = t1Var2;
                                    dVar12 = dVar11;
                                    rVar10 = rVar9;
                                    w1Var2 = (w1) obj6;
                                    p pVar7 = dVar12.o;
                                    deviceIdFactory$get$1.f26337a = dVar12;
                                    dVar13 = dVar12;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map21;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar12;
                                    deviceIdFactory$get$1.f26341f = rVar10;
                                    deviceIdFactory$get$1.f26342g = g0Var8;
                                    deviceIdFactory$get$1.f26343h = j0Var9;
                                    deviceIdFactory$get$1.f26344i = m0Var8;
                                    deviceIdFactory$get$1.f26345j = p0Var8;
                                    deviceIdFactory$get$1.f26346k = y0Var9;
                                    deviceIdFactory$get$1.f26347l = e1Var6;
                                    deviceIdFactory$get$1.f26348m = k1Var5;
                                    deviceIdFactory$get$1.n = n1Var5;
                                    deviceIdFactory$get$1.o = q1Var5;
                                    deviceIdFactory$get$1.p = t1Var3;
                                    deviceIdFactory$get$1.q = w1Var2;
                                    j0Var10 = j0Var9;
                                    deviceIdFactory$get$1.v = j7;
                                    deviceIdFactory$get$1.y = 15;
                                    Float fValueOf7 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar7.b.getF87262a()).f26632a);
                                    Integer numValueOf8 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar7.f26566d.getF87262a()).f26631a);
                                    Lazy lazy11 = pVar7.f26565c;
                                    z1Var = new z1(fValueOf7, numValueOf8, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy11.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy11.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar7.f26564a.getF87262a()).f26630a));
                                    coroutineSingletons6 = coroutineSingletons5;
                                    if (z1Var == coroutineSingletons6) {
                                        return coroutineSingletons6;
                                    }
                                    w1Var3 = w1Var2;
                                    obj7 = z1Var;
                                    dVar14 = dVar13;
                                    p0 p0Var110 = p0Var8;
                                    y0Var10 = y0Var9;
                                    e1Var7 = e1Var6;
                                    k1Var6 = k1Var5;
                                    n1Var6 = n1Var5;
                                    q1Var6 = q1Var5;
                                    t1Var4 = t1Var3;
                                    g0Var9 = g0Var8;
                                    p0Var9 = p0Var110;
                                    coroutineSingletons7 = coroutineSingletons6;
                                    m0Var9 = m0Var8;
                                    j0Var11 = j0Var10;
                                    z1Var2 = (z1) obj7;
                                    q qVar8 = dVar14.p;
                                    deviceIdFactory$get$1.f26337a = dVar14;
                                    dVar15 = dVar14;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map21;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar12;
                                    deviceIdFactory$get$1.f26341f = rVar10;
                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                    deviceIdFactory$get$1.f26344i = m0Var9;
                                    deviceIdFactory$get$1.f26345j = p0Var9;
                                    deviceIdFactory$get$1.f26346k = y0Var10;
                                    deviceIdFactory$get$1.f26347l = e1Var7;
                                    deviceIdFactory$get$1.f26348m = k1Var6;
                                    deviceIdFactory$get$1.n = n1Var6;
                                    deviceIdFactory$get$1.o = q1Var6;
                                    deviceIdFactory$get$1.p = t1Var4;
                                    w1Var4 = w1Var3;
                                    deviceIdFactory$get$1.q = w1Var4;
                                    m0Var10 = m0Var9;
                                    deviceIdFactory$get$1.r = z1Var2;
                                    deviceIdFactory$get$1.v = j7;
                                    deviceIdFactory$get$1.y = 16;
                                    Boolean boolValueOf8 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar8.f26567a.getF87262a()).f26634a);
                                    sensorsSignal = (SensorsSignal) qVar8.b.getF87262a();
                                    if (sensorsSignal != null) {
                                        arrayList5 = EmptyList.f87280a;
                                    } else {
                                        arrayList5 = EmptyList.f87280a;
                                    }
                                    f2Var = new f2(boolValueOf8, arrayList5);
                                    coroutineSingletons8 = coroutineSingletons7;
                                    if (f2Var == coroutineSingletons8) {
                                        return coroutineSingletons8;
                                    }
                                    coroutineSingletons9 = coroutineSingletons8;
                                    q1Var7 = q1Var6;
                                    n1Var7 = n1Var6;
                                    k1Var7 = k1Var6;
                                    e1Var8 = e1Var7;
                                    p0Var10 = p0Var9;
                                    t1Var5 = t1Var4;
                                    m0Var11 = m0Var10;
                                    y0Var11 = y0Var10;
                                    z1Var3 = z1Var2;
                                    obj8 = f2Var;
                                    dVar16 = dVar15;
                                    w1Var5 = w1Var4;
                                    f2Var2 = (f2) obj8;
                                    r rVar116 = dVar16.q;
                                    deviceIdFactory$get$1.f26337a = dVar16;
                                    dVar17 = dVar16;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map21;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar12;
                                    deviceIdFactory$get$1.f26341f = rVar10;
                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                    deviceIdFactory$get$1.f26344i = m0Var11;
                                    deviceIdFactory$get$1.f26345j = p0Var10;
                                    deviceIdFactory$get$1.f26346k = y0Var11;
                                    deviceIdFactory$get$1.f26347l = e1Var8;
                                    deviceIdFactory$get$1.f26348m = k1Var7;
                                    deviceIdFactory$get$1.n = n1Var7;
                                    deviceIdFactory$get$1.o = q1Var7;
                                    deviceIdFactory$get$1.p = t1Var5;
                                    w1Var6 = w1Var5;
                                    deviceIdFactory$get$1.q = w1Var6;
                                    e1Var9 = e1Var8;
                                    deviceIdFactory$get$1.r = z1Var3;
                                    deviceIdFactory$get$1.s = f2Var2;
                                    deviceIdFactory$get$1.v = j7;
                                    deviceIdFactory$get$1.y = 17;
                                    accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar116.f26568a.getF87262a();
                                    if (accessibilityEnabledSignal != null) {
                                        value32 = accessibilityEnabledSignal.getValue();
                                    } else {
                                        value32 = null;
                                    }
                                    adbEnabledSignal = (AdbEnabledSignal) rVar116.b.getF87262a();
                                    if (adbEnabledSignal != null) {
                                        value33 = adbEnabledSignal.getValue();
                                    } else {
                                        value33 = null;
                                    }
                                    alarmAlertPathSignal = (AlarmAlertPathSignal) rVar116.f26569c.getF87262a();
                                    if (alarmAlertPathSignal != null) {
                                        value34 = alarmAlertPathSignal.getValue();
                                    } else {
                                        value34 = null;
                                    }
                                    dateFormatSignal = (DateFormatSignal) rVar116.f26570d.getF87262a();
                                    if (dateFormatSignal != null) {
                                        value35 = dateFormatSignal.getValue();
                                    } else {
                                        value35 = null;
                                    }
                                    defaultInputMethodSignal = (DefaultInputMethodSignal) rVar116.f26571e.getF87262a();
                                    if (defaultInputMethodSignal != null) {
                                        value36 = defaultInputMethodSignal.getValue();
                                    } else {
                                        value36 = null;
                                    }
                                    developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar116.f26572f.getF87262a();
                                    if (developmentSettingsEnabledSignal != null) {
                                        value37 = developmentSettingsEnabledSignal.getValue();
                                    } else {
                                        value37 = null;
                                    }
                                    endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar116.f26573g.getF87262a();
                                    if (endButtonBehaviourSignal != null) {
                                        value38 = endButtonBehaviourSignal.getValue();
                                    } else {
                                        value38 = null;
                                    }
                                    fontScaleSignal = (FontScaleSignal) rVar116.f26574h.getF87262a();
                                    if (fontScaleSignal != null) {
                                        fG = null;
                                    } else {
                                        fG = null;
                                    }
                                    screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar116.f26575i.getF87262a();
                                    if (screenOffTimeoutSignal != null) {
                                        lS0 = null;
                                    } else {
                                        lS0 = null;
                                    }
                                    touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar116.f26576j.getF87262a();
                                    if (touchExplorationEnabledSignal != null) {
                                        value39 = touchExplorationEnabledSignal.getValue();
                                    } else {
                                        value39 = null;
                                    }
                                    transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar116.f26577k.getF87262a();
                                    if (transitionAnimationScaleSignal != null) {
                                        fG2 = null;
                                    } else {
                                        fG2 = null;
                                    }
                                    windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar116.f26578l.getF87262a();
                                    if (windowAnimationScaleSignal != null) {
                                        fG3 = null;
                                    } else {
                                        fG3 = null;
                                    }
                                    i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                    coroutineSingletons10 = coroutineSingletons9;
                                    if (i2Var == coroutineSingletons10) {
                                        return coroutineSingletons10;
                                    }
                                    j8 = j7;
                                    z1Var4 = z1Var3;
                                    f2Var3 = f2Var2;
                                    coroutineSingletons11 = coroutineSingletons10;
                                    obj9 = i2Var;
                                    k1Var8 = k1Var7;
                                    m0Var12 = m0Var11;
                                    p0Var11 = p0Var10;
                                    dVar18 = dVar17;
                                    n1Var8 = n1Var7;
                                    y0Var12 = y0Var11;
                                    e1Var10 = e1Var9;
                                    w1Var7 = w1Var6;
                                    q1Var8 = q1Var7;
                                    t1Var6 = t1Var5;
                                    j9 = j8;
                                    i2Var2 = (i2) obj9;
                                    s sVar7 = dVar18.r;
                                    deviceIdFactory$get$1.f26337a = dVar18;
                                    dVar19 = dVar18;
                                    deviceIdFactory$get$1.b = map19;
                                    deviceIdFactory$get$1.f26338c = map21;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar12;
                                    deviceIdFactory$get$1.f26341f = rVar10;
                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                    deviceIdFactory$get$1.f26344i = m0Var12;
                                    deviceIdFactory$get$1.f26345j = p0Var11;
                                    deviceIdFactory$get$1.f26346k = y0Var12;
                                    deviceIdFactory$get$1.f26347l = e1Var10;
                                    deviceIdFactory$get$1.f26348m = k1Var8;
                                    deviceIdFactory$get$1.n = n1Var8;
                                    deviceIdFactory$get$1.o = q1Var8;
                                    deviceIdFactory$get$1.p = t1Var6;
                                    w1 w1Var17 = w1Var7;
                                    deviceIdFactory$get$1.q = w1Var17;
                                    k1Var9 = k1Var8;
                                    deviceIdFactory$get$1.r = z1Var4;
                                    deviceIdFactory$get$1.s = f2Var3;
                                    deviceIdFactory$get$1.t = i2Var2;
                                    w1Var8 = w1Var17;
                                    deviceIdFactory$get$1.v = j9;
                                    deviceIdFactory$get$1.y = 18;
                                    sVar7.getClass();
                                    coroutineSingletons12 = coroutineSingletons11;
                                    rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar7.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar7.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar7.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar7.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar7.f26582e.getF87262a()).f26638a);
                                    if (rVar12 == coroutineSingletons12) {
                                        return coroutineSingletons12;
                                    }
                                    map22 = map19;
                                    map23 = map21;
                                    p0Var12 = p0Var11;
                                    n1Var9 = n1Var8;
                                    k1Var10 = k1Var9;
                                    f2Var4 = f2Var3;
                                    i2Var3 = i2Var2;
                                    coroutineSingletons13 = coroutineSingletons12;
                                    q1Var9 = q1Var8;
                                    dVar20 = dVar19;
                                    z1Var5 = z1Var4;
                                    j10 = j9;
                                    l2Var = (l2) rVar12;
                                    com.swiggy.app.core.deviceid.lib.infoproviders.h hVar7 = dVar20.s;
                                    deviceIdFactory$get$1.f26337a = dVar20;
                                    dVar21 = dVar20;
                                    deviceIdFactory$get$1.b = map22;
                                    deviceIdFactory$get$1.f26338c = map23;
                                    deviceIdFactory$get$1.f26339d = a0Var8;
                                    deviceIdFactory$get$1.f26340e = lVar12;
                                    deviceIdFactory$get$1.f26341f = rVar10;
                                    deviceIdFactory$get$1.f26342g = g0Var9;
                                    deviceIdFactory$get$1.f26343h = j0Var11;
                                    deviceIdFactory$get$1.f26344i = m0Var12;
                                    deviceIdFactory$get$1.f26345j = p0Var12;
                                    deviceIdFactory$get$1.f26346k = y0Var12;
                                    deviceIdFactory$get$1.f26347l = e1Var10;
                                    deviceIdFactory$get$1.f26348m = k1Var10;
                                    deviceIdFactory$get$1.n = n1Var9;
                                    deviceIdFactory$get$1.o = q1Var9;
                                    deviceIdFactory$get$1.p = t1Var6;
                                    w1Var9 = w1Var8;
                                    deviceIdFactory$get$1.q = w1Var9;
                                    q1Var10 = q1Var9;
                                    deviceIdFactory$get$1.r = z1Var5;
                                    deviceIdFactory$get$1.s = f2Var4;
                                    deviceIdFactory$get$1.t = i2Var3;
                                    deviceIdFactory$get$1.u = l2Var;
                                    t1Var7 = t1Var6;
                                    j11 = j10;
                                    deviceIdFactory$get$1.v = j11;
                                    deviceIdFactory$get$1.y = 19;
                                    rVar12 = hVar7.a(deviceIdFactory$get$1);
                                    coroutineSingletons14 = coroutineSingletons13;
                                    if (rVar12 == coroutineSingletons14) {
                                        return coroutineSingletons14;
                                    }
                                    map24 = map23;
                                    l2Var2 = l2Var;
                                    lVar13 = lVar12;
                                    rVar11 = rVar10;
                                    n1Var10 = n1Var9;
                                    k1Var11 = k1Var10;
                                    j0Var12 = j0Var11;
                                    g0Var10 = g0Var9;
                                    e1Var11 = e1Var10;
                                    y0Var13 = y0Var12;
                                    m0Var13 = m0Var12;
                                    p0Var13 = p0Var12;
                                    a0Var9 = a0Var8;
                                    i2Var4 = i2Var3;
                                    map25 = map22;
                                    f2Var5 = f2Var4;
                                    z1Var6 = z1Var5;
                                    q1Var11 = q1Var10;
                                    dVar22 = dVar21;
                                    t1Var8 = t1Var7;
                                    w1Var10 = w1Var9;
                                    return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 7:
                j3 = deviceIdFactory$get$1.v;
                m0Var2 = deviceIdFactory$get$1.f26344i;
                j0Var2 = deviceIdFactory$get$1.f26343h;
                g0Var3 = deviceIdFactory$get$1.f26342g;
                rVar3 = deviceIdFactory$get$1.f26341f;
                lVar4 = deviceIdFactory$get$1.f26340e;
                a0Var4 = deviceIdFactory$get$1.f26339d;
                map10 = deviceIdFactory$get$1.f26338c;
                map9 = deviceIdFactory$get$1.b;
                dVar3 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                p0Var2 = (p0) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.i iVar8 = dVar3.f26373h;
                deviceIdFactory$get$1.f26337a = dVar3;
                deviceIdFactory$get$1.b = map9;
                deviceIdFactory$get$1.f26338c = map10;
                deviceIdFactory$get$1.f26339d = a0Var4;
                deviceIdFactory$get$1.f26340e = lVar4;
                deviceIdFactory$get$1.f26341f = rVar3;
                deviceIdFactory$get$1.f26342g = g0Var3;
                deviceIdFactory$get$1.f26343h = j0Var2;
                deviceIdFactory$get$1.f26344i = m0Var2;
                deviceIdFactory$get$1.f26345j = p0Var2;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 8;
                glesVersionSignal = (GlesVersionSignal) iVar8.f26536a.getF87262a();
                if (glesVersionSignal != null) {
                    value18 = glesVersionSignal.getValue();
                } else {
                    value18 = null;
                }
                y0Var = new y0(value18);
                if (y0Var != coroutineSingletons15) {
                    map11 = map9;
                    a0Var5 = a0Var4;
                    rVar4 = rVar3;
                    j0Var3 = j0Var2;
                    p0Var3 = p0Var2;
                    rVar12 = y0Var;
                    dVar4 = dVar3;
                    map12 = map10;
                    lVar5 = lVar4;
                    g0Var4 = g0Var3;
                    m0Var3 = m0Var2;
                    y0Var2 = (y0) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.j jVar8 = dVar4.f26374i;
                    deviceIdFactory$get$1.f26337a = dVar4;
                    map13 = map12;
                    deviceIdFactory$get$1.b = map11;
                    deviceIdFactory$get$1.f26338c = map13;
                    deviceIdFactory$get$1.f26339d = a0Var5;
                    deviceIdFactory$get$1.f26340e = lVar5;
                    deviceIdFactory$get$1.f26341f = rVar4;
                    deviceIdFactory$get$1.f26342g = g0Var4;
                    deviceIdFactory$get$1.f26343h = j0Var3;
                    deviceIdFactory$get$1.f26344i = m0Var3;
                    deviceIdFactory$get$1.f26345j = p0Var3;
                    deviceIdFactory$get$1.f26346k = y0Var2;
                    deviceIdFactory$get$1.v = j3;
                    deviceIdFactory$get$1.y = 9;
                    inputDevicesV2Signal = (InputDevicesV2Signal) jVar8.f26537a.getF87262a();
                    if (inputDevicesV2Signal != null) {
                        arrayList4 = EmptyList.f87280a;
                    } else {
                        arrayList4 = EmptyList.f87280a;
                    }
                    rVar12 = new e1(arrayList4);
                    if (rVar12 != coroutineSingletons15) {
                        map14 = map13;
                        y0Var3 = y0Var2;
                        j4 = j3;
                        e1Var = (e1) rVar12;
                        map15 = map14;
                        com.swiggy.app.core.deviceid.lib.infoproviders.k kVar8 = dVar4.f26375j;
                        deviceIdFactory$get$1.f26337a = dVar4;
                        map16 = map11;
                        deviceIdFactory$get$1.b = map16;
                        deviceIdFactory$get$1.f26338c = map15;
                        deviceIdFactory$get$1.f26339d = a0Var5;
                        deviceIdFactory$get$1.f26340e = lVar5;
                        deviceIdFactory$get$1.f26341f = rVar4;
                        deviceIdFactory$get$1.f26342g = g0Var4;
                        deviceIdFactory$get$1.f26343h = j0Var3;
                        deviceIdFactory$get$1.f26344i = m0Var3;
                        deviceIdFactory$get$1.f26345j = p0Var3;
                        deviceIdFactory$get$1.f26346k = y0Var3;
                        deviceIdFactory$get$1.f26347l = e1Var;
                        deviceIdFactory$get$1.v = j4;
                        deviceIdFactory$get$1.y = 10;
                        y0Var4 = y0Var3;
                        k1Var = new k1(kVar8.f26538a, kVar8.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar8.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar8.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar8.f26541e.getF87262a()).f26623a));
                        if (k1Var != coroutineSingletons15) {
                            map17 = map15;
                            obj2 = k1Var;
                            dVar5 = dVar4;
                            map18 = map16;
                            rVar5 = rVar4;
                            lVar6 = lVar5;
                            m0Var4 = m0Var3;
                            j0Var4 = j0Var3;
                            y0Var5 = y0Var4;
                            long j116 = j4;
                            e1Var2 = e1Var;
                            a0Var6 = a0Var5;
                            g0Var5 = g0Var4;
                            p0Var4 = p0Var3;
                            j5 = j116;
                            k1Var2 = (k1) obj2;
                            map19 = map18;
                            com.swiggy.app.core.deviceid.lib.infoproviders.l lVar112 = dVar5.f26376k;
                            deviceIdFactory$get$1.f26337a = dVar5;
                            dVar6 = dVar5;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map17;
                            deviceIdFactory$get$1.f26339d = a0Var6;
                            deviceIdFactory$get$1.f26340e = lVar6;
                            deviceIdFactory$get$1.f26341f = rVar5;
                            deviceIdFactory$get$1.f26342g = g0Var5;
                            deviceIdFactory$get$1.f26343h = j0Var4;
                            deviceIdFactory$get$1.f26344i = m0Var4;
                            deviceIdFactory$get$1.f26345j = p0Var4;
                            deviceIdFactory$get$1.f26346k = y0Var5;
                            deviceIdFactory$get$1.f26347l = e1Var2;
                            deviceIdFactory$get$1.f26348m = k1Var2;
                            deviceIdFactory$get$1.v = j5;
                            deviceIdFactory$get$1.y = 11;
                            totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar112.f26544d.getF87262a();
                            if (totalExternalStorageSpaceSignal != null) {
                                value20 = totalExternalStorageSpaceSignal.getValue();
                            } else {
                                value20 = null;
                            }
                            freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar112.f26545e.getF87262a();
                            if (freeExternalStorageSpaceSignal != null) {
                                value21 = freeExternalStorageSpaceSignal.getValue();
                            } else {
                                value21 = null;
                            }
                            totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar112.b.getF87262a();
                            if (totalInternalStorageSpaceSignal != null) {
                                value22 = totalInternalStorageSpaceSignal.getValue();
                            } else {
                                value22 = null;
                            }
                            freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar112.f26543c.getF87262a();
                            if (freeInternalStorageSpaceSignal != null) {
                                value23 = freeInternalStorageSpaceSignal.getValue();
                            } else {
                                value23 = null;
                            }
                            totalRamSignal = (TotalRamSignal) lVar112.f26542a.getF87262a();
                            if (totalRamSignal != null) {
                                value24 = totalRamSignal.getValue();
                            } else {
                                value24 = null;
                            }
                            n1Var = new n1(value20, value21, value22, value23, value24);
                            if (n1Var != coroutineSingletons15) {
                                map20 = map17;
                                obj3 = n1Var;
                                rVar6 = rVar5;
                                dVar7 = dVar6;
                                j0Var5 = j0Var4;
                                p0Var5 = p0Var4;
                                e1 e1Var19 = e1Var2;
                                a0Var7 = a0Var6;
                                lVar7 = lVar6;
                                g0Var6 = g0Var5;
                                m0Var5 = m0Var4;
                                y0Var6 = y0Var5;
                                j6 = j5;
                                e1Var3 = e1Var19;
                                n1Var2 = (n1) obj3;
                                m mVar8 = dVar7.f26377l;
                                deviceIdFactory$get$1.f26337a = dVar7;
                                dVar8 = dVar7;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map20;
                                deviceIdFactory$get$1.f26339d = a0Var7;
                                deviceIdFactory$get$1.f26340e = lVar7;
                                deviceIdFactory$get$1.f26341f = rVar6;
                                deviceIdFactory$get$1.f26342g = g0Var6;
                                deviceIdFactory$get$1.f26343h = j0Var5;
                                deviceIdFactory$get$1.f26344i = m0Var5;
                                deviceIdFactory$get$1.f26345j = p0Var5;
                                deviceIdFactory$get$1.f26346k = y0Var6;
                                deviceIdFactory$get$1.f26347l = e1Var3;
                                deviceIdFactory$get$1.f26348m = k1Var2;
                                deviceIdFactory$get$1.n = n1Var2;
                                deviceIdFactory$get$1.v = j6;
                                deviceIdFactory$get$1.y = 12;
                                bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar8.f26546a.getF87262a();
                                if (bVar2 != null) {
                                    list3 = EmptyList.f87280a;
                                } else {
                                    list3 = EmptyList.f87280a;
                                }
                                lVar8 = lVar7;
                                list4 = (List) CollectionsKt.W(0, list3);
                                if (list4 == null) {
                                    list4 = EmptyList.f87280a;
                                }
                                List list1112 = list4;
                                list5 = (List) CollectionsKt.W(1, list3);
                                if (list5 == null) {
                                    list5 = EmptyList.f87280a;
                                }
                                List list1113 = list5;
                                eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar8.b.getF87262a();
                                if (eVar != null) {
                                    boolValueOf = Boolean.valueOf(eVar.f26628a);
                                } else {
                                    boolValueOf = null;
                                }
                                q1Var = new q1(list1112, list1113, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar8.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar8.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar8.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar8.f26550f.getF87262a()).f26624a);
                                if (q1Var == coroutineSingletons15) {
                                    return coroutineSingletons15;
                                }
                                com.swiggy.app.core.deviceid.lib.info.r rVar117 = rVar6;
                                a0Var8 = a0Var7;
                                rVar7 = rVar117;
                                coroutineSingletons = coroutineSingletons15;
                                g0Var7 = g0Var6;
                                j0Var6 = j0Var5;
                                m0Var6 = m0Var5;
                                p0Var6 = p0Var5;
                                y0Var7 = y0Var6;
                                e1Var4 = e1Var3;
                                n1Var3 = n1Var2;
                                k1Var3 = k1Var2;
                                lVar9 = lVar8;
                                map21 = map20;
                                obj4 = q1Var;
                                dVar9 = dVar8;
                                q1Var2 = (q1) obj4;
                                j7 = j6;
                                n nVar8 = dVar9.f26378m;
                                deviceIdFactory$get$1.f26337a = dVar9;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map21;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar9;
                                deviceIdFactory$get$1.f26341f = rVar7;
                                deviceIdFactory$get$1.f26342g = g0Var7;
                                deviceIdFactory$get$1.f26343h = j0Var6;
                                deviceIdFactory$get$1.f26344i = m0Var6;
                                deviceIdFactory$get$1.f26345j = p0Var6;
                                deviceIdFactory$get$1.f26346k = y0Var7;
                                deviceIdFactory$get$1.f26347l = e1Var4;
                                deviceIdFactory$get$1.f26348m = k1Var3;
                                deviceIdFactory$get$1.n = n1Var3;
                                deviceIdFactory$get$1.o = q1Var2;
                                dVar10 = dVar9;
                                deviceIdFactory$get$1.v = j7;
                                deviceIdFactory$get$1.y = 13;
                                manufacturerNameSignal = (ManufacturerNameSignal) nVar8.f26552c.getF87262a();
                                if (manufacturerNameSignal != null) {
                                    value25 = manufacturerNameSignal.getValue();
                                } else {
                                    value25 = null;
                                }
                                modelNameSignal = (ModelNameSignal) nVar8.b.getF87262a();
                                if (modelNameSignal != null) {
                                    value26 = modelNameSignal.getValue();
                                } else {
                                    value26 = null;
                                }
                                String str11111114 = Build.PRODUCT;
                                String str11111115 = Build.BRAND;
                                androidVersionSignal = (AndroidVersionSignal) nVar8.f26551a.getF87262a();
                                if (androidVersionSignal != null) {
                                    value27 = androidVersionSignal.getValue();
                                } else {
                                    value27 = null;
                                }
                                sdkVersionSignal = (SdkVersionSignal) nVar8.f26554e.getF87262a();
                                if (sdkVersionSignal != null) {
                                    value28 = sdkVersionSignal.getValue();
                                } else {
                                    value28 = null;
                                }
                                String str11111116 = Build.BOARD;
                                String str11111117 = Build.DEVICE;
                                String str11111118 = Build.FINGERPRINT;
                                kernelVersionSignal = (KernelVersionSignal) nVar8.f26553d.getF87262a();
                                if (kernelVersionSignal != null) {
                                    value29 = kernelVersionSignal.getValue();
                                } else {
                                    value29 = null;
                                }
                                String str11111119 = Build.ID;
                                t1Var = new t1(value25, value26, value27, value28, value29);
                                coroutineSingletons2 = coroutineSingletons;
                                if (t1Var == coroutineSingletons2) {
                                    return coroutineSingletons2;
                                }
                                coroutineSingletons3 = coroutineSingletons2;
                                lVar10 = lVar9;
                                rVar8 = rVar7;
                                q1Var3 = q1Var2;
                                obj5 = t1Var;
                                j0Var7 = j0Var6;
                                m0Var7 = m0Var6;
                                p0Var7 = p0Var6;
                                y0Var8 = y0Var7;
                                e1Var5 = e1Var4;
                                n1Var4 = n1Var3;
                                k1Var4 = k1Var3;
                                t1Var2 = (t1) obj5;
                                o oVar9 = dVar10.n;
                                deviceIdFactory$get$1.f26337a = dVar10;
                                dVar11 = dVar10;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map21;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar10;
                                deviceIdFactory$get$1.f26341f = rVar8;
                                deviceIdFactory$get$1.f26342g = g0Var7;
                                deviceIdFactory$get$1.f26343h = j0Var7;
                                deviceIdFactory$get$1.f26344i = m0Var7;
                                deviceIdFactory$get$1.f26345j = p0Var7;
                                deviceIdFactory$get$1.f26346k = y0Var8;
                                deviceIdFactory$get$1.f26347l = e1Var5;
                                deviceIdFactory$get$1.f26348m = k1Var4;
                                deviceIdFactory$get$1.n = n1Var4;
                                deviceIdFactory$get$1.o = q1Var3;
                                deviceIdFactory$get$1.p = t1Var2;
                                lVar11 = lVar10;
                                j0Var8 = j0Var7;
                                deviceIdFactory$get$1.v = j7;
                                deviceIdFactory$get$1.y = 14;
                                String str212 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar9.f26555a.getF87262a()).f26612a;
                                String str213 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar9.f26557d.getF87262a()).f26617a;
                                int i10 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar9.b.getF87262a()).f26613a;
                                String str111111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar9.f26556c.getF87262a()).f26614a;
                                boolean z8 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar9.f26558e.getF87262a()).f26610a;
                                long j117 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar9.f26559f.getF87262a()).f26611a;
                                String str111111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar9.f26560g.getF87262a()).f26615a;
                                String str111111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar9.f26562i.getF87262a()).f26616a;
                                String str111111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar9.f26561h.getF87262a()).f26618a;
                                applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar9.f26563j.getF87262a();
                                if (applicationsDetailedListSignal != null) {
                                    q1Var4 = q1Var3;
                                    rVar9 = rVar8;
                                    list6 = EmptyList.f87280a;
                                } else {
                                    q1Var4 = q1Var3;
                                    rVar9 = rVar8;
                                    list6 = EmptyList.f87280a;
                                }
                                w1Var = new w1(str212, str213, str111111110, i10, z8, j117, str111111111, str111111112, str111111113, list6);
                                coroutineSingletons4 = coroutineSingletons3;
                                if (w1Var == coroutineSingletons4) {
                                    return coroutineSingletons4;
                                }
                                coroutineSingletons5 = coroutineSingletons4;
                                j0Var9 = j0Var8;
                                y0Var9 = y0Var8;
                                p0Var8 = p0Var7;
                                m0Var8 = m0Var7;
                                lVar12 = lVar11;
                                n1Var5 = n1Var4;
                                k1Var5 = k1Var4;
                                e1Var6 = e1Var5;
                                g0Var8 = g0Var7;
                                q1Var5 = q1Var4;
                                obj6 = w1Var;
                                t1Var3 = t1Var2;
                                dVar12 = dVar11;
                                rVar10 = rVar9;
                                w1Var2 = (w1) obj6;
                                p pVar8 = dVar12.o;
                                deviceIdFactory$get$1.f26337a = dVar12;
                                dVar13 = dVar12;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map21;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar12;
                                deviceIdFactory$get$1.f26341f = rVar10;
                                deviceIdFactory$get$1.f26342g = g0Var8;
                                deviceIdFactory$get$1.f26343h = j0Var9;
                                deviceIdFactory$get$1.f26344i = m0Var8;
                                deviceIdFactory$get$1.f26345j = p0Var8;
                                deviceIdFactory$get$1.f26346k = y0Var9;
                                deviceIdFactory$get$1.f26347l = e1Var6;
                                deviceIdFactory$get$1.f26348m = k1Var5;
                                deviceIdFactory$get$1.n = n1Var5;
                                deviceIdFactory$get$1.o = q1Var5;
                                deviceIdFactory$get$1.p = t1Var3;
                                deviceIdFactory$get$1.q = w1Var2;
                                j0Var10 = j0Var9;
                                deviceIdFactory$get$1.v = j7;
                                deviceIdFactory$get$1.y = 15;
                                Float fValueOf8 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar8.b.getF87262a()).f26632a);
                                Integer numValueOf9 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar8.f26566d.getF87262a()).f26631a);
                                Lazy lazy12 = pVar8.f26565c;
                                z1Var = new z1(fValueOf8, numValueOf9, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy12.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy12.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar8.f26564a.getF87262a()).f26630a));
                                coroutineSingletons6 = coroutineSingletons5;
                                if (z1Var == coroutineSingletons6) {
                                    return coroutineSingletons6;
                                }
                                w1Var3 = w1Var2;
                                obj7 = z1Var;
                                dVar14 = dVar13;
                                p0 p0Var111 = p0Var8;
                                y0Var10 = y0Var9;
                                e1Var7 = e1Var6;
                                k1Var6 = k1Var5;
                                n1Var6 = n1Var5;
                                q1Var6 = q1Var5;
                                t1Var4 = t1Var3;
                                g0Var9 = g0Var8;
                                p0Var9 = p0Var111;
                                coroutineSingletons7 = coroutineSingletons6;
                                m0Var9 = m0Var8;
                                j0Var11 = j0Var10;
                                z1Var2 = (z1) obj7;
                                q qVar9 = dVar14.p;
                                deviceIdFactory$get$1.f26337a = dVar14;
                                dVar15 = dVar14;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map21;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar12;
                                deviceIdFactory$get$1.f26341f = rVar10;
                                deviceIdFactory$get$1.f26342g = g0Var9;
                                deviceIdFactory$get$1.f26343h = j0Var11;
                                deviceIdFactory$get$1.f26344i = m0Var9;
                                deviceIdFactory$get$1.f26345j = p0Var9;
                                deviceIdFactory$get$1.f26346k = y0Var10;
                                deviceIdFactory$get$1.f26347l = e1Var7;
                                deviceIdFactory$get$1.f26348m = k1Var6;
                                deviceIdFactory$get$1.n = n1Var6;
                                deviceIdFactory$get$1.o = q1Var6;
                                deviceIdFactory$get$1.p = t1Var4;
                                w1Var4 = w1Var3;
                                deviceIdFactory$get$1.q = w1Var4;
                                m0Var10 = m0Var9;
                                deviceIdFactory$get$1.r = z1Var2;
                                deviceIdFactory$get$1.v = j7;
                                deviceIdFactory$get$1.y = 16;
                                Boolean boolValueOf9 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar9.f26567a.getF87262a()).f26634a);
                                sensorsSignal = (SensorsSignal) qVar9.b.getF87262a();
                                if (sensorsSignal != null) {
                                    arrayList5 = EmptyList.f87280a;
                                } else {
                                    arrayList5 = EmptyList.f87280a;
                                }
                                f2Var = new f2(boolValueOf9, arrayList5);
                                coroutineSingletons8 = coroutineSingletons7;
                                if (f2Var == coroutineSingletons8) {
                                    return coroutineSingletons8;
                                }
                                coroutineSingletons9 = coroutineSingletons8;
                                q1Var7 = q1Var6;
                                n1Var7 = n1Var6;
                                k1Var7 = k1Var6;
                                e1Var8 = e1Var7;
                                p0Var10 = p0Var9;
                                t1Var5 = t1Var4;
                                m0Var11 = m0Var10;
                                y0Var11 = y0Var10;
                                z1Var3 = z1Var2;
                                obj8 = f2Var;
                                dVar16 = dVar15;
                                w1Var5 = w1Var4;
                                f2Var2 = (f2) obj8;
                                r rVar118 = dVar16.q;
                                deviceIdFactory$get$1.f26337a = dVar16;
                                dVar17 = dVar16;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map21;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar12;
                                deviceIdFactory$get$1.f26341f = rVar10;
                                deviceIdFactory$get$1.f26342g = g0Var9;
                                deviceIdFactory$get$1.f26343h = j0Var11;
                                deviceIdFactory$get$1.f26344i = m0Var11;
                                deviceIdFactory$get$1.f26345j = p0Var10;
                                deviceIdFactory$get$1.f26346k = y0Var11;
                                deviceIdFactory$get$1.f26347l = e1Var8;
                                deviceIdFactory$get$1.f26348m = k1Var7;
                                deviceIdFactory$get$1.n = n1Var7;
                                deviceIdFactory$get$1.o = q1Var7;
                                deviceIdFactory$get$1.p = t1Var5;
                                w1Var6 = w1Var5;
                                deviceIdFactory$get$1.q = w1Var6;
                                e1Var9 = e1Var8;
                                deviceIdFactory$get$1.r = z1Var3;
                                deviceIdFactory$get$1.s = f2Var2;
                                deviceIdFactory$get$1.v = j7;
                                deviceIdFactory$get$1.y = 17;
                                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar118.f26568a.getF87262a();
                                if (accessibilityEnabledSignal != null) {
                                    value32 = accessibilityEnabledSignal.getValue();
                                } else {
                                    value32 = null;
                                }
                                adbEnabledSignal = (AdbEnabledSignal) rVar118.b.getF87262a();
                                if (adbEnabledSignal != null) {
                                    value33 = adbEnabledSignal.getValue();
                                } else {
                                    value33 = null;
                                }
                                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar118.f26569c.getF87262a();
                                if (alarmAlertPathSignal != null) {
                                    value34 = alarmAlertPathSignal.getValue();
                                } else {
                                    value34 = null;
                                }
                                dateFormatSignal = (DateFormatSignal) rVar118.f26570d.getF87262a();
                                if (dateFormatSignal != null) {
                                    value35 = dateFormatSignal.getValue();
                                } else {
                                    value35 = null;
                                }
                                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar118.f26571e.getF87262a();
                                if (defaultInputMethodSignal != null) {
                                    value36 = defaultInputMethodSignal.getValue();
                                } else {
                                    value36 = null;
                                }
                                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar118.f26572f.getF87262a();
                                if (developmentSettingsEnabledSignal != null) {
                                    value37 = developmentSettingsEnabledSignal.getValue();
                                } else {
                                    value37 = null;
                                }
                                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar118.f26573g.getF87262a();
                                if (endButtonBehaviourSignal != null) {
                                    value38 = endButtonBehaviourSignal.getValue();
                                } else {
                                    value38 = null;
                                }
                                fontScaleSignal = (FontScaleSignal) rVar118.f26574h.getF87262a();
                                if (fontScaleSignal != null) {
                                    fG = null;
                                } else {
                                    fG = null;
                                }
                                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar118.f26575i.getF87262a();
                                if (screenOffTimeoutSignal != null) {
                                    lS0 = null;
                                } else {
                                    lS0 = null;
                                }
                                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar118.f26576j.getF87262a();
                                if (touchExplorationEnabledSignal != null) {
                                    value39 = touchExplorationEnabledSignal.getValue();
                                } else {
                                    value39 = null;
                                }
                                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar118.f26577k.getF87262a();
                                if (transitionAnimationScaleSignal != null) {
                                    fG2 = null;
                                } else {
                                    fG2 = null;
                                }
                                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar118.f26578l.getF87262a();
                                if (windowAnimationScaleSignal != null) {
                                    fG3 = null;
                                } else {
                                    fG3 = null;
                                }
                                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                                coroutineSingletons10 = coroutineSingletons9;
                                if (i2Var == coroutineSingletons10) {
                                    return coroutineSingletons10;
                                }
                                j8 = j7;
                                z1Var4 = z1Var3;
                                f2Var3 = f2Var2;
                                coroutineSingletons11 = coroutineSingletons10;
                                obj9 = i2Var;
                                k1Var8 = k1Var7;
                                m0Var12 = m0Var11;
                                p0Var11 = p0Var10;
                                dVar18 = dVar17;
                                n1Var8 = n1Var7;
                                y0Var12 = y0Var11;
                                e1Var10 = e1Var9;
                                w1Var7 = w1Var6;
                                q1Var8 = q1Var7;
                                t1Var6 = t1Var5;
                                j9 = j8;
                                i2Var2 = (i2) obj9;
                                s sVar8 = dVar18.r;
                                deviceIdFactory$get$1.f26337a = dVar18;
                                dVar19 = dVar18;
                                deviceIdFactory$get$1.b = map19;
                                deviceIdFactory$get$1.f26338c = map21;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar12;
                                deviceIdFactory$get$1.f26341f = rVar10;
                                deviceIdFactory$get$1.f26342g = g0Var9;
                                deviceIdFactory$get$1.f26343h = j0Var11;
                                deviceIdFactory$get$1.f26344i = m0Var12;
                                deviceIdFactory$get$1.f26345j = p0Var11;
                                deviceIdFactory$get$1.f26346k = y0Var12;
                                deviceIdFactory$get$1.f26347l = e1Var10;
                                deviceIdFactory$get$1.f26348m = k1Var8;
                                deviceIdFactory$get$1.n = n1Var8;
                                deviceIdFactory$get$1.o = q1Var8;
                                deviceIdFactory$get$1.p = t1Var6;
                                w1 w1Var18 = w1Var7;
                                deviceIdFactory$get$1.q = w1Var18;
                                k1Var9 = k1Var8;
                                deviceIdFactory$get$1.r = z1Var4;
                                deviceIdFactory$get$1.s = f2Var3;
                                deviceIdFactory$get$1.t = i2Var2;
                                w1Var8 = w1Var18;
                                deviceIdFactory$get$1.v = j9;
                                deviceIdFactory$get$1.y = 18;
                                sVar8.getClass();
                                coroutineSingletons12 = coroutineSingletons11;
                                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar8.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar8.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar8.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar8.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar8.f26582e.getF87262a()).f26638a);
                                if (rVar12 == coroutineSingletons12) {
                                    return coroutineSingletons12;
                                }
                                map22 = map19;
                                map23 = map21;
                                p0Var12 = p0Var11;
                                n1Var9 = n1Var8;
                                k1Var10 = k1Var9;
                                f2Var4 = f2Var3;
                                i2Var3 = i2Var2;
                                coroutineSingletons13 = coroutineSingletons12;
                                q1Var9 = q1Var8;
                                dVar20 = dVar19;
                                z1Var5 = z1Var4;
                                j10 = j9;
                                l2Var = (l2) rVar12;
                                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar8 = dVar20.s;
                                deviceIdFactory$get$1.f26337a = dVar20;
                                dVar21 = dVar20;
                                deviceIdFactory$get$1.b = map22;
                                deviceIdFactory$get$1.f26338c = map23;
                                deviceIdFactory$get$1.f26339d = a0Var8;
                                deviceIdFactory$get$1.f26340e = lVar12;
                                deviceIdFactory$get$1.f26341f = rVar10;
                                deviceIdFactory$get$1.f26342g = g0Var9;
                                deviceIdFactory$get$1.f26343h = j0Var11;
                                deviceIdFactory$get$1.f26344i = m0Var12;
                                deviceIdFactory$get$1.f26345j = p0Var12;
                                deviceIdFactory$get$1.f26346k = y0Var12;
                                deviceIdFactory$get$1.f26347l = e1Var10;
                                deviceIdFactory$get$1.f26348m = k1Var10;
                                deviceIdFactory$get$1.n = n1Var9;
                                deviceIdFactory$get$1.o = q1Var9;
                                deviceIdFactory$get$1.p = t1Var6;
                                w1Var9 = w1Var8;
                                deviceIdFactory$get$1.q = w1Var9;
                                q1Var10 = q1Var9;
                                deviceIdFactory$get$1.r = z1Var5;
                                deviceIdFactory$get$1.s = f2Var4;
                                deviceIdFactory$get$1.t = i2Var3;
                                deviceIdFactory$get$1.u = l2Var;
                                t1Var7 = t1Var6;
                                j11 = j10;
                                deviceIdFactory$get$1.v = j11;
                                deviceIdFactory$get$1.y = 19;
                                rVar12 = hVar8.a(deviceIdFactory$get$1);
                                coroutineSingletons14 = coroutineSingletons13;
                                if (rVar12 == coroutineSingletons14) {
                                    return coroutineSingletons14;
                                }
                                map24 = map23;
                                l2Var2 = l2Var;
                                lVar13 = lVar12;
                                rVar11 = rVar10;
                                n1Var10 = n1Var9;
                                k1Var11 = k1Var10;
                                j0Var12 = j0Var11;
                                g0Var10 = g0Var9;
                                e1Var11 = e1Var10;
                                y0Var13 = y0Var12;
                                m0Var13 = m0Var12;
                                p0Var13 = p0Var12;
                                a0Var9 = a0Var8;
                                i2Var4 = i2Var3;
                                map25 = map22;
                                f2Var5 = f2Var4;
                                z1Var6 = z1Var5;
                                q1Var11 = q1Var10;
                                dVar22 = dVar21;
                                t1Var8 = t1Var7;
                                w1Var10 = w1Var9;
                                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                            }
                        }
                    }
                }
                return coroutineSingletons15;
            case 8:
                j3 = deviceIdFactory$get$1.v;
                p0 p0Var20 = deviceIdFactory$get$1.f26345j;
                m0 m0Var14 = deviceIdFactory$get$1.f26344i;
                j0 j0Var14 = deviceIdFactory$get$1.f26343h;
                g0 g0Var12 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar22 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar21 = deviceIdFactory$get$1.f26340e;
                a0 a0Var14 = deviceIdFactory$get$1.f26339d;
                Map map33 = deviceIdFactory$get$1.f26338c;
                Map map34 = deviceIdFactory$get$1.b;
                d dVar32 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                dVar4 = dVar32;
                map11 = map34;
                map12 = map33;
                a0Var5 = a0Var14;
                lVar5 = lVar21;
                rVar4 = rVar22;
                g0Var4 = g0Var12;
                j0Var3 = j0Var14;
                m0Var3 = m0Var14;
                p0Var3 = p0Var20;
                y0Var2 = (y0) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.j jVar9 = dVar4.f26374i;
                deviceIdFactory$get$1.f26337a = dVar4;
                map13 = map12;
                deviceIdFactory$get$1.b = map11;
                deviceIdFactory$get$1.f26338c = map13;
                deviceIdFactory$get$1.f26339d = a0Var5;
                deviceIdFactory$get$1.f26340e = lVar5;
                deviceIdFactory$get$1.f26341f = rVar4;
                deviceIdFactory$get$1.f26342g = g0Var4;
                deviceIdFactory$get$1.f26343h = j0Var3;
                deviceIdFactory$get$1.f26344i = m0Var3;
                deviceIdFactory$get$1.f26345j = p0Var3;
                deviceIdFactory$get$1.f26346k = y0Var2;
                deviceIdFactory$get$1.v = j3;
                deviceIdFactory$get$1.y = 9;
                inputDevicesV2Signal = (InputDevicesV2Signal) jVar9.f26537a.getF87262a();
                if (inputDevicesV2Signal != null) {
                    arrayList4 = EmptyList.f87280a;
                } else {
                    arrayList4 = EmptyList.f87280a;
                }
                rVar12 = new e1(arrayList4);
                if (rVar12 != coroutineSingletons15) {
                    map14 = map13;
                    y0Var3 = y0Var2;
                    j4 = j3;
                    e1Var = (e1) rVar12;
                    map15 = map14;
                    com.swiggy.app.core.deviceid.lib.infoproviders.k kVar9 = dVar4.f26375j;
                    deviceIdFactory$get$1.f26337a = dVar4;
                    map16 = map11;
                    deviceIdFactory$get$1.b = map16;
                    deviceIdFactory$get$1.f26338c = map15;
                    deviceIdFactory$get$1.f26339d = a0Var5;
                    deviceIdFactory$get$1.f26340e = lVar5;
                    deviceIdFactory$get$1.f26341f = rVar4;
                    deviceIdFactory$get$1.f26342g = g0Var4;
                    deviceIdFactory$get$1.f26343h = j0Var3;
                    deviceIdFactory$get$1.f26344i = m0Var3;
                    deviceIdFactory$get$1.f26345j = p0Var3;
                    deviceIdFactory$get$1.f26346k = y0Var3;
                    deviceIdFactory$get$1.f26347l = e1Var;
                    deviceIdFactory$get$1.v = j4;
                    deviceIdFactory$get$1.y = 10;
                    y0Var4 = y0Var3;
                    k1Var = new k1(kVar9.f26538a, kVar9.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar9.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar9.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar9.f26541e.getF87262a()).f26623a));
                    if (k1Var != coroutineSingletons15) {
                        map17 = map15;
                        obj2 = k1Var;
                        dVar5 = dVar4;
                        map18 = map16;
                        rVar5 = rVar4;
                        lVar6 = lVar5;
                        m0Var4 = m0Var3;
                        j0Var4 = j0Var3;
                        y0Var5 = y0Var4;
                        long j118 = j4;
                        e1Var2 = e1Var;
                        a0Var6 = a0Var5;
                        g0Var5 = g0Var4;
                        p0Var4 = p0Var3;
                        j5 = j118;
                        k1Var2 = (k1) obj2;
                        map19 = map18;
                        com.swiggy.app.core.deviceid.lib.infoproviders.l lVar113 = dVar5.f26376k;
                        deviceIdFactory$get$1.f26337a = dVar5;
                        dVar6 = dVar5;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map17;
                        deviceIdFactory$get$1.f26339d = a0Var6;
                        deviceIdFactory$get$1.f26340e = lVar6;
                        deviceIdFactory$get$1.f26341f = rVar5;
                        deviceIdFactory$get$1.f26342g = g0Var5;
                        deviceIdFactory$get$1.f26343h = j0Var4;
                        deviceIdFactory$get$1.f26344i = m0Var4;
                        deviceIdFactory$get$1.f26345j = p0Var4;
                        deviceIdFactory$get$1.f26346k = y0Var5;
                        deviceIdFactory$get$1.f26347l = e1Var2;
                        deviceIdFactory$get$1.f26348m = k1Var2;
                        deviceIdFactory$get$1.v = j5;
                        deviceIdFactory$get$1.y = 11;
                        totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar113.f26544d.getF87262a();
                        if (totalExternalStorageSpaceSignal != null) {
                            value20 = totalExternalStorageSpaceSignal.getValue();
                        } else {
                            value20 = null;
                        }
                        freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar113.f26545e.getF87262a();
                        if (freeExternalStorageSpaceSignal != null) {
                            value21 = freeExternalStorageSpaceSignal.getValue();
                        } else {
                            value21 = null;
                        }
                        totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar113.b.getF87262a();
                        if (totalInternalStorageSpaceSignal != null) {
                            value22 = totalInternalStorageSpaceSignal.getValue();
                        } else {
                            value22 = null;
                        }
                        freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar113.f26543c.getF87262a();
                        if (freeInternalStorageSpaceSignal != null) {
                            value23 = freeInternalStorageSpaceSignal.getValue();
                        } else {
                            value23 = null;
                        }
                        totalRamSignal = (TotalRamSignal) lVar113.f26542a.getF87262a();
                        if (totalRamSignal != null) {
                            value24 = totalRamSignal.getValue();
                        } else {
                            value24 = null;
                        }
                        n1Var = new n1(value20, value21, value22, value23, value24);
                        if (n1Var != coroutineSingletons15) {
                            map20 = map17;
                            obj3 = n1Var;
                            rVar6 = rVar5;
                            dVar7 = dVar6;
                            j0Var5 = j0Var4;
                            p0Var5 = p0Var4;
                            e1 e1Var110 = e1Var2;
                            a0Var7 = a0Var6;
                            lVar7 = lVar6;
                            g0Var6 = g0Var5;
                            m0Var5 = m0Var4;
                            y0Var6 = y0Var5;
                            j6 = j5;
                            e1Var3 = e1Var110;
                            n1Var2 = (n1) obj3;
                            m mVar9 = dVar7.f26377l;
                            deviceIdFactory$get$1.f26337a = dVar7;
                            dVar8 = dVar7;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map20;
                            deviceIdFactory$get$1.f26339d = a0Var7;
                            deviceIdFactory$get$1.f26340e = lVar7;
                            deviceIdFactory$get$1.f26341f = rVar6;
                            deviceIdFactory$get$1.f26342g = g0Var6;
                            deviceIdFactory$get$1.f26343h = j0Var5;
                            deviceIdFactory$get$1.f26344i = m0Var5;
                            deviceIdFactory$get$1.f26345j = p0Var5;
                            deviceIdFactory$get$1.f26346k = y0Var6;
                            deviceIdFactory$get$1.f26347l = e1Var3;
                            deviceIdFactory$get$1.f26348m = k1Var2;
                            deviceIdFactory$get$1.n = n1Var2;
                            deviceIdFactory$get$1.v = j6;
                            deviceIdFactory$get$1.y = 12;
                            bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar9.f26546a.getF87262a();
                            if (bVar2 != null) {
                                list3 = EmptyList.f87280a;
                            } else {
                                list3 = EmptyList.f87280a;
                            }
                            lVar8 = lVar7;
                            list4 = (List) CollectionsKt.W(0, list3);
                            if (list4 == null) {
                                list4 = EmptyList.f87280a;
                            }
                            List list1114 = list4;
                            list5 = (List) CollectionsKt.W(1, list3);
                            if (list5 == null) {
                                list5 = EmptyList.f87280a;
                            }
                            List list1115 = list5;
                            eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar9.b.getF87262a();
                            if (eVar != null) {
                                boolValueOf = Boolean.valueOf(eVar.f26628a);
                            } else {
                                boolValueOf = null;
                            }
                            q1Var = new q1(list1114, list1115, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar9.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar9.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar9.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar9.f26550f.getF87262a()).f26624a);
                            if (q1Var == coroutineSingletons15) {
                                return coroutineSingletons15;
                            }
                            com.swiggy.app.core.deviceid.lib.info.r rVar119 = rVar6;
                            a0Var8 = a0Var7;
                            rVar7 = rVar119;
                            coroutineSingletons = coroutineSingletons15;
                            g0Var7 = g0Var6;
                            j0Var6 = j0Var5;
                            m0Var6 = m0Var5;
                            p0Var6 = p0Var5;
                            y0Var7 = y0Var6;
                            e1Var4 = e1Var3;
                            n1Var3 = n1Var2;
                            k1Var3 = k1Var2;
                            lVar9 = lVar8;
                            map21 = map20;
                            obj4 = q1Var;
                            dVar9 = dVar8;
                            q1Var2 = (q1) obj4;
                            j7 = j6;
                            n nVar9 = dVar9.f26378m;
                            deviceIdFactory$get$1.f26337a = dVar9;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map21;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar9;
                            deviceIdFactory$get$1.f26341f = rVar7;
                            deviceIdFactory$get$1.f26342g = g0Var7;
                            deviceIdFactory$get$1.f26343h = j0Var6;
                            deviceIdFactory$get$1.f26344i = m0Var6;
                            deviceIdFactory$get$1.f26345j = p0Var6;
                            deviceIdFactory$get$1.f26346k = y0Var7;
                            deviceIdFactory$get$1.f26347l = e1Var4;
                            deviceIdFactory$get$1.f26348m = k1Var3;
                            deviceIdFactory$get$1.n = n1Var3;
                            deviceIdFactory$get$1.o = q1Var2;
                            dVar10 = dVar9;
                            deviceIdFactory$get$1.v = j7;
                            deviceIdFactory$get$1.y = 13;
                            manufacturerNameSignal = (ManufacturerNameSignal) nVar9.f26552c.getF87262a();
                            if (manufacturerNameSignal != null) {
                                value25 = manufacturerNameSignal.getValue();
                            } else {
                                value25 = null;
                            }
                            modelNameSignal = (ModelNameSignal) nVar9.b.getF87262a();
                            if (modelNameSignal != null) {
                                value26 = modelNameSignal.getValue();
                            } else {
                                value26 = null;
                            }
                            String str111111114 = Build.PRODUCT;
                            String str111111115 = Build.BRAND;
                            androidVersionSignal = (AndroidVersionSignal) nVar9.f26551a.getF87262a();
                            if (androidVersionSignal != null) {
                                value27 = androidVersionSignal.getValue();
                            } else {
                                value27 = null;
                            }
                            sdkVersionSignal = (SdkVersionSignal) nVar9.f26554e.getF87262a();
                            if (sdkVersionSignal != null) {
                                value28 = sdkVersionSignal.getValue();
                            } else {
                                value28 = null;
                            }
                            String str111111116 = Build.BOARD;
                            String str111111117 = Build.DEVICE;
                            String str111111118 = Build.FINGERPRINT;
                            kernelVersionSignal = (KernelVersionSignal) nVar9.f26553d.getF87262a();
                            if (kernelVersionSignal != null) {
                                value29 = kernelVersionSignal.getValue();
                            } else {
                                value29 = null;
                            }
                            String str111111119 = Build.ID;
                            t1Var = new t1(value25, value26, value27, value28, value29);
                            coroutineSingletons2 = coroutineSingletons;
                            if (t1Var == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                            coroutineSingletons3 = coroutineSingletons2;
                            lVar10 = lVar9;
                            rVar8 = rVar7;
                            q1Var3 = q1Var2;
                            obj5 = t1Var;
                            j0Var7 = j0Var6;
                            m0Var7 = m0Var6;
                            p0Var7 = p0Var6;
                            y0Var8 = y0Var7;
                            e1Var5 = e1Var4;
                            n1Var4 = n1Var3;
                            k1Var4 = k1Var3;
                            t1Var2 = (t1) obj5;
                            o oVar10 = dVar10.n;
                            deviceIdFactory$get$1.f26337a = dVar10;
                            dVar11 = dVar10;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map21;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar10;
                            deviceIdFactory$get$1.f26341f = rVar8;
                            deviceIdFactory$get$1.f26342g = g0Var7;
                            deviceIdFactory$get$1.f26343h = j0Var7;
                            deviceIdFactory$get$1.f26344i = m0Var7;
                            deviceIdFactory$get$1.f26345j = p0Var7;
                            deviceIdFactory$get$1.f26346k = y0Var8;
                            deviceIdFactory$get$1.f26347l = e1Var5;
                            deviceIdFactory$get$1.f26348m = k1Var4;
                            deviceIdFactory$get$1.n = n1Var4;
                            deviceIdFactory$get$1.o = q1Var3;
                            deviceIdFactory$get$1.p = t1Var2;
                            lVar11 = lVar10;
                            j0Var8 = j0Var7;
                            deviceIdFactory$get$1.v = j7;
                            deviceIdFactory$get$1.y = 14;
                            String str214 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar10.f26555a.getF87262a()).f26612a;
                            String str215 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar10.f26557d.getF87262a()).f26617a;
                            int i11 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar10.b.getF87262a()).f26613a;
                            String str1111111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar10.f26556c.getF87262a()).f26614a;
                            boolean z9 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar10.f26558e.getF87262a()).f26610a;
                            long j119 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar10.f26559f.getF87262a()).f26611a;
                            String str1111111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar10.f26560g.getF87262a()).f26615a;
                            String str1111111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar10.f26562i.getF87262a()).f26616a;
                            String str1111111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar10.f26561h.getF87262a()).f26618a;
                            applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar10.f26563j.getF87262a();
                            if (applicationsDetailedListSignal != null) {
                                q1Var4 = q1Var3;
                                rVar9 = rVar8;
                                list6 = EmptyList.f87280a;
                            } else {
                                q1Var4 = q1Var3;
                                rVar9 = rVar8;
                                list6 = EmptyList.f87280a;
                            }
                            w1Var = new w1(str214, str215, str1111111110, i11, z9, j119, str1111111111, str1111111112, str1111111113, list6);
                            coroutineSingletons4 = coroutineSingletons3;
                            if (w1Var == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                            coroutineSingletons5 = coroutineSingletons4;
                            j0Var9 = j0Var8;
                            y0Var9 = y0Var8;
                            p0Var8 = p0Var7;
                            m0Var8 = m0Var7;
                            lVar12 = lVar11;
                            n1Var5 = n1Var4;
                            k1Var5 = k1Var4;
                            e1Var6 = e1Var5;
                            g0Var8 = g0Var7;
                            q1Var5 = q1Var4;
                            obj6 = w1Var;
                            t1Var3 = t1Var2;
                            dVar12 = dVar11;
                            rVar10 = rVar9;
                            w1Var2 = (w1) obj6;
                            p pVar9 = dVar12.o;
                            deviceIdFactory$get$1.f26337a = dVar12;
                            dVar13 = dVar12;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map21;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar12;
                            deviceIdFactory$get$1.f26341f = rVar10;
                            deviceIdFactory$get$1.f26342g = g0Var8;
                            deviceIdFactory$get$1.f26343h = j0Var9;
                            deviceIdFactory$get$1.f26344i = m0Var8;
                            deviceIdFactory$get$1.f26345j = p0Var8;
                            deviceIdFactory$get$1.f26346k = y0Var9;
                            deviceIdFactory$get$1.f26347l = e1Var6;
                            deviceIdFactory$get$1.f26348m = k1Var5;
                            deviceIdFactory$get$1.n = n1Var5;
                            deviceIdFactory$get$1.o = q1Var5;
                            deviceIdFactory$get$1.p = t1Var3;
                            deviceIdFactory$get$1.q = w1Var2;
                            j0Var10 = j0Var9;
                            deviceIdFactory$get$1.v = j7;
                            deviceIdFactory$get$1.y = 15;
                            Float fValueOf9 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar9.b.getF87262a()).f26632a);
                            Integer numValueOf10 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar9.f26566d.getF87262a()).f26631a);
                            Lazy lazy13 = pVar9.f26565c;
                            z1Var = new z1(fValueOf9, numValueOf10, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy13.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy13.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar9.f26564a.getF87262a()).f26630a));
                            coroutineSingletons6 = coroutineSingletons5;
                            if (z1Var == coroutineSingletons6) {
                                return coroutineSingletons6;
                            }
                            w1Var3 = w1Var2;
                            obj7 = z1Var;
                            dVar14 = dVar13;
                            p0 p0Var112 = p0Var8;
                            y0Var10 = y0Var9;
                            e1Var7 = e1Var6;
                            k1Var6 = k1Var5;
                            n1Var6 = n1Var5;
                            q1Var6 = q1Var5;
                            t1Var4 = t1Var3;
                            g0Var9 = g0Var8;
                            p0Var9 = p0Var112;
                            coroutineSingletons7 = coroutineSingletons6;
                            m0Var9 = m0Var8;
                            j0Var11 = j0Var10;
                            z1Var2 = (z1) obj7;
                            q qVar10 = dVar14.p;
                            deviceIdFactory$get$1.f26337a = dVar14;
                            dVar15 = dVar14;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map21;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar12;
                            deviceIdFactory$get$1.f26341f = rVar10;
                            deviceIdFactory$get$1.f26342g = g0Var9;
                            deviceIdFactory$get$1.f26343h = j0Var11;
                            deviceIdFactory$get$1.f26344i = m0Var9;
                            deviceIdFactory$get$1.f26345j = p0Var9;
                            deviceIdFactory$get$1.f26346k = y0Var10;
                            deviceIdFactory$get$1.f26347l = e1Var7;
                            deviceIdFactory$get$1.f26348m = k1Var6;
                            deviceIdFactory$get$1.n = n1Var6;
                            deviceIdFactory$get$1.o = q1Var6;
                            deviceIdFactory$get$1.p = t1Var4;
                            w1Var4 = w1Var3;
                            deviceIdFactory$get$1.q = w1Var4;
                            m0Var10 = m0Var9;
                            deviceIdFactory$get$1.r = z1Var2;
                            deviceIdFactory$get$1.v = j7;
                            deviceIdFactory$get$1.y = 16;
                            Boolean boolValueOf10 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar10.f26567a.getF87262a()).f26634a);
                            sensorsSignal = (SensorsSignal) qVar10.b.getF87262a();
                            if (sensorsSignal != null) {
                                arrayList5 = EmptyList.f87280a;
                            } else {
                                arrayList5 = EmptyList.f87280a;
                            }
                            f2Var = new f2(boolValueOf10, arrayList5);
                            coroutineSingletons8 = coroutineSingletons7;
                            if (f2Var == coroutineSingletons8) {
                                return coroutineSingletons8;
                            }
                            coroutineSingletons9 = coroutineSingletons8;
                            q1Var7 = q1Var6;
                            n1Var7 = n1Var6;
                            k1Var7 = k1Var6;
                            e1Var8 = e1Var7;
                            p0Var10 = p0Var9;
                            t1Var5 = t1Var4;
                            m0Var11 = m0Var10;
                            y0Var11 = y0Var10;
                            z1Var3 = z1Var2;
                            obj8 = f2Var;
                            dVar16 = dVar15;
                            w1Var5 = w1Var4;
                            f2Var2 = (f2) obj8;
                            r rVar1110 = dVar16.q;
                            deviceIdFactory$get$1.f26337a = dVar16;
                            dVar17 = dVar16;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map21;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar12;
                            deviceIdFactory$get$1.f26341f = rVar10;
                            deviceIdFactory$get$1.f26342g = g0Var9;
                            deviceIdFactory$get$1.f26343h = j0Var11;
                            deviceIdFactory$get$1.f26344i = m0Var11;
                            deviceIdFactory$get$1.f26345j = p0Var10;
                            deviceIdFactory$get$1.f26346k = y0Var11;
                            deviceIdFactory$get$1.f26347l = e1Var8;
                            deviceIdFactory$get$1.f26348m = k1Var7;
                            deviceIdFactory$get$1.n = n1Var7;
                            deviceIdFactory$get$1.o = q1Var7;
                            deviceIdFactory$get$1.p = t1Var5;
                            w1Var6 = w1Var5;
                            deviceIdFactory$get$1.q = w1Var6;
                            e1Var9 = e1Var8;
                            deviceIdFactory$get$1.r = z1Var3;
                            deviceIdFactory$get$1.s = f2Var2;
                            deviceIdFactory$get$1.v = j7;
                            deviceIdFactory$get$1.y = 17;
                            accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1110.f26568a.getF87262a();
                            if (accessibilityEnabledSignal != null) {
                                value32 = accessibilityEnabledSignal.getValue();
                            } else {
                                value32 = null;
                            }
                            adbEnabledSignal = (AdbEnabledSignal) rVar1110.b.getF87262a();
                            if (adbEnabledSignal != null) {
                                value33 = adbEnabledSignal.getValue();
                            } else {
                                value33 = null;
                            }
                            alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1110.f26569c.getF87262a();
                            if (alarmAlertPathSignal != null) {
                                value34 = alarmAlertPathSignal.getValue();
                            } else {
                                value34 = null;
                            }
                            dateFormatSignal = (DateFormatSignal) rVar1110.f26570d.getF87262a();
                            if (dateFormatSignal != null) {
                                value35 = dateFormatSignal.getValue();
                            } else {
                                value35 = null;
                            }
                            defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1110.f26571e.getF87262a();
                            if (defaultInputMethodSignal != null) {
                                value36 = defaultInputMethodSignal.getValue();
                            } else {
                                value36 = null;
                            }
                            developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1110.f26572f.getF87262a();
                            if (developmentSettingsEnabledSignal != null) {
                                value37 = developmentSettingsEnabledSignal.getValue();
                            } else {
                                value37 = null;
                            }
                            endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1110.f26573g.getF87262a();
                            if (endButtonBehaviourSignal != null) {
                                value38 = endButtonBehaviourSignal.getValue();
                            } else {
                                value38 = null;
                            }
                            fontScaleSignal = (FontScaleSignal) rVar1110.f26574h.getF87262a();
                            if (fontScaleSignal != null) {
                                fG = null;
                            } else {
                                fG = null;
                            }
                            screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1110.f26575i.getF87262a();
                            if (screenOffTimeoutSignal != null) {
                                lS0 = null;
                            } else {
                                lS0 = null;
                            }
                            touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1110.f26576j.getF87262a();
                            if (touchExplorationEnabledSignal != null) {
                                value39 = touchExplorationEnabledSignal.getValue();
                            } else {
                                value39 = null;
                            }
                            transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1110.f26577k.getF87262a();
                            if (transitionAnimationScaleSignal != null) {
                                fG2 = null;
                            } else {
                                fG2 = null;
                            }
                            windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1110.f26578l.getF87262a();
                            if (windowAnimationScaleSignal != null) {
                                fG3 = null;
                            } else {
                                fG3 = null;
                            }
                            i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                            coroutineSingletons10 = coroutineSingletons9;
                            if (i2Var == coroutineSingletons10) {
                                return coroutineSingletons10;
                            }
                            j8 = j7;
                            z1Var4 = z1Var3;
                            f2Var3 = f2Var2;
                            coroutineSingletons11 = coroutineSingletons10;
                            obj9 = i2Var;
                            k1Var8 = k1Var7;
                            m0Var12 = m0Var11;
                            p0Var11 = p0Var10;
                            dVar18 = dVar17;
                            n1Var8 = n1Var7;
                            y0Var12 = y0Var11;
                            e1Var10 = e1Var9;
                            w1Var7 = w1Var6;
                            q1Var8 = q1Var7;
                            t1Var6 = t1Var5;
                            j9 = j8;
                            i2Var2 = (i2) obj9;
                            s sVar9 = dVar18.r;
                            deviceIdFactory$get$1.f26337a = dVar18;
                            dVar19 = dVar18;
                            deviceIdFactory$get$1.b = map19;
                            deviceIdFactory$get$1.f26338c = map21;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar12;
                            deviceIdFactory$get$1.f26341f = rVar10;
                            deviceIdFactory$get$1.f26342g = g0Var9;
                            deviceIdFactory$get$1.f26343h = j0Var11;
                            deviceIdFactory$get$1.f26344i = m0Var12;
                            deviceIdFactory$get$1.f26345j = p0Var11;
                            deviceIdFactory$get$1.f26346k = y0Var12;
                            deviceIdFactory$get$1.f26347l = e1Var10;
                            deviceIdFactory$get$1.f26348m = k1Var8;
                            deviceIdFactory$get$1.n = n1Var8;
                            deviceIdFactory$get$1.o = q1Var8;
                            deviceIdFactory$get$1.p = t1Var6;
                            w1 w1Var19 = w1Var7;
                            deviceIdFactory$get$1.q = w1Var19;
                            k1Var9 = k1Var8;
                            deviceIdFactory$get$1.r = z1Var4;
                            deviceIdFactory$get$1.s = f2Var3;
                            deviceIdFactory$get$1.t = i2Var2;
                            w1Var8 = w1Var19;
                            deviceIdFactory$get$1.v = j9;
                            deviceIdFactory$get$1.y = 18;
                            sVar9.getClass();
                            coroutineSingletons12 = coroutineSingletons11;
                            rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar9.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar9.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar9.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar9.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar9.f26582e.getF87262a()).f26638a);
                            if (rVar12 == coroutineSingletons12) {
                                return coroutineSingletons12;
                            }
                            map22 = map19;
                            map23 = map21;
                            p0Var12 = p0Var11;
                            n1Var9 = n1Var8;
                            k1Var10 = k1Var9;
                            f2Var4 = f2Var3;
                            i2Var3 = i2Var2;
                            coroutineSingletons13 = coroutineSingletons12;
                            q1Var9 = q1Var8;
                            dVar20 = dVar19;
                            z1Var5 = z1Var4;
                            j10 = j9;
                            l2Var = (l2) rVar12;
                            com.swiggy.app.core.deviceid.lib.infoproviders.h hVar9 = dVar20.s;
                            deviceIdFactory$get$1.f26337a = dVar20;
                            dVar21 = dVar20;
                            deviceIdFactory$get$1.b = map22;
                            deviceIdFactory$get$1.f26338c = map23;
                            deviceIdFactory$get$1.f26339d = a0Var8;
                            deviceIdFactory$get$1.f26340e = lVar12;
                            deviceIdFactory$get$1.f26341f = rVar10;
                            deviceIdFactory$get$1.f26342g = g0Var9;
                            deviceIdFactory$get$1.f26343h = j0Var11;
                            deviceIdFactory$get$1.f26344i = m0Var12;
                            deviceIdFactory$get$1.f26345j = p0Var12;
                            deviceIdFactory$get$1.f26346k = y0Var12;
                            deviceIdFactory$get$1.f26347l = e1Var10;
                            deviceIdFactory$get$1.f26348m = k1Var10;
                            deviceIdFactory$get$1.n = n1Var9;
                            deviceIdFactory$get$1.o = q1Var9;
                            deviceIdFactory$get$1.p = t1Var6;
                            w1Var9 = w1Var8;
                            deviceIdFactory$get$1.q = w1Var9;
                            q1Var10 = q1Var9;
                            deviceIdFactory$get$1.r = z1Var5;
                            deviceIdFactory$get$1.s = f2Var4;
                            deviceIdFactory$get$1.t = i2Var3;
                            deviceIdFactory$get$1.u = l2Var;
                            t1Var7 = t1Var6;
                            j11 = j10;
                            deviceIdFactory$get$1.v = j11;
                            deviceIdFactory$get$1.y = 19;
                            rVar12 = hVar9.a(deviceIdFactory$get$1);
                            coroutineSingletons14 = coroutineSingletons13;
                            if (rVar12 == coroutineSingletons14) {
                                return coroutineSingletons14;
                            }
                            map24 = map23;
                            l2Var2 = l2Var;
                            lVar13 = lVar12;
                            rVar11 = rVar10;
                            n1Var10 = n1Var9;
                            k1Var11 = k1Var10;
                            j0Var12 = j0Var11;
                            g0Var10 = g0Var9;
                            e1Var11 = e1Var10;
                            y0Var13 = y0Var12;
                            m0Var13 = m0Var12;
                            p0Var13 = p0Var12;
                            a0Var9 = a0Var8;
                            i2Var4 = i2Var3;
                            map25 = map22;
                            f2Var5 = f2Var4;
                            z1Var6 = z1Var5;
                            q1Var11 = q1Var10;
                            dVar22 = dVar21;
                            t1Var8 = t1Var7;
                            w1Var10 = w1Var9;
                            return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                        }
                    }
                }
                return coroutineSingletons15;
            case 9:
                j4 = deviceIdFactory$get$1.v;
                y0Var3 = deviceIdFactory$get$1.f26346k;
                p0Var3 = deviceIdFactory$get$1.f26345j;
                m0Var3 = deviceIdFactory$get$1.f26344i;
                j0Var3 = deviceIdFactory$get$1.f26343h;
                g0Var4 = deviceIdFactory$get$1.f26342g;
                rVar4 = deviceIdFactory$get$1.f26341f;
                lVar5 = deviceIdFactory$get$1.f26340e;
                a0Var5 = deviceIdFactory$get$1.f26339d;
                map14 = deviceIdFactory$get$1.f26338c;
                map11 = deviceIdFactory$get$1.b;
                dVar4 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                e1Var = (e1) rVar12;
                map15 = map14;
                com.swiggy.app.core.deviceid.lib.infoproviders.k kVar10 = dVar4.f26375j;
                deviceIdFactory$get$1.f26337a = dVar4;
                map16 = map11;
                deviceIdFactory$get$1.b = map16;
                deviceIdFactory$get$1.f26338c = map15;
                deviceIdFactory$get$1.f26339d = a0Var5;
                deviceIdFactory$get$1.f26340e = lVar5;
                deviceIdFactory$get$1.f26341f = rVar4;
                deviceIdFactory$get$1.f26342g = g0Var4;
                deviceIdFactory$get$1.f26343h = j0Var3;
                deviceIdFactory$get$1.f26344i = m0Var3;
                deviceIdFactory$get$1.f26345j = p0Var3;
                deviceIdFactory$get$1.f26346k = y0Var3;
                deviceIdFactory$get$1.f26347l = e1Var;
                deviceIdFactory$get$1.v = j4;
                deviceIdFactory$get$1.y = 10;
                y0Var4 = y0Var3;
                k1Var = new k1(kVar10.f26538a, kVar10.b, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.a) kVar10.f26540d.getF87262a()).f26621a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.b) kVar10.f26539c.getF87262a()).f26622a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.location.c) kVar10.f26541e.getF87262a()).f26623a));
                if (k1Var != coroutineSingletons15) {
                    map17 = map15;
                    obj2 = k1Var;
                    dVar5 = dVar4;
                    map18 = map16;
                    rVar5 = rVar4;
                    lVar6 = lVar5;
                    m0Var4 = m0Var3;
                    j0Var4 = j0Var3;
                    y0Var5 = y0Var4;
                    long j1110 = j4;
                    e1Var2 = e1Var;
                    a0Var6 = a0Var5;
                    g0Var5 = g0Var4;
                    p0Var4 = p0Var3;
                    j5 = j1110;
                    k1Var2 = (k1) obj2;
                    map19 = map18;
                    com.swiggy.app.core.deviceid.lib.infoproviders.l lVar114 = dVar5.f26376k;
                    deviceIdFactory$get$1.f26337a = dVar5;
                    dVar6 = dVar5;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map17;
                    deviceIdFactory$get$1.f26339d = a0Var6;
                    deviceIdFactory$get$1.f26340e = lVar6;
                    deviceIdFactory$get$1.f26341f = rVar5;
                    deviceIdFactory$get$1.f26342g = g0Var5;
                    deviceIdFactory$get$1.f26343h = j0Var4;
                    deviceIdFactory$get$1.f26344i = m0Var4;
                    deviceIdFactory$get$1.f26345j = p0Var4;
                    deviceIdFactory$get$1.f26346k = y0Var5;
                    deviceIdFactory$get$1.f26347l = e1Var2;
                    deviceIdFactory$get$1.f26348m = k1Var2;
                    deviceIdFactory$get$1.v = j5;
                    deviceIdFactory$get$1.y = 11;
                    totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar114.f26544d.getF87262a();
                    if (totalExternalStorageSpaceSignal != null) {
                        value20 = totalExternalStorageSpaceSignal.getValue();
                    } else {
                        value20 = null;
                    }
                    freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar114.f26545e.getF87262a();
                    if (freeExternalStorageSpaceSignal != null) {
                        value21 = freeExternalStorageSpaceSignal.getValue();
                    } else {
                        value21 = null;
                    }
                    totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar114.b.getF87262a();
                    if (totalInternalStorageSpaceSignal != null) {
                        value22 = totalInternalStorageSpaceSignal.getValue();
                    } else {
                        value22 = null;
                    }
                    freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar114.f26543c.getF87262a();
                    if (freeInternalStorageSpaceSignal != null) {
                        value23 = freeInternalStorageSpaceSignal.getValue();
                    } else {
                        value23 = null;
                    }
                    totalRamSignal = (TotalRamSignal) lVar114.f26542a.getF87262a();
                    if (totalRamSignal != null) {
                        value24 = totalRamSignal.getValue();
                    } else {
                        value24 = null;
                    }
                    n1Var = new n1(value20, value21, value22, value23, value24);
                    if (n1Var != coroutineSingletons15) {
                        map20 = map17;
                        obj3 = n1Var;
                        rVar6 = rVar5;
                        dVar7 = dVar6;
                        j0Var5 = j0Var4;
                        p0Var5 = p0Var4;
                        e1 e1Var111 = e1Var2;
                        a0Var7 = a0Var6;
                        lVar7 = lVar6;
                        g0Var6 = g0Var5;
                        m0Var5 = m0Var4;
                        y0Var6 = y0Var5;
                        j6 = j5;
                        e1Var3 = e1Var111;
                        n1Var2 = (n1) obj3;
                        m mVar10 = dVar7.f26377l;
                        deviceIdFactory$get$1.f26337a = dVar7;
                        dVar8 = dVar7;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map20;
                        deviceIdFactory$get$1.f26339d = a0Var7;
                        deviceIdFactory$get$1.f26340e = lVar7;
                        deviceIdFactory$get$1.f26341f = rVar6;
                        deviceIdFactory$get$1.f26342g = g0Var6;
                        deviceIdFactory$get$1.f26343h = j0Var5;
                        deviceIdFactory$get$1.f26344i = m0Var5;
                        deviceIdFactory$get$1.f26345j = p0Var5;
                        deviceIdFactory$get$1.f26346k = y0Var6;
                        deviceIdFactory$get$1.f26347l = e1Var3;
                        deviceIdFactory$get$1.f26348m = k1Var2;
                        deviceIdFactory$get$1.n = n1Var2;
                        deviceIdFactory$get$1.v = j6;
                        deviceIdFactory$get$1.y = 12;
                        bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar10.f26546a.getF87262a();
                        if (bVar2 != null) {
                            list3 = EmptyList.f87280a;
                        } else {
                            list3 = EmptyList.f87280a;
                        }
                        lVar8 = lVar7;
                        list4 = (List) CollectionsKt.W(0, list3);
                        if (list4 == null) {
                            list4 = EmptyList.f87280a;
                        }
                        List list1116 = list4;
                        list5 = (List) CollectionsKt.W(1, list3);
                        if (list5 == null) {
                            list5 = EmptyList.f87280a;
                        }
                        List list1117 = list5;
                        eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar10.b.getF87262a();
                        if (eVar != null) {
                            boolValueOf = Boolean.valueOf(eVar.f26628a);
                        } else {
                            boolValueOf = null;
                        }
                        q1Var = new q1(list1116, list1117, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar10.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar10.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar10.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar10.f26550f.getF87262a()).f26624a);
                        if (q1Var == coroutineSingletons15) {
                            return coroutineSingletons15;
                        }
                        com.swiggy.app.core.deviceid.lib.info.r rVar1111 = rVar6;
                        a0Var8 = a0Var7;
                        rVar7 = rVar1111;
                        coroutineSingletons = coroutineSingletons15;
                        g0Var7 = g0Var6;
                        j0Var6 = j0Var5;
                        m0Var6 = m0Var5;
                        p0Var6 = p0Var5;
                        y0Var7 = y0Var6;
                        e1Var4 = e1Var3;
                        n1Var3 = n1Var2;
                        k1Var3 = k1Var2;
                        lVar9 = lVar8;
                        map21 = map20;
                        obj4 = q1Var;
                        dVar9 = dVar8;
                        q1Var2 = (q1) obj4;
                        j7 = j6;
                        n nVar10 = dVar9.f26378m;
                        deviceIdFactory$get$1.f26337a = dVar9;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map21;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar9;
                        deviceIdFactory$get$1.f26341f = rVar7;
                        deviceIdFactory$get$1.f26342g = g0Var7;
                        deviceIdFactory$get$1.f26343h = j0Var6;
                        deviceIdFactory$get$1.f26344i = m0Var6;
                        deviceIdFactory$get$1.f26345j = p0Var6;
                        deviceIdFactory$get$1.f26346k = y0Var7;
                        deviceIdFactory$get$1.f26347l = e1Var4;
                        deviceIdFactory$get$1.f26348m = k1Var3;
                        deviceIdFactory$get$1.n = n1Var3;
                        deviceIdFactory$get$1.o = q1Var2;
                        dVar10 = dVar9;
                        deviceIdFactory$get$1.v = j7;
                        deviceIdFactory$get$1.y = 13;
                        manufacturerNameSignal = (ManufacturerNameSignal) nVar10.f26552c.getF87262a();
                        if (manufacturerNameSignal != null) {
                            value25 = manufacturerNameSignal.getValue();
                        } else {
                            value25 = null;
                        }
                        modelNameSignal = (ModelNameSignal) nVar10.b.getF87262a();
                        if (modelNameSignal != null) {
                            value26 = modelNameSignal.getValue();
                        } else {
                            value26 = null;
                        }
                        String str1111111114 = Build.PRODUCT;
                        String str1111111115 = Build.BRAND;
                        androidVersionSignal = (AndroidVersionSignal) nVar10.f26551a.getF87262a();
                        if (androidVersionSignal != null) {
                            value27 = androidVersionSignal.getValue();
                        } else {
                            value27 = null;
                        }
                        sdkVersionSignal = (SdkVersionSignal) nVar10.f26554e.getF87262a();
                        if (sdkVersionSignal != null) {
                            value28 = sdkVersionSignal.getValue();
                        } else {
                            value28 = null;
                        }
                        String str1111111116 = Build.BOARD;
                        String str1111111117 = Build.DEVICE;
                        String str1111111118 = Build.FINGERPRINT;
                        kernelVersionSignal = (KernelVersionSignal) nVar10.f26553d.getF87262a();
                        if (kernelVersionSignal != null) {
                            value29 = kernelVersionSignal.getValue();
                        } else {
                            value29 = null;
                        }
                        String str1111111119 = Build.ID;
                        t1Var = new t1(value25, value26, value27, value28, value29);
                        coroutineSingletons2 = coroutineSingletons;
                        if (t1Var == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                        coroutineSingletons3 = coroutineSingletons2;
                        lVar10 = lVar9;
                        rVar8 = rVar7;
                        q1Var3 = q1Var2;
                        obj5 = t1Var;
                        j0Var7 = j0Var6;
                        m0Var7 = m0Var6;
                        p0Var7 = p0Var6;
                        y0Var8 = y0Var7;
                        e1Var5 = e1Var4;
                        n1Var4 = n1Var3;
                        k1Var4 = k1Var3;
                        t1Var2 = (t1) obj5;
                        o oVar11 = dVar10.n;
                        deviceIdFactory$get$1.f26337a = dVar10;
                        dVar11 = dVar10;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map21;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar10;
                        deviceIdFactory$get$1.f26341f = rVar8;
                        deviceIdFactory$get$1.f26342g = g0Var7;
                        deviceIdFactory$get$1.f26343h = j0Var7;
                        deviceIdFactory$get$1.f26344i = m0Var7;
                        deviceIdFactory$get$1.f26345j = p0Var7;
                        deviceIdFactory$get$1.f26346k = y0Var8;
                        deviceIdFactory$get$1.f26347l = e1Var5;
                        deviceIdFactory$get$1.f26348m = k1Var4;
                        deviceIdFactory$get$1.n = n1Var4;
                        deviceIdFactory$get$1.o = q1Var3;
                        deviceIdFactory$get$1.p = t1Var2;
                        lVar11 = lVar10;
                        j0Var8 = j0Var7;
                        deviceIdFactory$get$1.v = j7;
                        deviceIdFactory$get$1.y = 14;
                        String str216 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar11.f26555a.getF87262a()).f26612a;
                        String str217 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar11.f26557d.getF87262a()).f26617a;
                        int i12 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar11.b.getF87262a()).f26613a;
                        String str11111111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar11.f26556c.getF87262a()).f26614a;
                        boolean z10 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar11.f26558e.getF87262a()).f26610a;
                        long j1111 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar11.f26559f.getF87262a()).f26611a;
                        String str11111111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar11.f26560g.getF87262a()).f26615a;
                        String str11111111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar11.f26562i.getF87262a()).f26616a;
                        String str11111111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar11.f26561h.getF87262a()).f26618a;
                        applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar11.f26563j.getF87262a();
                        if (applicationsDetailedListSignal != null) {
                            q1Var4 = q1Var3;
                            rVar9 = rVar8;
                            list6 = EmptyList.f87280a;
                        } else {
                            q1Var4 = q1Var3;
                            rVar9 = rVar8;
                            list6 = EmptyList.f87280a;
                        }
                        w1Var = new w1(str216, str217, str11111111110, i12, z10, j1111, str11111111111, str11111111112, str11111111113, list6);
                        coroutineSingletons4 = coroutineSingletons3;
                        if (w1Var == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        coroutineSingletons5 = coroutineSingletons4;
                        j0Var9 = j0Var8;
                        y0Var9 = y0Var8;
                        p0Var8 = p0Var7;
                        m0Var8 = m0Var7;
                        lVar12 = lVar11;
                        n1Var5 = n1Var4;
                        k1Var5 = k1Var4;
                        e1Var6 = e1Var5;
                        g0Var8 = g0Var7;
                        q1Var5 = q1Var4;
                        obj6 = w1Var;
                        t1Var3 = t1Var2;
                        dVar12 = dVar11;
                        rVar10 = rVar9;
                        w1Var2 = (w1) obj6;
                        p pVar10 = dVar12.o;
                        deviceIdFactory$get$1.f26337a = dVar12;
                        dVar13 = dVar12;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map21;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar12;
                        deviceIdFactory$get$1.f26341f = rVar10;
                        deviceIdFactory$get$1.f26342g = g0Var8;
                        deviceIdFactory$get$1.f26343h = j0Var9;
                        deviceIdFactory$get$1.f26344i = m0Var8;
                        deviceIdFactory$get$1.f26345j = p0Var8;
                        deviceIdFactory$get$1.f26346k = y0Var9;
                        deviceIdFactory$get$1.f26347l = e1Var6;
                        deviceIdFactory$get$1.f26348m = k1Var5;
                        deviceIdFactory$get$1.n = n1Var5;
                        deviceIdFactory$get$1.o = q1Var5;
                        deviceIdFactory$get$1.p = t1Var3;
                        deviceIdFactory$get$1.q = w1Var2;
                        j0Var10 = j0Var9;
                        deviceIdFactory$get$1.v = j7;
                        deviceIdFactory$get$1.y = 15;
                        Float fValueOf10 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar10.b.getF87262a()).f26632a);
                        Integer numValueOf11 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar10.f26566d.getF87262a()).f26631a);
                        Lazy lazy14 = pVar10.f26565c;
                        z1Var = new z1(fValueOf10, numValueOf11, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy14.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy14.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar10.f26564a.getF87262a()).f26630a));
                        coroutineSingletons6 = coroutineSingletons5;
                        if (z1Var == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                        w1Var3 = w1Var2;
                        obj7 = z1Var;
                        dVar14 = dVar13;
                        p0 p0Var113 = p0Var8;
                        y0Var10 = y0Var9;
                        e1Var7 = e1Var6;
                        k1Var6 = k1Var5;
                        n1Var6 = n1Var5;
                        q1Var6 = q1Var5;
                        t1Var4 = t1Var3;
                        g0Var9 = g0Var8;
                        p0Var9 = p0Var113;
                        coroutineSingletons7 = coroutineSingletons6;
                        m0Var9 = m0Var8;
                        j0Var11 = j0Var10;
                        z1Var2 = (z1) obj7;
                        q qVar11 = dVar14.p;
                        deviceIdFactory$get$1.f26337a = dVar14;
                        dVar15 = dVar14;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map21;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar12;
                        deviceIdFactory$get$1.f26341f = rVar10;
                        deviceIdFactory$get$1.f26342g = g0Var9;
                        deviceIdFactory$get$1.f26343h = j0Var11;
                        deviceIdFactory$get$1.f26344i = m0Var9;
                        deviceIdFactory$get$1.f26345j = p0Var9;
                        deviceIdFactory$get$1.f26346k = y0Var10;
                        deviceIdFactory$get$1.f26347l = e1Var7;
                        deviceIdFactory$get$1.f26348m = k1Var6;
                        deviceIdFactory$get$1.n = n1Var6;
                        deviceIdFactory$get$1.o = q1Var6;
                        deviceIdFactory$get$1.p = t1Var4;
                        w1Var4 = w1Var3;
                        deviceIdFactory$get$1.q = w1Var4;
                        m0Var10 = m0Var9;
                        deviceIdFactory$get$1.r = z1Var2;
                        deviceIdFactory$get$1.v = j7;
                        deviceIdFactory$get$1.y = 16;
                        Boolean boolValueOf11 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar11.f26567a.getF87262a()).f26634a);
                        sensorsSignal = (SensorsSignal) qVar11.b.getF87262a();
                        if (sensorsSignal != null) {
                            arrayList5 = EmptyList.f87280a;
                        } else {
                            arrayList5 = EmptyList.f87280a;
                        }
                        f2Var = new f2(boolValueOf11, arrayList5);
                        coroutineSingletons8 = coroutineSingletons7;
                        if (f2Var == coroutineSingletons8) {
                            return coroutineSingletons8;
                        }
                        coroutineSingletons9 = coroutineSingletons8;
                        q1Var7 = q1Var6;
                        n1Var7 = n1Var6;
                        k1Var7 = k1Var6;
                        e1Var8 = e1Var7;
                        p0Var10 = p0Var9;
                        t1Var5 = t1Var4;
                        m0Var11 = m0Var10;
                        y0Var11 = y0Var10;
                        z1Var3 = z1Var2;
                        obj8 = f2Var;
                        dVar16 = dVar15;
                        w1Var5 = w1Var4;
                        f2Var2 = (f2) obj8;
                        r rVar1112 = dVar16.q;
                        deviceIdFactory$get$1.f26337a = dVar16;
                        dVar17 = dVar16;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map21;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar12;
                        deviceIdFactory$get$1.f26341f = rVar10;
                        deviceIdFactory$get$1.f26342g = g0Var9;
                        deviceIdFactory$get$1.f26343h = j0Var11;
                        deviceIdFactory$get$1.f26344i = m0Var11;
                        deviceIdFactory$get$1.f26345j = p0Var10;
                        deviceIdFactory$get$1.f26346k = y0Var11;
                        deviceIdFactory$get$1.f26347l = e1Var8;
                        deviceIdFactory$get$1.f26348m = k1Var7;
                        deviceIdFactory$get$1.n = n1Var7;
                        deviceIdFactory$get$1.o = q1Var7;
                        deviceIdFactory$get$1.p = t1Var5;
                        w1Var6 = w1Var5;
                        deviceIdFactory$get$1.q = w1Var6;
                        e1Var9 = e1Var8;
                        deviceIdFactory$get$1.r = z1Var3;
                        deviceIdFactory$get$1.s = f2Var2;
                        deviceIdFactory$get$1.v = j7;
                        deviceIdFactory$get$1.y = 17;
                        accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1112.f26568a.getF87262a();
                        if (accessibilityEnabledSignal != null) {
                            value32 = accessibilityEnabledSignal.getValue();
                        } else {
                            value32 = null;
                        }
                        adbEnabledSignal = (AdbEnabledSignal) rVar1112.b.getF87262a();
                        if (adbEnabledSignal != null) {
                            value33 = adbEnabledSignal.getValue();
                        } else {
                            value33 = null;
                        }
                        alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1112.f26569c.getF87262a();
                        if (alarmAlertPathSignal != null) {
                            value34 = alarmAlertPathSignal.getValue();
                        } else {
                            value34 = null;
                        }
                        dateFormatSignal = (DateFormatSignal) rVar1112.f26570d.getF87262a();
                        if (dateFormatSignal != null) {
                            value35 = dateFormatSignal.getValue();
                        } else {
                            value35 = null;
                        }
                        defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1112.f26571e.getF87262a();
                        if (defaultInputMethodSignal != null) {
                            value36 = defaultInputMethodSignal.getValue();
                        } else {
                            value36 = null;
                        }
                        developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1112.f26572f.getF87262a();
                        if (developmentSettingsEnabledSignal != null) {
                            value37 = developmentSettingsEnabledSignal.getValue();
                        } else {
                            value37 = null;
                        }
                        endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1112.f26573g.getF87262a();
                        if (endButtonBehaviourSignal != null) {
                            value38 = endButtonBehaviourSignal.getValue();
                        } else {
                            value38 = null;
                        }
                        fontScaleSignal = (FontScaleSignal) rVar1112.f26574h.getF87262a();
                        if (fontScaleSignal != null) {
                            fG = null;
                        } else {
                            fG = null;
                        }
                        screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1112.f26575i.getF87262a();
                        if (screenOffTimeoutSignal != null) {
                            lS0 = null;
                        } else {
                            lS0 = null;
                        }
                        touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1112.f26576j.getF87262a();
                        if (touchExplorationEnabledSignal != null) {
                            value39 = touchExplorationEnabledSignal.getValue();
                        } else {
                            value39 = null;
                        }
                        transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1112.f26577k.getF87262a();
                        if (transitionAnimationScaleSignal != null) {
                            fG2 = null;
                        } else {
                            fG2 = null;
                        }
                        windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1112.f26578l.getF87262a();
                        if (windowAnimationScaleSignal != null) {
                            fG3 = null;
                        } else {
                            fG3 = null;
                        }
                        i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                        coroutineSingletons10 = coroutineSingletons9;
                        if (i2Var == coroutineSingletons10) {
                            return coroutineSingletons10;
                        }
                        j8 = j7;
                        z1Var4 = z1Var3;
                        f2Var3 = f2Var2;
                        coroutineSingletons11 = coroutineSingletons10;
                        obj9 = i2Var;
                        k1Var8 = k1Var7;
                        m0Var12 = m0Var11;
                        p0Var11 = p0Var10;
                        dVar18 = dVar17;
                        n1Var8 = n1Var7;
                        y0Var12 = y0Var11;
                        e1Var10 = e1Var9;
                        w1Var7 = w1Var6;
                        q1Var8 = q1Var7;
                        t1Var6 = t1Var5;
                        j9 = j8;
                        i2Var2 = (i2) obj9;
                        s sVar10 = dVar18.r;
                        deviceIdFactory$get$1.f26337a = dVar18;
                        dVar19 = dVar18;
                        deviceIdFactory$get$1.b = map19;
                        deviceIdFactory$get$1.f26338c = map21;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar12;
                        deviceIdFactory$get$1.f26341f = rVar10;
                        deviceIdFactory$get$1.f26342g = g0Var9;
                        deviceIdFactory$get$1.f26343h = j0Var11;
                        deviceIdFactory$get$1.f26344i = m0Var12;
                        deviceIdFactory$get$1.f26345j = p0Var11;
                        deviceIdFactory$get$1.f26346k = y0Var12;
                        deviceIdFactory$get$1.f26347l = e1Var10;
                        deviceIdFactory$get$1.f26348m = k1Var8;
                        deviceIdFactory$get$1.n = n1Var8;
                        deviceIdFactory$get$1.o = q1Var8;
                        deviceIdFactory$get$1.p = t1Var6;
                        w1 w1Var110 = w1Var7;
                        deviceIdFactory$get$1.q = w1Var110;
                        k1Var9 = k1Var8;
                        deviceIdFactory$get$1.r = z1Var4;
                        deviceIdFactory$get$1.s = f2Var3;
                        deviceIdFactory$get$1.t = i2Var2;
                        w1Var8 = w1Var110;
                        deviceIdFactory$get$1.v = j9;
                        deviceIdFactory$get$1.y = 18;
                        sVar10.getClass();
                        coroutineSingletons12 = coroutineSingletons11;
                        rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar10.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar10.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar10.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar10.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar10.f26582e.getF87262a()).f26638a);
                        if (rVar12 == coroutineSingletons12) {
                            return coroutineSingletons12;
                        }
                        map22 = map19;
                        map23 = map21;
                        p0Var12 = p0Var11;
                        n1Var9 = n1Var8;
                        k1Var10 = k1Var9;
                        f2Var4 = f2Var3;
                        i2Var3 = i2Var2;
                        coroutineSingletons13 = coroutineSingletons12;
                        q1Var9 = q1Var8;
                        dVar20 = dVar19;
                        z1Var5 = z1Var4;
                        j10 = j9;
                        l2Var = (l2) rVar12;
                        com.swiggy.app.core.deviceid.lib.infoproviders.h hVar10 = dVar20.s;
                        deviceIdFactory$get$1.f26337a = dVar20;
                        dVar21 = dVar20;
                        deviceIdFactory$get$1.b = map22;
                        deviceIdFactory$get$1.f26338c = map23;
                        deviceIdFactory$get$1.f26339d = a0Var8;
                        deviceIdFactory$get$1.f26340e = lVar12;
                        deviceIdFactory$get$1.f26341f = rVar10;
                        deviceIdFactory$get$1.f26342g = g0Var9;
                        deviceIdFactory$get$1.f26343h = j0Var11;
                        deviceIdFactory$get$1.f26344i = m0Var12;
                        deviceIdFactory$get$1.f26345j = p0Var12;
                        deviceIdFactory$get$1.f26346k = y0Var12;
                        deviceIdFactory$get$1.f26347l = e1Var10;
                        deviceIdFactory$get$1.f26348m = k1Var10;
                        deviceIdFactory$get$1.n = n1Var9;
                        deviceIdFactory$get$1.o = q1Var9;
                        deviceIdFactory$get$1.p = t1Var6;
                        w1Var9 = w1Var8;
                        deviceIdFactory$get$1.q = w1Var9;
                        q1Var10 = q1Var9;
                        deviceIdFactory$get$1.r = z1Var5;
                        deviceIdFactory$get$1.s = f2Var4;
                        deviceIdFactory$get$1.t = i2Var3;
                        deviceIdFactory$get$1.u = l2Var;
                        t1Var7 = t1Var6;
                        j11 = j10;
                        deviceIdFactory$get$1.v = j11;
                        deviceIdFactory$get$1.y = 19;
                        rVar12 = hVar10.a(deviceIdFactory$get$1);
                        coroutineSingletons14 = coroutineSingletons13;
                        if (rVar12 == coroutineSingletons14) {
                            return coroutineSingletons14;
                        }
                        map24 = map23;
                        l2Var2 = l2Var;
                        lVar13 = lVar12;
                        rVar11 = rVar10;
                        n1Var10 = n1Var9;
                        k1Var11 = k1Var10;
                        j0Var12 = j0Var11;
                        g0Var10 = g0Var9;
                        e1Var11 = e1Var10;
                        y0Var13 = y0Var12;
                        m0Var13 = m0Var12;
                        p0Var13 = p0Var12;
                        a0Var9 = a0Var8;
                        i2Var4 = i2Var3;
                        map25 = map22;
                        f2Var5 = f2Var4;
                        z1Var6 = z1Var5;
                        q1Var11 = q1Var10;
                        dVar22 = dVar21;
                        t1Var8 = t1Var7;
                        w1Var10 = w1Var9;
                        return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                    }
                }
                return coroutineSingletons15;
            case 10:
                long j20 = deviceIdFactory$get$1.v;
                e1 e1Var20 = deviceIdFactory$get$1.f26347l;
                y0 y0Var14 = deviceIdFactory$get$1.f26346k;
                p0 p0Var21 = deviceIdFactory$get$1.f26345j;
                m0 m0Var15 = deviceIdFactory$get$1.f26344i;
                j0 j0Var15 = deviceIdFactory$get$1.f26343h;
                g0 g0Var13 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar23 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar22 = deviceIdFactory$get$1.f26340e;
                a0 a0Var15 = deviceIdFactory$get$1.f26339d;
                Map map35 = deviceIdFactory$get$1.f26338c;
                map18 = deviceIdFactory$get$1.b;
                dVar5 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                obj2 = rVar12;
                a0Var6 = a0Var15;
                map17 = map35;
                rVar5 = rVar23;
                lVar6 = lVar22;
                j0Var4 = j0Var15;
                g0Var5 = g0Var13;
                p0Var4 = p0Var21;
                m0Var4 = m0Var15;
                y0Var5 = y0Var14;
                j5 = j20;
                e1Var2 = e1Var20;
                k1Var2 = (k1) obj2;
                map19 = map18;
                com.swiggy.app.core.deviceid.lib.infoproviders.l lVar115 = dVar5.f26376k;
                deviceIdFactory$get$1.f26337a = dVar5;
                dVar6 = dVar5;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map17;
                deviceIdFactory$get$1.f26339d = a0Var6;
                deviceIdFactory$get$1.f26340e = lVar6;
                deviceIdFactory$get$1.f26341f = rVar5;
                deviceIdFactory$get$1.f26342g = g0Var5;
                deviceIdFactory$get$1.f26343h = j0Var4;
                deviceIdFactory$get$1.f26344i = m0Var4;
                deviceIdFactory$get$1.f26345j = p0Var4;
                deviceIdFactory$get$1.f26346k = y0Var5;
                deviceIdFactory$get$1.f26347l = e1Var2;
                deviceIdFactory$get$1.f26348m = k1Var2;
                deviceIdFactory$get$1.v = j5;
                deviceIdFactory$get$1.y = 11;
                totalExternalStorageSpaceSignal = (TotalExternalStorageSpaceSignal) lVar115.f26544d.getF87262a();
                if (totalExternalStorageSpaceSignal != null) {
                    value20 = totalExternalStorageSpaceSignal.getValue();
                } else {
                    value20 = null;
                }
                freeExternalStorageSpaceSignal = (FreeExternalStorageSpaceSignal) lVar115.f26545e.getF87262a();
                if (freeExternalStorageSpaceSignal != null) {
                    value21 = freeExternalStorageSpaceSignal.getValue();
                } else {
                    value21 = null;
                }
                totalInternalStorageSpaceSignal = (TotalInternalStorageSpaceSignal) lVar115.b.getF87262a();
                if (totalInternalStorageSpaceSignal != null) {
                    value22 = totalInternalStorageSpaceSignal.getValue();
                } else {
                    value22 = null;
                }
                freeInternalStorageSpaceSignal = (FreeInternalStorageSpaceSignal) lVar115.f26543c.getF87262a();
                if (freeInternalStorageSpaceSignal != null) {
                    value23 = freeInternalStorageSpaceSignal.getValue();
                } else {
                    value23 = null;
                }
                totalRamSignal = (TotalRamSignal) lVar115.f26542a.getF87262a();
                if (totalRamSignal != null) {
                    value24 = totalRamSignal.getValue();
                } else {
                    value24 = null;
                }
                n1Var = new n1(value20, value21, value22, value23, value24);
                if (n1Var != coroutineSingletons15) {
                    map20 = map17;
                    obj3 = n1Var;
                    rVar6 = rVar5;
                    dVar7 = dVar6;
                    j0Var5 = j0Var4;
                    p0Var5 = p0Var4;
                    e1 e1Var112 = e1Var2;
                    a0Var7 = a0Var6;
                    lVar7 = lVar6;
                    g0Var6 = g0Var5;
                    m0Var5 = m0Var4;
                    y0Var6 = y0Var5;
                    j6 = j5;
                    e1Var3 = e1Var112;
                    n1Var2 = (n1) obj3;
                    m mVar11 = dVar7.f26377l;
                    deviceIdFactory$get$1.f26337a = dVar7;
                    dVar8 = dVar7;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map20;
                    deviceIdFactory$get$1.f26339d = a0Var7;
                    deviceIdFactory$get$1.f26340e = lVar7;
                    deviceIdFactory$get$1.f26341f = rVar6;
                    deviceIdFactory$get$1.f26342g = g0Var6;
                    deviceIdFactory$get$1.f26343h = j0Var5;
                    deviceIdFactory$get$1.f26344i = m0Var5;
                    deviceIdFactory$get$1.f26345j = p0Var5;
                    deviceIdFactory$get$1.f26346k = y0Var6;
                    deviceIdFactory$get$1.f26347l = e1Var3;
                    deviceIdFactory$get$1.f26348m = k1Var2;
                    deviceIdFactory$get$1.n = n1Var2;
                    deviceIdFactory$get$1.v = j6;
                    deviceIdFactory$get$1.y = 12;
                    bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar11.f26546a.getF87262a();
                    if (bVar2 != null) {
                        list3 = EmptyList.f87280a;
                    } else {
                        list3 = EmptyList.f87280a;
                    }
                    lVar8 = lVar7;
                    list4 = (List) CollectionsKt.W(0, list3);
                    if (list4 == null) {
                        list4 = EmptyList.f87280a;
                    }
                    List list1118 = list4;
                    list5 = (List) CollectionsKt.W(1, list3);
                    if (list5 == null) {
                        list5 = EmptyList.f87280a;
                    }
                    List list1119 = list5;
                    eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar11.b.getF87262a();
                    if (eVar != null) {
                        boolValueOf = Boolean.valueOf(eVar.f26628a);
                    } else {
                        boolValueOf = null;
                    }
                    q1Var = new q1(list1118, list1119, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar11.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar11.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar11.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar11.f26550f.getF87262a()).f26624a);
                    if (q1Var == coroutineSingletons15) {
                        return coroutineSingletons15;
                    }
                    com.swiggy.app.core.deviceid.lib.info.r rVar1113 = rVar6;
                    a0Var8 = a0Var7;
                    rVar7 = rVar1113;
                    coroutineSingletons = coroutineSingletons15;
                    g0Var7 = g0Var6;
                    j0Var6 = j0Var5;
                    m0Var6 = m0Var5;
                    p0Var6 = p0Var5;
                    y0Var7 = y0Var6;
                    e1Var4 = e1Var3;
                    n1Var3 = n1Var2;
                    k1Var3 = k1Var2;
                    lVar9 = lVar8;
                    map21 = map20;
                    obj4 = q1Var;
                    dVar9 = dVar8;
                    q1Var2 = (q1) obj4;
                    j7 = j6;
                    n nVar11 = dVar9.f26378m;
                    deviceIdFactory$get$1.f26337a = dVar9;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map21;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar9;
                    deviceIdFactory$get$1.f26341f = rVar7;
                    deviceIdFactory$get$1.f26342g = g0Var7;
                    deviceIdFactory$get$1.f26343h = j0Var6;
                    deviceIdFactory$get$1.f26344i = m0Var6;
                    deviceIdFactory$get$1.f26345j = p0Var6;
                    deviceIdFactory$get$1.f26346k = y0Var7;
                    deviceIdFactory$get$1.f26347l = e1Var4;
                    deviceIdFactory$get$1.f26348m = k1Var3;
                    deviceIdFactory$get$1.n = n1Var3;
                    deviceIdFactory$get$1.o = q1Var2;
                    dVar10 = dVar9;
                    deviceIdFactory$get$1.v = j7;
                    deviceIdFactory$get$1.y = 13;
                    manufacturerNameSignal = (ManufacturerNameSignal) nVar11.f26552c.getF87262a();
                    if (manufacturerNameSignal != null) {
                        value25 = manufacturerNameSignal.getValue();
                    } else {
                        value25 = null;
                    }
                    modelNameSignal = (ModelNameSignal) nVar11.b.getF87262a();
                    if (modelNameSignal != null) {
                        value26 = modelNameSignal.getValue();
                    } else {
                        value26 = null;
                    }
                    String str11111111114 = Build.PRODUCT;
                    String str11111111115 = Build.BRAND;
                    androidVersionSignal = (AndroidVersionSignal) nVar11.f26551a.getF87262a();
                    if (androidVersionSignal != null) {
                        value27 = androidVersionSignal.getValue();
                    } else {
                        value27 = null;
                    }
                    sdkVersionSignal = (SdkVersionSignal) nVar11.f26554e.getF87262a();
                    if (sdkVersionSignal != null) {
                        value28 = sdkVersionSignal.getValue();
                    } else {
                        value28 = null;
                    }
                    String str11111111116 = Build.BOARD;
                    String str11111111117 = Build.DEVICE;
                    String str11111111118 = Build.FINGERPRINT;
                    kernelVersionSignal = (KernelVersionSignal) nVar11.f26553d.getF87262a();
                    if (kernelVersionSignal != null) {
                        value29 = kernelVersionSignal.getValue();
                    } else {
                        value29 = null;
                    }
                    String str11111111119 = Build.ID;
                    t1Var = new t1(value25, value26, value27, value28, value29);
                    coroutineSingletons2 = coroutineSingletons;
                    if (t1Var == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    coroutineSingletons3 = coroutineSingletons2;
                    lVar10 = lVar9;
                    rVar8 = rVar7;
                    q1Var3 = q1Var2;
                    obj5 = t1Var;
                    j0Var7 = j0Var6;
                    m0Var7 = m0Var6;
                    p0Var7 = p0Var6;
                    y0Var8 = y0Var7;
                    e1Var5 = e1Var4;
                    n1Var4 = n1Var3;
                    k1Var4 = k1Var3;
                    t1Var2 = (t1) obj5;
                    o oVar12 = dVar10.n;
                    deviceIdFactory$get$1.f26337a = dVar10;
                    dVar11 = dVar10;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map21;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar10;
                    deviceIdFactory$get$1.f26341f = rVar8;
                    deviceIdFactory$get$1.f26342g = g0Var7;
                    deviceIdFactory$get$1.f26343h = j0Var7;
                    deviceIdFactory$get$1.f26344i = m0Var7;
                    deviceIdFactory$get$1.f26345j = p0Var7;
                    deviceIdFactory$get$1.f26346k = y0Var8;
                    deviceIdFactory$get$1.f26347l = e1Var5;
                    deviceIdFactory$get$1.f26348m = k1Var4;
                    deviceIdFactory$get$1.n = n1Var4;
                    deviceIdFactory$get$1.o = q1Var3;
                    deviceIdFactory$get$1.p = t1Var2;
                    lVar11 = lVar10;
                    j0Var8 = j0Var7;
                    deviceIdFactory$get$1.v = j7;
                    deviceIdFactory$get$1.y = 14;
                    String str218 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar12.f26555a.getF87262a()).f26612a;
                    String str219 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar12.f26557d.getF87262a()).f26617a;
                    int i13 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar12.b.getF87262a()).f26613a;
                    String str111111111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar12.f26556c.getF87262a()).f26614a;
                    boolean z11 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar12.f26558e.getF87262a()).f26610a;
                    long j1112 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar12.f26559f.getF87262a()).f26611a;
                    String str111111111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar12.f26560g.getF87262a()).f26615a;
                    String str111111111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar12.f26562i.getF87262a()).f26616a;
                    String str111111111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar12.f26561h.getF87262a()).f26618a;
                    applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar12.f26563j.getF87262a();
                    if (applicationsDetailedListSignal != null) {
                        q1Var4 = q1Var3;
                        rVar9 = rVar8;
                        list6 = EmptyList.f87280a;
                    } else {
                        q1Var4 = q1Var3;
                        rVar9 = rVar8;
                        list6 = EmptyList.f87280a;
                    }
                    w1Var = new w1(str218, str219, str111111111110, i13, z11, j1112, str111111111111, str111111111112, str111111111113, list6);
                    coroutineSingletons4 = coroutineSingletons3;
                    if (w1Var == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                    coroutineSingletons5 = coroutineSingletons4;
                    j0Var9 = j0Var8;
                    y0Var9 = y0Var8;
                    p0Var8 = p0Var7;
                    m0Var8 = m0Var7;
                    lVar12 = lVar11;
                    n1Var5 = n1Var4;
                    k1Var5 = k1Var4;
                    e1Var6 = e1Var5;
                    g0Var8 = g0Var7;
                    q1Var5 = q1Var4;
                    obj6 = w1Var;
                    t1Var3 = t1Var2;
                    dVar12 = dVar11;
                    rVar10 = rVar9;
                    w1Var2 = (w1) obj6;
                    p pVar11 = dVar12.o;
                    deviceIdFactory$get$1.f26337a = dVar12;
                    dVar13 = dVar12;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map21;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar12;
                    deviceIdFactory$get$1.f26341f = rVar10;
                    deviceIdFactory$get$1.f26342g = g0Var8;
                    deviceIdFactory$get$1.f26343h = j0Var9;
                    deviceIdFactory$get$1.f26344i = m0Var8;
                    deviceIdFactory$get$1.f26345j = p0Var8;
                    deviceIdFactory$get$1.f26346k = y0Var9;
                    deviceIdFactory$get$1.f26347l = e1Var6;
                    deviceIdFactory$get$1.f26348m = k1Var5;
                    deviceIdFactory$get$1.n = n1Var5;
                    deviceIdFactory$get$1.o = q1Var5;
                    deviceIdFactory$get$1.p = t1Var3;
                    deviceIdFactory$get$1.q = w1Var2;
                    j0Var10 = j0Var9;
                    deviceIdFactory$get$1.v = j7;
                    deviceIdFactory$get$1.y = 15;
                    Float fValueOf11 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar11.b.getF87262a()).f26632a);
                    Integer numValueOf12 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar11.f26566d.getF87262a()).f26631a);
                    Lazy lazy15 = pVar11.f26565c;
                    z1Var = new z1(fValueOf11, numValueOf12, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy15.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy15.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar11.f26564a.getF87262a()).f26630a));
                    coroutineSingletons6 = coroutineSingletons5;
                    if (z1Var == coroutineSingletons6) {
                        return coroutineSingletons6;
                    }
                    w1Var3 = w1Var2;
                    obj7 = z1Var;
                    dVar14 = dVar13;
                    p0 p0Var114 = p0Var8;
                    y0Var10 = y0Var9;
                    e1Var7 = e1Var6;
                    k1Var6 = k1Var5;
                    n1Var6 = n1Var5;
                    q1Var6 = q1Var5;
                    t1Var4 = t1Var3;
                    g0Var9 = g0Var8;
                    p0Var9 = p0Var114;
                    coroutineSingletons7 = coroutineSingletons6;
                    m0Var9 = m0Var8;
                    j0Var11 = j0Var10;
                    z1Var2 = (z1) obj7;
                    q qVar12 = dVar14.p;
                    deviceIdFactory$get$1.f26337a = dVar14;
                    dVar15 = dVar14;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map21;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar12;
                    deviceIdFactory$get$1.f26341f = rVar10;
                    deviceIdFactory$get$1.f26342g = g0Var9;
                    deviceIdFactory$get$1.f26343h = j0Var11;
                    deviceIdFactory$get$1.f26344i = m0Var9;
                    deviceIdFactory$get$1.f26345j = p0Var9;
                    deviceIdFactory$get$1.f26346k = y0Var10;
                    deviceIdFactory$get$1.f26347l = e1Var7;
                    deviceIdFactory$get$1.f26348m = k1Var6;
                    deviceIdFactory$get$1.n = n1Var6;
                    deviceIdFactory$get$1.o = q1Var6;
                    deviceIdFactory$get$1.p = t1Var4;
                    w1Var4 = w1Var3;
                    deviceIdFactory$get$1.q = w1Var4;
                    m0Var10 = m0Var9;
                    deviceIdFactory$get$1.r = z1Var2;
                    deviceIdFactory$get$1.v = j7;
                    deviceIdFactory$get$1.y = 16;
                    Boolean boolValueOf12 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar12.f26567a.getF87262a()).f26634a);
                    sensorsSignal = (SensorsSignal) qVar12.b.getF87262a();
                    if (sensorsSignal != null) {
                        arrayList5 = EmptyList.f87280a;
                    } else {
                        arrayList5 = EmptyList.f87280a;
                    }
                    f2Var = new f2(boolValueOf12, arrayList5);
                    coroutineSingletons8 = coroutineSingletons7;
                    if (f2Var == coroutineSingletons8) {
                        return coroutineSingletons8;
                    }
                    coroutineSingletons9 = coroutineSingletons8;
                    q1Var7 = q1Var6;
                    n1Var7 = n1Var6;
                    k1Var7 = k1Var6;
                    e1Var8 = e1Var7;
                    p0Var10 = p0Var9;
                    t1Var5 = t1Var4;
                    m0Var11 = m0Var10;
                    y0Var11 = y0Var10;
                    z1Var3 = z1Var2;
                    obj8 = f2Var;
                    dVar16 = dVar15;
                    w1Var5 = w1Var4;
                    f2Var2 = (f2) obj8;
                    r rVar1114 = dVar16.q;
                    deviceIdFactory$get$1.f26337a = dVar16;
                    dVar17 = dVar16;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map21;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar12;
                    deviceIdFactory$get$1.f26341f = rVar10;
                    deviceIdFactory$get$1.f26342g = g0Var9;
                    deviceIdFactory$get$1.f26343h = j0Var11;
                    deviceIdFactory$get$1.f26344i = m0Var11;
                    deviceIdFactory$get$1.f26345j = p0Var10;
                    deviceIdFactory$get$1.f26346k = y0Var11;
                    deviceIdFactory$get$1.f26347l = e1Var8;
                    deviceIdFactory$get$1.f26348m = k1Var7;
                    deviceIdFactory$get$1.n = n1Var7;
                    deviceIdFactory$get$1.o = q1Var7;
                    deviceIdFactory$get$1.p = t1Var5;
                    w1Var6 = w1Var5;
                    deviceIdFactory$get$1.q = w1Var6;
                    e1Var9 = e1Var8;
                    deviceIdFactory$get$1.r = z1Var3;
                    deviceIdFactory$get$1.s = f2Var2;
                    deviceIdFactory$get$1.v = j7;
                    deviceIdFactory$get$1.y = 17;
                    accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1114.f26568a.getF87262a();
                    if (accessibilityEnabledSignal != null) {
                        value32 = accessibilityEnabledSignal.getValue();
                    } else {
                        value32 = null;
                    }
                    adbEnabledSignal = (AdbEnabledSignal) rVar1114.b.getF87262a();
                    if (adbEnabledSignal != null) {
                        value33 = adbEnabledSignal.getValue();
                    } else {
                        value33 = null;
                    }
                    alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1114.f26569c.getF87262a();
                    if (alarmAlertPathSignal != null) {
                        value34 = alarmAlertPathSignal.getValue();
                    } else {
                        value34 = null;
                    }
                    dateFormatSignal = (DateFormatSignal) rVar1114.f26570d.getF87262a();
                    if (dateFormatSignal != null) {
                        value35 = dateFormatSignal.getValue();
                    } else {
                        value35 = null;
                    }
                    defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1114.f26571e.getF87262a();
                    if (defaultInputMethodSignal != null) {
                        value36 = defaultInputMethodSignal.getValue();
                    } else {
                        value36 = null;
                    }
                    developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1114.f26572f.getF87262a();
                    if (developmentSettingsEnabledSignal != null) {
                        value37 = developmentSettingsEnabledSignal.getValue();
                    } else {
                        value37 = null;
                    }
                    endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1114.f26573g.getF87262a();
                    if (endButtonBehaviourSignal != null) {
                        value38 = endButtonBehaviourSignal.getValue();
                    } else {
                        value38 = null;
                    }
                    fontScaleSignal = (FontScaleSignal) rVar1114.f26574h.getF87262a();
                    if (fontScaleSignal != null) {
                        fG = null;
                    } else {
                        fG = null;
                    }
                    screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1114.f26575i.getF87262a();
                    if (screenOffTimeoutSignal != null) {
                        lS0 = null;
                    } else {
                        lS0 = null;
                    }
                    touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1114.f26576j.getF87262a();
                    if (touchExplorationEnabledSignal != null) {
                        value39 = touchExplorationEnabledSignal.getValue();
                    } else {
                        value39 = null;
                    }
                    transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1114.f26577k.getF87262a();
                    if (transitionAnimationScaleSignal != null) {
                        fG2 = null;
                    } else {
                        fG2 = null;
                    }
                    windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1114.f26578l.getF87262a();
                    if (windowAnimationScaleSignal != null) {
                        fG3 = null;
                    } else {
                        fG3 = null;
                    }
                    i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                    coroutineSingletons10 = coroutineSingletons9;
                    if (i2Var == coroutineSingletons10) {
                        return coroutineSingletons10;
                    }
                    j8 = j7;
                    z1Var4 = z1Var3;
                    f2Var3 = f2Var2;
                    coroutineSingletons11 = coroutineSingletons10;
                    obj9 = i2Var;
                    k1Var8 = k1Var7;
                    m0Var12 = m0Var11;
                    p0Var11 = p0Var10;
                    dVar18 = dVar17;
                    n1Var8 = n1Var7;
                    y0Var12 = y0Var11;
                    e1Var10 = e1Var9;
                    w1Var7 = w1Var6;
                    q1Var8 = q1Var7;
                    t1Var6 = t1Var5;
                    j9 = j8;
                    i2Var2 = (i2) obj9;
                    s sVar11 = dVar18.r;
                    deviceIdFactory$get$1.f26337a = dVar18;
                    dVar19 = dVar18;
                    deviceIdFactory$get$1.b = map19;
                    deviceIdFactory$get$1.f26338c = map21;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar12;
                    deviceIdFactory$get$1.f26341f = rVar10;
                    deviceIdFactory$get$1.f26342g = g0Var9;
                    deviceIdFactory$get$1.f26343h = j0Var11;
                    deviceIdFactory$get$1.f26344i = m0Var12;
                    deviceIdFactory$get$1.f26345j = p0Var11;
                    deviceIdFactory$get$1.f26346k = y0Var12;
                    deviceIdFactory$get$1.f26347l = e1Var10;
                    deviceIdFactory$get$1.f26348m = k1Var8;
                    deviceIdFactory$get$1.n = n1Var8;
                    deviceIdFactory$get$1.o = q1Var8;
                    deviceIdFactory$get$1.p = t1Var6;
                    w1 w1Var111 = w1Var7;
                    deviceIdFactory$get$1.q = w1Var111;
                    k1Var9 = k1Var8;
                    deviceIdFactory$get$1.r = z1Var4;
                    deviceIdFactory$get$1.s = f2Var3;
                    deviceIdFactory$get$1.t = i2Var2;
                    w1Var8 = w1Var111;
                    deviceIdFactory$get$1.v = j9;
                    deviceIdFactory$get$1.y = 18;
                    sVar11.getClass();
                    coroutineSingletons12 = coroutineSingletons11;
                    rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar11.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar11.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar11.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar11.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar11.f26582e.getF87262a()).f26638a);
                    if (rVar12 == coroutineSingletons12) {
                        return coroutineSingletons12;
                    }
                    map22 = map19;
                    map23 = map21;
                    p0Var12 = p0Var11;
                    n1Var9 = n1Var8;
                    k1Var10 = k1Var9;
                    f2Var4 = f2Var3;
                    i2Var3 = i2Var2;
                    coroutineSingletons13 = coroutineSingletons12;
                    q1Var9 = q1Var8;
                    dVar20 = dVar19;
                    z1Var5 = z1Var4;
                    j10 = j9;
                    l2Var = (l2) rVar12;
                    com.swiggy.app.core.deviceid.lib.infoproviders.h hVar11 = dVar20.s;
                    deviceIdFactory$get$1.f26337a = dVar20;
                    dVar21 = dVar20;
                    deviceIdFactory$get$1.b = map22;
                    deviceIdFactory$get$1.f26338c = map23;
                    deviceIdFactory$get$1.f26339d = a0Var8;
                    deviceIdFactory$get$1.f26340e = lVar12;
                    deviceIdFactory$get$1.f26341f = rVar10;
                    deviceIdFactory$get$1.f26342g = g0Var9;
                    deviceIdFactory$get$1.f26343h = j0Var11;
                    deviceIdFactory$get$1.f26344i = m0Var12;
                    deviceIdFactory$get$1.f26345j = p0Var12;
                    deviceIdFactory$get$1.f26346k = y0Var12;
                    deviceIdFactory$get$1.f26347l = e1Var10;
                    deviceIdFactory$get$1.f26348m = k1Var10;
                    deviceIdFactory$get$1.n = n1Var9;
                    deviceIdFactory$get$1.o = q1Var9;
                    deviceIdFactory$get$1.p = t1Var6;
                    w1Var9 = w1Var8;
                    deviceIdFactory$get$1.q = w1Var9;
                    q1Var10 = q1Var9;
                    deviceIdFactory$get$1.r = z1Var5;
                    deviceIdFactory$get$1.s = f2Var4;
                    deviceIdFactory$get$1.t = i2Var3;
                    deviceIdFactory$get$1.u = l2Var;
                    t1Var7 = t1Var6;
                    j11 = j10;
                    deviceIdFactory$get$1.v = j11;
                    deviceIdFactory$get$1.y = 19;
                    rVar12 = hVar11.a(deviceIdFactory$get$1);
                    coroutineSingletons14 = coroutineSingletons13;
                    if (rVar12 == coroutineSingletons14) {
                        return coroutineSingletons14;
                    }
                    map24 = map23;
                    l2Var2 = l2Var;
                    lVar13 = lVar12;
                    rVar11 = rVar10;
                    n1Var10 = n1Var9;
                    k1Var11 = k1Var10;
                    j0Var12 = j0Var11;
                    g0Var10 = g0Var9;
                    e1Var11 = e1Var10;
                    y0Var13 = y0Var12;
                    m0Var13 = m0Var12;
                    p0Var13 = p0Var12;
                    a0Var9 = a0Var8;
                    i2Var4 = i2Var3;
                    map25 = map22;
                    f2Var5 = f2Var4;
                    z1Var6 = z1Var5;
                    q1Var11 = q1Var10;
                    dVar22 = dVar21;
                    t1Var8 = t1Var7;
                    w1Var10 = w1Var9;
                    return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
                }
                return coroutineSingletons15;
            case 11:
                long j21 = deviceIdFactory$get$1.v;
                k1 k1Var12 = deviceIdFactory$get$1.f26348m;
                e1 e1Var21 = deviceIdFactory$get$1.f26347l;
                y0 y0Var15 = deviceIdFactory$get$1.f26346k;
                p0 p0Var22 = deviceIdFactory$get$1.f26345j;
                m0 m0Var16 = deviceIdFactory$get$1.f26344i;
                j0 j0Var16 = deviceIdFactory$get$1.f26343h;
                g0 g0Var14 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar24 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar23 = deviceIdFactory$get$1.f26340e;
                a0 a0Var16 = deviceIdFactory$get$1.f26339d;
                Map map36 = deviceIdFactory$get$1.f26338c;
                map19 = deviceIdFactory$get$1.b;
                dVar7 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                obj3 = rVar12;
                map20 = map36;
                lVar7 = lVar23;
                k1Var2 = k1Var12;
                g0Var6 = g0Var14;
                m0Var5 = m0Var16;
                y0Var6 = y0Var15;
                e1Var3 = e1Var21;
                a0Var7 = a0Var16;
                rVar6 = rVar24;
                j0Var5 = j0Var16;
                p0Var5 = p0Var22;
                j6 = j21;
                n1Var2 = (n1) obj3;
                m mVar12 = dVar7.f26377l;
                deviceIdFactory$get$1.f26337a = dVar7;
                dVar8 = dVar7;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map20;
                deviceIdFactory$get$1.f26339d = a0Var7;
                deviceIdFactory$get$1.f26340e = lVar7;
                deviceIdFactory$get$1.f26341f = rVar6;
                deviceIdFactory$get$1.f26342g = g0Var6;
                deviceIdFactory$get$1.f26343h = j0Var5;
                deviceIdFactory$get$1.f26344i = m0Var5;
                deviceIdFactory$get$1.f26345j = p0Var5;
                deviceIdFactory$get$1.f26346k = y0Var6;
                deviceIdFactory$get$1.f26347l = e1Var3;
                deviceIdFactory$get$1.f26348m = k1Var2;
                deviceIdFactory$get$1.n = n1Var2;
                deviceIdFactory$get$1.v = j6;
                deviceIdFactory$get$1.y = 12;
                bVar2 = (com.swiggy.app.core.deviceid.lib.signals.network.b) mVar12.f26546a.getF87262a();
                if (bVar2 != null) {
                    list3 = EmptyList.f87280a;
                } else {
                    list3 = EmptyList.f87280a;
                }
                lVar8 = lVar7;
                list4 = (List) CollectionsKt.W(0, list3);
                if (list4 == null) {
                    list4 = EmptyList.f87280a;
                }
                List list11110 = list4;
                list5 = (List) CollectionsKt.W(1, list3);
                if (list5 == null) {
                    list5 = EmptyList.f87280a;
                }
                List list11111 = list5;
                eVar = (com.swiggy.app.core.deviceid.lib.signals.network.e) mVar12.b.getF87262a();
                if (eVar != null) {
                    boolValueOf = Boolean.valueOf(eVar.f26628a);
                } else {
                    boolValueOf = null;
                }
                q1Var = new q1(list11110, list11111, boolValueOf, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.network.c) mVar12.f26547c.getF87262a()).f26626a), ((com.swiggy.app.core.deviceid.lib.signals.network.d) mVar12.f26548d.getF87262a()).f26627a, ((com.swiggy.app.core.deviceid.lib.signals.network.f) mVar12.f26549e.getF87262a()).f26629a, ((com.swiggy.app.core.deviceid.lib.signals.network.a) mVar12.f26550f.getF87262a()).f26624a);
                if (q1Var == coroutineSingletons15) {
                    return coroutineSingletons15;
                }
                com.swiggy.app.core.deviceid.lib.info.r rVar1115 = rVar6;
                a0Var8 = a0Var7;
                rVar7 = rVar1115;
                coroutineSingletons = coroutineSingletons15;
                g0Var7 = g0Var6;
                j0Var6 = j0Var5;
                m0Var6 = m0Var5;
                p0Var6 = p0Var5;
                y0Var7 = y0Var6;
                e1Var4 = e1Var3;
                n1Var3 = n1Var2;
                k1Var3 = k1Var2;
                lVar9 = lVar8;
                map21 = map20;
                obj4 = q1Var;
                dVar9 = dVar8;
                q1Var2 = (q1) obj4;
                j7 = j6;
                n nVar12 = dVar9.f26378m;
                deviceIdFactory$get$1.f26337a = dVar9;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar9;
                deviceIdFactory$get$1.f26341f = rVar7;
                deviceIdFactory$get$1.f26342g = g0Var7;
                deviceIdFactory$get$1.f26343h = j0Var6;
                deviceIdFactory$get$1.f26344i = m0Var6;
                deviceIdFactory$get$1.f26345j = p0Var6;
                deviceIdFactory$get$1.f26346k = y0Var7;
                deviceIdFactory$get$1.f26347l = e1Var4;
                deviceIdFactory$get$1.f26348m = k1Var3;
                deviceIdFactory$get$1.n = n1Var3;
                deviceIdFactory$get$1.o = q1Var2;
                dVar10 = dVar9;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 13;
                manufacturerNameSignal = (ManufacturerNameSignal) nVar12.f26552c.getF87262a();
                if (manufacturerNameSignal != null) {
                    value25 = manufacturerNameSignal.getValue();
                } else {
                    value25 = null;
                }
                modelNameSignal = (ModelNameSignal) nVar12.b.getF87262a();
                if (modelNameSignal != null) {
                    value26 = modelNameSignal.getValue();
                } else {
                    value26 = null;
                }
                String str111111111114 = Build.PRODUCT;
                String str111111111115 = Build.BRAND;
                androidVersionSignal = (AndroidVersionSignal) nVar12.f26551a.getF87262a();
                if (androidVersionSignal != null) {
                    value27 = androidVersionSignal.getValue();
                } else {
                    value27 = null;
                }
                sdkVersionSignal = (SdkVersionSignal) nVar12.f26554e.getF87262a();
                if (sdkVersionSignal != null) {
                    value28 = sdkVersionSignal.getValue();
                } else {
                    value28 = null;
                }
                String str111111111116 = Build.BOARD;
                String str111111111117 = Build.DEVICE;
                String str111111111118 = Build.FINGERPRINT;
                kernelVersionSignal = (KernelVersionSignal) nVar12.f26553d.getF87262a();
                if (kernelVersionSignal != null) {
                    value29 = kernelVersionSignal.getValue();
                } else {
                    value29 = null;
                }
                String str111111111119 = Build.ID;
                t1Var = new t1(value25, value26, value27, value28, value29);
                coroutineSingletons2 = coroutineSingletons;
                if (t1Var == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
                coroutineSingletons3 = coroutineSingletons2;
                lVar10 = lVar9;
                rVar8 = rVar7;
                q1Var3 = q1Var2;
                obj5 = t1Var;
                j0Var7 = j0Var6;
                m0Var7 = m0Var6;
                p0Var7 = p0Var6;
                y0Var8 = y0Var7;
                e1Var5 = e1Var4;
                n1Var4 = n1Var3;
                k1Var4 = k1Var3;
                t1Var2 = (t1) obj5;
                o oVar13 = dVar10.n;
                deviceIdFactory$get$1.f26337a = dVar10;
                dVar11 = dVar10;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar10;
                deviceIdFactory$get$1.f26341f = rVar8;
                deviceIdFactory$get$1.f26342g = g0Var7;
                deviceIdFactory$get$1.f26343h = j0Var7;
                deviceIdFactory$get$1.f26344i = m0Var7;
                deviceIdFactory$get$1.f26345j = p0Var7;
                deviceIdFactory$get$1.f26346k = y0Var8;
                deviceIdFactory$get$1.f26347l = e1Var5;
                deviceIdFactory$get$1.f26348m = k1Var4;
                deviceIdFactory$get$1.n = n1Var4;
                deviceIdFactory$get$1.o = q1Var3;
                deviceIdFactory$get$1.p = t1Var2;
                lVar11 = lVar10;
                j0Var8 = j0Var7;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 14;
                String str2110 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar13.f26555a.getF87262a()).f26612a;
                String str2111 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar13.f26557d.getF87262a()).f26617a;
                int i14 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar13.b.getF87262a()).f26613a;
                String str1111111111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar13.f26556c.getF87262a()).f26614a;
                boolean z12 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar13.f26558e.getF87262a()).f26610a;
                long j1113 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar13.f26559f.getF87262a()).f26611a;
                String str1111111111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar13.f26560g.getF87262a()).f26615a;
                String str1111111111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar13.f26562i.getF87262a()).f26616a;
                String str1111111111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar13.f26561h.getF87262a()).f26618a;
                applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar13.f26563j.getF87262a();
                if (applicationsDetailedListSignal != null) {
                    q1Var4 = q1Var3;
                    rVar9 = rVar8;
                    list6 = EmptyList.f87280a;
                } else {
                    q1Var4 = q1Var3;
                    rVar9 = rVar8;
                    list6 = EmptyList.f87280a;
                }
                w1Var = new w1(str2110, str2111, str1111111111110, i14, z12, j1113, str1111111111111, str1111111111112, str1111111111113, list6);
                coroutineSingletons4 = coroutineSingletons3;
                if (w1Var == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                coroutineSingletons5 = coroutineSingletons4;
                j0Var9 = j0Var8;
                y0Var9 = y0Var8;
                p0Var8 = p0Var7;
                m0Var8 = m0Var7;
                lVar12 = lVar11;
                n1Var5 = n1Var4;
                k1Var5 = k1Var4;
                e1Var6 = e1Var5;
                g0Var8 = g0Var7;
                q1Var5 = q1Var4;
                obj6 = w1Var;
                t1Var3 = t1Var2;
                dVar12 = dVar11;
                rVar10 = rVar9;
                w1Var2 = (w1) obj6;
                p pVar12 = dVar12.o;
                deviceIdFactory$get$1.f26337a = dVar12;
                dVar13 = dVar12;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var8;
                deviceIdFactory$get$1.f26343h = j0Var9;
                deviceIdFactory$get$1.f26344i = m0Var8;
                deviceIdFactory$get$1.f26345j = p0Var8;
                deviceIdFactory$get$1.f26346k = y0Var9;
                deviceIdFactory$get$1.f26347l = e1Var6;
                deviceIdFactory$get$1.f26348m = k1Var5;
                deviceIdFactory$get$1.n = n1Var5;
                deviceIdFactory$get$1.o = q1Var5;
                deviceIdFactory$get$1.p = t1Var3;
                deviceIdFactory$get$1.q = w1Var2;
                j0Var10 = j0Var9;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 15;
                Float fValueOf12 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar12.b.getF87262a()).f26632a);
                Integer numValueOf13 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar12.f26566d.getF87262a()).f26631a);
                Lazy lazy16 = pVar12.f26565c;
                z1Var = new z1(fValueOf12, numValueOf13, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy16.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy16.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar12.f26564a.getF87262a()).f26630a));
                coroutineSingletons6 = coroutineSingletons5;
                if (z1Var == coroutineSingletons6) {
                    return coroutineSingletons6;
                }
                w1Var3 = w1Var2;
                obj7 = z1Var;
                dVar14 = dVar13;
                p0 p0Var115 = p0Var8;
                y0Var10 = y0Var9;
                e1Var7 = e1Var6;
                k1Var6 = k1Var5;
                n1Var6 = n1Var5;
                q1Var6 = q1Var5;
                t1Var4 = t1Var3;
                g0Var9 = g0Var8;
                p0Var9 = p0Var115;
                coroutineSingletons7 = coroutineSingletons6;
                m0Var9 = m0Var8;
                j0Var11 = j0Var10;
                z1Var2 = (z1) obj7;
                q qVar13 = dVar14.p;
                deviceIdFactory$get$1.f26337a = dVar14;
                dVar15 = dVar14;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var9;
                deviceIdFactory$get$1.f26345j = p0Var9;
                deviceIdFactory$get$1.f26346k = y0Var10;
                deviceIdFactory$get$1.f26347l = e1Var7;
                deviceIdFactory$get$1.f26348m = k1Var6;
                deviceIdFactory$get$1.n = n1Var6;
                deviceIdFactory$get$1.o = q1Var6;
                deviceIdFactory$get$1.p = t1Var4;
                w1Var4 = w1Var3;
                deviceIdFactory$get$1.q = w1Var4;
                m0Var10 = m0Var9;
                deviceIdFactory$get$1.r = z1Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 16;
                Boolean boolValueOf13 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar13.f26567a.getF87262a()).f26634a);
                sensorsSignal = (SensorsSignal) qVar13.b.getF87262a();
                if (sensorsSignal != null) {
                    arrayList5 = EmptyList.f87280a;
                } else {
                    arrayList5 = EmptyList.f87280a;
                }
                f2Var = new f2(boolValueOf13, arrayList5);
                coroutineSingletons8 = coroutineSingletons7;
                if (f2Var == coroutineSingletons8) {
                    return coroutineSingletons8;
                }
                coroutineSingletons9 = coroutineSingletons8;
                q1Var7 = q1Var6;
                n1Var7 = n1Var6;
                k1Var7 = k1Var6;
                e1Var8 = e1Var7;
                p0Var10 = p0Var9;
                t1Var5 = t1Var4;
                m0Var11 = m0Var10;
                y0Var11 = y0Var10;
                z1Var3 = z1Var2;
                obj8 = f2Var;
                dVar16 = dVar15;
                w1Var5 = w1Var4;
                f2Var2 = (f2) obj8;
                r rVar1116 = dVar16.q;
                deviceIdFactory$get$1.f26337a = dVar16;
                dVar17 = dVar16;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var11;
                deviceIdFactory$get$1.f26345j = p0Var10;
                deviceIdFactory$get$1.f26346k = y0Var11;
                deviceIdFactory$get$1.f26347l = e1Var8;
                deviceIdFactory$get$1.f26348m = k1Var7;
                deviceIdFactory$get$1.n = n1Var7;
                deviceIdFactory$get$1.o = q1Var7;
                deviceIdFactory$get$1.p = t1Var5;
                w1Var6 = w1Var5;
                deviceIdFactory$get$1.q = w1Var6;
                e1Var9 = e1Var8;
                deviceIdFactory$get$1.r = z1Var3;
                deviceIdFactory$get$1.s = f2Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 17;
                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1116.f26568a.getF87262a();
                if (accessibilityEnabledSignal != null) {
                    value32 = accessibilityEnabledSignal.getValue();
                } else {
                    value32 = null;
                }
                adbEnabledSignal = (AdbEnabledSignal) rVar1116.b.getF87262a();
                if (adbEnabledSignal != null) {
                    value33 = adbEnabledSignal.getValue();
                } else {
                    value33 = null;
                }
                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1116.f26569c.getF87262a();
                if (alarmAlertPathSignal != null) {
                    value34 = alarmAlertPathSignal.getValue();
                } else {
                    value34 = null;
                }
                dateFormatSignal = (DateFormatSignal) rVar1116.f26570d.getF87262a();
                if (dateFormatSignal != null) {
                    value35 = dateFormatSignal.getValue();
                } else {
                    value35 = null;
                }
                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1116.f26571e.getF87262a();
                if (defaultInputMethodSignal != null) {
                    value36 = defaultInputMethodSignal.getValue();
                } else {
                    value36 = null;
                }
                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1116.f26572f.getF87262a();
                if (developmentSettingsEnabledSignal != null) {
                    value37 = developmentSettingsEnabledSignal.getValue();
                } else {
                    value37 = null;
                }
                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1116.f26573g.getF87262a();
                if (endButtonBehaviourSignal != null) {
                    value38 = endButtonBehaviourSignal.getValue();
                } else {
                    value38 = null;
                }
                fontScaleSignal = (FontScaleSignal) rVar1116.f26574h.getF87262a();
                if (fontScaleSignal != null) {
                    fG = null;
                } else {
                    fG = null;
                }
                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1116.f26575i.getF87262a();
                if (screenOffTimeoutSignal != null) {
                    lS0 = null;
                } else {
                    lS0 = null;
                }
                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1116.f26576j.getF87262a();
                if (touchExplorationEnabledSignal != null) {
                    value39 = touchExplorationEnabledSignal.getValue();
                } else {
                    value39 = null;
                }
                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1116.f26577k.getF87262a();
                if (transitionAnimationScaleSignal != null) {
                    fG2 = null;
                } else {
                    fG2 = null;
                }
                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1116.f26578l.getF87262a();
                if (windowAnimationScaleSignal != null) {
                    fG3 = null;
                } else {
                    fG3 = null;
                }
                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                coroutineSingletons10 = coroutineSingletons9;
                if (i2Var == coroutineSingletons10) {
                    return coroutineSingletons10;
                }
                j8 = j7;
                z1Var4 = z1Var3;
                f2Var3 = f2Var2;
                coroutineSingletons11 = coroutineSingletons10;
                obj9 = i2Var;
                k1Var8 = k1Var7;
                m0Var12 = m0Var11;
                p0Var11 = p0Var10;
                dVar18 = dVar17;
                n1Var8 = n1Var7;
                y0Var12 = y0Var11;
                e1Var10 = e1Var9;
                w1Var7 = w1Var6;
                q1Var8 = q1Var7;
                t1Var6 = t1Var5;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar12 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var112 = w1Var7;
                deviceIdFactory$get$1.q = w1Var112;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var112;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar12.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar12.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar12.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar12.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar12.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar12.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar12 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar12.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 12:
                long j22 = deviceIdFactory$get$1.v;
                n1 n1Var11 = deviceIdFactory$get$1.n;
                k1 k1Var13 = deviceIdFactory$get$1.f26348m;
                e1 e1Var22 = deviceIdFactory$get$1.f26347l;
                y0 y0Var16 = deviceIdFactory$get$1.f26346k;
                p0 p0Var23 = deviceIdFactory$get$1.f26345j;
                m0 m0Var17 = deviceIdFactory$get$1.f26344i;
                j0 j0Var17 = deviceIdFactory$get$1.f26343h;
                g0 g0Var15 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar25 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar24 = deviceIdFactory$get$1.f26340e;
                a0Var8 = deviceIdFactory$get$1.f26339d;
                Map map37 = deviceIdFactory$get$1.f26338c;
                Map map38 = deviceIdFactory$get$1.b;
                d dVar33 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                map21 = map37;
                map19 = map38;
                obj4 = rVar12;
                coroutineSingletons = coroutineSingletons15;
                g0Var7 = g0Var15;
                dVar9 = dVar33;
                p0Var6 = p0Var23;
                k1Var3 = k1Var13;
                n1Var3 = n1Var11;
                e1Var4 = e1Var22;
                y0Var7 = y0Var16;
                j6 = j22;
                rVar7 = rVar25;
                lVar9 = lVar24;
                m0Var6 = m0Var17;
                j0Var6 = j0Var17;
                q1Var2 = (q1) obj4;
                j7 = j6;
                n nVar13 = dVar9.f26378m;
                deviceIdFactory$get$1.f26337a = dVar9;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar9;
                deviceIdFactory$get$1.f26341f = rVar7;
                deviceIdFactory$get$1.f26342g = g0Var7;
                deviceIdFactory$get$1.f26343h = j0Var6;
                deviceIdFactory$get$1.f26344i = m0Var6;
                deviceIdFactory$get$1.f26345j = p0Var6;
                deviceIdFactory$get$1.f26346k = y0Var7;
                deviceIdFactory$get$1.f26347l = e1Var4;
                deviceIdFactory$get$1.f26348m = k1Var3;
                deviceIdFactory$get$1.n = n1Var3;
                deviceIdFactory$get$1.o = q1Var2;
                dVar10 = dVar9;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 13;
                manufacturerNameSignal = (ManufacturerNameSignal) nVar13.f26552c.getF87262a();
                if (manufacturerNameSignal != null) {
                    value25 = manufacturerNameSignal.getValue();
                } else {
                    value25 = null;
                }
                modelNameSignal = (ModelNameSignal) nVar13.b.getF87262a();
                if (modelNameSignal != null) {
                    value26 = modelNameSignal.getValue();
                } else {
                    value26 = null;
                }
                String str1111111111114 = Build.PRODUCT;
                String str1111111111115 = Build.BRAND;
                androidVersionSignal = (AndroidVersionSignal) nVar13.f26551a.getF87262a();
                if (androidVersionSignal != null) {
                    value27 = androidVersionSignal.getValue();
                } else {
                    value27 = null;
                }
                sdkVersionSignal = (SdkVersionSignal) nVar13.f26554e.getF87262a();
                if (sdkVersionSignal != null) {
                    value28 = sdkVersionSignal.getValue();
                } else {
                    value28 = null;
                }
                String str1111111111116 = Build.BOARD;
                String str1111111111117 = Build.DEVICE;
                String str1111111111118 = Build.FINGERPRINT;
                kernelVersionSignal = (KernelVersionSignal) nVar13.f26553d.getF87262a();
                if (kernelVersionSignal != null) {
                    value29 = kernelVersionSignal.getValue();
                } else {
                    value29 = null;
                }
                String str1111111111119 = Build.ID;
                t1Var = new t1(value25, value26, value27, value28, value29);
                coroutineSingletons2 = coroutineSingletons;
                if (t1Var == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
                coroutineSingletons3 = coroutineSingletons2;
                lVar10 = lVar9;
                rVar8 = rVar7;
                q1Var3 = q1Var2;
                obj5 = t1Var;
                j0Var7 = j0Var6;
                m0Var7 = m0Var6;
                p0Var7 = p0Var6;
                y0Var8 = y0Var7;
                e1Var5 = e1Var4;
                n1Var4 = n1Var3;
                k1Var4 = k1Var3;
                t1Var2 = (t1) obj5;
                o oVar14 = dVar10.n;
                deviceIdFactory$get$1.f26337a = dVar10;
                dVar11 = dVar10;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar10;
                deviceIdFactory$get$1.f26341f = rVar8;
                deviceIdFactory$get$1.f26342g = g0Var7;
                deviceIdFactory$get$1.f26343h = j0Var7;
                deviceIdFactory$get$1.f26344i = m0Var7;
                deviceIdFactory$get$1.f26345j = p0Var7;
                deviceIdFactory$get$1.f26346k = y0Var8;
                deviceIdFactory$get$1.f26347l = e1Var5;
                deviceIdFactory$get$1.f26348m = k1Var4;
                deviceIdFactory$get$1.n = n1Var4;
                deviceIdFactory$get$1.o = q1Var3;
                deviceIdFactory$get$1.p = t1Var2;
                lVar11 = lVar10;
                j0Var8 = j0Var7;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 14;
                String str2112 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar14.f26555a.getF87262a()).f26612a;
                String str2113 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar14.f26557d.getF87262a()).f26617a;
                int i15 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar14.b.getF87262a()).f26613a;
                String str11111111111110 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar14.f26556c.getF87262a()).f26614a;
                boolean z13 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar14.f26558e.getF87262a()).f26610a;
                long j1114 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar14.f26559f.getF87262a()).f26611a;
                String str11111111111111 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar14.f26560g.getF87262a()).f26615a;
                String str11111111111112 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar14.f26562i.getF87262a()).f26616a;
                String str11111111111113 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar14.f26561h.getF87262a()).f26618a;
                applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar14.f26563j.getF87262a();
                if (applicationsDetailedListSignal != null) {
                    q1Var4 = q1Var3;
                    rVar9 = rVar8;
                    list6 = EmptyList.f87280a;
                } else {
                    q1Var4 = q1Var3;
                    rVar9 = rVar8;
                    list6 = EmptyList.f87280a;
                }
                w1Var = new w1(str2112, str2113, str11111111111110, i15, z13, j1114, str11111111111111, str11111111111112, str11111111111113, list6);
                coroutineSingletons4 = coroutineSingletons3;
                if (w1Var == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                coroutineSingletons5 = coroutineSingletons4;
                j0Var9 = j0Var8;
                y0Var9 = y0Var8;
                p0Var8 = p0Var7;
                m0Var8 = m0Var7;
                lVar12 = lVar11;
                n1Var5 = n1Var4;
                k1Var5 = k1Var4;
                e1Var6 = e1Var5;
                g0Var8 = g0Var7;
                q1Var5 = q1Var4;
                obj6 = w1Var;
                t1Var3 = t1Var2;
                dVar12 = dVar11;
                rVar10 = rVar9;
                w1Var2 = (w1) obj6;
                p pVar13 = dVar12.o;
                deviceIdFactory$get$1.f26337a = dVar12;
                dVar13 = dVar12;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var8;
                deviceIdFactory$get$1.f26343h = j0Var9;
                deviceIdFactory$get$1.f26344i = m0Var8;
                deviceIdFactory$get$1.f26345j = p0Var8;
                deviceIdFactory$get$1.f26346k = y0Var9;
                deviceIdFactory$get$1.f26347l = e1Var6;
                deviceIdFactory$get$1.f26348m = k1Var5;
                deviceIdFactory$get$1.n = n1Var5;
                deviceIdFactory$get$1.o = q1Var5;
                deviceIdFactory$get$1.p = t1Var3;
                deviceIdFactory$get$1.q = w1Var2;
                j0Var10 = j0Var9;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 15;
                Float fValueOf13 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar13.b.getF87262a()).f26632a);
                Integer numValueOf14 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar13.f26566d.getF87262a()).f26631a);
                Lazy lazy17 = pVar13.f26565c;
                z1Var = new z1(fValueOf13, numValueOf14, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy17.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy17.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar13.f26564a.getF87262a()).f26630a));
                coroutineSingletons6 = coroutineSingletons5;
                if (z1Var == coroutineSingletons6) {
                    return coroutineSingletons6;
                }
                w1Var3 = w1Var2;
                obj7 = z1Var;
                dVar14 = dVar13;
                p0 p0Var116 = p0Var8;
                y0Var10 = y0Var9;
                e1Var7 = e1Var6;
                k1Var6 = k1Var5;
                n1Var6 = n1Var5;
                q1Var6 = q1Var5;
                t1Var4 = t1Var3;
                g0Var9 = g0Var8;
                p0Var9 = p0Var116;
                coroutineSingletons7 = coroutineSingletons6;
                m0Var9 = m0Var8;
                j0Var11 = j0Var10;
                z1Var2 = (z1) obj7;
                q qVar14 = dVar14.p;
                deviceIdFactory$get$1.f26337a = dVar14;
                dVar15 = dVar14;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var9;
                deviceIdFactory$get$1.f26345j = p0Var9;
                deviceIdFactory$get$1.f26346k = y0Var10;
                deviceIdFactory$get$1.f26347l = e1Var7;
                deviceIdFactory$get$1.f26348m = k1Var6;
                deviceIdFactory$get$1.n = n1Var6;
                deviceIdFactory$get$1.o = q1Var6;
                deviceIdFactory$get$1.p = t1Var4;
                w1Var4 = w1Var3;
                deviceIdFactory$get$1.q = w1Var4;
                m0Var10 = m0Var9;
                deviceIdFactory$get$1.r = z1Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 16;
                Boolean boolValueOf14 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar14.f26567a.getF87262a()).f26634a);
                sensorsSignal = (SensorsSignal) qVar14.b.getF87262a();
                if (sensorsSignal != null) {
                    arrayList5 = EmptyList.f87280a;
                } else {
                    arrayList5 = EmptyList.f87280a;
                }
                f2Var = new f2(boolValueOf14, arrayList5);
                coroutineSingletons8 = coroutineSingletons7;
                if (f2Var == coroutineSingletons8) {
                    return coroutineSingletons8;
                }
                coroutineSingletons9 = coroutineSingletons8;
                q1Var7 = q1Var6;
                n1Var7 = n1Var6;
                k1Var7 = k1Var6;
                e1Var8 = e1Var7;
                p0Var10 = p0Var9;
                t1Var5 = t1Var4;
                m0Var11 = m0Var10;
                y0Var11 = y0Var10;
                z1Var3 = z1Var2;
                obj8 = f2Var;
                dVar16 = dVar15;
                w1Var5 = w1Var4;
                f2Var2 = (f2) obj8;
                r rVar1117 = dVar16.q;
                deviceIdFactory$get$1.f26337a = dVar16;
                dVar17 = dVar16;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var11;
                deviceIdFactory$get$1.f26345j = p0Var10;
                deviceIdFactory$get$1.f26346k = y0Var11;
                deviceIdFactory$get$1.f26347l = e1Var8;
                deviceIdFactory$get$1.f26348m = k1Var7;
                deviceIdFactory$get$1.n = n1Var7;
                deviceIdFactory$get$1.o = q1Var7;
                deviceIdFactory$get$1.p = t1Var5;
                w1Var6 = w1Var5;
                deviceIdFactory$get$1.q = w1Var6;
                e1Var9 = e1Var8;
                deviceIdFactory$get$1.r = z1Var3;
                deviceIdFactory$get$1.s = f2Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 17;
                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1117.f26568a.getF87262a();
                if (accessibilityEnabledSignal != null) {
                    value32 = accessibilityEnabledSignal.getValue();
                } else {
                    value32 = null;
                }
                adbEnabledSignal = (AdbEnabledSignal) rVar1117.b.getF87262a();
                if (adbEnabledSignal != null) {
                    value33 = adbEnabledSignal.getValue();
                } else {
                    value33 = null;
                }
                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1117.f26569c.getF87262a();
                if (alarmAlertPathSignal != null) {
                    value34 = alarmAlertPathSignal.getValue();
                } else {
                    value34 = null;
                }
                dateFormatSignal = (DateFormatSignal) rVar1117.f26570d.getF87262a();
                if (dateFormatSignal != null) {
                    value35 = dateFormatSignal.getValue();
                } else {
                    value35 = null;
                }
                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1117.f26571e.getF87262a();
                if (defaultInputMethodSignal != null) {
                    value36 = defaultInputMethodSignal.getValue();
                } else {
                    value36 = null;
                }
                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1117.f26572f.getF87262a();
                if (developmentSettingsEnabledSignal != null) {
                    value37 = developmentSettingsEnabledSignal.getValue();
                } else {
                    value37 = null;
                }
                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1117.f26573g.getF87262a();
                if (endButtonBehaviourSignal != null) {
                    value38 = endButtonBehaviourSignal.getValue();
                } else {
                    value38 = null;
                }
                fontScaleSignal = (FontScaleSignal) rVar1117.f26574h.getF87262a();
                if (fontScaleSignal != null) {
                    fG = null;
                } else {
                    fG = null;
                }
                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1117.f26575i.getF87262a();
                if (screenOffTimeoutSignal != null) {
                    lS0 = null;
                } else {
                    lS0 = null;
                }
                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1117.f26576j.getF87262a();
                if (touchExplorationEnabledSignal != null) {
                    value39 = touchExplorationEnabledSignal.getValue();
                } else {
                    value39 = null;
                }
                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1117.f26577k.getF87262a();
                if (transitionAnimationScaleSignal != null) {
                    fG2 = null;
                } else {
                    fG2 = null;
                }
                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1117.f26578l.getF87262a();
                if (windowAnimationScaleSignal != null) {
                    fG3 = null;
                } else {
                    fG3 = null;
                }
                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                coroutineSingletons10 = coroutineSingletons9;
                if (i2Var == coroutineSingletons10) {
                    return coroutineSingletons10;
                }
                j8 = j7;
                z1Var4 = z1Var3;
                f2Var3 = f2Var2;
                coroutineSingletons11 = coroutineSingletons10;
                obj9 = i2Var;
                k1Var8 = k1Var7;
                m0Var12 = m0Var11;
                p0Var11 = p0Var10;
                dVar18 = dVar17;
                n1Var8 = n1Var7;
                y0Var12 = y0Var11;
                e1Var10 = e1Var9;
                w1Var7 = w1Var6;
                q1Var8 = q1Var7;
                t1Var6 = t1Var5;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar13 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var113 = w1Var7;
                deviceIdFactory$get$1.q = w1Var113;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var113;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar13.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar13.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar13.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar13.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar13.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar13.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar13 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar13.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 13:
                long j23 = deviceIdFactory$get$1.v;
                q1 q1Var12 = deviceIdFactory$get$1.o;
                n1Var3 = deviceIdFactory$get$1.n;
                k1Var3 = deviceIdFactory$get$1.f26348m;
                e1 e1Var23 = deviceIdFactory$get$1.f26347l;
                y0 y0Var17 = deviceIdFactory$get$1.f26346k;
                p0 p0Var24 = deviceIdFactory$get$1.f26345j;
                m0 m0Var18 = deviceIdFactory$get$1.f26344i;
                j0 j0Var18 = deviceIdFactory$get$1.f26343h;
                g0 g0Var16 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar26 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar25 = deviceIdFactory$get$1.f26340e;
                a0 a0Var17 = deviceIdFactory$get$1.f26339d;
                Map map39 = deviceIdFactory$get$1.f26338c;
                Map map40 = deviceIdFactory$get$1.b;
                d dVar34 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                map21 = map39;
                map19 = map40;
                obj5 = rVar12;
                j7 = j23;
                j0Var7 = j0Var18;
                rVar8 = rVar26;
                q1Var3 = q1Var12;
                y0Var8 = y0Var17;
                m0Var7 = m0Var18;
                dVar10 = dVar34;
                e1Var5 = e1Var23;
                lVar10 = lVar25;
                a0Var8 = a0Var17;
                coroutineSingletons3 = coroutineSingletons15;
                g0Var7 = g0Var16;
                p0Var7 = p0Var24;
                n1Var4 = n1Var3;
                k1Var4 = k1Var3;
                t1Var2 = (t1) obj5;
                o oVar15 = dVar10.n;
                deviceIdFactory$get$1.f26337a = dVar10;
                dVar11 = dVar10;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar10;
                deviceIdFactory$get$1.f26341f = rVar8;
                deviceIdFactory$get$1.f26342g = g0Var7;
                deviceIdFactory$get$1.f26343h = j0Var7;
                deviceIdFactory$get$1.f26344i = m0Var7;
                deviceIdFactory$get$1.f26345j = p0Var7;
                deviceIdFactory$get$1.f26346k = y0Var8;
                deviceIdFactory$get$1.f26347l = e1Var5;
                deviceIdFactory$get$1.f26348m = k1Var4;
                deviceIdFactory$get$1.n = n1Var4;
                deviceIdFactory$get$1.o = q1Var3;
                deviceIdFactory$get$1.p = t1Var2;
                lVar11 = lVar10;
                j0Var8 = j0Var7;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 14;
                String str2114 = ((com.swiggy.app.core.deviceid.lib.signals.app.c) oVar15.f26555a.getF87262a()).f26612a;
                String str2115 = ((com.swiggy.app.core.deviceid.lib.signals.app.h) oVar15.f26557d.getF87262a()).f26617a;
                int i16 = ((com.swiggy.app.core.deviceid.lib.signals.app.d) oVar15.b.getF87262a()).f26613a;
                String str11111111111114 = ((com.swiggy.app.core.deviceid.lib.signals.app.e) oVar15.f26556c.getF87262a()).f26614a;
                boolean z14 = ((com.swiggy.app.core.deviceid.lib.signals.app.a) oVar15.f26558e.getF87262a()).f26610a;
                long j1115 = ((com.swiggy.app.core.deviceid.lib.signals.app.b) oVar15.f26559f.getF87262a()).f26611a;
                String str11111111111115 = ((com.swiggy.app.core.deviceid.lib.signals.app.f) oVar15.f26560g.getF87262a()).f26615a;
                String str11111111111116 = ((com.swiggy.app.core.deviceid.lib.signals.app.g) oVar15.f26562i.getF87262a()).f26616a;
                String str11111111111117 = ((com.swiggy.app.core.deviceid.lib.signals.app.i) oVar15.f26561h.getF87262a()).f26618a;
                applicationsDetailedListSignal = (ApplicationsDetailedListSignal) oVar15.f26563j.getF87262a();
                if (applicationsDetailedListSignal != null) {
                    q1Var4 = q1Var3;
                    rVar9 = rVar8;
                    list6 = EmptyList.f87280a;
                } else {
                    q1Var4 = q1Var3;
                    rVar9 = rVar8;
                    list6 = EmptyList.f87280a;
                }
                w1Var = new w1(str2114, str2115, str11111111111114, i16, z14, j1115, str11111111111115, str11111111111116, str11111111111117, list6);
                coroutineSingletons4 = coroutineSingletons3;
                if (w1Var == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                coroutineSingletons5 = coroutineSingletons4;
                j0Var9 = j0Var8;
                y0Var9 = y0Var8;
                p0Var8 = p0Var7;
                m0Var8 = m0Var7;
                lVar12 = lVar11;
                n1Var5 = n1Var4;
                k1Var5 = k1Var4;
                e1Var6 = e1Var5;
                g0Var8 = g0Var7;
                q1Var5 = q1Var4;
                obj6 = w1Var;
                t1Var3 = t1Var2;
                dVar12 = dVar11;
                rVar10 = rVar9;
                w1Var2 = (w1) obj6;
                p pVar14 = dVar12.o;
                deviceIdFactory$get$1.f26337a = dVar12;
                dVar13 = dVar12;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var8;
                deviceIdFactory$get$1.f26343h = j0Var9;
                deviceIdFactory$get$1.f26344i = m0Var8;
                deviceIdFactory$get$1.f26345j = p0Var8;
                deviceIdFactory$get$1.f26346k = y0Var9;
                deviceIdFactory$get$1.f26347l = e1Var6;
                deviceIdFactory$get$1.f26348m = k1Var5;
                deviceIdFactory$get$1.n = n1Var5;
                deviceIdFactory$get$1.o = q1Var5;
                deviceIdFactory$get$1.p = t1Var3;
                deviceIdFactory$get$1.q = w1Var2;
                j0Var10 = j0Var9;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 15;
                Float fValueOf14 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar14.b.getF87262a()).f26632a);
                Integer numValueOf15 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar14.f26566d.getF87262a()).f26631a);
                Lazy lazy18 = pVar14.f26565c;
                z1Var = new z1(fValueOf14, numValueOf15, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy18.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy18.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar14.f26564a.getF87262a()).f26630a));
                coroutineSingletons6 = coroutineSingletons5;
                if (z1Var == coroutineSingletons6) {
                    return coroutineSingletons6;
                }
                w1Var3 = w1Var2;
                obj7 = z1Var;
                dVar14 = dVar13;
                p0 p0Var117 = p0Var8;
                y0Var10 = y0Var9;
                e1Var7 = e1Var6;
                k1Var6 = k1Var5;
                n1Var6 = n1Var5;
                q1Var6 = q1Var5;
                t1Var4 = t1Var3;
                g0Var9 = g0Var8;
                p0Var9 = p0Var117;
                coroutineSingletons7 = coroutineSingletons6;
                m0Var9 = m0Var8;
                j0Var11 = j0Var10;
                z1Var2 = (z1) obj7;
                q qVar15 = dVar14.p;
                deviceIdFactory$get$1.f26337a = dVar14;
                dVar15 = dVar14;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var9;
                deviceIdFactory$get$1.f26345j = p0Var9;
                deviceIdFactory$get$1.f26346k = y0Var10;
                deviceIdFactory$get$1.f26347l = e1Var7;
                deviceIdFactory$get$1.f26348m = k1Var6;
                deviceIdFactory$get$1.n = n1Var6;
                deviceIdFactory$get$1.o = q1Var6;
                deviceIdFactory$get$1.p = t1Var4;
                w1Var4 = w1Var3;
                deviceIdFactory$get$1.q = w1Var4;
                m0Var10 = m0Var9;
                deviceIdFactory$get$1.r = z1Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 16;
                Boolean boolValueOf15 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar15.f26567a.getF87262a()).f26634a);
                sensorsSignal = (SensorsSignal) qVar15.b.getF87262a();
                if (sensorsSignal != null) {
                    arrayList5 = EmptyList.f87280a;
                } else {
                    arrayList5 = EmptyList.f87280a;
                }
                f2Var = new f2(boolValueOf15, arrayList5);
                coroutineSingletons8 = coroutineSingletons7;
                if (f2Var == coroutineSingletons8) {
                    return coroutineSingletons8;
                }
                coroutineSingletons9 = coroutineSingletons8;
                q1Var7 = q1Var6;
                n1Var7 = n1Var6;
                k1Var7 = k1Var6;
                e1Var8 = e1Var7;
                p0Var10 = p0Var9;
                t1Var5 = t1Var4;
                m0Var11 = m0Var10;
                y0Var11 = y0Var10;
                z1Var3 = z1Var2;
                obj8 = f2Var;
                dVar16 = dVar15;
                w1Var5 = w1Var4;
                f2Var2 = (f2) obj8;
                r rVar1118 = dVar16.q;
                deviceIdFactory$get$1.f26337a = dVar16;
                dVar17 = dVar16;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var11;
                deviceIdFactory$get$1.f26345j = p0Var10;
                deviceIdFactory$get$1.f26346k = y0Var11;
                deviceIdFactory$get$1.f26347l = e1Var8;
                deviceIdFactory$get$1.f26348m = k1Var7;
                deviceIdFactory$get$1.n = n1Var7;
                deviceIdFactory$get$1.o = q1Var7;
                deviceIdFactory$get$1.p = t1Var5;
                w1Var6 = w1Var5;
                deviceIdFactory$get$1.q = w1Var6;
                e1Var9 = e1Var8;
                deviceIdFactory$get$1.r = z1Var3;
                deviceIdFactory$get$1.s = f2Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 17;
                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1118.f26568a.getF87262a();
                if (accessibilityEnabledSignal != null) {
                    value32 = accessibilityEnabledSignal.getValue();
                } else {
                    value32 = null;
                }
                adbEnabledSignal = (AdbEnabledSignal) rVar1118.b.getF87262a();
                if (adbEnabledSignal != null) {
                    value33 = adbEnabledSignal.getValue();
                } else {
                    value33 = null;
                }
                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1118.f26569c.getF87262a();
                if (alarmAlertPathSignal != null) {
                    value34 = alarmAlertPathSignal.getValue();
                } else {
                    value34 = null;
                }
                dateFormatSignal = (DateFormatSignal) rVar1118.f26570d.getF87262a();
                if (dateFormatSignal != null) {
                    value35 = dateFormatSignal.getValue();
                } else {
                    value35 = null;
                }
                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1118.f26571e.getF87262a();
                if (defaultInputMethodSignal != null) {
                    value36 = defaultInputMethodSignal.getValue();
                } else {
                    value36 = null;
                }
                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1118.f26572f.getF87262a();
                if (developmentSettingsEnabledSignal != null) {
                    value37 = developmentSettingsEnabledSignal.getValue();
                } else {
                    value37 = null;
                }
                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1118.f26573g.getF87262a();
                if (endButtonBehaviourSignal != null) {
                    value38 = endButtonBehaviourSignal.getValue();
                } else {
                    value38 = null;
                }
                fontScaleSignal = (FontScaleSignal) rVar1118.f26574h.getF87262a();
                if (fontScaleSignal != null) {
                    fG = null;
                } else {
                    fG = null;
                }
                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1118.f26575i.getF87262a();
                if (screenOffTimeoutSignal != null) {
                    lS0 = null;
                } else {
                    lS0 = null;
                }
                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1118.f26576j.getF87262a();
                if (touchExplorationEnabledSignal != null) {
                    value39 = touchExplorationEnabledSignal.getValue();
                } else {
                    value39 = null;
                }
                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1118.f26577k.getF87262a();
                if (transitionAnimationScaleSignal != null) {
                    fG2 = null;
                } else {
                    fG2 = null;
                }
                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1118.f26578l.getF87262a();
                if (windowAnimationScaleSignal != null) {
                    fG3 = null;
                } else {
                    fG3 = null;
                }
                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                coroutineSingletons10 = coroutineSingletons9;
                if (i2Var == coroutineSingletons10) {
                    return coroutineSingletons10;
                }
                j8 = j7;
                z1Var4 = z1Var3;
                f2Var3 = f2Var2;
                coroutineSingletons11 = coroutineSingletons10;
                obj9 = i2Var;
                k1Var8 = k1Var7;
                m0Var12 = m0Var11;
                p0Var11 = p0Var10;
                dVar18 = dVar17;
                n1Var8 = n1Var7;
                y0Var12 = y0Var11;
                e1Var10 = e1Var9;
                w1Var7 = w1Var6;
                q1Var8 = q1Var7;
                t1Var6 = t1Var5;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar14 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var114 = w1Var7;
                deviceIdFactory$get$1.q = w1Var114;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var114;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar14.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar14.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar14.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar14.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar14.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar14.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar14 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar14.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 14:
                long j24 = deviceIdFactory$get$1.v;
                t1 t1Var9 = deviceIdFactory$get$1.p;
                q1 q1Var13 = deviceIdFactory$get$1.o;
                n1 n1Var12 = deviceIdFactory$get$1.n;
                k1 k1Var14 = deviceIdFactory$get$1.f26348m;
                e1 e1Var24 = deviceIdFactory$get$1.f26347l;
                y0 y0Var18 = deviceIdFactory$get$1.f26346k;
                p0 p0Var25 = deviceIdFactory$get$1.f26345j;
                m0 m0Var19 = deviceIdFactory$get$1.f26344i;
                j0 j0Var19 = deviceIdFactory$get$1.f26343h;
                g0 g0Var17 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar27 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar26 = deviceIdFactory$get$1.f26340e;
                a0 a0Var18 = deviceIdFactory$get$1.f26339d;
                map21 = deviceIdFactory$get$1.f26338c;
                Map map41 = deviceIdFactory$get$1.b;
                d dVar35 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                n1Var5 = n1Var12;
                m0Var8 = m0Var19;
                j7 = j24;
                p0Var8 = p0Var25;
                lVar12 = lVar26;
                coroutineSingletons5 = coroutineSingletons15;
                q1Var5 = q1Var13;
                y0Var9 = y0Var18;
                rVar10 = rVar27;
                t1Var3 = t1Var9;
                a0Var8 = a0Var18;
                map19 = map41;
                obj6 = rVar12;
                dVar12 = dVar35;
                j0Var9 = j0Var19;
                k1Var5 = k1Var14;
                g0Var8 = g0Var17;
                e1Var6 = e1Var24;
                w1Var2 = (w1) obj6;
                p pVar15 = dVar12.o;
                deviceIdFactory$get$1.f26337a = dVar12;
                dVar13 = dVar12;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var8;
                deviceIdFactory$get$1.f26343h = j0Var9;
                deviceIdFactory$get$1.f26344i = m0Var8;
                deviceIdFactory$get$1.f26345j = p0Var8;
                deviceIdFactory$get$1.f26346k = y0Var9;
                deviceIdFactory$get$1.f26347l = e1Var6;
                deviceIdFactory$get$1.f26348m = k1Var5;
                deviceIdFactory$get$1.n = n1Var5;
                deviceIdFactory$get$1.o = q1Var5;
                deviceIdFactory$get$1.p = t1Var3;
                deviceIdFactory$get$1.q = w1Var2;
                j0Var10 = j0Var9;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 15;
                Float fValueOf15 = Float.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.c) pVar15.b.getF87262a()).f26632a);
                Integer numValueOf16 = Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.b) pVar15.f26566d.getF87262a()).f26631a);
                Lazy lazy19 = pVar15.f26565c;
                z1Var = new z1(fValueOf15, numValueOf16, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy19.getF87262a()).f26633a.f87263a, (Integer) ((com.swiggy.app.core.deviceid.lib.signals.screen.d) lazy19.getF87262a()).f26633a.b, Integer.valueOf(((com.swiggy.app.core.deviceid.lib.signals.screen.a) pVar15.f26564a.getF87262a()).f26630a));
                coroutineSingletons6 = coroutineSingletons5;
                if (z1Var == coroutineSingletons6) {
                    return coroutineSingletons6;
                }
                w1Var3 = w1Var2;
                obj7 = z1Var;
                dVar14 = dVar13;
                p0 p0Var118 = p0Var8;
                y0Var10 = y0Var9;
                e1Var7 = e1Var6;
                k1Var6 = k1Var5;
                n1Var6 = n1Var5;
                q1Var6 = q1Var5;
                t1Var4 = t1Var3;
                g0Var9 = g0Var8;
                p0Var9 = p0Var118;
                coroutineSingletons7 = coroutineSingletons6;
                m0Var9 = m0Var8;
                j0Var11 = j0Var10;
                z1Var2 = (z1) obj7;
                q qVar16 = dVar14.p;
                deviceIdFactory$get$1.f26337a = dVar14;
                dVar15 = dVar14;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var9;
                deviceIdFactory$get$1.f26345j = p0Var9;
                deviceIdFactory$get$1.f26346k = y0Var10;
                deviceIdFactory$get$1.f26347l = e1Var7;
                deviceIdFactory$get$1.f26348m = k1Var6;
                deviceIdFactory$get$1.n = n1Var6;
                deviceIdFactory$get$1.o = q1Var6;
                deviceIdFactory$get$1.p = t1Var4;
                w1Var4 = w1Var3;
                deviceIdFactory$get$1.q = w1Var4;
                m0Var10 = m0Var9;
                deviceIdFactory$get$1.r = z1Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 16;
                Boolean boolValueOf16 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar16.f26567a.getF87262a()).f26634a);
                sensorsSignal = (SensorsSignal) qVar16.b.getF87262a();
                if (sensorsSignal != null) {
                    arrayList5 = EmptyList.f87280a;
                } else {
                    arrayList5 = EmptyList.f87280a;
                }
                f2Var = new f2(boolValueOf16, arrayList5);
                coroutineSingletons8 = coroutineSingletons7;
                if (f2Var == coroutineSingletons8) {
                    return coroutineSingletons8;
                }
                coroutineSingletons9 = coroutineSingletons8;
                q1Var7 = q1Var6;
                n1Var7 = n1Var6;
                k1Var7 = k1Var6;
                e1Var8 = e1Var7;
                p0Var10 = p0Var9;
                t1Var5 = t1Var4;
                m0Var11 = m0Var10;
                y0Var11 = y0Var10;
                z1Var3 = z1Var2;
                obj8 = f2Var;
                dVar16 = dVar15;
                w1Var5 = w1Var4;
                f2Var2 = (f2) obj8;
                r rVar1119 = dVar16.q;
                deviceIdFactory$get$1.f26337a = dVar16;
                dVar17 = dVar16;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var11;
                deviceIdFactory$get$1.f26345j = p0Var10;
                deviceIdFactory$get$1.f26346k = y0Var11;
                deviceIdFactory$get$1.f26347l = e1Var8;
                deviceIdFactory$get$1.f26348m = k1Var7;
                deviceIdFactory$get$1.n = n1Var7;
                deviceIdFactory$get$1.o = q1Var7;
                deviceIdFactory$get$1.p = t1Var5;
                w1Var6 = w1Var5;
                deviceIdFactory$get$1.q = w1Var6;
                e1Var9 = e1Var8;
                deviceIdFactory$get$1.r = z1Var3;
                deviceIdFactory$get$1.s = f2Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 17;
                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar1119.f26568a.getF87262a();
                if (accessibilityEnabledSignal != null) {
                    value32 = accessibilityEnabledSignal.getValue();
                } else {
                    value32 = null;
                }
                adbEnabledSignal = (AdbEnabledSignal) rVar1119.b.getF87262a();
                if (adbEnabledSignal != null) {
                    value33 = adbEnabledSignal.getValue();
                } else {
                    value33 = null;
                }
                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar1119.f26569c.getF87262a();
                if (alarmAlertPathSignal != null) {
                    value34 = alarmAlertPathSignal.getValue();
                } else {
                    value34 = null;
                }
                dateFormatSignal = (DateFormatSignal) rVar1119.f26570d.getF87262a();
                if (dateFormatSignal != null) {
                    value35 = dateFormatSignal.getValue();
                } else {
                    value35 = null;
                }
                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar1119.f26571e.getF87262a();
                if (defaultInputMethodSignal != null) {
                    value36 = defaultInputMethodSignal.getValue();
                } else {
                    value36 = null;
                }
                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar1119.f26572f.getF87262a();
                if (developmentSettingsEnabledSignal != null) {
                    value37 = developmentSettingsEnabledSignal.getValue();
                } else {
                    value37 = null;
                }
                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar1119.f26573g.getF87262a();
                if (endButtonBehaviourSignal != null) {
                    value38 = endButtonBehaviourSignal.getValue();
                } else {
                    value38 = null;
                }
                fontScaleSignal = (FontScaleSignal) rVar1119.f26574h.getF87262a();
                if (fontScaleSignal != null) {
                    fG = null;
                } else {
                    fG = null;
                }
                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar1119.f26575i.getF87262a();
                if (screenOffTimeoutSignal != null) {
                    lS0 = null;
                } else {
                    lS0 = null;
                }
                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar1119.f26576j.getF87262a();
                if (touchExplorationEnabledSignal != null) {
                    value39 = touchExplorationEnabledSignal.getValue();
                } else {
                    value39 = null;
                }
                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar1119.f26577k.getF87262a();
                if (transitionAnimationScaleSignal != null) {
                    fG2 = null;
                } else {
                    fG2 = null;
                }
                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar1119.f26578l.getF87262a();
                if (windowAnimationScaleSignal != null) {
                    fG3 = null;
                } else {
                    fG3 = null;
                }
                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                coroutineSingletons10 = coroutineSingletons9;
                if (i2Var == coroutineSingletons10) {
                    return coroutineSingletons10;
                }
                j8 = j7;
                z1Var4 = z1Var3;
                f2Var3 = f2Var2;
                coroutineSingletons11 = coroutineSingletons10;
                obj9 = i2Var;
                k1Var8 = k1Var7;
                m0Var12 = m0Var11;
                p0Var11 = p0Var10;
                dVar18 = dVar17;
                n1Var8 = n1Var7;
                y0Var12 = y0Var11;
                e1Var10 = e1Var9;
                w1Var7 = w1Var6;
                q1Var8 = q1Var7;
                t1Var6 = t1Var5;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar15 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var115 = w1Var7;
                deviceIdFactory$get$1.q = w1Var115;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var115;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar15.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar15.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar15.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar15.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar15.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar15.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar15 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar15.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 15:
                long j25 = deviceIdFactory$get$1.v;
                w1 w1Var20 = deviceIdFactory$get$1.q;
                t1 t1Var10 = deviceIdFactory$get$1.p;
                q1 q1Var14 = deviceIdFactory$get$1.o;
                n1 n1Var13 = deviceIdFactory$get$1.n;
                k1 k1Var15 = deviceIdFactory$get$1.f26348m;
                e1 e1Var25 = deviceIdFactory$get$1.f26347l;
                y0 y0Var19 = deviceIdFactory$get$1.f26346k;
                p0 p0Var26 = deviceIdFactory$get$1.f26345j;
                m0 m0Var20 = deviceIdFactory$get$1.f26344i;
                j0 j0Var20 = deviceIdFactory$get$1.f26343h;
                g0 g0Var18 = deviceIdFactory$get$1.f26342g;
                w1Var3 = w1Var20;
                com.swiggy.app.core.deviceid.lib.info.r rVar28 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar27 = deviceIdFactory$get$1.f26340e;
                a0 a0Var19 = deviceIdFactory$get$1.f26339d;
                Map map42 = deviceIdFactory$get$1.f26338c;
                Map map43 = deviceIdFactory$get$1.b;
                d dVar36 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                k1Var6 = k1Var15;
                j0Var11 = j0Var20;
                j7 = j25;
                y0Var10 = y0Var19;
                lVar12 = lVar27;
                map19 = map43;
                t1Var4 = t1Var10;
                rVar10 = rVar28;
                coroutineSingletons7 = coroutineSingletons15;
                e1Var7 = e1Var25;
                g0Var9 = g0Var18;
                a0Var8 = a0Var19;
                map21 = map42;
                obj7 = rVar12;
                dVar14 = dVar36;
                m0Var9 = m0Var20;
                n1Var6 = n1Var13;
                p0Var9 = p0Var26;
                q1Var6 = q1Var14;
                z1Var2 = (z1) obj7;
                q qVar17 = dVar14.p;
                deviceIdFactory$get$1.f26337a = dVar14;
                dVar15 = dVar14;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var9;
                deviceIdFactory$get$1.f26345j = p0Var9;
                deviceIdFactory$get$1.f26346k = y0Var10;
                deviceIdFactory$get$1.f26347l = e1Var7;
                deviceIdFactory$get$1.f26348m = k1Var6;
                deviceIdFactory$get$1.n = n1Var6;
                deviceIdFactory$get$1.o = q1Var6;
                deviceIdFactory$get$1.p = t1Var4;
                w1Var4 = w1Var3;
                deviceIdFactory$get$1.q = w1Var4;
                m0Var10 = m0Var9;
                deviceIdFactory$get$1.r = z1Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 16;
                Boolean boolValueOf17 = Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.sensor.a) qVar17.f26567a.getF87262a()).f26634a);
                sensorsSignal = (SensorsSignal) qVar17.b.getF87262a();
                if (sensorsSignal != null) {
                    arrayList5 = EmptyList.f87280a;
                } else {
                    arrayList5 = EmptyList.f87280a;
                }
                f2Var = new f2(boolValueOf17, arrayList5);
                coroutineSingletons8 = coroutineSingletons7;
                if (f2Var == coroutineSingletons8) {
                    return coroutineSingletons8;
                }
                coroutineSingletons9 = coroutineSingletons8;
                q1Var7 = q1Var6;
                n1Var7 = n1Var6;
                k1Var7 = k1Var6;
                e1Var8 = e1Var7;
                p0Var10 = p0Var9;
                t1Var5 = t1Var4;
                m0Var11 = m0Var10;
                y0Var11 = y0Var10;
                z1Var3 = z1Var2;
                obj8 = f2Var;
                dVar16 = dVar15;
                w1Var5 = w1Var4;
                f2Var2 = (f2) obj8;
                r rVar11110 = dVar16.q;
                deviceIdFactory$get$1.f26337a = dVar16;
                dVar17 = dVar16;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var11;
                deviceIdFactory$get$1.f26345j = p0Var10;
                deviceIdFactory$get$1.f26346k = y0Var11;
                deviceIdFactory$get$1.f26347l = e1Var8;
                deviceIdFactory$get$1.f26348m = k1Var7;
                deviceIdFactory$get$1.n = n1Var7;
                deviceIdFactory$get$1.o = q1Var7;
                deviceIdFactory$get$1.p = t1Var5;
                w1Var6 = w1Var5;
                deviceIdFactory$get$1.q = w1Var6;
                e1Var9 = e1Var8;
                deviceIdFactory$get$1.r = z1Var3;
                deviceIdFactory$get$1.s = f2Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 17;
                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar11110.f26568a.getF87262a();
                if (accessibilityEnabledSignal != null) {
                    value32 = accessibilityEnabledSignal.getValue();
                } else {
                    value32 = null;
                }
                adbEnabledSignal = (AdbEnabledSignal) rVar11110.b.getF87262a();
                if (adbEnabledSignal != null) {
                    value33 = adbEnabledSignal.getValue();
                } else {
                    value33 = null;
                }
                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar11110.f26569c.getF87262a();
                if (alarmAlertPathSignal != null) {
                    value34 = alarmAlertPathSignal.getValue();
                } else {
                    value34 = null;
                }
                dateFormatSignal = (DateFormatSignal) rVar11110.f26570d.getF87262a();
                if (dateFormatSignal != null) {
                    value35 = dateFormatSignal.getValue();
                } else {
                    value35 = null;
                }
                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar11110.f26571e.getF87262a();
                if (defaultInputMethodSignal != null) {
                    value36 = defaultInputMethodSignal.getValue();
                } else {
                    value36 = null;
                }
                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar11110.f26572f.getF87262a();
                if (developmentSettingsEnabledSignal != null) {
                    value37 = developmentSettingsEnabledSignal.getValue();
                } else {
                    value37 = null;
                }
                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar11110.f26573g.getF87262a();
                if (endButtonBehaviourSignal != null) {
                    value38 = endButtonBehaviourSignal.getValue();
                } else {
                    value38 = null;
                }
                fontScaleSignal = (FontScaleSignal) rVar11110.f26574h.getF87262a();
                if (fontScaleSignal != null) {
                    fG = null;
                } else {
                    fG = null;
                }
                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar11110.f26575i.getF87262a();
                if (screenOffTimeoutSignal != null) {
                    lS0 = null;
                } else {
                    lS0 = null;
                }
                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar11110.f26576j.getF87262a();
                if (touchExplorationEnabledSignal != null) {
                    value39 = touchExplorationEnabledSignal.getValue();
                } else {
                    value39 = null;
                }
                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar11110.f26577k.getF87262a();
                if (transitionAnimationScaleSignal != null) {
                    fG2 = null;
                } else {
                    fG2 = null;
                }
                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar11110.f26578l.getF87262a();
                if (windowAnimationScaleSignal != null) {
                    fG3 = null;
                } else {
                    fG3 = null;
                }
                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                coroutineSingletons10 = coroutineSingletons9;
                if (i2Var == coroutineSingletons10) {
                    return coroutineSingletons10;
                }
                j8 = j7;
                z1Var4 = z1Var3;
                f2Var3 = f2Var2;
                coroutineSingletons11 = coroutineSingletons10;
                obj9 = i2Var;
                k1Var8 = k1Var7;
                m0Var12 = m0Var11;
                p0Var11 = p0Var10;
                dVar18 = dVar17;
                n1Var8 = n1Var7;
                y0Var12 = y0Var11;
                e1Var10 = e1Var9;
                w1Var7 = w1Var6;
                q1Var8 = q1Var7;
                t1Var6 = t1Var5;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar16 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var116 = w1Var7;
                deviceIdFactory$get$1.q = w1Var116;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var116;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar16.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar16.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar16.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar16.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar16.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar16.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar16 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar16.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 16:
                long j26 = deviceIdFactory$get$1.v;
                z1 z1Var7 = deviceIdFactory$get$1.r;
                w1 w1Var21 = deviceIdFactory$get$1.q;
                t1 t1Var11 = deviceIdFactory$get$1.p;
                q1 q1Var15 = deviceIdFactory$get$1.o;
                n1 n1Var14 = deviceIdFactory$get$1.n;
                k1 k1Var16 = deviceIdFactory$get$1.f26348m;
                e1 e1Var26 = deviceIdFactory$get$1.f26347l;
                y0 y0Var20 = deviceIdFactory$get$1.f26346k;
                p0 p0Var27 = deviceIdFactory$get$1.f26345j;
                m0 m0Var21 = deviceIdFactory$get$1.f26344i;
                j0 j0Var21 = deviceIdFactory$get$1.f26343h;
                z1Var3 = z1Var7;
                g0 g0Var19 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar29 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar28 = deviceIdFactory$get$1.f26340e;
                a0 a0Var20 = deviceIdFactory$get$1.f26339d;
                Map map44 = deviceIdFactory$get$1.f26338c;
                Map map45 = deviceIdFactory$get$1.b;
                d dVar37 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                coroutineSingletons9 = coroutineSingletons15;
                q1Var7 = q1Var15;
                g0Var9 = g0Var19;
                j7 = j26;
                w1Var5 = w1Var21;
                n1Var7 = n1Var14;
                y0Var11 = y0Var20;
                lVar12 = lVar28;
                map21 = map44;
                m0Var11 = m0Var21;
                t1Var5 = t1Var11;
                k1Var7 = k1Var16;
                p0Var10 = p0Var27;
                a0Var8 = a0Var20;
                obj8 = rVar12;
                j0Var11 = j0Var21;
                rVar10 = rVar29;
                map19 = map45;
                dVar16 = dVar37;
                e1Var8 = e1Var26;
                f2Var2 = (f2) obj8;
                r rVar11111 = dVar16.q;
                deviceIdFactory$get$1.f26337a = dVar16;
                dVar17 = dVar16;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var11;
                deviceIdFactory$get$1.f26345j = p0Var10;
                deviceIdFactory$get$1.f26346k = y0Var11;
                deviceIdFactory$get$1.f26347l = e1Var8;
                deviceIdFactory$get$1.f26348m = k1Var7;
                deviceIdFactory$get$1.n = n1Var7;
                deviceIdFactory$get$1.o = q1Var7;
                deviceIdFactory$get$1.p = t1Var5;
                w1Var6 = w1Var5;
                deviceIdFactory$get$1.q = w1Var6;
                e1Var9 = e1Var8;
                deviceIdFactory$get$1.r = z1Var3;
                deviceIdFactory$get$1.s = f2Var2;
                deviceIdFactory$get$1.v = j7;
                deviceIdFactory$get$1.y = 17;
                accessibilityEnabledSignal = (AccessibilityEnabledSignal) rVar11111.f26568a.getF87262a();
                if (accessibilityEnabledSignal != null) {
                    value32 = accessibilityEnabledSignal.getValue();
                } else {
                    value32 = null;
                }
                adbEnabledSignal = (AdbEnabledSignal) rVar11111.b.getF87262a();
                if (adbEnabledSignal != null) {
                    value33 = adbEnabledSignal.getValue();
                } else {
                    value33 = null;
                }
                alarmAlertPathSignal = (AlarmAlertPathSignal) rVar11111.f26569c.getF87262a();
                if (alarmAlertPathSignal != null) {
                    value34 = alarmAlertPathSignal.getValue();
                } else {
                    value34 = null;
                }
                dateFormatSignal = (DateFormatSignal) rVar11111.f26570d.getF87262a();
                if (dateFormatSignal != null) {
                    value35 = dateFormatSignal.getValue();
                } else {
                    value35 = null;
                }
                defaultInputMethodSignal = (DefaultInputMethodSignal) rVar11111.f26571e.getF87262a();
                if (defaultInputMethodSignal != null) {
                    value36 = defaultInputMethodSignal.getValue();
                } else {
                    value36 = null;
                }
                developmentSettingsEnabledSignal = (DevelopmentSettingsEnabledSignal) rVar11111.f26572f.getF87262a();
                if (developmentSettingsEnabledSignal != null) {
                    value37 = developmentSettingsEnabledSignal.getValue();
                } else {
                    value37 = null;
                }
                endButtonBehaviourSignal = (EndButtonBehaviourSignal) rVar11111.f26573g.getF87262a();
                if (endButtonBehaviourSignal != null) {
                    value38 = endButtonBehaviourSignal.getValue();
                } else {
                    value38 = null;
                }
                fontScaleSignal = (FontScaleSignal) rVar11111.f26574h.getF87262a();
                if (fontScaleSignal != null) {
                    fG = null;
                } else {
                    fG = null;
                }
                screenOffTimeoutSignal = (ScreenOffTimeoutSignal) rVar11111.f26575i.getF87262a();
                if (screenOffTimeoutSignal != null) {
                    lS0 = null;
                } else {
                    lS0 = null;
                }
                touchExplorationEnabledSignal = (TouchExplorationEnabledSignal) rVar11111.f26576j.getF87262a();
                if (touchExplorationEnabledSignal != null) {
                    value39 = touchExplorationEnabledSignal.getValue();
                } else {
                    value39 = null;
                }
                transitionAnimationScaleSignal = (TransitionAnimationScaleSignal) rVar11111.f26577k.getF87262a();
                if (transitionAnimationScaleSignal != null) {
                    fG2 = null;
                } else {
                    fG2 = null;
                }
                windowAnimationScaleSignal = (WindowAnimationScaleSignal) rVar11111.f26578l.getF87262a();
                if (windowAnimationScaleSignal != null) {
                    fG3 = null;
                } else {
                    fG3 = null;
                }
                i2Var = new i2(value32, value33, value34, value35, value36, value37, value38, fG, lS0, value39, fG2, fG3);
                coroutineSingletons10 = coroutineSingletons9;
                if (i2Var == coroutineSingletons10) {
                    return coroutineSingletons10;
                }
                j8 = j7;
                z1Var4 = z1Var3;
                f2Var3 = f2Var2;
                coroutineSingletons11 = coroutineSingletons10;
                obj9 = i2Var;
                k1Var8 = k1Var7;
                m0Var12 = m0Var11;
                p0Var11 = p0Var10;
                dVar18 = dVar17;
                n1Var8 = n1Var7;
                y0Var12 = y0Var11;
                e1Var10 = e1Var9;
                w1Var7 = w1Var6;
                q1Var8 = q1Var7;
                t1Var6 = t1Var5;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar17 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var117 = w1Var7;
                deviceIdFactory$get$1.q = w1Var117;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var117;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar17.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar17.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar17.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar17.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar17.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar17.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar17 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar17.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 17:
                long j27 = deviceIdFactory$get$1.v;
                f2 f2Var6 = deviceIdFactory$get$1.s;
                z1 z1Var8 = deviceIdFactory$get$1.r;
                w1 w1Var22 = deviceIdFactory$get$1.q;
                t1 t1Var12 = deviceIdFactory$get$1.p;
                q1 q1Var16 = deviceIdFactory$get$1.o;
                n1 n1Var15 = deviceIdFactory$get$1.n;
                k1 k1Var17 = deviceIdFactory$get$1.f26348m;
                e1 e1Var27 = deviceIdFactory$get$1.f26347l;
                y0 y0Var21 = deviceIdFactory$get$1.f26346k;
                p0 p0Var28 = deviceIdFactory$get$1.f26345j;
                m0 m0Var22 = deviceIdFactory$get$1.f26344i;
                j0 j0Var22 = deviceIdFactory$get$1.f26343h;
                g0 g0Var20 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar30 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar29 = deviceIdFactory$get$1.f26340e;
                a0 a0Var21 = deviceIdFactory$get$1.f26339d;
                Map map46 = deviceIdFactory$get$1.f26338c;
                Map map47 = deviceIdFactory$get$1.b;
                d dVar38 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                a0Var8 = a0Var21;
                obj9 = rVar12;
                dVar18 = dVar38;
                k1Var8 = k1Var17;
                e1Var10 = e1Var27;
                y0Var12 = y0Var21;
                m0Var12 = m0Var22;
                coroutineSingletons11 = coroutineSingletons15;
                t1Var6 = t1Var12;
                n1Var8 = n1Var15;
                g0Var9 = g0Var20;
                z1Var4 = z1Var8;
                w1Var7 = w1Var22;
                p0Var11 = p0Var28;
                f2Var3 = f2Var6;
                rVar10 = rVar30;
                map19 = map47;
                j8 = j27;
                lVar12 = lVar29;
                map21 = map46;
                q1Var8 = q1Var16;
                j0Var11 = j0Var22;
                j9 = j8;
                i2Var2 = (i2) obj9;
                s sVar18 = dVar18.r;
                deviceIdFactory$get$1.f26337a = dVar18;
                dVar19 = dVar18;
                deviceIdFactory$get$1.b = map19;
                deviceIdFactory$get$1.f26338c = map21;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var11;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var8;
                deviceIdFactory$get$1.n = n1Var8;
                deviceIdFactory$get$1.o = q1Var8;
                deviceIdFactory$get$1.p = t1Var6;
                w1 w1Var118 = w1Var7;
                deviceIdFactory$get$1.q = w1Var118;
                k1Var9 = k1Var8;
                deviceIdFactory$get$1.r = z1Var4;
                deviceIdFactory$get$1.s = f2Var3;
                deviceIdFactory$get$1.t = i2Var2;
                w1Var8 = w1Var118;
                deviceIdFactory$get$1.v = j9;
                deviceIdFactory$get$1.y = 18;
                sVar18.getClass();
                coroutineSingletons12 = coroutineSingletons11;
                rVar12 = new l2(Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.b) sVar18.f26580c.getF87262a()).f26636a), ((com.swiggy.app.core.deviceid.lib.signals.system.e) sVar18.f26581d.getF87262a()).f26639a, Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.a) sVar18.f26579a.getF87262a()).f26635a), Boolean.valueOf(((com.swiggy.app.core.deviceid.lib.signals.system.c) sVar18.b.getF87262a()).f26637a), ((com.swiggy.app.core.deviceid.lib.signals.system.d) sVar18.f26582e.getF87262a()).f26638a);
                if (rVar12 == coroutineSingletons12) {
                    return coroutineSingletons12;
                }
                map22 = map19;
                map23 = map21;
                p0Var12 = p0Var11;
                n1Var9 = n1Var8;
                k1Var10 = k1Var9;
                f2Var4 = f2Var3;
                i2Var3 = i2Var2;
                coroutineSingletons13 = coroutineSingletons12;
                q1Var9 = q1Var8;
                dVar20 = dVar19;
                z1Var5 = z1Var4;
                j10 = j9;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar18 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar18.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case 18:
                long j28 = deviceIdFactory$get$1.v;
                i2 i2Var5 = deviceIdFactory$get$1.t;
                f2 f2Var7 = deviceIdFactory$get$1.s;
                z1 z1Var9 = deviceIdFactory$get$1.r;
                w1 w1Var23 = deviceIdFactory$get$1.q;
                t1 t1Var13 = deviceIdFactory$get$1.p;
                q1 q1Var17 = deviceIdFactory$get$1.o;
                n1 n1Var16 = deviceIdFactory$get$1.n;
                k1 k1Var18 = deviceIdFactory$get$1.f26348m;
                e1 e1Var28 = deviceIdFactory$get$1.f26347l;
                y0 y0Var22 = deviceIdFactory$get$1.f26346k;
                p0 p0Var29 = deviceIdFactory$get$1.f26345j;
                m0 m0Var23 = deviceIdFactory$get$1.f26344i;
                j0 j0Var23 = deviceIdFactory$get$1.f26343h;
                g0 g0Var21 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar31 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar30 = deviceIdFactory$get$1.f26340e;
                a0 a0Var22 = deviceIdFactory$get$1.f26339d;
                Map map48 = deviceIdFactory$get$1.f26338c;
                map22 = deviceIdFactory$get$1.b;
                d dVar39 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                j10 = j28;
                f2Var4 = f2Var7;
                z1Var5 = z1Var9;
                w1Var8 = w1Var23;
                n1Var9 = n1Var16;
                k1Var10 = k1Var18;
                e1Var10 = e1Var28;
                y0Var12 = y0Var22;
                p0Var12 = p0Var29;
                m0Var12 = m0Var23;
                rVar10 = rVar31;
                lVar12 = lVar30;
                a0Var8 = a0Var22;
                dVar20 = dVar39;
                q1Var9 = q1Var17;
                i2Var3 = i2Var5;
                g0Var9 = g0Var21;
                coroutineSingletons13 = coroutineSingletons15;
                t1Var6 = t1Var13;
                j0Var11 = j0Var23;
                map23 = map48;
                l2Var = (l2) rVar12;
                com.swiggy.app.core.deviceid.lib.infoproviders.h hVar19 = dVar20.s;
                deviceIdFactory$get$1.f26337a = dVar20;
                dVar21 = dVar20;
                deviceIdFactory$get$1.b = map22;
                deviceIdFactory$get$1.f26338c = map23;
                deviceIdFactory$get$1.f26339d = a0Var8;
                deviceIdFactory$get$1.f26340e = lVar12;
                deviceIdFactory$get$1.f26341f = rVar10;
                deviceIdFactory$get$1.f26342g = g0Var9;
                deviceIdFactory$get$1.f26343h = j0Var11;
                deviceIdFactory$get$1.f26344i = m0Var12;
                deviceIdFactory$get$1.f26345j = p0Var12;
                deviceIdFactory$get$1.f26346k = y0Var12;
                deviceIdFactory$get$1.f26347l = e1Var10;
                deviceIdFactory$get$1.f26348m = k1Var10;
                deviceIdFactory$get$1.n = n1Var9;
                deviceIdFactory$get$1.o = q1Var9;
                deviceIdFactory$get$1.p = t1Var6;
                w1Var9 = w1Var8;
                deviceIdFactory$get$1.q = w1Var9;
                q1Var10 = q1Var9;
                deviceIdFactory$get$1.r = z1Var5;
                deviceIdFactory$get$1.s = f2Var4;
                deviceIdFactory$get$1.t = i2Var3;
                deviceIdFactory$get$1.u = l2Var;
                t1Var7 = t1Var6;
                j11 = j10;
                deviceIdFactory$get$1.v = j11;
                deviceIdFactory$get$1.y = 19;
                rVar12 = hVar19.a(deviceIdFactory$get$1);
                coroutineSingletons14 = coroutineSingletons13;
                if (rVar12 == coroutineSingletons14) {
                    return coroutineSingletons14;
                }
                map24 = map23;
                l2Var2 = l2Var;
                lVar13 = lVar12;
                rVar11 = rVar10;
                n1Var10 = n1Var9;
                k1Var11 = k1Var10;
                j0Var12 = j0Var11;
                g0Var10 = g0Var9;
                e1Var11 = e1Var10;
                y0Var13 = y0Var12;
                m0Var13 = m0Var12;
                p0Var13 = p0Var12;
                a0Var9 = a0Var8;
                i2Var4 = i2Var3;
                map25 = map22;
                f2Var5 = f2Var4;
                z1Var6 = z1Var5;
                q1Var11 = q1Var10;
                dVar22 = dVar21;
                t1Var8 = t1Var7;
                w1Var10 = w1Var9;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                j11 = deviceIdFactory$get$1.v;
                l2 l2Var3 = deviceIdFactory$get$1.u;
                i2 i2Var6 = deviceIdFactory$get$1.t;
                f2 f2Var8 = deviceIdFactory$get$1.s;
                z1 z1Var10 = deviceIdFactory$get$1.r;
                w1 w1Var24 = deviceIdFactory$get$1.q;
                t1 t1Var14 = deviceIdFactory$get$1.p;
                q1 q1Var18 = deviceIdFactory$get$1.o;
                n1 n1Var17 = deviceIdFactory$get$1.n;
                k1 k1Var19 = deviceIdFactory$get$1.f26348m;
                e1 e1Var29 = deviceIdFactory$get$1.f26347l;
                y0 y0Var23 = deviceIdFactory$get$1.f26346k;
                p0 p0Var30 = deviceIdFactory$get$1.f26345j;
                m0 m0Var24 = deviceIdFactory$get$1.f26344i;
                j0 j0Var24 = deviceIdFactory$get$1.f26343h;
                g0 g0Var22 = deviceIdFactory$get$1.f26342g;
                com.swiggy.app.core.deviceid.lib.info.r rVar32 = deviceIdFactory$get$1.f26341f;
                com.swiggy.app.core.deviceid.lib.info.l lVar31 = deviceIdFactory$get$1.f26340e;
                a0 a0Var23 = deviceIdFactory$get$1.f26339d;
                Map map49 = deviceIdFactory$get$1.f26338c;
                Map map50 = deviceIdFactory$get$1.b;
                dVar22 = deviceIdFactory$get$1.f26337a;
                kotlin.l.b(rVar12);
                l2Var2 = l2Var3;
                m0Var13 = m0Var24;
                j0Var12 = j0Var24;
                g0Var10 = g0Var22;
                rVar11 = rVar32;
                lVar13 = lVar31;
                map25 = map50;
                i2Var4 = i2Var6;
                f2Var5 = f2Var8;
                z1Var6 = z1Var10;
                w1Var10 = w1Var24;
                t1Var8 = t1Var14;
                q1Var11 = q1Var18;
                n1Var10 = n1Var17;
                k1Var11 = k1Var19;
                e1Var11 = e1Var29;
                y0Var13 = y0Var23;
                p0Var13 = p0Var30;
                a0Var9 = a0Var23;
                map24 = map49;
                return ((kotlinx.serialization.json.b) dVar22.t.getF87262a()).d(c.Companion.serializer(), new c(j11, map25, map24, a0Var9, lVar13, rVar11, g0Var10, j0Var12, m0Var13, p0Var13, y0Var13, e1Var11, k1Var11, n1Var10, q1Var11, t1Var8, w1Var10, f2Var5, i2Var4, l2Var2, z1Var6, (v0) rVar12));
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

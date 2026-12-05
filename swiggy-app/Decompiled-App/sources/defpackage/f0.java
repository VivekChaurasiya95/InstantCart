package defpackage;

import android.app.ActivityManager;
import android.app.WallpaperInfo;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.hardware.fingerprint.FingerprintManager;
import android.location.Address;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Debug;
import android.os.SystemClock;
import android.provider.Settings;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.devicefingerprint.datacollectors.a;
import com.bureau.devicefingerprint.datacollectors.b;
import com.bureau.devicefingerprint.datacollectors.f;
import com.bureau.devicefingerprint.datacollectors.g;
import com.bureau.devicefingerprint.datacollectors.h;
import com.bureau.devicefingerprint.models.devicedataholder.AndroidId;
import com.bureau.devicefingerprint.models.devicedataholder.AppGuidInfo;
import com.bureau.devicefingerprint.models.devicedataholder.AppSetId;
import com.bureau.devicefingerprint.models.devicedataholder.BatteryInfo;
import com.bureau.devicefingerprint.models.devicedataholder.ClientInfo;
import com.bureau.devicefingerprint.models.devicedataholder.CloningInfo;
import com.bureau.devicefingerprint.models.devicedataholder.CpuInfo;
import com.bureau.devicefingerprint.models.devicedataholder.DebuggerInfo;
import com.bureau.devicefingerprint.models.devicedataholder.DeviceDataHolder;
import com.bureau.devicefingerprint.models.devicedataholder.DevicePersonalizationInfo;
import com.bureau.devicefingerprint.models.devicedataholder.DeviceSecurityInfo;
import com.bureau.devicefingerprint.models.devicedataholder.Ei;
import com.bureau.devicefingerprint.models.devicedataholder.FingerPrintSensorInfo;
import com.bureau.devicefingerprint.models.devicedataholder.GsfId;
import com.bureau.devicefingerprint.models.devicedataholder.Hdi;
import com.bureau.devicefingerprint.models.devicedataholder.LocationInfo;
import com.bureau.devicefingerprint.models.devicedataholder.LocationInfoHolder;
import com.bureau.devicefingerprint.models.devicedataholder.MaxBatteryInfo;
import com.bureau.devicefingerprint.models.devicedataholder.MaxDeviceDataHolder;
import com.bureau.devicefingerprint.models.devicedataholder.MaxRawParameters;
import com.bureau.devicefingerprint.models.devicedataholder.MaxScreenInfoHolder;
import com.bureau.devicefingerprint.models.devicedataholder.MaxSettingsInfo;
import com.bureau.devicefingerprint.models.devicedataholder.MaxSystemProperties;
import com.bureau.devicefingerprint.models.devicedataholder.MemInfo;
import com.bureau.devicefingerprint.models.devicedataholder.MetaData;
import com.bureau.devicefingerprint.models.devicedataholder.NdkInfo;
import com.bureau.devicefingerprint.models.devicedataholder.NetworkInfo;
import com.bureau.devicefingerprint.models.devicedataholder.OsBuildInfo;
import com.bureau.devicefingerprint.models.devicedataholder.RawParameters;
import com.bureau.devicefingerprint.models.devicedataholder.ScreenInfoHolder;
import com.bureau.devicefingerprint.models.devicedataholder.SensorData;
import com.bureau.devicefingerprint.models.devicedataholder.SensorsInfo;
import com.bureau.devicefingerprint.models.devicedataholder.SettingsInfo;
import com.bureau.devicefingerprint.models.devicedataholder.SignaturesInfo;
import com.bureau.devicefingerprint.models.devicedataholder.SocialEngineeringInfo;
import com.bureau.devicefingerprint.models.devicedataholder.SystemProperties;
import com.bureau.devicefingerprint.models.devicedataholder.VirtualOSDetectionInfo;
import com.bureau.devicefingerprint.models.devicedataholder.WebInfo;
import com.bureau.devicefingerprint.models.devicedataholder.WifiInfoParameters;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.tools.NDKMappers;
import com.bureauidx.globalfpid.GlobalFPID;
import com.google.android.gms.ads.y;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.commonsui.ui.fragment.e;
import in.swiggy.dls.componentkit.view.recycler.c;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 {
    public final e2 A;
    public final y0 B;
    public final h1 C;
    public final f2 D;
    public final e0 E;
    public final m0 F;
    public final v0 G;
    public final p1 H;
    public final f I;
    public final r1 J;
    public final m1 K;
    public final e1 L;
    public final z1 M;
    public final w1 N;
    public final y1 O;
    public final c1 P;
    public final d2 Q;
    public final c R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27430a;
    public final g2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f27431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g1 f27432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a2 f27433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p0 f27434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1 f27435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w0 f27436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l1 f27437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f27438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f27439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f27440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h0 f27441m;
    public final b n;
    public final f o;
    public final a p;
    public final x0 q;
    public final n0 r;
    public final r0 s;
    public final com.bureau.base.a t;
    public final x1 u;
    public final c0 v;
    public final m w;
    public final NDKMappers x;
    public final h2 y;
    public final com.bureau.devicefingerprint.datacollectors.c z;

    public f0(Context context, g2 g2Var, n nVar, g1 g1Var, a2 a2Var, p0 p0Var, f1 f1Var, w0 w0Var, l1 l1Var, h hVar, g gVar, d0 d0Var, h0 h0Var, b bVar, f fVar, a aVar, x0 x0Var, n0 n0Var, r0 r0Var, com.bureau.base.a aVar2, x1 x1Var, c0 c0Var, m mVar, NDKMappers nDKMappers, h2 h2Var, com.bureau.devicefingerprint.datacollectors.c cVar, e2 e2Var, y0 y0Var, h1 h1Var, f2 f2Var, e0 e0Var, m0 m0Var, v0 v0Var, p1 p1Var, f fVar2, r1 r1Var, m1 m1Var, e1 e1Var, z1 z1Var, w1 w1Var, y1 y1Var, c1 c1Var, d2 d2Var, c cVar2) {
        Deobfuscator$devicefingerprint$Release.getString(-55686101587331L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-55720461325699L);
        g2Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-55797770737027L);
        nVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-55883670082947L);
        g1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-55969569428867L);
        a2Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56038288905603L);
        p0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56167137924483L);
        f1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56227267466627L);
        w0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56300281910659L);
        l1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56407656093059L);
        hVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56489260471683L);
        gVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56575159817603L);
        d0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56643879294339L);
        h0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56716893738371L);
        bVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56815677986179L);
        fVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56910167266691L);
        aVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-56983181710723L);
        x0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57064786089347L);
        n0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57137800533379L);
        r0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57258059617667L);
        aVar2.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57292419356035L);
        x1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57391203603843L);
        c0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57477102949763L);
        mVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57563002295683L);
        nDKMappers.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57610246935939L);
        h2Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57704736216451L);
        cVar.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57812110398851L);
        e2Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57928074515843L);
        y0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-57996793992579L);
        h1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58082693338499L);
        f2Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58215837324675L);
        e0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58327506474371L);
        m0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58417700787587L);
        v0Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58486420264323L);
        p1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58585204512131L);
        fVar2.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58675398825347L);
        r1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58782773007747L);
        m1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-58915916993923L);
        e1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-59044766012803L);
        z1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-59190794900867L);
        w1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-59306759017859L);
        y1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-59401248298371L);
        c1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-59474262742403L);
        d2Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-59555867121027L);
        this.f27430a = context;
        this.b = g2Var;
        this.f27431c = nVar;
        this.f27432d = g1Var;
        this.f27433e = a2Var;
        this.f27434f = p0Var;
        this.f27435g = f1Var;
        this.f27436h = w0Var;
        this.f27437i = l1Var;
        this.f27438j = hVar;
        this.f27439k = gVar;
        this.f27440l = d0Var;
        this.f27441m = h0Var;
        this.n = bVar;
        this.o = fVar;
        this.p = aVar;
        this.q = x0Var;
        this.r = n0Var;
        this.s = r0Var;
        this.t = aVar2;
        this.u = x1Var;
        this.v = c0Var;
        this.w = mVar;
        this.x = nDKMappers;
        this.y = h2Var;
        this.z = cVar;
        this.A = e2Var;
        this.B = y0Var;
        this.C = h1Var;
        this.D = f2Var;
        this.E = e0Var;
        this.F = m0Var;
        this.G = v0Var;
        this.H = p1Var;
        this.I = fVar2;
        this.J = r1Var;
        this.K = m1Var;
        this.L = e1Var;
        this.M = z1Var;
        this.N = w1Var;
        this.O = y1Var;
        this.P = c1Var;
        this.Q = d2Var;
        this.R = cVar2;
    }

    public static String c(String str, List list) {
        Object next;
        String string;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!x.x((String) next, "[" + str + "]:", false));
        String str2 = (String) next;
        if (str2 == null || (string = StringsKt.u0(StringsKt.j0(str2, Deobfuscator$devicefingerprint$Release.getString(-61325393646979L), str2)).toString()) == null) {
            return null;
        }
        return StringsKt.a0(string, Deobfuscator$devicefingerprint$Release.getString(-61333983581571L), Deobfuscator$devicefingerprint$Release.getString(-61342573516163L));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object a(DeviceDataHolder deviceDataHolder, ContinuationImpl continuationImpl) {
        aes$key aes_key;
        String string;
        int intProperty;
        long jElapsedRealtime;
        CpuInfo cpuInfo;
        String strQ3;
        char c2;
        String str;
        long j2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        List listK;
        String str7;
        boolean z2;
        boolean zIsDebuggerConnected;
        boolean zIsRooted;
        PackageInfo packageInfo;
        String str8;
        DeviceDataHolder deviceDataHolder2;
        NetworkCapabilities networkCapabilities;
        String str9;
        int iAvailableProcessors;
        DevicePersonalizationInfo devicePersonalizationInfo;
        DeviceSecurityInfo deviceSecurityInfo;
        MaxRawParameters maxRawParameters;
        f0 f0Var = this;
        DeviceDataHolder deviceDataHolder3 = deviceDataHolder;
        Context context = f0Var.f27430a;
        NDKMappers nDKMappers = f0Var.x;
        String string2 = "";
        if (continuationImpl instanceof aes$key) {
            aes_key = (aes$key) continuationImpl;
            int i2 = aes_key.f64f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aes_key.f64f = i2 - Integer.MIN_VALUE;
            } else {
                aes_key = new aes$key(f0Var, continuationImpl);
            }
        } else {
            aes_key = new aes$key(f0Var, continuationImpl);
        }
        Object objB = aes_key.f62d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aes_key.f64f;
        if (i3 == 0) {
            l.b(objB);
            String string3 = Deobfuscator$devicefingerprint$Release.getString(-61140710053251L);
            try {
                string3 = nDKMappers.getApplicationId();
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
            }
            String string4 = Deobfuscator$devicefingerprint$Release.getString(-61145005020547L);
            try {
                string4 = nDKMappers.getSourceDir(context);
            } catch (Throwable th2) {
                ExceptionSafeExecutorKt.logError(th2);
            }
            deviceDataHolder3.setNdkInfo_(new NdkInfo(string3, string4));
            g2 g2Var = f0Var.b;
            g2Var.getClass();
            try {
                string = Settings.Secure.getString(g2Var.f27482a, "android_id");
                string.getClass();
            } catch (Throwable th3) {
                ExceptionSafeExecutorKt.logError(th3);
                string = "";
            }
            deviceDataHolder3.setAndroidId_(new AndroidId(string));
            MetaData metaData = deviceDataHolder3.getMetaData();
            f fVar = f0Var.I;
            metaData.setGpsEnabled(fVar.d());
            deviceDataHolder3.getMetaData().setNetworkEnabled(fVar.g());
            x1 x1Var = f0Var.u;
            x1Var.getClass();
            String string5 = Deobfuscator$devicefingerprint$Release.getString(-32226990216579L);
            try {
                string5 = x1Var.a();
            } catch (Throwable th4) {
                ExceptionSafeExecutorKt.logError(th4);
            }
            deviceDataHolder3.setUniqueFileId_(string5);
            n nVar = f0Var.f27431c;
            nVar.getClass();
            try {
                Object systemService = nVar.f88780a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-35559884838275L));
                if (systemService == null) {
                    throw new NullPointerException(Deobfuscator$devicefingerprint$Release.getString(-35624309347715L));
                }
                intProperty = ((BatteryManager) systemService).getIntProperty(1);
                deviceDataHolder3.setBatteryInfo_(new BatteryInfo(String.valueOf(intProperty)));
                g1 g1Var = f0Var.f27432d;
                g1Var.getClass();
                try {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } catch (Throwable th5) {
                    ExceptionSafeExecutorKt.logError(th5);
                    jElapsedRealtime = 0;
                }
                deviceDataHolder3.setElapsedTime_(new Long(jElapsedRealtime));
                CpuInfo cpuInfo2 = new CpuInfo(null, null, null, 7, null);
                try {
                    HashMap map = new HashMap();
                    a2 a2Var = f0Var.f27433e;
                    a2Var.getClass();
                    Map mapC = p0.c();
                    try {
                        mapC = a2.a(a2Var);
                    } catch (Throwable th6) {
                        ExceptionSafeExecutorKt.logError(th6);
                    }
                    for (Map.Entry entry : mapC.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                    try {
                        String str10 = Build.SUPPORTED_ABIS[0];
                        str10.getClass();
                        str9 = str10;
                    } catch (Throwable th7) {
                        ExceptionSafeExecutorKt.logError(th7);
                        str9 = "";
                    }
                    try {
                        iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                    } catch (Throwable th8) {
                        ExceptionSafeExecutorKt.logError(th8);
                        iAvailableProcessors = 0;
                    }
                    cpuInfo = new CpuInfo(str9, Integer.valueOf(iAvailableProcessors), map);
                } catch (Throwable th9) {
                    ExceptionSafeExecutorKt.logError(th9);
                    cpuInfo = cpuInfo2;
                }
                deviceDataHolder3.setCpuInfo_(cpuInfo);
                if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getItsH().getEnabled()) {
                    try {
                        f0Var.R.getClass();
                        strQ3 = GlobalFPID.q3();
                    } catch (Throwable th10) {
                        ExceptionSafeExecutorKt.logError(th10);
                        strQ3 = null;
                    }
                } else {
                    strQ3 = null;
                }
                deviceDataHolder3.setTsH(strQ3);
                Context context2 = f0Var.f27434f.f90845a.f9793a;
                try {
                    FingerprintManager fingerprintManagerA = androidx.core.hardware.fingerprint.a.a(context2);
                    if (fingerprintManagerA != null && androidx.core.hardware.fingerprint.a.c(fingerprintManagerA)) {
                        FingerprintManager fingerprintManagerA2 = androidx.core.hardware.fingerprint.a.a(context2);
                        c2 = !(fingerprintManagerA2 != null && androidx.core.hardware.fingerprint.a.b(fingerprintManagerA2)) ? (char) 2 : (char) 3;
                    } else {
                        c2 = 1;
                    }
                } catch (Throwable th11) {
                    ExceptionSafeExecutorKt.logError(th11);
                    c2 = 4;
                }
                if (c2 == 1) {
                    str = "NOT_SUPPORTED";
                } else if (c2 == 2) {
                    str = "SUPPORTED";
                } else if (c2 == 3) {
                    str = "ENABLED";
                } else {
                    if (c2 != 4) {
                        throw null;
                    }
                    str = "UNKNOWN";
                }
                deviceDataHolder3.setFingerPrintSensorInfo_(new FingerPrintSensorInfo(str));
                f1 f1Var = f0Var.f27435g;
                f1Var.getClass();
                String string6 = Deobfuscator$devicefingerprint$Release.getString(-45683122754947L);
                try {
                    string6 = f1.a(f1Var);
                } catch (Throwable th12) {
                    ExceptionSafeExecutorKt.logError(th12);
                }
                deviceDataHolder3.setGsfId_(new GsfId(string6));
                y0 y0Var = f0Var.B;
                y0Var.getClass();
                try {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    Object systemService2 = y0Var.f91178a.getSystemService("activity");
                    if (systemService2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
                    }
                    ((ActivityManager) systemService2).getMemoryInfo(memoryInfo);
                    j2 = memoryInfo.totalMem;
                    Pair pairA = y0.a();
                    deviceDataHolder3.setMemInfo_(new MemInfo(null, pairA != null ? (Long) pairA.f87263a : null, Long.valueOf(j2), 1, null));
                    Pair pairA2 = y0.a();
                    deviceDataHolder3.setRawParameters(new RawParameters(pairA2 != null ? ((Number) pairA2.b).longValue() : 0L));
                    g1Var.getClass();
                    String string7 = Deobfuscator$devicefingerprint$Release.getString(-36719526008195L);
                    try {
                        String str11 = Build.VERSION.RELEASE;
                        Deobfuscator$devicefingerprint$Release.getString(-36723820975491L);
                        str11.getClass();
                        str2 = str11;
                    } catch (Throwable th13) {
                        ExceptionSafeExecutorKt.logError(th13);
                        str2 = string7;
                    }
                    String string8 = Deobfuscator$devicefingerprint$Release.getString(-37007288817027L);
                    try {
                        String str12 = Build.FINGERPRINT;
                        Deobfuscator$devicefingerprint$Release.getString(-37011583784323L);
                        str12.getClass();
                        str3 = str12;
                    } catch (Throwable th14) {
                        ExceptionSafeExecutorKt.logError(th14);
                        str3 = string8;
                    }
                    String string9 = Deobfuscator$devicefingerprint$Release.getString(-36783950517635L);
                    try {
                        String property = System.getProperty(Deobfuscator$devicefingerprint$Release.getString(-36788245484931L));
                        if (property == null) {
                            string9 = Deobfuscator$devicefingerprint$Release.getString(-36835490125187L);
                            str4 = string9;
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-36839785092483L);
                            str4 = property;
                        }
                    } catch (Throwable th15) {
                        ExceptionSafeExecutorKt.logError(th15);
                    }
                    String string10 = Deobfuscator$devicefingerprint$Release.getString(-36659396466051L);
                    try {
                        String str13 = Build.MANUFACTURER;
                        Deobfuscator$devicefingerprint$Release.getString(-36663691433347L);
                        str13.getClass();
                        str5 = str13;
                    } catch (Throwable th16) {
                        ExceptionSafeExecutorKt.logError(th16);
                        str5 = string10;
                    }
                    String string11 = Deobfuscator$devicefingerprint$Release.getString(-36629331694979L);
                    try {
                        String str14 = Build.MODEL;
                        Deobfuscator$devicefingerprint$Release.getString(-36633626662275L);
                        str14.getClass();
                        str6 = str14;
                    } catch (Throwable th17) {
                        ExceptionSafeExecutorKt.logError(th17);
                        str6 = string11;
                    }
                    String string12 = Deobfuscator$devicefingerprint$Release.getString(-36758180713859L);
                    try {
                        string12 = String.valueOf(Build.VERSION.SDK_INT);
                    } catch (Throwable th18) {
                        ExceptionSafeExecutorKt.logError(th18);
                    }
                    String str15 = string12;
                    String string13 = Deobfuscator$devicefingerprint$Release.getString(-36762475681155L);
                    try {
                        string13 = Build.DEVICE.toString();
                    } catch (Throwable th19) {
                        ExceptionSafeExecutorKt.logError(th19);
                    }
                    String str16 = string13;
                    String string14 = Deobfuscator$devicefingerprint$Release.getString(-36779655550339L);
                    try {
                        string14 = Build.PRODUCT.toString();
                    } catch (Throwable th20) {
                        ExceptionSafeExecutorKt.logError(th20);
                    }
                    String str17 = string14;
                    String string15 = Deobfuscator$devicefingerprint$Release.getString(-36766770648451L);
                    try {
                        string15 = Build.HOST.toString();
                    } catch (Throwable th21) {
                        ExceptionSafeExecutorKt.logError(th21);
                    }
                    String str18 = string15;
                    String string16 = Deobfuscator$devicefingerprint$Release.getString(-36771065615747L);
                    try {
                        string16 = Build.BRAND.toString();
                    } catch (Throwable th22) {
                        ExceptionSafeExecutorKt.logError(th22);
                    }
                    String str19 = string16;
                    String string17 = Deobfuscator$devicefingerprint$Release.getString(-36775360583043L);
                    try {
                        string17 = Build.BOARD.toString();
                    } catch (Throwable th23) {
                        ExceptionSafeExecutorKt.logError(th23);
                    }
                    deviceDataHolder3.setOsBuildInfo_(new OsBuildInfo(str2, str3, str4, str5, str6, str15, string17, str16, str18, str17, str19));
                    h hVar = f0Var.f27438j;
                    hVar.getClass();
                    String strG = hVar.g(Deobfuscator$devicefingerprint$Release.getString(-12749313529219L));
                    String strF = hVar.f(Deobfuscator$devicefingerprint$Release.getString(-12049233859971L));
                    try {
                        Intent intentRegisterReceiver = hVar.b.registerReceiver(null, new IntentFilter(Deobfuscator$devicefingerprint$Release.getString(-12100773467523L)));
                        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(Deobfuscator$devicefingerprint$Release.getString(-12263982224771L), -1) : -1;
                        z = Intrinsics.e(hVar.f(Deobfuscator$devicefingerprint$Release.getString(-12049233859971L)), Deobfuscator$devicefingerprint$Release.getString(-12298341963139L)) && (intExtra == 2 || intExtra == 1);
                    } catch (Throwable th24) {
                        ExceptionSafeExecutorKt.logError(th24);
                    }
                    deviceDataHolder3.setSettingsInfo_(new SettingsInfo(strG, strF, Boolean.valueOf(z), hVar.f(Deobfuscator$devicefingerprint$Release.getString(-12306931897731L)), hVar.f(Deobfuscator$devicefingerprint$Release.getString(-12431485949315L))));
                    List listH = EmptyList.f87280a;
                    try {
                        listH = y.h(new String[]{Deobfuscator$devicefingerprint$Release.getString(-20514614400387L), Deobfuscator$devicefingerprint$Release.getString(-20527499302275L), Deobfuscator$devicefingerprint$Release.getString(-20540384204163L)});
                    } catch (Throwable th25) {
                        ExceptionSafeExecutorKt.logError(th25);
                    }
                    String strC = c(Deobfuscator$devicefingerprint$Release.getString(-61149299987843L), listH);
                    String strC2 = c(Deobfuscator$devicefingerprint$Release.getString(-61200839595395L), listH);
                    Boolean boolValueOf = Boolean.valueOf(Intrinsics.e(c(Deobfuscator$devicefingerprint$Release.getString(-61252379202947L), listH), Deobfuscator$devicefingerprint$Release.getString(-61316803712387L)));
                    if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getMsp().getEnabled()) {
                        listK = EmptyList.f87280a;
                        try {
                            listK = y.g(Deobfuscator$devicefingerprint$Release.getString(-20480254662019L));
                        } catch (Throwable th26) {
                            ExceptionSafeExecutorKt.logError(th26);
                        }
                    } else {
                        listK = e.K();
                    }
                    deviceDataHolder3.setSystemProperties_(new SystemProperties(strC, strC2, boolValueOf, listK));
                    g gVar = f0Var.f27439k;
                    gVar.getClass();
                    String strC3 = g.c();
                    String strD = g.d();
                    String string18 = Deobfuscator$devicefingerprint$Release.getString(-47740412089731L);
                    try {
                        string18 = e.I(Deobfuscator$devicefingerprint$Release.getString(-47744707057027L));
                    } catch (Throwable th27) {
                        ExceptionSafeExecutorKt.logError(th27);
                    }
                    String str20 = string18;
                    n0 n0Var = f0Var.r;
                    n0Var.getClass();
                    try {
                        WifiInfo connectionInfo = n0Var.f88781a.getConnectionInfo();
                        connectionInfo.getClass();
                        String macAddress = connectionInfo.getMacAddress();
                        macAddress.getClass();
                        str7 = macAddress;
                    } catch (Throwable th28) {
                        ExceptionSafeExecutorKt.logError(th28);
                        str7 = "";
                    }
                    try {
                        Object systemService3 = gVar.f15733a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-47130526733699L));
                        ConnectivityManager connectivityManager = systemService3 instanceof ConnectivityManager ? (ConnectivityManager) systemService3 : null;
                        z2 = (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null || !networkCapabilities.hasTransport(4)) ? false : true;
                    } catch (Throwable th29) {
                        ExceptionSafeExecutorKt.logError(th29);
                    }
                    deviceDataHolder3.setNetworkInfo_(new NetworkInfo(str20, strC3, strD, Boolean.valueOf(z2), str7, in.swiggy.android.feature.logout.a.f(gVar.f()), in.swiggy.android.feature.logout.a.f(gVar.e()), gVar.g()));
                    f0Var.f27440l.getClass();
                    String string19 = Deobfuscator$devicefingerprint$Release.getString(-21493866943875L);
                    try {
                        String property2 = System.getProperty(Deobfuscator$devicefingerprint$Release.getString(-21498161911171L));
                        if (property2 == null) {
                            string19 = Deobfuscator$devicefingerprint$Release.getString(-21545406551427L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-21549701518723L);
                            string19 = property2;
                        }
                    } catch (Throwable th30) {
                        ExceptionSafeExecutorKt.logError(th30);
                    }
                    deviceDataHolder3.setWebInfo_(new WebInfo(string19));
                    deviceDataHolder3.setKeyStoreKey_(f0Var.f27441m.a());
                    deviceDataHolder3.setSdkVersion_(Deobfuscator$devicefingerprint$Release.getString(-59637471499651L));
                    b bVar = f0Var.n;
                    bVar.getClass();
                    try {
                        zIsDebuggerConnected = Debug.isDebuggerConnected();
                    } catch (Throwable th31) {
                        ExceptionSafeExecutorKt.logError(th31);
                        zIsDebuggerConnected = false;
                    }
                    Boolean boolF = in.swiggy.android.feature.logout.a.f(zIsDebuggerConnected);
                    bVar.getClass();
                    try {
                        zIsRooted = bVar.b.isRooted();
                    } catch (Throwable th32) {
                        ExceptionSafeExecutorKt.logError(th32);
                        zIsRooted = false;
                    }
                    deviceDataHolder3.setDebuggerInfo_(new DebuggerInfo(boolF, in.swiggy.android.feature.logout.a.f(zIsRooted)));
                    SignaturesInfo signaturesInfo = new SignaturesInfo(null, null, 3, null);
                    try {
                        ArrayList arrayList = new ArrayList();
                        Signature[] signatureArrA = f0Var.o.a();
                        if (signatureArrA != null) {
                            for (Signature signature : signatureArrA) {
                                byte[] byteArray = signature.toByteArray();
                                Deobfuscator$devicefingerprint$Release.getString(-61067695609219L);
                                byteArray.getClass();
                                arrayList.add(com.bureau.base.g.c(byteArray));
                            }
                        }
                        signaturesInfo = new SignaturesInfo(Boolean.valueOf(f0Var.w.b()), arrayList);
                    } catch (Throwable th33) {
                        ExceptionSafeExecutorKt.logError(th33);
                    }
                    deviceDataHolder3.setSignaturesInfo_(signaturesInfo);
                    deviceDataHolder3.setVoiceCallMode_(in.swiggy.android.feature.logout.a.g(f0Var.p.a()));
                    String string20 = Deobfuscator$devicefingerprint$Release.getString(-59663241303427L);
                    try {
                        string20 = context.getFilesDir().getAbsolutePath();
                    } catch (Throwable th34) {
                        ExceptionSafeExecutorKt.logError(th34);
                    }
                    deviceDataHolder3.setAppDirectorypath_(string20);
                    deviceDataHolder3.setScreenInfo_(new ScreenInfoHolder(in.swiggy.android.feature.logout.a.g(f0Var.q.f())));
                    deviceDataHolder3.setEmulatorDetectedAdvanced(((v1) f0Var.E).b());
                    deviceDataHolder3.setCameraInjectionInfo(f0Var.s.a());
                    ClientInfo clientInfo = deviceDataHolder3.getMetaData().getClientInfo();
                    com.bureau.base.a aVar = f0Var.t;
                    aVar.getClass();
                    Context context3 = aVar.f15667a;
                    try {
                        packageInfo = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0);
                    } catch (Throwable unused) {
                        packageInfo = null;
                    }
                    if (packageInfo != null) {
                        try {
                            str8 = packageInfo.packageName;
                        } catch (Throwable unused2) {
                        }
                    } else {
                        str8 = null;
                    }
                    if (str8 == null) {
                        str8 = "";
                    }
                    clientInfo.setClientAppPackage(str8);
                    try {
                        ApplicationInfo applicationInfo = context3.getApplicationInfo();
                        applicationInfo.getClass();
                        string2 = applicationInfo.loadLabel(context3.getPackageManager()).toString();
                    } catch (Throwable unused3) {
                    }
                    clientInfo.setClientAppName(string2);
                    clientInfo.setClientAppVersion(aVar.a());
                    aes_key.f60a = f0Var;
                    aes_key.b = deviceDataHolder3;
                    aes_key.f61c = deviceDataHolder3;
                    aes_key.f64f = 1;
                    objB = f0Var.b(aes_key);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    deviceDataHolder2 = deviceDataHolder3;
                } catch (Throwable th35) {
                    ExceptionSafeExecutorKt.logError(th35);
                    j2 = 0;
                }
            } catch (Throwable th36) {
                ExceptionSafeExecutorKt.logError(th36);
                intProperty = 0;
            }
        } else {
            if (i3 != 1) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-60298896463235L));
                return null;
            }
            DeviceDataHolder deviceDataHolder4 = aes_key.f61c;
            DeviceDataHolder deviceDataHolder5 = aes_key.b;
            f0 f0Var2 = aes_key.f60a;
            l.b(objB);
            deviceDataHolder3 = deviceDataHolder4;
            f0Var = f0Var2;
            deviceDataHolder2 = deviceDataHolder5;
        }
        deviceDataHolder3.setAppGuidInfo((AppGuidInfo) objB);
        h2 h2Var = f0Var.y;
        g gVar2 = f0Var.f27439k;
        com.bureau.devicefingerprint.datacollectors.c cVar = f0Var.z;
        h2 h2Var2 = f0Var.y;
        n0 n0Var2 = f0Var.r;
        w1 w1Var = f0Var.N;
        h1 h1Var = f0Var.C;
        e2 e2Var = f0Var.A;
        g1 g1Var2 = f0Var.f27432d;
        c cVar2 = f0Var.R;
        x0 x0Var = f0Var.q;
        n nVar2 = f0Var.f27431c;
        z1 z1Var = f0Var.M;
        h hVar2 = f0Var.f27438j;
        WallpaperInfo wallpaperInfoA = h2Var.a();
        String string21 = Deobfuscator$devicefingerprint$Release.getString(-59667536270723L);
        try {
            string21 = h2Var2.b().length() == 0 ? Deobfuscator$devicefingerprint$Release.getString(-59671831238019L) : com.bureau.base.g.b(h2Var2.b());
        } catch (Throwable th37) {
            ExceptionSafeExecutorKt.logError(th37);
        }
        String str21 = string21;
        boolean z3 = wallpaperInfoA != null;
        String serviceName = wallpaperInfoA != null ? wallpaperInfoA.getServiceName() : null;
        if (serviceName == null) {
            serviceName = Deobfuscator$devicefingerprint$Release.getString(-59676126205315L);
        }
        String str22 = serviceName;
        String settingsActivity = wallpaperInfoA != null ? wallpaperInfoA.getSettingsActivity() : null;
        if (settingsActivity == null) {
            settingsActivity = Deobfuscator$devicefingerprint$Release.getString(-59680421172611L);
        }
        String str23 = settingsActivity;
        String packageName = wallpaperInfoA != null ? wallpaperInfoA.getPackageName() : null;
        if (packageName == null) {
            packageName = Deobfuscator$devicefingerprint$Release.getString(-59684716139907L);
        }
        deviceDataHolder2.setWallpaperInfo(new com.bureau.devicefingerprint.models.devicedataholder.WallpaperInfo(str21, z3, str22, str23, packageName));
        deviceDataHolder2.setVirtualOSDetectionInfo(new VirtualOSDetectionInfo(e2Var.a(), false, e2Var.b()));
        deviceDataHolder2.setCloningInfo(new CloningInfo(h1Var.c(), h1Var.a(), h1Var.b()));
        deviceDataHolder2.setRemoteControlDetected(in.swiggy.android.feature.logout.a.f(f0Var.D.a()));
        BureauBackendConfig bureauBackendConfig = BureauBackendConfig.INSTANCE;
        if (bureauBackendConfig.getBackendConfig().getFeatureFlags().getGpu().getEnabled()) {
            deviceDataHolder2.setGpuInfo(f0Var.G.a());
        }
        deviceDataHolder2.setRiskyAppsInstalled(f0Var.F.a());
        deviceDataHolder2.setPermissionsGranted(f0Var.H.a());
        if (bureauBackendConfig.getBackendConfig().getFeatureFlags().getSc().getEnabled()) {
            Hdi hdi = deviceDataHolder2.getHdi();
            cVar.getClass();
            hdi.setSc(com.bureau.devicefingerprint.datacollectors.c.a());
        }
        if (bureauBackendConfig.getBackendConfig().getFeatureFlags().getSkist().getEnabled()) {
            Hdi hdi2 = deviceDataHolder2.getHdi();
            cVar.getClass();
            hdi2.setKst(com.bureau.devicefingerprint.datacollectors.c.b());
        }
        try {
            Ei ei = deviceDataHolder2.getEi();
            if (ei == null) {
                ei = new Ei(null, null, null, null, 15, null);
                deviceDataHolder2.setEi(ei);
            }
            cVar2.getClass();
            ei.setQ5(Boolean.valueOf(GlobalFPID.q5()));
            ei.setQ6(Boolean.valueOf(GlobalFPID.q6()));
            ei.setQ7(Boolean.valueOf(GlobalFPID.q7()));
            ei.setQ8(Boolean.valueOf(GlobalFPID.q8()));
        } catch (Throwable th38) {
            ExceptionSafeExecutorKt.logError(th38);
        }
        if (deviceDataHolder2 instanceof MaxDeviceDataHolder) {
            MaxDeviceDataHolder maxDeviceDataHolder = (MaxDeviceDataHolder) deviceDataHolder2;
            maxDeviceDataHolder.setEncryptionStatus_(in.swiggy.android.feature.logout.a.g(f0Var.O.a()));
            DevicePersonalizationInfo devicePersonalizationInfo2 = new DevicePersonalizationInfo(null, null, null, null, null, 31, null);
            try {
                ArrayList arrayList2 = new ArrayList();
                for (String str24 : z1Var.b()) {
                    arrayList2.add(str24);
                }
                devicePersonalizationInfo = new DevicePersonalizationInfo(arrayList2, z1.a(), z1Var.c(), z1Var.d(), z1.e());
            } catch (Throwable th39) {
                ExceptionSafeExecutorKt.logError(th39);
                devicePersonalizationInfo = devicePersonalizationInfo2;
            }
            maxDeviceDataHolder.setDevicePersonalizationInfo_(devicePersonalizationInfo);
            DeviceSecurityInfo deviceSecurityInfo2 = new DeviceSecurityInfo(null, null, null, 7, null);
            try {
                HashMap map2 = new HashMap();
                w1Var.getClass();
                for (Map.Entry entry2 : w1.b().entrySet()) {
                    map2.put(entry2.getKey(), entry2.getValue());
                }
                deviceSecurityInfo = new DeviceSecurityInfo(w1Var.a(), Boolean.valueOf(w1Var.c()), map2);
            } catch (Throwable th40) {
                ExceptionSafeExecutorKt.logError(th40);
                deviceSecurityInfo = deviceSecurityInfo2;
            }
            maxDeviceDataHolder.setDeviceSecurityInfo_(deviceSecurityInfo);
            SensorsInfo sensorsInfo = new SensorsInfo(null, 1, null);
            try {
                ArrayList arrayList3 = new ArrayList();
                for (a1 a1Var : f0Var.P.a()) {
                    arrayList3.add(new SensorData(a1Var.f53a, a1Var.b));
                }
                sensorsInfo = new SensorsInfo(arrayList3);
            } catch (Throwable th41) {
                ExceptionSafeExecutorKt.logError(th41);
            }
            maxDeviceDataHolder.setSensorsInfo_(sensorsInfo);
            maxDeviceDataHolder.setTelecomBaseStationInfo_(f0Var.K.a());
            f0Var.L.getClass();
            e1.a();
            maxDeviceDataHolder.setSocialEngineeringInfo(new SocialEngineeringInfo(false));
            maxDeviceDataHolder.setWifiInfoParameters(new WifiInfoParameters(n0Var2.b(), n0Var2.c(), n0Var2.a()));
            Context context4 = f0Var.f27430a;
            gVar2.getClass();
            Pair pairA3 = g.a(context4);
            RawParameters rawParameters = deviceDataHolder2.getRawParameters();
            if (rawParameters != null) {
                MaxRawParameters.Companion companion = MaxRawParameters.INSTANCE;
                int iA = nVar2.a();
                nVar2.c();
                Float f2 = new Float(-1.0f);
                Integer numG = in.swiggy.android.feature.logout.a.g(nVar2.e());
                g1Var2.getClass();
                String strB = g1.b();
                String strC4 = g1.c();
                String str25 = (String) pairA3.b;
                String str26 = (String) pairA3.f87263a;
                String string22 = Deobfuscator$devicefingerprint$Release.getString(-59689011107203L);
                try {
                    string22 = CollectionsKt.b0(gVar2.b(), Deobfuscator$devicefingerprint$Release.getString(-59693306074499L), null, null, null, 62);
                } catch (Throwable th42) {
                    ExceptionSafeExecutorKt.logError(th42);
                }
                String str27 = string22;
                String string23 = (String) g1.a().f87263a;
                if (string23 == null) {
                    string23 = Deobfuscator$devicefingerprint$Release.getString(-59706190976387L);
                }
                String str28 = string23;
                String string24 = (String) g1.a().b;
                if (string24 == null) {
                    string24 = Deobfuscator$devicefingerprint$Release.getString(-59710485943683L);
                }
                maxRawParameters = companion.toMaxRawParameters(rawParameters, iA, f2, numG, strB, strC4, str25, str26, str27, str28, string24, x0Var.e());
            } else {
                maxRawParameters = null;
            }
            deviceDataHolder2.setRawParameters(maxRawParameters);
            BatteryInfo batteryInfo_ = deviceDataHolder2.getBatteryInfo_();
            deviceDataHolder2.setBatteryInfo_(batteryInfo_ != null ? MaxBatteryInfo.INSTANCE.toMaxBatteryInfo(batteryInfo_, nVar2.b(), in.swiggy.android.feature.logout.a.f(nVar2.d())) : null);
            ScreenInfoHolder screenInfo_ = deviceDataHolder2.getScreenInfo_();
            deviceDataHolder2.setScreenInfo_(screenInfo_ != null ? MaxScreenInfoHolder.INSTANCE.toMaxScreenInfoHolder(screenInfo_, in.swiggy.android.feature.logout.a.g(x0Var.a()), x0Var.b(), in.swiggy.android.feature.logout.a.g(x0Var.c()), in.swiggy.android.feature.logout.a.g(x0Var.d())) : null);
            SettingsInfo settingsInfo_ = deviceDataHolder2.getSettingsInfo_();
            deviceDataHolder2.setSettingsInfo_(settingsInfo_ != null ? MaxSettingsInfo.INSTANCE.toMaxSettingsInfo(settingsInfo_, hVar2.a(), hVar2.b(), hVar2.c(), hVar2.d(), hVar2.e(), hVar2.i(), hVar2.j(), hVar2.k(), hVar2.l(), hVar2.m(), hVar2.n(), hVar2.o(), hVar2.p()) : null);
            List listH2 = EmptyList.f87280a;
            try {
                listH2 = y.h(new String[]{Deobfuscator$devicefingerprint$Release.getString(-20879686620547L), Deobfuscator$devicefingerprint$Release.getString(-20892571522435L), Deobfuscator$devicefingerprint$Release.getString(-20905456424323L)});
            } catch (Throwable th43) {
                ExceptionSafeExecutorKt.logError(th43);
            }
            SystemProperties systemProperties_ = deviceDataHolder2.getSystemProperties_();
            deviceDataHolder2.setSystemProperties_(systemProperties_ != null ? MaxSystemProperties.INSTANCE.toMaxSystemProperties(systemProperties_, c(Deobfuscator$devicefingerprint$Release.getString(-59714780910979L), listH2), c(Deobfuscator$devicefingerprint$Release.getString(-59779205420419L), listH2), c(Deobfuscator$devicefingerprint$Release.getString(-59865104766339L), listH2), c(Deobfuscator$devicefingerprint$Release.getString(-59925234308483L), listH2), in.swiggy.android.feature.logout.a.f(Intrinsics.e(c(Deobfuscator$devicefingerprint$Release.getString(-60011133654403L), listH2), Deobfuscator$devicefingerprint$Release.getString(-60097033000323L))), in.swiggy.android.feature.logout.a.f(Intrinsics.e(c(Deobfuscator$devicefingerprint$Release.getString(-60105622934915L), listH2), Deobfuscator$devicefingerprint$Release.getString(-60208702150019L))), in.swiggy.android.feature.logout.a.f(Intrinsics.e(c(Deobfuscator$devicefingerprint$Release.getString(-60217292084611L), listH2), Deobfuscator$devicefingerprint$Release.getString(-60290306528643L)))) : null);
        }
        return deviceDataHolder2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:35:0x008e, B:37:0x0096, B:39:0x009c), top: B:52:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009c A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:35:0x008e, B:37:0x0096, B:39:0x009c), top: B:52:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        aes$LPT9 aes_lpt9;
        Throwable th;
        AppGuidInfo appGuidInfo;
        AppGuidInfo appGuidInfo2;
        String str;
        Object objC;
        String str2;
        if (continuationImpl instanceof aes$LPT9) {
            aes_lpt9 = (aes$LPT9) continuationImpl;
            int i2 = aes_lpt9.f57e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aes_lpt9.f57e = i2 - Integer.MIN_VALUE;
            } else {
                aes_lpt9 = new aes$LPT9(this, continuationImpl);
            }
        } else {
            aes_lpt9 = new aes$LPT9(this, continuationImpl);
        }
        Object obj = aes_lpt9.f55c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aes_lpt9.f57e;
        if (i3 != 0) {
            if (i3 == 1) {
                appGuidInfo = (AppGuidInfo) aes_lpt9.b;
                f0 f0Var = (f0) aes_lpt9.f54a;
                try {
                    l.b(obj);
                    appGuidInfo2 = appGuidInfo;
                    this = f0Var;
                    try {
                        str = (String) obj;
                        try {
                            d2 d2Var = this.Q;
                            aes_lpt9.f54a = appGuidInfo2;
                            aes_lpt9.b = str;
                            aes_lpt9.f57e = 2;
                            objC = d2Var.c(aes_lpt9);
                            if (objC != coroutineSingletons) {
                                obj = objC;
                                str2 = str;
                                if (!((Boolean) obj).booleanValue()) {
                                }
                            }
                            return coroutineSingletons;
                        } catch (Throwable th2) {
                            th = th2;
                            appGuidInfo = appGuidInfo2;
                            ExceptionSafeExecutorKt.logError(th);
                            return appGuidInfo;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                if (i3 != 2) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-60861537179011L));
                    return null;
                }
                str2 = (String) aes_lpt9.b;
                AppGuidInfo appGuidInfo3 = (AppGuidInfo) aes_lpt9.f54a;
                try {
                    l.b(obj);
                    return !((Boolean) obj).booleanValue() ? new AppGuidInfo(str2, false) : new AppGuidInfo(str2, true);
                } catch (Throwable th5) {
                    th = th5;
                    appGuidInfo = appGuidInfo3;
                }
            }
            ExceptionSafeExecutorKt.logError(th);
            return appGuidInfo;
        }
        l.b(obj);
        AppGuidInfo appGuidInfo4 = new AppGuidInfo(Deobfuscator$devicefingerprint$Release.getString(-60857242211715L), false);
        try {
            d2 d2Var2 = this.Q;
            aes_lpt9.f54a = this;
            aes_lpt9.b = appGuidInfo4;
            aes_lpt9.f57e = 1;
            Object objE = d2Var2.e(aes_lpt9);
            if (objE != coroutineSingletons) {
                appGuidInfo2 = appGuidInfo4;
                obj = objE;
                str = (String) obj;
                d2 d2Var3 = this.Q;
                aes_lpt9.f54a = appGuidInfo2;
                aes_lpt9.b = str;
                aes_lpt9.f57e = 2;
                objC = d2Var3.c(aes_lpt9);
                if (objC != coroutineSingletons) {
                    obj = objC;
                    str2 = str;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            return coroutineSingletons;
        } catch (Throwable th6) {
            th = th6;
            appGuidInfo = appGuidInfo4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        aes$a0b1c2 aes_a0b1c2;
        if (continuationImpl instanceof aes$a0b1c2) {
            aes_a0b1c2 = (aes$a0b1c2) continuationImpl;
            int i2 = aes_a0b1c2.f59c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aes_a0b1c2.f59c = i2 - Integer.MIN_VALUE;
            } else {
                aes_a0b1c2 = new aes$a0b1c2(this, continuationImpl);
            }
        } else {
            aes_a0b1c2 = new aes$a0b1c2(this, continuationImpl);
        }
        Object objA = aes_a0b1c2.f58a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aes_a0b1c2.f59c;
        if (i3 == 0) {
            l.b(objA);
            aes_a0b1c2.f59c = 1;
            objA = this.f27436h.a(aes_a0b1c2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-60651083781507L));
                return null;
            }
            l.b(objA);
        }
        AppSetId appSetId = (AppSetId) objA;
        return new AppSetId(appSetId.getAppSetId(), appSetId.getAppSetScope());
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:106:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01de  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f3 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:114:0x0206  */
    /* JADX WARN: Code duplicated, block: B:115:0x0208  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0100 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0106 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0116 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0126 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0132 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0172 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:87:0x017b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ba A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #3 {all -> 0x009b, blocks: (B:93:0x0193, B:99:0x01ba, B:108:0x01df, B:110:0x01f3, B:112:0x01fe, B:116:0x0209, B:103:0x01d5, B:97:0x01b4, B:29:0x0098, B:35:0x00a3, B:37:0x00a9, B:39:0x00af, B:41:0x00b5, B:43:0x00bc, B:46:0x00c4, B:49:0x00cc, B:52:0x00d8, B:55:0x00e0, B:58:0x00ed, B:60:0x00f3, B:63:0x0100, B:65:0x0106, B:68:0x010e, B:71:0x0116, B:73:0x011c, B:79:0x0132, B:82:0x0141, B:84:0x0172, B:89:0x017d, B:77:0x0126, B:24:0x0076, B:26:0x007e, B:94:0x019e, B:100:0x01bf), top: B:126:0x0076, inners: #1, #2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    public final Object e(ContinuationImpl continuationImpl) {
        aes$while aes_while;
        LocationInfo locationInfo;
        Object objB;
        Location locationC;
        LocationInfoHolder locationInfoHolder;
        f0 f0Var;
        boolean z;
        Object objE;
        int i2;
        boolean zE;
        boolean z2;
        boolean zF;
        boolean z3;
        boolean zE2;
        Address address;
        double altitude;
        double latitude;
        double longitude;
        float accuracy;
        float accuracy2;
        String string;
        String string2;
        String adminArea;
        float speed;
        float bearing;
        String string3;
        long elapsedRealtimeNanos;
        LocationInfoHolder locationInfoHolder2;
        f0 f0Var2 = this;
        if (continuationImpl instanceof aes$while) {
            aes_while = (aes$while) continuationImpl;
            int i3 = aes_while.f76g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aes_while.f76g = i3 - Integer.MIN_VALUE;
            } else {
                aes_while = new aes$while(f0Var2, continuationImpl);
            }
        } else {
            aes_while = new aes$while(f0Var2, continuationImpl);
        }
        aes$while aes_while2 = aes_while;
        Object obj = aes_while2.f74e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r3 = aes_while2.f76g;
        if (r3 != 0) {
            try {
                if (r3 == 1) {
                    Location location = (Location) aes_while2.f72c;
                    LocationInfo locationInfo2 = aes_while2.b;
                    f0 f0Var3 = aes_while2.f71a;
                    l.b(obj);
                    locationInfo = locationInfo2;
                    objB = obj;
                    locationC = location;
                    f0Var2 = f0Var3;
                } else {
                    if (r3 != 2) {
                        e.f(Deobfuscator$devicefingerprint$Release.getString(-61368343319939L));
                        return null;
                    }
                    int i4 = aes_while2.f73d;
                    LocationInfoHolder locationInfoHolder3 = (LocationInfoHolder) aes_while2.f72c;
                    LocationInfo locationInfo3 = aes_while2.b;
                    f0 f0Var4 = aes_while2.f71a;
                    l.b(obj);
                    locationInfoHolder = locationInfoHolder3;
                    locationInfo = locationInfo3;
                    f0Var = f0Var4;
                    z = true;
                    objE = obj;
                    i2 = i4;
                }
                Boolean bool = (Boolean) objE;
                bool.getClass();
                f fVar = f0Var.I;
                fVar.getClass();
                try {
                    in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar = b2.z;
                    Context context = fVar.f15728a;
                    String string4 = Deobfuscator$devicefingerprint$Release.getString(-44166999299459L);
                    aVar.getClass();
                    zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context, string4);
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    zE = false;
                }
                if (zE) {
                    z2 = z;
                } else {
                    f fVar2 = f0Var.I;
                    fVar2.getClass();
                    try {
                        in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar2 = b2.z;
                        Context context2 = fVar2.f15728a;
                        String string5 = Deobfuscator$devicefingerprint$Release.getString(-44338797991299L);
                        aVar2.getClass();
                        zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context2, string5);
                    } catch (Throwable th2) {
                        ExceptionSafeExecutorKt.logError(th2);
                        zE2 = false;
                    }
                    if (zE2) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                }
                if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getImldth().getEnabled()) {
                    f0Var.I.getClass();
                    zF = f.f();
                } else {
                    zF = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (i2 != 0) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                return new LocationInfo(locationInfoHolder, bool, boolValueOf, Boolean.valueOf(z3), Boolean.valueOf(zF));
            } catch (Throwable th3) {
                th = th3;
                ExceptionSafeExecutorKt.logError(th);
                return r3;
            }
        }
        l.b(obj);
        locationInfo = new LocationInfo(null, null, null, null, null, 31, null);
        try {
            locationC = f0Var2.I.c();
            if (locationC != null) {
                f fVar3 = f0Var2.I;
                double latitude2 = locationC.getLatitude();
                double longitude2 = locationC.getLongitude();
                aes_while2.f71a = f0Var2;
                aes_while2.b = locationInfo;
                aes_while2.f72c = locationC;
                aes_while2.f76g = 1;
                objB = fVar3.b(latitude2, longitude2, aes_while2);
                if (objB == coroutineSingletons) {
                }
            } else {
                address = null;
                altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                if (locationC != null) {
                    latitude = locationC.getLatitude();
                } else {
                    latitude = 0.0d;
                }
                String strValueOf = String.valueOf(latitude);
                if (locationC != null) {
                    longitude = locationC.getLongitude();
                } else {
                    longitude = 0.0d;
                }
                String strValueOf2 = String.valueOf(longitude);
                accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (locationC != null) {
                    accuracy2 = locationC.getAccuracy();
                } else {
                    accuracy2 = 0.0f;
                }
                if (address != null) {
                    string = address.getLocality();
                } else {
                    string = null;
                }
                if (string == null) {
                    string = Deobfuscator$devicefingerprint$Release.getString(-61351163450755L);
                }
                String str = string;
                if (address != null) {
                    string2 = address.getCountryName();
                } else {
                    string2 = null;
                }
                if (string2 == null) {
                    string2 = Deobfuscator$devicefingerprint$Release.getString(-61355458418051L);
                }
                String str2 = string2;
                adminArea = address != null ? address.getAdminArea() : null;
                if (adminArea == null) {
                    adminArea = Deobfuscator$devicefingerprint$Release.getString(-61359753385347L);
                }
                String str3 = adminArea;
                if (locationC != null) {
                    altitude = locationC.getAltitude();
                }
                if (locationC != null) {
                    speed = locationC.getSpeed();
                } else {
                    speed = 0.0f;
                }
                if (locationC != null) {
                    bearing = locationC.getBearing();
                } else {
                    bearing = 0.0f;
                }
                if (locationC != null) {
                    accuracy = locationC.getAccuracy();
                }
                if (locationC != null || (string3 = locationC.getProvider()) == null) {
                    string3 = Deobfuscator$devicefingerprint$Release.getString(-61364048352643L);
                }
                String str4 = string3;
                if (locationC != null) {
                    elapsedRealtimeNanos = locationC.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                } else {
                    elapsedRealtimeNanos = 0;
                }
                locationInfoHolder2 = new LocationInfoHolder(str, strValueOf, strValueOf2, new Float(accuracy2), str2, str3, new Double(altitude), new Float(accuracy), str4, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                if (locationC != null) {
                    z = true;
                    i2 = androidx.compose.ui.contentcapture.b.f(locationC) ? 1 : 0;
                    f fVar4 = f0Var2.I;
                    aes_while2.f71a = f0Var2;
                    aes_while2.b = locationInfo;
                    aes_while2.f72c = locationInfoHolder2;
                    aes_while2.f73d = i2;
                    aes_while2.f76g = 2;
                    objE = fVar4.e();
                    if (objE != coroutineSingletons) {
                        f0Var = f0Var2;
                        locationInfoHolder = locationInfoHolder2;
                        Boolean bool2 = (Boolean) objE;
                        bool2.getClass();
                        f fVar5 = f0Var.I;
                        fVar5.getClass();
                        in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar3 = b2.z;
                        Context context3 = fVar5.f15728a;
                        String string6 = Deobfuscator$devicefingerprint$Release.getString(-44166999299459L);
                        aVar3.getClass();
                        zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context3, string6);
                        if (zE) {
                            f fVar6 = f0Var.I;
                            fVar6.getClass();
                            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar4 = b2.z;
                            Context context4 = fVar6.f15728a;
                            String string7 = Deobfuscator$devicefingerprint$Release.getString(-44338797991299L);
                            aVar4.getClass();
                            zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context4, string7);
                            if (zE2) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = z;
                        }
                        if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getImldth().getEnabled()) {
                            f0Var.I.getClass();
                            zF = f.f();
                        } else {
                            zF = false;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z2);
                        if (i2 != 0) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        return new LocationInfo(locationInfoHolder, bool2, boolValueOf2, Boolean.valueOf(z3), Boolean.valueOf(zF));
                    }
                } else {
                    z = true;
                }
                f fVar7 = f0Var2.I;
                aes_while2.f71a = f0Var2;
                aes_while2.b = locationInfo;
                aes_while2.f72c = locationInfoHolder2;
                aes_while2.f73d = i2;
                aes_while2.f76g = 2;
                objE = fVar7.e();
                if (objE != coroutineSingletons) {
                    f0Var = f0Var2;
                    locationInfoHolder = locationInfoHolder2;
                    Boolean bool3 = (Boolean) objE;
                    bool3.getClass();
                    f fVar8 = f0Var.I;
                    fVar8.getClass();
                    in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar5 = b2.z;
                    Context context5 = fVar8.f15728a;
                    String string8 = Deobfuscator$devicefingerprint$Release.getString(-44166999299459L);
                    aVar5.getClass();
                    zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context5, string8);
                    if (zE) {
                        f fVar9 = f0Var.I;
                        fVar9.getClass();
                        in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar6 = b2.z;
                        Context context6 = fVar9.f15728a;
                        String string9 = Deobfuscator$devicefingerprint$Release.getString(-44338797991299L);
                        aVar6.getClass();
                        zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context6, string9);
                        if (zE2) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = z;
                    }
                    if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getImldth().getEnabled()) {
                        f0Var.I.getClass();
                        zF = f.f();
                    } else {
                        zF = false;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    if (i2 != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    return new LocationInfo(locationInfoHolder, bool3, boolValueOf3, Boolean.valueOf(z3), Boolean.valueOf(zF));
                }
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            th = th4;
            r3 = locationInfo;
            ExceptionSafeExecutorKt.logError(th);
            return r3;
        }
        address = (Address) objB;
        altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (locationC != null) {
            latitude = locationC.getLatitude();
        } else {
            latitude = 0.0d;
        }
        String strValueOf3 = String.valueOf(latitude);
        if (locationC != null) {
            longitude = locationC.getLongitude();
        } else {
            longitude = 0.0d;
        }
        String strValueOf4 = String.valueOf(longitude);
        accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (locationC != null) {
            accuracy2 = locationC.getAccuracy();
        } else {
            accuracy2 = 0.0f;
        }
        if (address != null) {
            string = address.getLocality();
        } else {
            string = null;
        }
        if (string == null) {
            string = Deobfuscator$devicefingerprint$Release.getString(-61351163450755L);
        }
        String str5 = string;
        if (address != null) {
            string2 = address.getCountryName();
        } else {
            string2 = null;
        }
        if (string2 == null) {
            string2 = Deobfuscator$devicefingerprint$Release.getString(-61355458418051L);
        }
        String str6 = string2;
        if (address != null) {
        }
        if (adminArea == null) {
            adminArea = Deobfuscator$devicefingerprint$Release.getString(-61359753385347L);
        }
        String str7 = adminArea;
        if (locationC != null) {
            altitude = locationC.getAltitude();
        }
        if (locationC != null) {
            speed = locationC.getSpeed();
        } else {
            speed = 0.0f;
        }
        if (locationC != null) {
            bearing = locationC.getBearing();
        } else {
            bearing = 0.0f;
        }
        if (locationC != null) {
            accuracy = locationC.getAccuracy();
        }
        if (locationC != null) {
            string3 = Deobfuscator$devicefingerprint$Release.getString(-61364048352643L);
        } else {
            string3 = Deobfuscator$devicefingerprint$Release.getString(-61364048352643L);
        }
        String str8 = string3;
        if (locationC != null) {
            elapsedRealtimeNanos = locationC.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
        } else {
            elapsedRealtimeNanos = 0;
        }
        locationInfoHolder2 = new LocationInfoHolder(str5, strValueOf3, strValueOf4, new Float(accuracy2), str6, str7, new Double(altitude), new Float(accuracy), str8, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
        if (locationC != null) {
            z = true;
            if (androidx.compose.ui.contentcapture.b.f(locationC)) {
            }
            f fVar10 = f0Var2.I;
            aes_while2.f71a = f0Var2;
            aes_while2.b = locationInfo;
            aes_while2.f72c = locationInfoHolder2;
            aes_while2.f73d = i2;
            aes_while2.f76g = 2;
            objE = fVar10.e();
            if (objE != coroutineSingletons) {
                f0Var = f0Var2;
                locationInfoHolder = locationInfoHolder2;
                Boolean bool4 = (Boolean) objE;
                bool4.getClass();
                f fVar11 = f0Var.I;
                fVar11.getClass();
                in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar7 = b2.z;
                Context context7 = fVar11.f15728a;
                String string10 = Deobfuscator$devicefingerprint$Release.getString(-44166999299459L);
                aVar7.getClass();
                zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context7, string10);
                if (zE) {
                    f fVar12 = f0Var.I;
                    fVar12.getClass();
                    in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar8 = b2.z;
                    Context context8 = fVar12.f15728a;
                    String string11 = Deobfuscator$devicefingerprint$Release.getString(-44338797991299L);
                    aVar8.getClass();
                    zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context8, string11);
                    if (zE2) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = z;
                }
                if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getImldth().getEnabled()) {
                    f0Var.I.getClass();
                    zF = f.f();
                } else {
                    zF = false;
                }
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                if (i2 != 0) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                return new LocationInfo(locationInfoHolder, bool4, boolValueOf4, Boolean.valueOf(z3), Boolean.valueOf(zF));
            }
            return coroutineSingletons;
        }
        z = true;
        f fVar13 = f0Var2.I;
        aes_while2.f71a = f0Var2;
        aes_while2.b = locationInfo;
        aes_while2.f72c = locationInfoHolder2;
        aes_while2.f73d = i2;
        aes_while2.f76g = 2;
        objE = fVar13.e();
        if (objE != coroutineSingletons) {
            f0Var = f0Var2;
            locationInfoHolder = locationInfoHolder2;
            Boolean bool5 = (Boolean) objE;
            bool5.getClass();
            f fVar14 = f0Var.I;
            fVar14.getClass();
            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar9 = b2.z;
            Context context9 = fVar14.f15728a;
            String string12 = Deobfuscator$devicefingerprint$Release.getString(-44166999299459L);
            aVar9.getClass();
            zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context9, string12);
            if (zE) {
                f fVar15 = f0Var.I;
                fVar15.getClass();
                in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar10 = b2.z;
                Context context10 = fVar15.f15728a;
                String string13 = Deobfuscator$devicefingerprint$Release.getString(-44338797991299L);
                aVar10.getClass();
                zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context10, string13);
                if (zE2) {
                    z2 = z;
                } else {
                    z2 = false;
                }
            } else {
                z2 = z;
            }
            if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getImldth().getEnabled()) {
                f0Var.I.getClass();
                zF = f.f();
            } else {
                zF = false;
            }
            Boolean boolValueOf5 = Boolean.valueOf(z2);
            if (i2 != 0) {
                z3 = z;
            } else {
                z3 = false;
            }
            return new LocationInfo(locationInfoHolder, bool5, boolValueOf5, Boolean.valueOf(z3), Boolean.valueOf(zF));
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017a A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0184  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b9 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fa A[Catch: all -> 0x021a, TRY_LEAVE, TryCatch #3 {all -> 0x021a, blocks: (B:112:0x01da, B:118:0x01fa, B:131:0x021e, B:135:0x0228, B:122:0x020e, B:116:0x01f4, B:113:0x01e5, B:119:0x01ff), top: B:146:0x01da, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0214  */
    /* JADX WARN: Code duplicated, block: B:125:0x0215  */
    /* JADX WARN: Code duplicated, block: B:130:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0226  */
    /* JADX WARN: Code duplicated, block: B:134:0x0227  */
    /* JADX WARN: Code duplicated, block: B:150:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0103 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0108  */
    /* JADX WARN: Code duplicated, block: B:67:0x010b A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0120 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x0128 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0135 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x013b A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0148 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x014e A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0153  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x015b  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0164 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x016e A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x003d, B:23:0x005f, B:50:0x00dc, B:56:0x00ea, B:58:0x00f0, B:60:0x00f6, B:62:0x00fc, B:64:0x0103, B:67:0x010b, B:70:0x0113, B:73:0x0120, B:76:0x0128, B:79:0x0135, B:81:0x013b, B:84:0x0148, B:86:0x014e, B:89:0x0156, B:92:0x015e, B:94:0x0164, B:100:0x017a, B:102:0x0186, B:104:0x01b9, B:108:0x01c2, B:98:0x016e, B:26:0x0068, B:41:0x00ad, B:43:0x00b1, B:29:0x0070, B:36:0x0099, B:38:0x009d), top: B:145:0x0029 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final Object f(ContinuationImpl continuationImpl) {
        aes$public aes_public;
        LocationInfo locationInfo;
        Location locationA;
        f0 f0Var;
        Location location;
        LocationInfo locationInfo2;
        Object objC;
        LocationInfo locationInfo3;
        f0 f0Var2;
        Address address;
        double altitude;
        double latitude;
        double longitude;
        float accuracy;
        float accuracy2;
        String string;
        String string2;
        String adminArea;
        float speed;
        float bearing;
        String string3;
        long elapsedRealtimeNanos;
        LocationInfoHolder locationInfoHolder;
        int i2;
        Object objH;
        int i3;
        Object obj;
        LocationInfo locationInfo4;
        LocationInfoHolder locationInfoHolder2;
        boolean zE;
        boolean z;
        boolean zE2;
        f0 f0Var3 = this;
        if (continuationImpl instanceof aes$public) {
            aes_public = (aes$public) continuationImpl;
            int i4 = aes_public.f70g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aes_public.f70g = i4 - Integer.MIN_VALUE;
            } else {
                aes_public = new aes$public(f0Var3, continuationImpl);
            }
        } else {
            aes_public = new aes$public(f0Var3, continuationImpl);
        }
        aes$public aes_public2 = aes_public;
        Object objD = aes_public2.f68e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r3 = aes_public2.f70g;
        boolean z2 = true;
        try {
            if (r3 == 0) {
                l.b(objD);
                LocationInfo locationInfo5 = new LocationInfo(null, null, null, null, null, 31, null);
                try {
                    r1 r1Var = f0Var3.J;
                    aes_public2.f65a = f0Var3;
                    aes_public2.b = locationInfo5;
                    aes_public2.f70g = 1;
                    objD = r1Var.d(aes_public2);
                    if (objD != coroutineSingletons) {
                        locationInfo = locationInfo5;
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    th = th;
                    r3 = locationInfo5;
                    ExceptionSafeExecutorKt.logError(th);
                    return r3;
                }
            }
            if (r3 == 1) {
                locationInfo = aes_public2.b;
                f0Var3 = aes_public2.f65a;
                l.b(objD);
            } else {
                if (r3 == 2) {
                    locationInfo = aes_public2.b;
                    f0Var3 = aes_public2.f65a;
                    l.b(objD);
                    locationA = (Location) objD;
                    if (locationA == null) {
                        locationA = f0Var3.J.a();
                    }
                    f0Var = f0Var3;
                    location = locationA;
                    locationInfo2 = locationInfo;
                    if (location != null) {
                        try {
                            r1 r1Var2 = f0Var.J;
                            double latitude2 = location.getLatitude();
                            double longitude2 = location.getLongitude();
                            aes_public2.f65a = f0Var;
                            aes_public2.b = locationInfo2;
                            aes_public2.f66c = location;
                            aes_public2.f70g = 3;
                            objC = r1Var2.c(latitude2, longitude2, aes_public2);
                            if (objC != coroutineSingletons) {
                                locationInfo3 = locationInfo2;
                                objD = objC;
                                f0Var2 = f0Var;
                                address = (Address) objD;
                                altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                if (location != null) {
                                    latitude = location.getLatitude();
                                } else {
                                    latitude = 0.0d;
                                }
                                String strValueOf = String.valueOf(latitude);
                                if (location != null) {
                                    longitude = location.getLongitude();
                                } else {
                                    longitude = 0.0d;
                                }
                                String strValueOf2 = String.valueOf(longitude);
                                accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                if (location != null) {
                                    accuracy2 = location.getAccuracy();
                                } else {
                                    accuracy2 = 0.0f;
                                }
                                if (address != null) {
                                    string = address.getLocality();
                                } else {
                                    string = null;
                                }
                                if (string == null) {
                                    string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                                }
                                String str = string;
                                if (address != null) {
                                    string2 = address.getCountryName();
                                } else {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                    string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                                }
                                String str2 = string2;
                                if (address != null) {
                                }
                                if (adminArea == null) {
                                    adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                                }
                                String str3 = adminArea;
                                if (location != null) {
                                    altitude = location.getAltitude();
                                }
                                if (location != null) {
                                    speed = location.getSpeed();
                                } else {
                                    speed = 0.0f;
                                }
                                if (location != null) {
                                    bearing = location.getBearing();
                                } else {
                                    bearing = 0.0f;
                                }
                                if (location != null) {
                                    accuracy = location.getAccuracy();
                                }
                                if (location != null) {
                                    string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                                } else {
                                    string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                                }
                                String str4 = string3;
                                if (location != null) {
                                    elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                                } else {
                                    elapsedRealtimeNanos = 0;
                                }
                                locationInfoHolder = new LocationInfoHolder(str, strValueOf, strValueOf2, new Float(accuracy2), str2, str3, new Double(altitude), new Float(accuracy), str4, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                                if (location == null) {
                                    i2 = 0;
                                } else {
                                    i2 = 0;
                                }
                                r1 r1Var3 = f0Var2.J;
                                aes_public2.f65a = f0Var2;
                                aes_public2.b = locationInfo3;
                                aes_public2.f66c = locationInfoHolder;
                                aes_public2.f67d = i2;
                                aes_public2.f70g = 4;
                                objH = r1Var3.h(aes_public2);
                                if (objH != coroutineSingletons) {
                                    i3 = i2;
                                    obj = objH;
                                    locationInfo4 = locationInfo3;
                                    locationInfoHolder2 = locationInfoHolder;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r3 = locationInfo2;
                            ExceptionSafeExecutorKt.logError(th);
                            return r3;
                        }
                    } else {
                        locationInfo3 = locationInfo2;
                        address = null;
                        f0Var2 = f0Var;
                        altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        if (location != null) {
                            latitude = location.getLatitude();
                        } else {
                            latitude = 0.0d;
                        }
                        String strValueOf3 = String.valueOf(latitude);
                        if (location != null) {
                            longitude = location.getLongitude();
                        } else {
                            longitude = 0.0d;
                        }
                        String strValueOf4 = String.valueOf(longitude);
                        accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (location != null) {
                            accuracy2 = location.getAccuracy();
                        } else {
                            accuracy2 = 0.0f;
                        }
                        if (address != null) {
                            string = address.getLocality();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                        }
                        String str5 = string;
                        if (address != null) {
                            string2 = address.getCountryName();
                        } else {
                            string2 = null;
                        }
                        if (string2 == null) {
                            string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                        }
                        String str6 = string2;
                        if (address != null) {
                        }
                        if (adminArea == null) {
                            adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                        }
                        String str7 = adminArea;
                        if (location != null) {
                            altitude = location.getAltitude();
                        }
                        if (location != null) {
                            speed = location.getSpeed();
                        } else {
                            speed = 0.0f;
                        }
                        if (location != null) {
                            bearing = location.getBearing();
                        } else {
                            bearing = 0.0f;
                        }
                        if (location != null) {
                            accuracy = location.getAccuracy();
                        }
                        if (location != null) {
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                        } else {
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                        }
                        String str8 = string3;
                        if (location != null) {
                            elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                        } else {
                            elapsedRealtimeNanos = 0;
                        }
                        locationInfoHolder = new LocationInfoHolder(str5, strValueOf3, strValueOf4, new Float(accuracy2), str6, str7, new Double(altitude), new Float(accuracy), str8, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                        if (location == null) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                        }
                        r1 r1Var4 = f0Var2.J;
                        aes_public2.f65a = f0Var2;
                        aes_public2.b = locationInfo3;
                        aes_public2.f66c = locationInfoHolder;
                        aes_public2.f67d = i2;
                        aes_public2.f70g = 4;
                        objH = r1Var4.h(aes_public2);
                        if (objH != coroutineSingletons) {
                            i3 = i2;
                            obj = objH;
                            locationInfo4 = locationInfo3;
                            locationInfoHolder2 = locationInfoHolder;
                        }
                    }
                    return coroutineSingletons;
                }
                if (r3 == 3) {
                    location = (Location) aes_public2.f66c;
                    locationInfo3 = aes_public2.b;
                    f0Var2 = aes_public2.f65a;
                    l.b(objD);
                    address = (Address) objD;
                    altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (location != null) {
                        latitude = location.getLatitude();
                    } else {
                        latitude = 0.0d;
                    }
                    String strValueOf5 = String.valueOf(latitude);
                    if (location != null) {
                        longitude = location.getLongitude();
                    } else {
                        longitude = 0.0d;
                    }
                    String strValueOf6 = String.valueOf(longitude);
                    accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (location != null) {
                        accuracy2 = location.getAccuracy();
                    } else {
                        accuracy2 = 0.0f;
                    }
                    if (address != null) {
                        string = address.getLocality();
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                    }
                    String str9 = string;
                    if (address != null) {
                        string2 = address.getCountryName();
                    } else {
                        string2 = null;
                    }
                    if (string2 == null) {
                        string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                    }
                    String str10 = string2;
                    adminArea = address != null ? address.getAdminArea() : null;
                    if (adminArea == null) {
                        adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                    }
                    String str11 = adminArea;
                    if (location != null) {
                        altitude = location.getAltitude();
                    }
                    if (location != null) {
                        speed = location.getSpeed();
                    } else {
                        speed = 0.0f;
                    }
                    if (location != null) {
                        bearing = location.getBearing();
                    } else {
                        bearing = 0.0f;
                    }
                    if (location != null) {
                        accuracy = location.getAccuracy();
                    }
                    if (location != null || (string3 = location.getProvider()) == null) {
                        string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                    }
                    String str12 = string3;
                    if (location != null) {
                        elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                    } else {
                        elapsedRealtimeNanos = 0;
                    }
                    locationInfoHolder = new LocationInfoHolder(str9, strValueOf5, strValueOf6, new Float(accuracy2), str10, str11, new Double(altitude), new Float(accuracy), str12, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                    if (location == null && androidx.compose.ui.contentcapture.b.f(location)) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    r1 r1Var5 = f0Var2.J;
                    aes_public2.f65a = f0Var2;
                    aes_public2.b = locationInfo3;
                    aes_public2.f66c = locationInfoHolder;
                    aes_public2.f67d = i2;
                    aes_public2.f70g = 4;
                    objH = r1Var5.h(aes_public2);
                    if (objH != coroutineSingletons) {
                        i3 = i2;
                        obj = objH;
                        locationInfo4 = locationInfo3;
                        locationInfoHolder2 = locationInfoHolder;
                    }
                    return coroutineSingletons;
                }
                if (r3 != 4) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-61591681619331L));
                    return null;
                }
                int i5 = aes_public2.f67d;
                LocationInfoHolder locationInfoHolder3 = (LocationInfoHolder) aes_public2.f66c;
                LocationInfo locationInfo6 = aes_public2.b;
                f0Var2 = aes_public2.f65a;
                l.b(objD);
                i3 = i5;
                obj = objD;
                locationInfo4 = locationInfo6;
                locationInfoHolder2 = locationInfoHolder3;
            }
            try {
                Boolean bool = (Boolean) obj;
                bool.getClass();
                r1 r1Var6 = f0Var2.J;
                r1Var6.getClass();
                try {
                    in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar = b2.z;
                    Context context = r1Var6.f90944a;
                    aVar.getClass();
                    zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context, "android.permission.ACCESS_FINE_LOCATION");
                } catch (Throwable th3) {
                    ExceptionSafeExecutorKt.logError(th3);
                    zE = false;
                }
                if (zE) {
                    z = true;
                } else {
                    r1 r1Var7 = f0Var2.J;
                    r1Var7.getClass();
                    try {
                        in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar2 = b2.z;
                        Context context2 = r1Var7.f90944a;
                        aVar2.getClass();
                        zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context2, "android.permission.ACCESS_COARSE_LOCATION");
                    } catch (Throwable th4) {
                        ExceptionSafeExecutorKt.logError(th4);
                        zE2 = false;
                    }
                    if (zE2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (i3 == 0) {
                    z2 = false;
                }
                return new LocationInfo(locationInfoHolder2, bool, boolValueOf, Boolean.valueOf(z2), null, 16, null);
            } catch (Throwable th5) {
                th = th5;
                r3 = locationInfo4;
                ExceptionSafeExecutorKt.logError(th);
                return r3;
            }
            locationA = (Location) objD;
            if (locationA == null) {
                r1 r1Var8 = f0Var3.J;
                aes_public2.f65a = f0Var3;
                aes_public2.b = locationInfo;
                aes_public2.f70g = 2;
                objD = r1Var8.g(aes_public2);
                if (objD != coroutineSingletons) {
                    locationA = (Location) objD;
                    if (locationA == null) {
                        locationA = f0Var3.J.a();
                    }
                    f0Var = f0Var3;
                    location = locationA;
                    locationInfo2 = locationInfo;
                    if (location != null) {
                        r1 r1Var9 = f0Var.J;
                        double latitude3 = location.getLatitude();
                        double longitude3 = location.getLongitude();
                        aes_public2.f65a = f0Var;
                        aes_public2.b = locationInfo2;
                        aes_public2.f66c = location;
                        aes_public2.f70g = 3;
                        objC = r1Var9.c(latitude3, longitude3, aes_public2);
                        if (objC != coroutineSingletons) {
                            locationInfo3 = locationInfo2;
                            objD = objC;
                            f0Var2 = f0Var;
                            address = (Address) objD;
                            altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                            if (location != null) {
                                latitude = location.getLatitude();
                            } else {
                                latitude = 0.0d;
                            }
                            String strValueOf7 = String.valueOf(latitude);
                            if (location != null) {
                                longitude = location.getLongitude();
                            } else {
                                longitude = 0.0d;
                            }
                            String strValueOf8 = String.valueOf(longitude);
                            accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (location != null) {
                                accuracy2 = location.getAccuracy();
                            } else {
                                accuracy2 = 0.0f;
                            }
                            if (address != null) {
                                string = address.getLocality();
                            } else {
                                string = null;
                            }
                            if (string == null) {
                                string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                            }
                            String str13 = string;
                            if (address != null) {
                                string2 = address.getCountryName();
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                                string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                            }
                            String str14 = string2;
                            if (address != null) {
                            }
                            if (adminArea == null) {
                                adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                            }
                            String str15 = adminArea;
                            if (location != null) {
                                altitude = location.getAltitude();
                            }
                            if (location != null) {
                                speed = location.getSpeed();
                            } else {
                                speed = 0.0f;
                            }
                            if (location != null) {
                                bearing = location.getBearing();
                            } else {
                                bearing = 0.0f;
                            }
                            if (location != null) {
                                accuracy = location.getAccuracy();
                            }
                            if (location != null) {
                                string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                            } else {
                                string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                            }
                            String str16 = string3;
                            if (location != null) {
                                elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                            } else {
                                elapsedRealtimeNanos = 0;
                            }
                            locationInfoHolder = new LocationInfoHolder(str13, strValueOf7, strValueOf8, new Float(accuracy2), str14, str15, new Double(altitude), new Float(accuracy), str16, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                            if (location == null) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                            }
                            r1 r1Var10 = f0Var2.J;
                            aes_public2.f65a = f0Var2;
                            aes_public2.b = locationInfo3;
                            aes_public2.f66c = locationInfoHolder;
                            aes_public2.f67d = i2;
                            aes_public2.f70g = 4;
                            objH = r1Var10.h(aes_public2);
                            if (objH != coroutineSingletons) {
                                i3 = i2;
                                obj = objH;
                                locationInfo4 = locationInfo3;
                                locationInfoHolder2 = locationInfoHolder;
                                Boolean bool2 = (Boolean) obj;
                                bool2.getClass();
                                r1 r1Var11 = f0Var2.J;
                                r1Var11.getClass();
                                in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar3 = b2.z;
                                Context context3 = r1Var11.f90944a;
                                aVar3.getClass();
                                zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context3, "android.permission.ACCESS_FINE_LOCATION");
                                if (zE) {
                                    r1 r1Var12 = f0Var2.J;
                                    r1Var12.getClass();
                                    in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar4 = b2.z;
                                    Context context4 = r1Var12.f90944a;
                                    aVar4.getClass();
                                    zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context4, "android.permission.ACCESS_COARSE_LOCATION");
                                    if (zE2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                                Boolean boolValueOf2 = Boolean.valueOf(z);
                                if (i3 == 0) {
                                    z2 = false;
                                }
                                return new LocationInfo(locationInfoHolder2, bool2, boolValueOf2, Boolean.valueOf(z2), null, 16, null);
                            }
                        }
                    } else {
                        locationInfo3 = locationInfo2;
                        address = null;
                        f0Var2 = f0Var;
                        altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        if (location != null) {
                            latitude = location.getLatitude();
                        } else {
                            latitude = 0.0d;
                        }
                        String strValueOf9 = String.valueOf(latitude);
                        if (location != null) {
                            longitude = location.getLongitude();
                        } else {
                            longitude = 0.0d;
                        }
                        String strValueOf10 = String.valueOf(longitude);
                        accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (location != null) {
                            accuracy2 = location.getAccuracy();
                        } else {
                            accuracy2 = 0.0f;
                        }
                        if (address != null) {
                            string = address.getLocality();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                        }
                        String str17 = string;
                        if (address != null) {
                            string2 = address.getCountryName();
                        } else {
                            string2 = null;
                        }
                        if (string2 == null) {
                            string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                        }
                        String str18 = string2;
                        if (address != null) {
                        }
                        if (adminArea == null) {
                            adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                        }
                        String str19 = adminArea;
                        if (location != null) {
                            altitude = location.getAltitude();
                        }
                        if (location != null) {
                            speed = location.getSpeed();
                        } else {
                            speed = 0.0f;
                        }
                        if (location != null) {
                            bearing = location.getBearing();
                        } else {
                            bearing = 0.0f;
                        }
                        if (location != null) {
                            accuracy = location.getAccuracy();
                        }
                        if (location != null) {
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                        } else {
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                        }
                        String str110 = string3;
                        if (location != null) {
                            elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                        } else {
                            elapsedRealtimeNanos = 0;
                        }
                        locationInfoHolder = new LocationInfoHolder(str17, strValueOf9, strValueOf10, new Float(accuracy2), str18, str19, new Double(altitude), new Float(accuracy), str110, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                        if (location == null) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                        }
                        r1 r1Var13 = f0Var2.J;
                        aes_public2.f65a = f0Var2;
                        aes_public2.b = locationInfo3;
                        aes_public2.f66c = locationInfoHolder;
                        aes_public2.f67d = i2;
                        aes_public2.f70g = 4;
                        objH = r1Var13.h(aes_public2);
                        if (objH != coroutineSingletons) {
                            i3 = i2;
                            obj = objH;
                            locationInfo4 = locationInfo3;
                            locationInfoHolder2 = locationInfoHolder;
                            Boolean bool3 = (Boolean) obj;
                            bool3.getClass();
                            r1 r1Var14 = f0Var2.J;
                            r1Var14.getClass();
                            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar5 = b2.z;
                            Context context5 = r1Var14.f90944a;
                            aVar5.getClass();
                            zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context5, "android.permission.ACCESS_FINE_LOCATION");
                            if (zE) {
                                r1 r1Var15 = f0Var2.J;
                                r1Var15.getClass();
                                in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar6 = b2.z;
                                Context context6 = r1Var15.f90944a;
                                aVar6.getClass();
                                zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context6, "android.permission.ACCESS_COARSE_LOCATION");
                                if (zE2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            Boolean boolValueOf3 = Boolean.valueOf(z);
                            if (i3 == 0) {
                                z2 = false;
                            }
                            return new LocationInfo(locationInfoHolder2, bool3, boolValueOf3, Boolean.valueOf(z2), null, 16, null);
                        }
                    }
                }
            } else {
                f0Var = f0Var3;
                location = locationA;
                locationInfo2 = locationInfo;
                if (location != null) {
                    r1 r1Var16 = f0Var.J;
                    double latitude4 = location.getLatitude();
                    double longitude4 = location.getLongitude();
                    aes_public2.f65a = f0Var;
                    aes_public2.b = locationInfo2;
                    aes_public2.f66c = location;
                    aes_public2.f70g = 3;
                    objC = r1Var16.c(latitude4, longitude4, aes_public2);
                    if (objC != coroutineSingletons) {
                        locationInfo3 = locationInfo2;
                        objD = objC;
                        f0Var2 = f0Var;
                        address = (Address) objD;
                        altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        if (location != null) {
                            latitude = location.getLatitude();
                        } else {
                            latitude = 0.0d;
                        }
                        String strValueOf11 = String.valueOf(latitude);
                        if (location != null) {
                            longitude = location.getLongitude();
                        } else {
                            longitude = 0.0d;
                        }
                        String strValueOf12 = String.valueOf(longitude);
                        accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (location != null) {
                            accuracy2 = location.getAccuracy();
                        } else {
                            accuracy2 = 0.0f;
                        }
                        if (address != null) {
                            string = address.getLocality();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                        }
                        String str111 = string;
                        if (address != null) {
                            string2 = address.getCountryName();
                        } else {
                            string2 = null;
                        }
                        if (string2 == null) {
                            string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                        }
                        String str112 = string2;
                        if (address != null) {
                        }
                        if (adminArea == null) {
                            adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                        }
                        String str113 = adminArea;
                        if (location != null) {
                            altitude = location.getAltitude();
                        }
                        if (location != null) {
                            speed = location.getSpeed();
                        } else {
                            speed = 0.0f;
                        }
                        if (location != null) {
                            bearing = location.getBearing();
                        } else {
                            bearing = 0.0f;
                        }
                        if (location != null) {
                            accuracy = location.getAccuracy();
                        }
                        if (location != null) {
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                        } else {
                            string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                        }
                        String str114 = string3;
                        if (location != null) {
                            elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                        } else {
                            elapsedRealtimeNanos = 0;
                        }
                        locationInfoHolder = new LocationInfoHolder(str111, strValueOf11, strValueOf12, new Float(accuracy2), str112, str113, new Double(altitude), new Float(accuracy), str114, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                        if (location == null) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                        }
                        r1 r1Var17 = f0Var2.J;
                        aes_public2.f65a = f0Var2;
                        aes_public2.b = locationInfo3;
                        aes_public2.f66c = locationInfoHolder;
                        aes_public2.f67d = i2;
                        aes_public2.f70g = 4;
                        objH = r1Var17.h(aes_public2);
                        if (objH != coroutineSingletons) {
                            i3 = i2;
                            obj = objH;
                            locationInfo4 = locationInfo3;
                            locationInfoHolder2 = locationInfoHolder;
                            Boolean bool4 = (Boolean) obj;
                            bool4.getClass();
                            r1 r1Var18 = f0Var2.J;
                            r1Var18.getClass();
                            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar7 = b2.z;
                            Context context7 = r1Var18.f90944a;
                            aVar7.getClass();
                            zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context7, "android.permission.ACCESS_FINE_LOCATION");
                            if (zE) {
                                r1 r1Var19 = f0Var2.J;
                                r1Var19.getClass();
                                in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar8 = b2.z;
                                Context context8 = r1Var19.f90944a;
                                aVar8.getClass();
                                zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context8, "android.permission.ACCESS_COARSE_LOCATION");
                                if (zE2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            Boolean boolValueOf4 = Boolean.valueOf(z);
                            if (i3 == 0) {
                                z2 = false;
                            }
                            return new LocationInfo(locationInfoHolder2, bool4, boolValueOf4, Boolean.valueOf(z2), null, 16, null);
                        }
                    }
                } else {
                    locationInfo3 = locationInfo2;
                    address = null;
                    f0Var2 = f0Var;
                    altitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (location != null) {
                        latitude = location.getLatitude();
                    } else {
                        latitude = 0.0d;
                    }
                    String strValueOf13 = String.valueOf(latitude);
                    if (location != null) {
                        longitude = location.getLongitude();
                    } else {
                        longitude = 0.0d;
                    }
                    String strValueOf14 = String.valueOf(longitude);
                    accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (location != null) {
                        accuracy2 = location.getAccuracy();
                    } else {
                        accuracy2 = 0.0f;
                    }
                    if (address != null) {
                        string = address.getLocality();
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = Deobfuscator$devicefingerprint$Release.getString(-61574501750147L);
                    }
                    String str115 = string;
                    if (address != null) {
                        string2 = address.getCountryName();
                    } else {
                        string2 = null;
                    }
                    if (string2 == null) {
                        string2 = Deobfuscator$devicefingerprint$Release.getString(-61578796717443L);
                    }
                    String str116 = string2;
                    if (address != null) {
                    }
                    if (adminArea == null) {
                        adminArea = Deobfuscator$devicefingerprint$Release.getString(-61583091684739L);
                    }
                    String str117 = adminArea;
                    if (location != null) {
                        altitude = location.getAltitude();
                    }
                    if (location != null) {
                        speed = location.getSpeed();
                    } else {
                        speed = 0.0f;
                    }
                    if (location != null) {
                        bearing = location.getBearing();
                    } else {
                        bearing = 0.0f;
                    }
                    if (location != null) {
                        accuracy = location.getAccuracy();
                    }
                    if (location != null) {
                        string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                    } else {
                        string3 = Deobfuscator$devicefingerprint$Release.getString(-61587386652035L);
                    }
                    String str118 = string3;
                    if (location != null) {
                        elapsedRealtimeNanos = location.getElapsedRealtimeNanos() / Constants.Network.MAX_PAYLOAD_SIZE;
                    } else {
                        elapsedRealtimeNanos = 0;
                    }
                    locationInfoHolder = new LocationInfoHolder(str115, strValueOf13, strValueOf14, new Float(accuracy2), str116, str117, new Double(altitude), new Float(accuracy), str118, new Float(bearing), new Float(speed), new Long(elapsedRealtimeNanos));
                    if (location == null) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                    }
                    r1 r1Var110 = f0Var2.J;
                    aes_public2.f65a = f0Var2;
                    aes_public2.b = locationInfo3;
                    aes_public2.f66c = locationInfoHolder;
                    aes_public2.f67d = i2;
                    aes_public2.f70g = 4;
                    objH = r1Var110.h(aes_public2);
                    if (objH != coroutineSingletons) {
                        i3 = i2;
                        obj = objH;
                        locationInfo4 = locationInfo3;
                        locationInfoHolder2 = locationInfoHolder;
                        Boolean bool5 = (Boolean) obj;
                        bool5.getClass();
                        r1 r1Var111 = f0Var2.J;
                        r1Var111.getClass();
                        in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar9 = b2.z;
                        Context context9 = r1Var111.f90944a;
                        aVar9.getClass();
                        zE = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context9, "android.permission.ACCESS_FINE_LOCATION");
                        if (zE) {
                            r1 r1Var112 = f0Var2.J;
                            r1Var112.getClass();
                            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar10 = b2.z;
                            Context context10 = r1Var112.f90944a;
                            aVar10.getClass();
                            zE2 = in.swiggy.dls.componentkit.restaurantlist.usecase.a.e(context10, "android.permission.ACCESS_COARSE_LOCATION");
                            if (zE2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        Boolean boolValueOf5 = Boolean.valueOf(z);
                        if (i3 == 0) {
                            z2 = false;
                        }
                        return new LocationInfo(locationInfoHolder2, bool5, boolValueOf5, Boolean.valueOf(z2), null, 16, null);
                    }
                }
            }
            return coroutineSingletons;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}

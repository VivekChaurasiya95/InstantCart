package com.google.common.util.concurrent;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.compose.foundation.lazy.layout.r1;
import com.google.android.exoplayer2.util.s;
import com.google.android.gms.ads.internal.client.d2;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.gms.common.api.internal.o0;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.internal.gtm.zzbg;
import com.google.android.gms.internal.gtm.zzbk;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.internal.measurement.zzdt;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.a1;
import com.google.android.gms.measurement.internal.a3;
import com.google.android.gms.measurement.internal.a4;
import com.google.android.gms.measurement.internal.c2;
import com.google.android.gms.measurement.internal.c3;
import com.google.android.gms.measurement.internal.d0;
import com.google.android.gms.measurement.internal.e1;
import com.google.android.gms.measurement.internal.e2;
import com.google.android.gms.measurement.internal.f0;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.h1;
import com.google.android.gms.measurement.internal.i3;
import com.google.android.gms.measurement.internal.j0;
import com.google.android.gms.measurement.internal.p1;
import com.google.android.gms.measurement.internal.q;
import com.google.android.gms.measurement.internal.q0;
import com.google.android.gms.measurement.internal.q1;
import com.google.android.gms.measurement.internal.t;
import com.google.android.gms.measurement.internal.t1;
import com.google.android.gms.measurement.internal.u0;
import com.google.android.gms.measurement.internal.u1;
import com.google.android.gms.measurement.internal.u2;
import com.google.android.gms.measurement.internal.u3;
import com.google.android.gms.measurement.internal.v1;
import com.google.android.gms.measurement.internal.x1;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzjb;
import com.google.android.gms.measurement.internal.zzjc$zza;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzr;
import com.google.android.gms.signin.internal.zak;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.HomeActivity;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23143a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f23144c;

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f23143a = i2;
        this.b = obj;
        this.f23144c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:113:0x030d  */
    /* JADX WARN: Code duplicated, block: B:114:0x030e A[Catch: NotFoundException -> 0x0313, TRY_LEAVE, TryCatch #8 {NotFoundException -> 0x0313, blocks: (B:111:0x02f9, B:114:0x030e), top: B:384:0x02f9 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0322  */
    /* JADX WARN: Code duplicated, block: B:121:0x0328  */
    /* JADX WARN: Code duplicated, block: B:122:0x0334  */
    /* JADX WARN: Code duplicated, block: B:125:0x033e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0351  */
    /* JADX WARN: Code duplicated, block: B:130:0x0355  */
    /* JADX WARN: Code duplicated, block: B:131:0x035c  */
    /* JADX WARN: Code duplicated, block: B:134:0x038c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0394  */
    /* JADX WARN: Code duplicated, block: B:137:0x039d  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:147:0x040b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0459  */
    /* JADX WARN: Code duplicated, block: B:152:0x0464  */
    /* JADX WARN: Code duplicated, block: B:180:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:211:0x0565  */
    /* JADX WARN: Code duplicated, block: B:212:0x0573  */
    /* JADX WARN: Code duplicated, block: B:215:0x0597  */
    /* JADX WARN: Code duplicated, block: B:226:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:228:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:231:0x060a A[PHI: r23
  0x060a: PHI (r23v6 java.lang.String) = (r23v5 java.lang.String), (r23v5 java.lang.String), (r1v0 java.lang.String), (r1v0 java.lang.String) binds: [B:227:0x05ec, B:229:0x05f4, B:222:0x05be, B:224:0x05c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:233:0x0618 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x0634  */
    /* JADX WARN: Code duplicated, block: B:239:0x0642 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x0666  */
    /* JADX WARN: Code duplicated, block: B:252:0x068b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:262:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:263:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:265:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:267:0x06df  */
    /* JADX WARN: Code duplicated, block: B:271:0x0711  */
    /* JADX WARN: Code duplicated, block: B:274:0x072d  */
    /* JADX WARN: Code duplicated, block: B:279:0x0746  */
    /* JADX WARN: Code duplicated, block: B:281:0x074c  */
    /* JADX WARN: Code duplicated, block: B:283:0x0757  */
    /* JADX WARN: Code duplicated, block: B:286:0x0769  */
    /* JADX WARN: Code duplicated, block: B:289:0x077d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0789  */
    /* JADX WARN: Code duplicated, block: B:296:0x0799  */
    /* JADX WARN: Code duplicated, block: B:298:0x07af  */
    /* JADX WARN: Code duplicated, block: B:300:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:303:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:304:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:306:0x0808  */
    /* JADX WARN: Code duplicated, block: B:308:0x0824  */
    /* JADX WARN: Code duplicated, block: B:309:0x0832  */
    /* JADX WARN: Code duplicated, block: B:312:0x0843  */
    /* JADX WARN: Code duplicated, block: B:314:0x0875  */
    /* JADX WARN: Code duplicated, block: B:318:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:324:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:329:0x0905  */
    /* JADX WARN: Code duplicated, block: B:331:0x0914  */
    /* JADX WARN: Code duplicated, block: B:333:0x091c  */
    /* JADX WARN: Code duplicated, block: B:334:0x091e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0926  */
    /* JADX WARN: Code duplicated, block: B:338:0x092e  */
    /* JADX WARN: Code duplicated, block: B:33:0x015f A[Catch: NameNotFoundException -> 0x017e, TryCatch #4 {NameNotFoundException -> 0x017e, blocks: (B:31:0x0154, B:33:0x015f, B:35:0x016b), top: B:376:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:341:0x0936  */
    /* JADX WARN: Code duplicated, block: B:343:0x0939  */
    /* JADX WARN: Code duplicated, block: B:345:0x0940  */
    /* JADX WARN: Code duplicated, block: B:349:0x097f  */
    /* JADX WARN: Code duplicated, block: B:353:0x0996  */
    /* JADX WARN: Code duplicated, block: B:354:0x0998  */
    /* JADX WARN: Code duplicated, block: B:356:0x099b  */
    /* JADX WARN: Code duplicated, block: B:35:0x016b A[Catch: NameNotFoundException -> 0x017e, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x017e, blocks: (B:31:0x0154, B:33:0x015f, B:35:0x016b), top: B:376:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0170  */
    /* JADX WARN: Code duplicated, block: B:384:0x02f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0670 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:? A[LOOP:0: B:245:0x0660->B:388:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x039d, please report this as an issue */
    private final void a() {
        q0 q0Var;
        d0 d0Var;
        String str;
        String string;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        String str2;
        Integer numValueOf;
        String[] stringArray;
        List listAsList;
        j0 j0Var;
        String strC;
        zzdt zzdtVar;
        Context context;
        long j2;
        x1 x1Var;
        q0 q0Var2;
        r1 r1Var;
        r1 r1Var2;
        s sVar;
        q1 q1VarG;
        f1 f1Var;
        Boolean boolG;
        q1 q1Var;
        String str3;
        Boolean boolG2;
        Boolean boolC;
        com.google.android.gms.measurement.internal.o oVarA;
        Iterator it;
        Boolean boolG3;
        boolean zBooleanValue;
        u0 u0Var;
        String strD;
        String string2;
        String str4;
        String str5;
        r1 r1Var3;
        f1 f1Var2;
        Boolean boolValueOf;
        boolean z;
        boolean zE;
        SharedPreferences sharedPreferences;
        boolean zContains;
        Boolean boolG4;
        boolean z2;
        d0 d0VarJ;
        d0 d0VarJ2;
        boolean z3;
        zzjb zzjbVarE;
        zzjb zzjbVarE2;
        zzjb zzjbVar;
        Iterator it2;
        String string3;
        String string4;
        String str6 = "admob_app_id";
        f1 f1Var3 = (f1) this.f23144c;
        com.google.android.gms.measurement.internal.f fVar = f1Var3.f21416g;
        q0 q0Var3 = f1Var3.f21417h;
        v1 v1Var = (v1) this.b;
        a1 a1Var = f1Var3.f21419j;
        AtomicInteger atomicInteger = f1Var3.G;
        h0 h0Var = f1Var3.f21418i;
        f1.d(a1Var);
        a1Var.v();
        q qVar = new q(f1Var3);
        qVar.x();
        f1Var3.v = qVar;
        long j3 = v1Var.f21685f;
        d0 d0Var2 = new d0(f1Var3);
        d0Var2.p = 0L;
        d0Var2.q = null;
        d0Var2.f21377i = j3;
        d0Var2.A();
        f1Var3.w = d0Var2;
        f0 f0Var = new f0(f1Var3);
        f0Var.A();
        f1Var3.t = f0Var;
        u2 u2Var = new u2(f1Var3);
        u2Var.A();
        f1Var3.u = u2Var;
        a4 a4Var = f1Var3.f21421l;
        if (a4Var.f21545c) {
            defpackage.e.f("Can't initialize twice");
            return;
        }
        a4Var.v();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                a4Var.zzj().f21446j.b("Utils falling back to Random for random id");
            }
        }
        a4Var.f21340e.set(jNextLong);
        ((f1) a4Var.b).G.incrementAndGet();
        a4Var.f21545c = true;
        if (q0Var3.f21545c) {
            defpackage.e.f("Can't initialize twice");
            return;
        }
        SharedPreferences sharedPreferences2 = ((f1) q0Var3.b).f21411a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        q0Var3.f21564d = sharedPreferences2;
        boolean z4 = sharedPreferences2.getBoolean("has_been_opened", false);
        q0Var3.t = z4;
        if (!z4) {
            SharedPreferences.Editor editorEdit = q0Var3.f21564d.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        q0Var3.f21567g = new com.bumptech.glide.load.engine.cache.e(q0Var3, Math.max(0L, ((Long) t.f21624d.a(null)).longValue()));
        ((f1) q0Var3.b).G.incrementAndGet();
        q0Var3.f21545c = true;
        d0 d0Var3 = f1Var3.w;
        boolean z5 = d0Var3.f21721c;
        f1 f1Var4 = (f1) d0Var3.b;
        if (z5) {
            defpackage.e.f("Can't initialize twice");
            return;
        }
        Context context2 = f1Var4.f21411a;
        String str7 = f1Var4.s;
        String str8 = f1Var4.b;
        String packageName = context2.getPackageName();
        Context context3 = f1Var4.f21411a;
        PackageManager packageManager = context3.getPackageManager();
        String str9 = "";
        String installerPackageName = "unknown";
        String str10 = "Unknown";
        int i2 = Integer.MIN_VALUE;
        if (packageManager == null) {
            d0Var = d0Var2;
            str = str7;
            q0Var = q0Var3;
            d0Var3.zzj().f21443g.c("PackageManager is null, app identity information might be inaccurate. appId", h0.z(packageName));
        } else {
            q0Var = q0Var3;
            d0Var = d0Var2;
            str = str7;
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                d0Var3.zzj().f21443g.c("Error retrieving app installer package name. appId", h0.z(packageName));
            }
            String str11 = installerPackageName;
            try {
                if (str11 == null) {
                    str11 = "manual_install";
                } else {
                    if ("com.android.vending".equals(str11)) {
                        installerPackageName = "";
                    }
                    packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
                    if (packageInfo != null) {
                        applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        if (TextUtils.isEmpty(applicationLabel)) {
                            string = "Unknown";
                        } else {
                            string = applicationLabel.toString();
                        }
                        try {
                            str2 = packageInfo.versionName;
                            try {
                                i2 = packageInfo.versionCode;
                                str10 = str2;
                            } catch (PackageManager.NameNotFoundException unused2) {
                                str10 = str2;
                                d0Var3.zzj().f21443g.a(h0.z(packageName), "Error retrieving package info. appId, appName", string);
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                        }
                    }
                }
                packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
                if (packageInfo != null) {
                    applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    if (TextUtils.isEmpty(applicationLabel)) {
                        string = applicationLabel.toString();
                    } else {
                        string = "Unknown";
                    }
                    str2 = packageInfo.versionName;
                    i2 = packageInfo.versionCode;
                    str10 = str2;
                }
            } catch (PackageManager.NameNotFoundException unused4) {
                string = "Unknown";
            }
            installerPackageName = str11;
        }
        String str12 = installerPackageName;
        String str13 = str10;
        int i3 = i2;
        d0Var3.f21372d = packageName;
        d0Var3.f21375g = str12;
        d0Var3.f21373e = str13;
        d0Var3.f21374f = i3;
        d0Var3.f21376h = 0L;
        boolean z6 = !TextUtils.isEmpty(str8) && "am".equals(f1Var4.f21412c);
        int iG = f1Var4.g();
        switch (iG) {
            case 0:
                d0Var3.zzj().o.b("App measurement collection enabled");
                break;
            case 1:
                d0Var3.zzj().f21449m.b("App measurement deactivated via the manifest");
                break;
            case 2:
                d0Var3.zzj().o.b("App measurement deactivated via the init parameters");
                break;
            case 3:
                d0Var3.zzj().f21449m.b("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                d0Var3.zzj().f21449m.b("App measurement disabled via the manifest");
                break;
            case 5:
                d0Var3.zzj().o.b("App measurement disabled via the init parameters");
                break;
            case 6:
                d0Var3.zzj().f21448l.b("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                d0Var3.zzj().f21449m.b("App measurement disabled via the global data collection setting");
                break;
            case 8:
                d0Var3.zzj().f21449m.b("App measurement disabled due to denied storage consent");
                break;
            default:
                d0Var3.zzj().f21449m.b("App measurement disabled");
                d0Var3.zzj().f21444h.b("Invalid scion state in identity");
                break;
        }
        boolean z7 = iG == 0;
        d0Var3.f21381m = "";
        d0Var3.n = "";
        if (z6) {
            d0Var3.n = str8;
        }
        try {
            Resources resources = context3.getResources();
            int identifier = resources.getIdentifier("google_app_id", "string", !TextUtils.isEmpty(str) ? str : u1.a(context3));
            if (identifier == 0) {
                string3 = null;
            } else {
                try {
                    string3 = resources.getString(identifier);
                } catch (Resources.NotFoundException unused5) {
                    string3 = null;
                }
            }
            if (!TextUtils.isEmpty(string3)) {
                str9 = string3;
            }
            d0Var3.f21381m = str9;
            if (!TextUtils.isEmpty(string3)) {
                Resources resources2 = context3.getResources();
                int identifier2 = resources2.getIdentifier("admob_app_id", "string", !TextUtils.isEmpty(str) ? str : u1.a(context3));
                if (identifier2 == 0) {
                    string4 = null;
                } else {
                    try {
                        string4 = resources2.getString(identifier2);
                    } catch (Resources.NotFoundException unused6) {
                        string4 = null;
                    }
                }
                d0Var3.n = string4;
            }
            if (z7) {
                d0Var3.zzj().o.a(d0Var3.f21372d, "App measurement enabled for app package, google app id", TextUtils.isEmpty(d0Var3.f21381m) ? d0Var3.n : d0Var3.f21381m);
            }
        } catch (IllegalStateException e2) {
            d0Var3.zzj().f21443g.a(h0.z(packageName), "Fetching Google App Id failed with exception. appId", e2);
        }
        d0Var3.f21378j = null;
        com.google.android.gms.measurement.internal.f fVar2 = f1Var4.f21416g;
        fVar2.getClass();
        c0.f("analytics.safelisted_events");
        Bundle bundleB = fVar2.B();
        if (bundleB != null) {
            if (bundleB.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleB.getInt("analytics.safelisted_events"));
            }
            if (numValueOf == null) {
                listAsList = null;
            } else {
                try {
                    stringArray = ((f1) fVar2.b).f21411a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = null;
                    } else {
                        listAsList = Arrays.asList(stringArray);
                    }
                } catch (Resources.NotFoundException e3) {
                    fVar2.zzj().f21443g.c("Failed to load string array from metadata: resource not found", e3);
                }
            }
            if (listAsList == null) {
                d0Var3.f21378j = listAsList;
            } else if (listAsList.isEmpty()) {
                d0Var3.zzj().f21448l.b("Safelisted event list is empty. Ignoring");
            } else {
                it2 = listAsList.iterator();
                do {
                    if (it2.hasNext()) {
                        d0Var3.f21378j = listAsList;
                    }
                } while (d0Var3.u().t0("safelisted event", (String) it2.next()));
            }
            if (packageManager != null) {
                d0Var3.f21380l = com.google.android.gms.common.wrappers.b.b(context3) ? 1 : 0;
            } else {
                d0Var3.f21380l = 0;
            }
            f1Var4.G.incrementAndGet();
            d0Var3.f21721c = true;
            f1.d(h0Var);
            j0Var = h0Var.f21449m;
            j0Var.c("App measurement initialized, version", 102001L);
            f1.d(h0Var);
            j0Var.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
            strC = d0Var.C();
            if (TextUtils.isEmpty(f1Var3.b)) {
                if (a4Var.x0(strC, fVar.f21406d)) {
                    f1.d(h0Var);
                    j0Var.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    f1.d(h0Var);
                    j0Var.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strC);
                }
            }
            f1.d(h0Var);
            h0Var.n.b("Debug-level message logging enabled");
            if (f1Var3.E != atomicInteger.get()) {
                f1.d(h0Var);
                h0Var.f21443g.a(Integer.valueOf(f1Var3.E), "Not all components initialized", Integer.valueOf(atomicInteger.get()));
            }
            f1Var3.x = true;
            zzdtVar = v1Var.f21686g;
            context = f1Var3.f21411a;
            j2 = f1Var3.H;
            x1Var = f1Var3.p;
            f1.d(a1Var);
            a1Var.v();
            if (zzrl.zza() && fVar.I(null, t.G0)) {
                f1.b(a4Var);
                a4Var.v();
                if (a4Var.C0() == 1) {
                    f1 f1Var5 = (f1) a4Var.b;
                    a4Var.v();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    androidx.compose.ui.graphics.b.n(f1Var5.f21411a, new zzr(f1Var5), intentFilter, 2);
                    a4Var.zzj().n.b("Registered app receiver");
                }
            }
            f1.b(q0Var);
            q0Var2 = q0Var;
            r1Var = q0Var2.x;
            r1Var2 = q0Var2.f21569i;
            sVar = q0Var2.f21568h;
            q1VarG = q0Var2.G();
            int i4 = q1VarG.b;
            if (zzox.zza()) {
                f1Var = f1Var3;
                if (fVar.I(null, t.W0)) {
                    zzjbVarE = fVar.E("google_analytics_default_allow_ad_storage", false);
                    zzjbVarE2 = fVar.E("google_analytics_default_allow_analytics_storage", false);
                    zzjbVar = zzjb.UNINITIALIZED;
                    if ((zzjbVarE == zzjbVar || zzjbVarE2 != zzjbVar) && q0Var2.A(-10)) {
                        EnumMap enumMap = new EnumMap(zzjc$zza.class);
                        enumMap.put(zzjc$zza.AD_STORAGE, zzjbVarE);
                        enumMap.put(zzjc$zza.ANALYTICS_STORAGE, zzjbVarE2);
                        q1Var = new q1(enumMap, -10);
                    } else {
                        if (!TextUtils.isEmpty(f1Var.j().D()) && (i4 == 0 || i4 == 30 || i4 == 10 || i4 == 30 || i4 == 30 || i4 == 40)) {
                            f1.c(x1Var);
                            x1Var.H(new q1(null, null, -10), j2, false);
                        } else if (TextUtils.isEmpty(f1Var.j().D()) && zzdtVar != null && zzdtVar.zzg != null && q0Var2.A(30)) {
                            q1Var = q1.d(30, zzdtVar.zzg);
                            if (!q1Var.q()) {
                            }
                        }
                        q1Var = null;
                    }
                }
                if (q1Var != null) {
                    f1.c(x1Var);
                    str3 = null;
                    x1Var.H(q1Var, j2, fVar.I(null, t.Z0));
                } else {
                    str3 = null;
                    q1Var = q1VarG;
                }
                f1.c(x1Var);
                x1Var.G(q1Var);
                q0Var2.v();
                int i5 = com.google.android.gms.measurement.internal.o.b(q0Var2.E().getString("dma_consent_settings", str3)).f21539a;
                if (zzox.zza() || !fVar.I(str3, t.W0)) {
                    str6 = "admob_app_id";
                    boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
                    if (boolG2 == null && q1.h(-10, i5)) {
                        f1.c(x1Var);
                        x1Var.F(new com.google.android.gms.measurement.internal.o(-10, (String) null, boolG2, (Boolean) null), fVar.I(null, t.Z0));
                    } else if (TextUtils.isEmpty(f1Var.j().D()) && (i5 == 0 || i5 == 30)) {
                        f1.c(x1Var);
                        x1Var.F(new com.google.android.gms.measurement.internal.o(-10, (String) null, (Boolean) null, (Boolean) null), fVar.I(null, t.Z0));
                    } else {
                        if (TextUtils.isEmpty(f1Var.j().D()) && zzdtVar != null && zzdtVar.zzg != null && q1.h(30, i5)) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D()) && zzdtVar != null && zzdtVar.zzg != null && q0Var2.o.u() == null && (boolC = com.google.android.gms.measurement.internal.o.c(zzdtVar.zzg)) != null) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    }
                } else {
                    boolean z8 = true;
                    zzjb zzjbVarE3 = fVar.E("google_analytics_default_allow_ad_personalization_signals", true);
                    zzjb zzjbVar2 = zzjb.UNINITIALIZED;
                    if (zzjbVarE3 != zzjbVar2) {
                        f1.d(h0Var);
                        h0Var.o.c("Default ad personalization consent from Manifest", zzjbVarE3);
                        z8 = true;
                    }
                    zzjb zzjbVarE4 = fVar.E("google_analytics_default_allow_ad_user_data", z8);
                    if (zzjbVarE4 != zzjbVar2 && q1.h(-10, i5)) {
                        f1.c(x1Var);
                        EnumMap enumMap2 = new EnumMap(zzjc$zza.class);
                        enumMap2.put(zzjc$zza.AD_USER_DATA, zzjbVarE4);
                        x1Var.F(new com.google.android.gms.measurement.internal.o(enumMap2, -10, (Boolean) null, (String) null), fVar.I(null, t.Z0));
                    } else if (TextUtils.isEmpty(f1Var.j().D())) {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    } else {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    }
                }
                boolG3 = fVar.G("google_analytics_tcf_data_enabled");
                if (boolG3 == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolG3.booleanValue();
                }
                if (zBooleanValue) {
                    f1.d(h0Var);
                    h0Var.n.b("TCF client enabled.");
                    f1.c(x1Var);
                    x1Var.v();
                    x1Var.zzj().n.b("Register tcfPrefChangeListener.");
                    if (x1Var.u == null) {
                        x1Var.v = new e2(x1Var, (f1) x1Var.b, 1);
                        c2 c2Var = new c2();
                        c2Var.f21363a = x1Var;
                        x1Var.u = c2Var;
                    }
                    x1Var.t().D().registerOnSharedPreferenceChangeListener(x1Var.u);
                    f1.c(x1Var);
                    x1Var.W();
                }
                if (sVar.f() == 0) {
                    f1.d(h0Var);
                    h0Var.o.c("Persisting first open", Long.valueOf(j2));
                    sVar.g(j2);
                }
                f1.c(x1Var);
                u0Var = x1Var.r;
                if (u0Var.c() && u0Var.d()) {
                    q0 q0Var4 = u0Var.b.f21417h;
                    f1.b(q0Var4);
                    q0Var4.y.v(null);
                }
                if (!f1Var.f()) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        d0VarJ2 = f1Var.j();
                        d0VarJ2.z();
                        if (TextUtils.isEmpty(d0VarJ2.n)) {
                            r1Var3 = r1Var2;
                            f1Var2 = f1Var;
                        } else {
                            f1Var.n();
                            strD = f1Var.j().D();
                            q0Var2.v();
                            string2 = q0Var2.E().getString("gmp_app_id", null);
                            d0 d0VarJ3 = f1Var.j();
                            d0VarJ3.z();
                            str4 = d0VarJ3.n;
                            q0Var2.v();
                            str5 = str6;
                            if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                                f1.d(h0Var);
                                h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                                q0Var2.v();
                                q0Var2.v();
                                if (q0Var2.E().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit2 = q0Var2.E().edit();
                                editorEdit2.clear();
                                editorEdit2.apply();
                                if (boolValueOf != null) {
                                    q0Var2.v();
                                    SharedPreferences.Editor editorEdit3 = q0Var2.E().edit();
                                    editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit3.apply();
                                }
                                f1Var.k().E();
                                f1Var2 = f1Var;
                                f1Var2.u.I();
                                f1Var2.u.H();
                                sVar.g(j2);
                                r1Var3 = r1Var2;
                                r1Var3.v(null);
                            } else {
                                r1Var3 = r1Var2;
                                f1Var2 = f1Var;
                            }
                            String strD2 = f1Var2.j().D();
                            q0Var2.v();
                            SharedPreferences.Editor editorEdit4 = q0Var2.E().edit();
                            editorEdit4.putString("gmp_app_id", strD2);
                            editorEdit4.apply();
                            d0 d0VarJ4 = f1Var2.j();
                            d0VarJ4.z();
                            String str14 = d0VarJ4.n;
                            q0Var2.v();
                            SharedPreferences.Editor editorEdit5 = q0Var2.E().edit();
                            editorEdit5.putString(str5, str14);
                            editorEdit5.apply();
                        }
                    } else {
                        f1Var.n();
                        strD = f1Var.j().D();
                        q0Var2.v();
                        string2 = q0Var2.E().getString("gmp_app_id", null);
                        d0 d0VarJ5 = f1Var.j();
                        d0VarJ5.z();
                        str4 = d0VarJ5.n;
                        q0Var2.v();
                        str5 = str6;
                        if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                            f1.d(h0Var);
                            h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                            q0Var2.v();
                            q0Var2.v();
                            if (q0Var2.E().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit6 = q0Var2.E().edit();
                            editorEdit6.clear();
                            editorEdit6.apply();
                            if (boolValueOf != null) {
                                q0Var2.v();
                                SharedPreferences.Editor editorEdit7 = q0Var2.E().edit();
                                editorEdit7.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit7.apply();
                            }
                            f1Var.k().E();
                            f1Var2 = f1Var;
                            f1Var2.u.I();
                            f1Var2.u.H();
                            sVar.g(j2);
                            r1Var3 = r1Var2;
                            r1Var3.v(null);
                        } else {
                            r1Var3 = r1Var2;
                            f1Var2 = f1Var;
                        }
                        String strD3 = f1Var2.j().D();
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit8 = q0Var2.E().edit();
                        editorEdit8.putString("gmp_app_id", strD3);
                        editorEdit8.apply();
                        d0 d0VarJ6 = f1Var2.j();
                        d0VarJ6.z();
                        String str15 = d0VarJ6.n;
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit9 = q0Var2.E().edit();
                        editorEdit9.putString(str5, str15);
                        editorEdit9.apply();
                    }
                    if (!q0Var2.G().i(zzjc$zza.ANALYTICS_STORAGE)) {
                        r1Var3.v(null);
                    }
                    f1.c(x1Var);
                    x1Var.a0(r1Var3.u());
                    f1.b(a4Var);
                    try {
                        ((f1) a4Var.b).f21411a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        z = true;
                    } catch (ClassNotFoundException unused7) {
                        z = false;
                    }
                    if (!z && !TextUtils.isEmpty(r1Var.u())) {
                        f1.d(h0Var);
                        h0Var.f21446j.b("Remote config removed with active feature rollouts");
                        r1Var.v(null);
                    }
                    if (TextUtils.isEmpty(f1Var2.j().D())) {
                        d0VarJ = f1Var2.j();
                        d0VarJ.z();
                        if (!TextUtils.isEmpty(d0VarJ.n)) {
                            zE = f1Var2.e();
                            sharedPreferences = q0Var2.f21564d;
                            if (sharedPreferences == null) {
                                zContains = false;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                                if (boolG4 == null && boolG4.booleanValue()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    q0Var2.C(!zE);
                                }
                            }
                            if (zE) {
                                f1.c(x1Var);
                                x1Var.T();
                            }
                            i3 i3Var = f1Var2.f21420k;
                            f1.c(i3Var);
                            i3Var.f21474f.b();
                            f1Var2.m().F(new AtomicReference());
                            u2 u2VarM = f1Var2.m();
                            Bundle bundleJ0 = q0Var2.A.j0();
                            u2VarM.v();
                            u2VarM.z();
                            u2VarM.E(new a3(u2VarM, u2VarM.O(false), bundleJ0, 0));
                        }
                    } else {
                        zE = f1Var2.e();
                        sharedPreferences = q0Var2.f21564d;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                            if (boolG4 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                q0Var2.C(!zE);
                            }
                        }
                        if (zE) {
                            f1.c(x1Var);
                            x1Var.T();
                        }
                        i3 i3Var2 = f1Var2.f21420k;
                        f1.c(i3Var2);
                        i3Var2.f21474f.b();
                        f1Var2.m().F(new AtomicReference());
                        u2 u2VarM2 = f1Var2.m();
                        Bundle bundleJ1 = q0Var2.A.j0();
                        u2VarM2.v();
                        u2VarM2.z();
                        u2VarM2.E(new a3(u2VarM2, u2VarM2.O(false), bundleJ1, 0));
                    }
                } else if (f1Var.e()) {
                    f1.b(a4Var);
                    if (!a4Var.y0("android.permission.INTERNET")) {
                        f1.d(h0Var);
                        h0Var.f21443g.b("App is missing INTERNET permission");
                    }
                    if (!a4Var.y0("android.permission.ACCESS_NETWORK_STATE")) {
                        f1.d(h0Var);
                        h0Var.f21443g.b("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    if (!com.google.android.gms.common.wrappers.c.a(context).d() && !fVar.A()) {
                        if (!a4.d0(context)) {
                            f1.d(h0Var);
                            h0Var.f21443g.b("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!a4.n0(context)) {
                            f1.d(h0Var);
                            h0Var.f21443g.b("AppMeasurementService not registered/enabled");
                        }
                    }
                    f1.d(h0Var);
                    h0Var.f21443g.b("Uploading is not possible. App measurement disabled");
                }
                if (zzrl.zza() && fVar.I(null, t.G0)) {
                    f1.b(a4Var);
                    a4Var.v();
                    if (a4Var.C0() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        f1.c(x1Var);
                        e1 e1Var = new e1(0);
                        e1Var.b = x1Var;
                        new Thread(e1Var).start();
                    }
                }
                q0Var2.q.a(true);
            }
            f1Var = f1Var3;
            Boolean boolG5 = fVar.G("google_analytics_default_allow_ad_storage");
            boolG = fVar.G("google_analytics_default_allow_analytics_storage");
            if ((boolG5 != null && boolG == null) || !q0Var2.A(-10)) {
                if (!TextUtils.isEmpty(f1Var.j().D()) && (i4 == 0 || i4 == 30 || i4 == 10 || i4 == 30 || i4 == 30 || i4 == 40)) {
                    f1.c(x1Var);
                    x1Var.H(new q1(null, null, -10), j2, false);
                } else if (TextUtils.isEmpty(f1Var.j().D()) && zzdtVar != null && zzdtVar.zzg != null && q0Var2.A(30)) {
                    q1Var = q1.d(30, zzdtVar.zzg);
                    if (!q1Var.q()) {
                    }
                }
                q1Var = null;
            }
            if (q1Var != null) {
                f1.c(x1Var);
                str3 = null;
                x1Var.H(q1Var, j2, fVar.I(null, t.Z0));
            } else {
                str3 = null;
                q1Var = q1VarG;
            }
            f1.c(x1Var);
            x1Var.G(q1Var);
            q0Var2.v();
            int i6 = com.google.android.gms.measurement.internal.o.b(q0Var2.E().getString("dma_consent_settings", str3)).f21539a;
            if (zzox.zza()) {
                str6 = "admob_app_id";
                boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
                if (boolG2 == null) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    } else {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    }
                } else if (TextUtils.isEmpty(f1Var.j().D())) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                } else {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                }
            } else {
                str6 = "admob_app_id";
                boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
                if (boolG2 == null) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    } else {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    }
                } else if (TextUtils.isEmpty(f1Var.j().D())) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                } else {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                }
            }
            boolG3 = fVar.G("google_analytics_tcf_data_enabled");
            if (boolG3 == null) {
                zBooleanValue = true;
            } else {
                zBooleanValue = boolG3.booleanValue();
            }
            if (zBooleanValue) {
                f1.d(h0Var);
                h0Var.n.b("TCF client enabled.");
                f1.c(x1Var);
                x1Var.v();
                x1Var.zzj().n.b("Register tcfPrefChangeListener.");
                if (x1Var.u == null) {
                    x1Var.v = new e2(x1Var, (f1) x1Var.b, 1);
                    c2 c2Var2 = new c2();
                    c2Var2.f21363a = x1Var;
                    x1Var.u = c2Var2;
                }
                x1Var.t().D().registerOnSharedPreferenceChangeListener(x1Var.u);
                f1.c(x1Var);
                x1Var.W();
            }
            if (sVar.f() == 0) {
                f1.d(h0Var);
                h0Var.o.c("Persisting first open", Long.valueOf(j2));
                sVar.g(j2);
            }
            f1.c(x1Var);
            u0Var = x1Var.r;
            if (u0Var.c()) {
                q0 q0Var5 = u0Var.b.f21417h;
                f1.b(q0Var5);
                q0Var5.y.v(null);
            }
            if (!f1Var.f()) {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    d0VarJ2 = f1Var.j();
                    d0VarJ2.z();
                    if (TextUtils.isEmpty(d0VarJ2.n)) {
                        f1Var.n();
                        strD = f1Var.j().D();
                        q0Var2.v();
                        string2 = q0Var2.E().getString("gmp_app_id", null);
                        d0 d0VarJ7 = f1Var.j();
                        d0VarJ7.z();
                        str4 = d0VarJ7.n;
                        q0Var2.v();
                        str5 = str6;
                        if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                            f1.d(h0Var);
                            h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                            q0Var2.v();
                            q0Var2.v();
                            if (q0Var2.E().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit10 = q0Var2.E().edit();
                            editorEdit10.clear();
                            editorEdit10.apply();
                            if (boolValueOf != null) {
                                q0Var2.v();
                                SharedPreferences.Editor editorEdit11 = q0Var2.E().edit();
                                editorEdit11.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit11.apply();
                            }
                            f1Var.k().E();
                            f1Var2 = f1Var;
                            f1Var2.u.I();
                            f1Var2.u.H();
                            sVar.g(j2);
                            r1Var3 = r1Var2;
                            r1Var3.v(null);
                        } else {
                            r1Var3 = r1Var2;
                            f1Var2 = f1Var;
                        }
                        String strD4 = f1Var2.j().D();
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit12 = q0Var2.E().edit();
                        editorEdit12.putString("gmp_app_id", strD4);
                        editorEdit12.apply();
                        d0 d0VarJ8 = f1Var2.j();
                        d0VarJ8.z();
                        String str16 = d0VarJ8.n;
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit13 = q0Var2.E().edit();
                        editorEdit13.putString(str5, str16);
                        editorEdit13.apply();
                    } else {
                        r1Var3 = r1Var2;
                        f1Var2 = f1Var;
                    }
                } else {
                    f1Var.n();
                    strD = f1Var.j().D();
                    q0Var2.v();
                    string2 = q0Var2.E().getString("gmp_app_id", null);
                    d0 d0VarJ9 = f1Var.j();
                    d0VarJ9.z();
                    str4 = d0VarJ9.n;
                    q0Var2.v();
                    str5 = str6;
                    if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                        f1.d(h0Var);
                        h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                        q0Var2.v();
                        q0Var2.v();
                        if (q0Var2.E().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit14 = q0Var2.E().edit();
                        editorEdit14.clear();
                        editorEdit14.apply();
                        if (boolValueOf != null) {
                            q0Var2.v();
                            SharedPreferences.Editor editorEdit15 = q0Var2.E().edit();
                            editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit15.apply();
                        }
                        f1Var.k().E();
                        f1Var2 = f1Var;
                        f1Var2.u.I();
                        f1Var2.u.H();
                        sVar.g(j2);
                        r1Var3 = r1Var2;
                        r1Var3.v(null);
                    } else {
                        r1Var3 = r1Var2;
                        f1Var2 = f1Var;
                    }
                    String strD5 = f1Var2.j().D();
                    q0Var2.v();
                    SharedPreferences.Editor editorEdit16 = q0Var2.E().edit();
                    editorEdit16.putString("gmp_app_id", strD5);
                    editorEdit16.apply();
                    d0 d0VarJ10 = f1Var2.j();
                    d0VarJ10.z();
                    String str17 = d0VarJ10.n;
                    q0Var2.v();
                    SharedPreferences.Editor editorEdit17 = q0Var2.E().edit();
                    editorEdit17.putString(str5, str17);
                    editorEdit17.apply();
                }
                if (!q0Var2.G().i(zzjc$zza.ANALYTICS_STORAGE)) {
                    r1Var3.v(null);
                }
                f1.c(x1Var);
                x1Var.a0(r1Var3.u());
                f1.b(a4Var);
                ((f1) a4Var.b).f21411a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                z = true;
                if (!z) {
                    f1.d(h0Var);
                    h0Var.f21446j.b("Remote config removed with active feature rollouts");
                    r1Var.v(null);
                }
                if (TextUtils.isEmpty(f1Var2.j().D())) {
                    d0VarJ = f1Var2.j();
                    d0VarJ.z();
                    if (!TextUtils.isEmpty(d0VarJ.n)) {
                        zE = f1Var2.e();
                        sharedPreferences = q0Var2.f21564d;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                            if (boolG4 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                q0Var2.C(!zE);
                            }
                        }
                        if (zE) {
                            f1.c(x1Var);
                            x1Var.T();
                        }
                        i3 i3Var3 = f1Var2.f21420k;
                        f1.c(i3Var3);
                        i3Var3.f21474f.b();
                        f1Var2.m().F(new AtomicReference());
                        u2 u2VarM3 = f1Var2.m();
                        Bundle bundleJ2 = q0Var2.A.j0();
                        u2VarM3.v();
                        u2VarM3.z();
                        u2VarM3.E(new a3(u2VarM3, u2VarM3.O(false), bundleJ2, 0));
                    }
                } else {
                    zE = f1Var2.e();
                    sharedPreferences = q0Var2.f21564d;
                    if (sharedPreferences == null) {
                        zContains = false;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                        if (boolG4 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            q0Var2.C(!zE);
                        }
                    }
                    if (zE) {
                        f1.c(x1Var);
                        x1Var.T();
                    }
                    i3 i3Var4 = f1Var2.f21420k;
                    f1.c(i3Var4);
                    i3Var4.f21474f.b();
                    f1Var2.m().F(new AtomicReference());
                    u2 u2VarM4 = f1Var2.m();
                    Bundle bundleJ3 = q0Var2.A.j0();
                    u2VarM4.v();
                    u2VarM4.z();
                    u2VarM4.E(new a3(u2VarM4, u2VarM4.O(false), bundleJ3, 0));
                }
            } else if (f1Var.e()) {
                f1.b(a4Var);
                if (!a4Var.y0("android.permission.INTERNET")) {
                    f1.d(h0Var);
                    h0Var.f21443g.b("App is missing INTERNET permission");
                }
                if (!a4Var.y0("android.permission.ACCESS_NETWORK_STATE")) {
                    f1.d(h0Var);
                    h0Var.f21443g.b("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!com.google.android.gms.common.wrappers.c.a(context).d()) {
                    if (!a4.d0(context)) {
                        f1.d(h0Var);
                        h0Var.f21443g.b("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!a4.n0(context)) {
                        f1.d(h0Var);
                        h0Var.f21443g.b("AppMeasurementService not registered/enabled");
                    }
                }
                f1.d(h0Var);
                h0Var.f21443g.b("Uploading is not possible. App measurement disabled");
            }
            if (zzrl.zza()) {
                f1.b(a4Var);
                a4Var.v();
                if (a4Var.C0() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    f1.c(x1Var);
                    e1 e1Var2 = new e1(0);
                    e1Var2.b = x1Var;
                    new Thread(e1Var2).start();
                }
            }
            q0Var2.q.a(true);
        }
        fVar2.zzj().f21443g.b("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf == null) {
            listAsList = null;
        } else {
            stringArray = ((f1) fVar2.b).f21411a.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = null;
            } else {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList == null) {
            d0Var3.f21378j = listAsList;
        } else if (listAsList.isEmpty()) {
            d0Var3.zzj().f21448l.b("Safelisted event list is empty. Ignoring");
        } else {
            it2 = listAsList.iterator();
            do {
                if (it2.hasNext()) {
                    d0Var3.f21378j = listAsList;
                }
            } while (d0Var3.u().t0("safelisted event", (String) it2.next()));
        }
        if (packageManager != null) {
            d0Var3.f21380l = com.google.android.gms.common.wrappers.b.b(context3) ? 1 : 0;
        } else {
            d0Var3.f21380l = 0;
        }
        f1Var4.G.incrementAndGet();
        d0Var3.f21721c = true;
        f1.d(h0Var);
        j0Var = h0Var.f21449m;
        j0Var.c("App measurement initialized, version", 102001L);
        f1.d(h0Var);
        j0Var.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        strC = d0Var.C();
        if (TextUtils.isEmpty(f1Var3.b)) {
            if (a4Var.x0(strC, fVar.f21406d)) {
                f1.d(h0Var);
                j0Var.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                f1.d(h0Var);
                j0Var.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strC);
            }
        }
        f1.d(h0Var);
        h0Var.n.b("Debug-level message logging enabled");
        if (f1Var3.E != atomicInteger.get()) {
            f1.d(h0Var);
            h0Var.f21443g.a(Integer.valueOf(f1Var3.E), "Not all components initialized", Integer.valueOf(atomicInteger.get()));
        }
        f1Var3.x = true;
        zzdtVar = v1Var.f21686g;
        context = f1Var3.f21411a;
        j2 = f1Var3.H;
        x1Var = f1Var3.p;
        f1.d(a1Var);
        a1Var.v();
        if (zzrl.zza()) {
            f1.b(a4Var);
            a4Var.v();
            if (a4Var.C0() == 1) {
                f1 f1Var6 = (f1) a4Var.b;
                a4Var.v();
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                androidx.compose.ui.graphics.b.n(f1Var6.f21411a, new zzr(f1Var6), intentFilter2, 2);
                a4Var.zzj().n.b("Registered app receiver");
            }
        }
        f1.b(q0Var);
        q0Var2 = q0Var;
        r1Var = q0Var2.x;
        r1Var2 = q0Var2.f21569i;
        sVar = q0Var2.f21568h;
        q1VarG = q0Var2.G();
        int i7 = q1VarG.b;
        if (zzox.zza()) {
            f1Var = f1Var3;
            if (fVar.I(null, t.W0)) {
                zzjbVarE = fVar.E("google_analytics_default_allow_ad_storage", false);
                zzjbVarE2 = fVar.E("google_analytics_default_allow_analytics_storage", false);
                zzjbVar = zzjb.UNINITIALIZED;
                if (zzjbVarE == zzjbVar) {
                    EnumMap enumMap3 = new EnumMap(zzjc$zza.class);
                    enumMap3.put(zzjc$zza.AD_STORAGE, zzjbVarE);
                    enumMap3.put(zzjc$zza.ANALYTICS_STORAGE, zzjbVarE2);
                    q1Var = new q1(enumMap3, -10);
                } else {
                    EnumMap enumMap4 = new EnumMap(zzjc$zza.class);
                    enumMap4.put(zzjc$zza.AD_STORAGE, zzjbVarE);
                    enumMap4.put(zzjc$zza.ANALYTICS_STORAGE, zzjbVarE2);
                    q1Var = new q1(enumMap4, -10);
                }
            }
            if (q1Var != null) {
                f1.c(x1Var);
                str3 = null;
                x1Var.H(q1Var, j2, fVar.I(null, t.Z0));
            } else {
                str3 = null;
                q1Var = q1VarG;
            }
            f1.c(x1Var);
            x1Var.G(q1Var);
            q0Var2.v();
            int i8 = com.google.android.gms.measurement.internal.o.b(q0Var2.E().getString("dma_consent_settings", str3)).f21539a;
            if (zzox.zza()) {
                str6 = "admob_app_id";
                boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
                if (boolG2 == null) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    } else {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    }
                } else if (TextUtils.isEmpty(f1Var.j().D())) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                } else {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                }
            } else {
                str6 = "admob_app_id";
                boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
                if (boolG2 == null) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    } else {
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                            it = oVarA.f21542e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                    f1.c(x1Var);
                                    x1Var.F(oVarA, fVar.I(null, t.Z0));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(f1Var.j().D())) {
                            f1.c(x1Var);
                            x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                        }
                    }
                } else if (TextUtils.isEmpty(f1Var.j().D())) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                } else {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                }
            }
            boolG3 = fVar.G("google_analytics_tcf_data_enabled");
            if (boolG3 == null) {
                zBooleanValue = true;
            } else {
                zBooleanValue = boolG3.booleanValue();
            }
            if (zBooleanValue) {
                f1.d(h0Var);
                h0Var.n.b("TCF client enabled.");
                f1.c(x1Var);
                x1Var.v();
                x1Var.zzj().n.b("Register tcfPrefChangeListener.");
                if (x1Var.u == null) {
                    x1Var.v = new e2(x1Var, (f1) x1Var.b, 1);
                    c2 c2Var3 = new c2();
                    c2Var3.f21363a = x1Var;
                    x1Var.u = c2Var3;
                }
                x1Var.t().D().registerOnSharedPreferenceChangeListener(x1Var.u);
                f1.c(x1Var);
                x1Var.W();
            }
            if (sVar.f() == 0) {
                f1.d(h0Var);
                h0Var.o.c("Persisting first open", Long.valueOf(j2));
                sVar.g(j2);
            }
            f1.c(x1Var);
            u0Var = x1Var.r;
            if (u0Var.c()) {
                q0 q0Var6 = u0Var.b.f21417h;
                f1.b(q0Var6);
                q0Var6.y.v(null);
            }
            if (!f1Var.f()) {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    d0VarJ2 = f1Var.j();
                    d0VarJ2.z();
                    if (TextUtils.isEmpty(d0VarJ2.n)) {
                        f1Var.n();
                        strD = f1Var.j().D();
                        q0Var2.v();
                        string2 = q0Var2.E().getString("gmp_app_id", null);
                        d0 d0VarJ11 = f1Var.j();
                        d0VarJ11.z();
                        str4 = d0VarJ11.n;
                        q0Var2.v();
                        str5 = str6;
                        if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                            f1.d(h0Var);
                            h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                            q0Var2.v();
                            q0Var2.v();
                            if (q0Var2.E().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit18 = q0Var2.E().edit();
                            editorEdit18.clear();
                            editorEdit18.apply();
                            if (boolValueOf != null) {
                                q0Var2.v();
                                SharedPreferences.Editor editorEdit19 = q0Var2.E().edit();
                                editorEdit19.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit19.apply();
                            }
                            f1Var.k().E();
                            f1Var2 = f1Var;
                            f1Var2.u.I();
                            f1Var2.u.H();
                            sVar.g(j2);
                            r1Var3 = r1Var2;
                            r1Var3.v(null);
                        } else {
                            r1Var3 = r1Var2;
                            f1Var2 = f1Var;
                        }
                        String strD6 = f1Var2.j().D();
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit110 = q0Var2.E().edit();
                        editorEdit110.putString("gmp_app_id", strD6);
                        editorEdit110.apply();
                        d0 d0VarJ12 = f1Var2.j();
                        d0VarJ12.z();
                        String str18 = d0VarJ12.n;
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit111 = q0Var2.E().edit();
                        editorEdit111.putString(str5, str18);
                        editorEdit111.apply();
                    } else {
                        r1Var3 = r1Var2;
                        f1Var2 = f1Var;
                    }
                } else {
                    f1Var.n();
                    strD = f1Var.j().D();
                    q0Var2.v();
                    string2 = q0Var2.E().getString("gmp_app_id", null);
                    d0 d0VarJ13 = f1Var.j();
                    d0VarJ13.z();
                    str4 = d0VarJ13.n;
                    q0Var2.v();
                    str5 = str6;
                    if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                        f1.d(h0Var);
                        h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                        q0Var2.v();
                        q0Var2.v();
                        if (q0Var2.E().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit112 = q0Var2.E().edit();
                        editorEdit112.clear();
                        editorEdit112.apply();
                        if (boolValueOf != null) {
                            q0Var2.v();
                            SharedPreferences.Editor editorEdit113 = q0Var2.E().edit();
                            editorEdit113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit113.apply();
                        }
                        f1Var.k().E();
                        f1Var2 = f1Var;
                        f1Var2.u.I();
                        f1Var2.u.H();
                        sVar.g(j2);
                        r1Var3 = r1Var2;
                        r1Var3.v(null);
                    } else {
                        r1Var3 = r1Var2;
                        f1Var2 = f1Var;
                    }
                    String strD7 = f1Var2.j().D();
                    q0Var2.v();
                    SharedPreferences.Editor editorEdit114 = q0Var2.E().edit();
                    editorEdit114.putString("gmp_app_id", strD7);
                    editorEdit114.apply();
                    d0 d0VarJ14 = f1Var2.j();
                    d0VarJ14.z();
                    String str19 = d0VarJ14.n;
                    q0Var2.v();
                    SharedPreferences.Editor editorEdit115 = q0Var2.E().edit();
                    editorEdit115.putString(str5, str19);
                    editorEdit115.apply();
                }
                if (!q0Var2.G().i(zzjc$zza.ANALYTICS_STORAGE)) {
                    r1Var3.v(null);
                }
                f1.c(x1Var);
                x1Var.a0(r1Var3.u());
                f1.b(a4Var);
                ((f1) a4Var.b).f21411a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                z = true;
                if (!z) {
                    f1.d(h0Var);
                    h0Var.f21446j.b("Remote config removed with active feature rollouts");
                    r1Var.v(null);
                }
                if (TextUtils.isEmpty(f1Var2.j().D())) {
                    d0VarJ = f1Var2.j();
                    d0VarJ.z();
                    if (!TextUtils.isEmpty(d0VarJ.n)) {
                        zE = f1Var2.e();
                        sharedPreferences = q0Var2.f21564d;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                            if (boolG4 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                q0Var2.C(!zE);
                            }
                        }
                        if (zE) {
                            f1.c(x1Var);
                            x1Var.T();
                        }
                        i3 i3Var5 = f1Var2.f21420k;
                        f1.c(i3Var5);
                        i3Var5.f21474f.b();
                        f1Var2.m().F(new AtomicReference());
                        u2 u2VarM5 = f1Var2.m();
                        Bundle bundleJ4 = q0Var2.A.j0();
                        u2VarM5.v();
                        u2VarM5.z();
                        u2VarM5.E(new a3(u2VarM5, u2VarM5.O(false), bundleJ4, 0));
                    }
                } else {
                    zE = f1Var2.e();
                    sharedPreferences = q0Var2.f21564d;
                    if (sharedPreferences == null) {
                        zContains = false;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                        if (boolG4 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            q0Var2.C(!zE);
                        }
                    }
                    if (zE) {
                        f1.c(x1Var);
                        x1Var.T();
                    }
                    i3 i3Var6 = f1Var2.f21420k;
                    f1.c(i3Var6);
                    i3Var6.f21474f.b();
                    f1Var2.m().F(new AtomicReference());
                    u2 u2VarM6 = f1Var2.m();
                    Bundle bundleJ5 = q0Var2.A.j0();
                    u2VarM6.v();
                    u2VarM6.z();
                    u2VarM6.E(new a3(u2VarM6, u2VarM6.O(false), bundleJ5, 0));
                }
            } else if (f1Var.e()) {
                f1.b(a4Var);
                if (!a4Var.y0("android.permission.INTERNET")) {
                    f1.d(h0Var);
                    h0Var.f21443g.b("App is missing INTERNET permission");
                }
                if (!a4Var.y0("android.permission.ACCESS_NETWORK_STATE")) {
                    f1.d(h0Var);
                    h0Var.f21443g.b("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!com.google.android.gms.common.wrappers.c.a(context).d()) {
                    if (!a4.d0(context)) {
                        f1.d(h0Var);
                        h0Var.f21443g.b("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!a4.n0(context)) {
                        f1.d(h0Var);
                        h0Var.f21443g.b("AppMeasurementService not registered/enabled");
                    }
                }
                f1.d(h0Var);
                h0Var.f21443g.b("Uploading is not possible. App measurement disabled");
            }
            if (zzrl.zza()) {
                f1.b(a4Var);
                a4Var.v();
                if (a4Var.C0() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    f1.c(x1Var);
                    e1 e1Var3 = new e1(0);
                    e1Var3.b = x1Var;
                    new Thread(e1Var3).start();
                }
            }
            q0Var2.q.a(true);
        }
        f1Var = f1Var3;
        Boolean boolG6 = fVar.G("google_analytics_default_allow_ad_storage");
        boolG = fVar.G("google_analytics_default_allow_analytics_storage");
        q1Var = boolG6 != null ? new q1(boolG6, boolG, -10) : new q1(boolG6, boolG, -10);
        if (q1Var != null) {
            f1.c(x1Var);
            str3 = null;
            x1Var.H(q1Var, j2, fVar.I(null, t.Z0));
        } else {
            str3 = null;
            q1Var = q1VarG;
        }
        f1.c(x1Var);
        x1Var.G(q1Var);
        q0Var2.v();
        int i9 = com.google.android.gms.measurement.internal.o.b(q0Var2.E().getString("dma_consent_settings", str3)).f21539a;
        if (zzox.zza()) {
            str6 = "admob_app_id";
            boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
            if (boolG2 == null) {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                } else {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                }
            } else if (TextUtils.isEmpty(f1Var.j().D())) {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                    it = oVarA.f21542e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                            f1.c(x1Var);
                            x1Var.F(oVarA, fVar.I(null, t.Z0));
                        }
                    }
                }
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    f1.c(x1Var);
                    x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                }
            } else {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                    it = oVarA.f21542e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                            f1.c(x1Var);
                            x1Var.F(oVarA, fVar.I(null, t.Z0));
                        }
                    }
                }
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    f1.c(x1Var);
                    x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                }
            }
        } else {
            str6 = "admob_app_id";
            boolG2 = fVar.G("google_analytics_default_allow_ad_user_data");
            if (boolG2 == null) {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                } else {
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                        it = oVarA.f21542e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                                f1.c(x1Var);
                                x1Var.F(oVarA, fVar.I(null, t.Z0));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f1Var.j().D())) {
                        f1.c(x1Var);
                        x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                    }
                }
            } else if (TextUtils.isEmpty(f1Var.j().D())) {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                    it = oVarA.f21542e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                            f1.c(x1Var);
                            x1Var.F(oVarA, fVar.I(null, t.Z0));
                        }
                    }
                }
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    f1.c(x1Var);
                    x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                }
            } else {
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    oVarA = com.google.android.gms.measurement.internal.o.a(30, zzdtVar.zzg);
                    it = oVarA.f21542e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                            f1.c(x1Var);
                            x1Var.F(oVarA, fVar.I(null, t.Z0));
                        }
                    }
                }
                if (TextUtils.isEmpty(f1Var.j().D())) {
                    f1.c(x1Var);
                    x1Var.P(zzdtVar.zze, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
                }
            }
        }
        boolG3 = fVar.G("google_analytics_tcf_data_enabled");
        if (boolG3 == null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = boolG3.booleanValue();
        }
        if (zBooleanValue) {
            f1.d(h0Var);
            h0Var.n.b("TCF client enabled.");
            f1.c(x1Var);
            x1Var.v();
            x1Var.zzj().n.b("Register tcfPrefChangeListener.");
            if (x1Var.u == null) {
                x1Var.v = new e2(x1Var, (f1) x1Var.b, 1);
                c2 c2Var4 = new c2();
                c2Var4.f21363a = x1Var;
                x1Var.u = c2Var4;
            }
            x1Var.t().D().registerOnSharedPreferenceChangeListener(x1Var.u);
            f1.c(x1Var);
            x1Var.W();
        }
        if (sVar.f() == 0) {
            f1.d(h0Var);
            h0Var.o.c("Persisting first open", Long.valueOf(j2));
            sVar.g(j2);
        }
        f1.c(x1Var);
        u0Var = x1Var.r;
        if (u0Var.c()) {
            q0 q0Var7 = u0Var.b.f21417h;
            f1.b(q0Var7);
            q0Var7.y.v(null);
        }
        if (!f1Var.f()) {
            if (TextUtils.isEmpty(f1Var.j().D())) {
                d0VarJ2 = f1Var.j();
                d0VarJ2.z();
                if (TextUtils.isEmpty(d0VarJ2.n)) {
                    f1Var.n();
                    strD = f1Var.j().D();
                    q0Var2.v();
                    string2 = q0Var2.E().getString("gmp_app_id", null);
                    d0 d0VarJ15 = f1Var.j();
                    d0VarJ15.z();
                    str4 = d0VarJ15.n;
                    q0Var2.v();
                    str5 = str6;
                    if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                        f1.d(h0Var);
                        h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                        q0Var2.v();
                        q0Var2.v();
                        if (q0Var2.E().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit116 = q0Var2.E().edit();
                        editorEdit116.clear();
                        editorEdit116.apply();
                        if (boolValueOf != null) {
                            q0Var2.v();
                            SharedPreferences.Editor editorEdit117 = q0Var2.E().edit();
                            editorEdit117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit117.apply();
                        }
                        f1Var.k().E();
                        f1Var2 = f1Var;
                        f1Var2.u.I();
                        f1Var2.u.H();
                        sVar.g(j2);
                        r1Var3 = r1Var2;
                        r1Var3.v(null);
                    } else {
                        r1Var3 = r1Var2;
                        f1Var2 = f1Var;
                    }
                    String strD8 = f1Var2.j().D();
                    q0Var2.v();
                    SharedPreferences.Editor editorEdit118 = q0Var2.E().edit();
                    editorEdit118.putString("gmp_app_id", strD8);
                    editorEdit118.apply();
                    d0 d0VarJ16 = f1Var2.j();
                    d0VarJ16.z();
                    String str110 = d0VarJ16.n;
                    q0Var2.v();
                    SharedPreferences.Editor editorEdit119 = q0Var2.E().edit();
                    editorEdit119.putString(str5, str110);
                    editorEdit119.apply();
                } else {
                    r1Var3 = r1Var2;
                    f1Var2 = f1Var;
                }
            } else {
                f1Var.n();
                strD = f1Var.j().D();
                q0Var2.v();
                string2 = q0Var2.E().getString("gmp_app_id", null);
                d0 d0VarJ17 = f1Var.j();
                d0VarJ17.z();
                str4 = d0VarJ17.n;
                q0Var2.v();
                str5 = str6;
                if (a4.i0(strD, string2, str4, q0Var2.E().getString(str5, null))) {
                    f1.d(h0Var);
                    h0Var.f21449m.b("Rechecking which service to use due to a GMP App Id change");
                    q0Var2.v();
                    q0Var2.v();
                    if (q0Var2.E().contains("measurement_enabled")) {
                        boolValueOf = Boolean.valueOf(q0Var2.E().getBoolean("measurement_enabled", true));
                    } else {
                        boolValueOf = null;
                    }
                    SharedPreferences.Editor editorEdit1110 = q0Var2.E().edit();
                    editorEdit1110.clear();
                    editorEdit1110.apply();
                    if (boolValueOf != null) {
                        q0Var2.v();
                        SharedPreferences.Editor editorEdit1111 = q0Var2.E().edit();
                        editorEdit1111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                        editorEdit1111.apply();
                    }
                    f1Var.k().E();
                    f1Var2 = f1Var;
                    f1Var2.u.I();
                    f1Var2.u.H();
                    sVar.g(j2);
                    r1Var3 = r1Var2;
                    r1Var3.v(null);
                } else {
                    r1Var3 = r1Var2;
                    f1Var2 = f1Var;
                }
                String strD9 = f1Var2.j().D();
                q0Var2.v();
                SharedPreferences.Editor editorEdit1112 = q0Var2.E().edit();
                editorEdit1112.putString("gmp_app_id", strD9);
                editorEdit1112.apply();
                d0 d0VarJ18 = f1Var2.j();
                d0VarJ18.z();
                String str111 = d0VarJ18.n;
                q0Var2.v();
                SharedPreferences.Editor editorEdit1113 = q0Var2.E().edit();
                editorEdit1113.putString(str5, str111);
                editorEdit1113.apply();
            }
            if (!q0Var2.G().i(zzjc$zza.ANALYTICS_STORAGE)) {
                r1Var3.v(null);
            }
            f1.c(x1Var);
            x1Var.a0(r1Var3.u());
            f1.b(a4Var);
            ((f1) a4Var.b).f21411a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            z = true;
            if (!z) {
                f1.d(h0Var);
                h0Var.f21446j.b("Remote config removed with active feature rollouts");
                r1Var.v(null);
            }
            if (TextUtils.isEmpty(f1Var2.j().D())) {
                d0VarJ = f1Var2.j();
                d0VarJ.z();
                if (!TextUtils.isEmpty(d0VarJ.n)) {
                    zE = f1Var2.e();
                    sharedPreferences = q0Var2.f21564d;
                    if (sharedPreferences == null) {
                        zContains = false;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                        if (boolG4 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            q0Var2.C(!zE);
                        }
                    }
                    if (zE) {
                        f1.c(x1Var);
                        x1Var.T();
                    }
                    i3 i3Var7 = f1Var2.f21420k;
                    f1.c(i3Var7);
                    i3Var7.f21474f.b();
                    f1Var2.m().F(new AtomicReference());
                    u2 u2VarM7 = f1Var2.m();
                    Bundle bundleJ6 = q0Var2.A.j0();
                    u2VarM7.v();
                    u2VarM7.z();
                    u2VarM7.E(new a3(u2VarM7, u2VarM7.O(false), bundleJ6, 0));
                }
            } else {
                zE = f1Var2.e();
                sharedPreferences = q0Var2.f21564d;
                if (sharedPreferences == null) {
                    zContains = false;
                } else {
                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                }
                if (!zContains) {
                    boolG4 = fVar.G("firebase_analytics_collection_deactivated");
                    if (boolG4 == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        q0Var2.C(!zE);
                    }
                }
                if (zE) {
                    f1.c(x1Var);
                    x1Var.T();
                }
                i3 i3Var8 = f1Var2.f21420k;
                f1.c(i3Var8);
                i3Var8.f21474f.b();
                f1Var2.m().F(new AtomicReference());
                u2 u2VarM8 = f1Var2.m();
                Bundle bundleJ7 = q0Var2.A.j0();
                u2VarM8.v();
                u2VarM8.z();
                u2VarM8.E(new a3(u2VarM8, u2VarM8.O(false), bundleJ7, 0));
            }
        } else if (f1Var.e()) {
            f1.b(a4Var);
            if (!a4Var.y0("android.permission.INTERNET")) {
                f1.d(h0Var);
                h0Var.f21443g.b("App is missing INTERNET permission");
            }
            if (!a4Var.y0("android.permission.ACCESS_NETWORK_STATE")) {
                f1.d(h0Var);
                h0Var.f21443g.b("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!com.google.android.gms.common.wrappers.c.a(context).d()) {
                if (!a4.d0(context)) {
                    f1.d(h0Var);
                    h0Var.f21443g.b("AppMeasurementReceiver not registered/enabled");
                }
                if (!a4.n0(context)) {
                    f1.d(h0Var);
                    h0Var.f21443g.b("AppMeasurementService not registered/enabled");
                }
            }
            f1.d(h0Var);
            h0Var.f21443g.b("Uploading is not possible. App measurement disabled");
        }
        if (zzrl.zza()) {
            f1.b(a4Var);
            a4Var.v();
            if (a4Var.C0() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                f1.c(x1Var);
                e1 e1Var4 = new e1(0);
                e1Var4.b = x1Var;
                new Thread(e1Var4).start();
            }
        }
        q0Var2.q.a(true);
    }

    /* JADX WARN: Code duplicated, block: B:237:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01f0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable thA;
        boolean z;
        Long lValueOf;
        androidx.work.impl.model.s sVar = null;
        switch (this.f23143a) {
            case 0:
                g gVar = (g) this.f23144c;
                Future future = (Future) this.b;
                if ((future instanceof com.google.common.util.concurrent.internal.a) && (thA = ((com.google.common.util.concurrent.internal.a) future).a()) != null) {
                    gVar.onFailure(thA);
                    return;
                }
                try {
                    in.swiggy.android.menu.header.s.r(future);
                    gVar.onSuccess();
                    return;
                } catch (Error e2) {
                    e = e2;
                    gVar.onFailure(e);
                    return;
                } catch (RuntimeException e3) {
                    e = e3;
                    gVar.onFailure(e);
                    return;
                } catch (ExecutionException e4) {
                    gVar.onFailure(e4.getCause());
                    return;
                }
            case 1:
                ((androidx.core.app.e) this.b).f9595a = this.f23144c;
                return;
            case 2:
                Object obj = this.f23144c;
                Object obj2 = this.b;
                try {
                    Method method = androidx.core.app.f.f9616d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        androidx.core.app.f.f9617e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e5) {
                    if (e5.getClass() == RuntimeException.class && e5.getMessage() != null && e5.getMessage().startsWith("Unable to stop")) {
                        throw e5;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 3:
                ((androidx.camera.core.processing.e) this.b).accept(this.f23144c);
                return;
            case 4:
                androidx.work.impl.e eVar = ((androidx.work.impl.foreground.a) this.f23144c).f12594a.f12704f;
                String str = (String) this.b;
                synchronized (eVar.f12587k) {
                    try {
                        androidx.work.impl.c0 c0VarC = eVar.c(str);
                        if (c0VarC != null) {
                            sVar = c0VarC.f12503a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (sVar == null || !sVar.c()) {
                    return;
                }
                synchronized (((androidx.work.impl.foreground.a) this.f23144c).f12595c) {
                    ((androidx.work.impl.foreground.a) this.f23144c).f12598f.put(in.swiggy.android.feature.logout.a.E(sVar), sVar);
                    androidx.work.impl.foreground.a aVar = (androidx.work.impl.foreground.a) this.f23144c;
                    ((androidx.work.impl.foreground.a) this.f23144c).f12599g.put(in.swiggy.android.feature.logout.a.E(sVar), androidx.work.impl.constraints.l.a(aVar.f12600h, sVar, ((androidx.work.impl.utils.taskexecutor.c) aVar.b).b, aVar));
                    break;
                }
                return;
            case 5:
                try {
                    ((com.android.volley.b) this.f23144c).b.put((com.android.volley.h) this.b);
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            case 6:
                d2 d2Var = (d2) this.b;
                Context context = (Context) this.f23144c;
                synchronized (d2Var.f20079e) {
                    d2Var.b(context);
                    break;
                }
                return;
            case 7:
                com.google.android.gms.ads.e eVar2 = (com.google.android.gms.ads.e) this.b;
                try {
                    eVar2.b.L(r2.a(eVar2.f20022a, (z1) this.f23144c));
                    return;
                } catch (RemoteException e6) {
                    com.google.android.gms.ads.internal.util.client.e.d("Failed to load ad.", e6);
                    return;
                }
            case 8:
                com.google.android.gms.analytics.i iVar = (com.google.android.gms.analytics.i) this.b;
                androidx.browser.customtabs.d dVar = iVar.f20300a;
                zzbx zzbxVar = (zzbx) dVar.f899f;
                zzbg zzbgVar = (zzbg) iVar.a(zzbg.class);
                if (TextUtils.isEmpty(zzbgVar.zze())) {
                    zzbgVar.zzj(zzbxVar.zzi().zzb());
                }
                if (dVar.b && TextUtils.isEmpty(zzbgVar.zzd())) {
                    zzbk zzbkVarZze = zzbxVar.zze();
                    zzbgVar.zzi(zzbkVarZze.zza());
                    zzbgVar.zzh(zzbkVarZze.zzb());
                }
                Iterator it = ((com.google.android.gms.analytics.n) this.f23144c).b.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    defpackage.e.c();
                    return;
                }
                c0.h("deliver should be called from worker thread");
                c0.b(iVar.f20301c, "Measurement must be submitted");
                ArrayList<com.google.android.gms.analytics.o> arrayList = iVar.f20306h;
                if (arrayList.isEmpty()) {
                    return;
                }
                HashSet hashSet = new HashSet();
                for (com.google.android.gms.analytics.o oVar : arrayList) {
                    Uri uriZzb = oVar.zzb();
                    if (!hashSet.contains(uriZzb)) {
                        hashSet.add(uriZzb);
                        oVar.a(iVar);
                    }
                }
                return;
            case 9:
                o0 o0Var = (o0) this.f23144c;
                zak zakVar = (zak) this.b;
                ConnectionResult connectionResult = zakVar.b;
                if (connectionResult.b == 0) {
                    zav zavVar = zakVar.f21787c;
                    c0.i(zavVar);
                    ConnectionResult connectionResult2 = zavVar.f20808c;
                    if (connectionResult2.b != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult2)), new Exception());
                        o0Var.f20659g.e(connectionResult2);
                        o0Var.f20658f.disconnect();
                        return;
                    }
                    e0 e0Var = o0Var.f20659g;
                    IBinder iBinder = zavVar.b;
                    com.google.android.gms.common.internal.l lVarD = iBinder == null ? null : com.google.android.gms.common.internal.a.d(iBinder);
                    Set set = o0Var.f20656d;
                    e0Var.getClass();
                    if (lVarD == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        e0Var.e(new ConnectionResult(4, null, null));
                    } else {
                        e0Var.f20621d = lVarD;
                        e0Var.f20622e = set;
                        if (e0Var.f20619a) {
                            ((com.google.android.gms.common.api.g) e0Var.b).getRemoteService(lVarD, set);
                        }
                    }
                } else {
                    o0Var.f20659g.e(connectionResult);
                }
                o0Var.f20658f.disconnect();
                return;
            case 10:
                ((p1) this.b).zzd();
                if (com.google.android.gms.ads.internal.client.o.a()) {
                    ((p1) this.b).zzl().E(this);
                    return;
                }
                z = ((com.google.android.gms.measurement.internal.m) this.f23144c).f21527c != 0;
                ((com.google.android.gms.measurement.internal.m) this.f23144c).f21527c = 0L;
                if (z) {
                    ((com.google.android.gms.measurement.internal.m) this.f23144c).c();
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                u3 u3Var = ((h1) this.f23144c).f21450a;
                u3Var.X();
                zzaf zzafVar = (zzaf) this.b;
                if (zzafVar.f21736c.a() == null) {
                    u3Var.getClass();
                    String str2 = zzafVar.f21735a;
                    c0.i(str2);
                    zzp zzpVarI = u3Var.I(str2);
                    if (zzpVarI != null) {
                        u3Var.l(zzafVar, zzpVarI);
                        return;
                    }
                    return;
                }
                u3Var.getClass();
                String str3 = zzafVar.f21735a;
                c0.i(str3);
                zzp zzpVarI2 = u3Var.I(str3);
                if (zzpVarI2 != null) {
                    u3Var.D(zzafVar, zzpVarI2);
                    return;
                }
                return;
            case 13:
                ((x1) this.b).R((List) this.f23144c);
                return;
            case 14:
                x1 x1Var = (x1) this.b;
                String str4 = (String) this.f23144c;
                f1 f1Var = (f1) x1Var.b;
                d0 d0VarJ = f1Var.j();
                String str5 = d0VarJ.q;
                z = (str5 == null || str5.equals(str4)) ? false : true;
                d0VarJ.q = str4;
                if (z) {
                    f1Var.j().E();
                    return;
                }
                return;
            case 15:
                x1 x1Var2 = ((AppMeasurementDynamiteService) this.f23144c).f21316a.p;
                f1.c(x1Var2);
                in.swiggy.android.mndutils.n nVar = (in.swiggy.android.mndutils.n) this.b;
                x1Var2.v();
                x1Var2.z();
                t1 t1Var = x1Var2.f21708e;
                if (nVar != t1Var) {
                    c0.l(t1Var == null, "EventInterceptor already set.");
                }
                x1Var2.f21708e = nVar;
                return;
            case 16:
                zzdl zzdlVar = (zzdl) this.b;
                x1 x1Var3 = (x1) this.f23144c;
                i3 i3VarY = x1Var3.y();
                f1 f1Var2 = (f1) x1Var3.b;
                if (i3VarY.t().G().i(zzjc$zza.ANALYTICS_STORAGE)) {
                    q0 q0VarT = i3VarY.t();
                    ((f1) i3VarY.b).n.getClass();
                    if (!q0VarT.B(System.currentTimeMillis()) && i3VarY.t().s.f() != 0) {
                        lValueOf = Long.valueOf(i3VarY.t().s.f());
                    }
                    if (lValueOf == null) {
                        a4 a4Var = f1Var2.f21421l;
                        f1.b(a4Var);
                        a4Var.R(zzdlVar, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            zzdlVar.zza(null);
                            return;
                        } catch (RemoteException e7) {
                            h0 h0Var = f1Var2.f21418i;
                            f1.d(h0Var);
                            h0Var.f21443g.c("getSessionId failed with exception", e7);
                            return;
                        }
                    }
                }
                i3VarY.zzj().f21448l.b("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                if (lValueOf == null) {
                    zzdlVar.zza(null);
                    return;
                }
                a4 a4Var2 = f1Var2.f21421l;
                f1.b(a4Var2);
                a4Var2.R(zzdlVar, lValueOf.longValue());
                return;
            case 17:
                AppMeasurementDynamiteService appMeasurementDynamiteService = (AppMeasurementDynamiteService) this.f23144c;
                a4 a4Var3 = appMeasurementDynamiteService.f21316a.f21421l;
                f1.b(a4Var3);
                zzdl zzdlVar2 = (zzdl) this.b;
                f1 f1Var3 = appMeasurementDynamiteService.f21316a;
                a4Var3.U(zzdlVar2, f1Var3.A != null && f1Var3.A.booleanValue());
                return;
            case 18:
                synchronized (((c3) this.f23144c)) {
                    try {
                        ((c3) this.f23144c).f21364a = false;
                        if (!((c3) this.f23144c).f21365c.J()) {
                            ((c3) this.f23144c).f21365c.zzj().o.b("Connected to service");
                            u2 u2Var = ((c3) this.f23144c).f21365c;
                            com.google.android.gms.measurement.internal.c0 c0Var = (com.google.android.gms.measurement.internal.c0) this.b;
                            u2Var.v();
                            u2Var.f21653e = c0Var;
                            u2Var.N();
                            u2Var.M();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                u3 u3Var2 = (u3) this.b;
                u3Var2.X();
                Runnable runnable = (Runnable) this.f23144c;
                u3Var2.zzl().v();
                if (u3Var2.p == null) {
                    u3Var2.p = new ArrayList();
                }
                u3Var2.p.add(runnable);
                u3Var2.Z();
                return;
            case 20:
                ((View) this.b).setLayoutParams((ViewGroup.LayoutParams) this.f23144c);
                return;
            case 21:
                boolean zIsPopupShowing = ((AutoCompleteTextView) this.b).isPopupShowing();
                com.google.android.material.textfield.n nVar2 = (com.google.android.material.textfield.n) ((com.google.android.material.textfield.j) this.f23144c).b;
                nVar2.g(zIsPopupShowing);
                nVar2.f22500i = zIsPopupShowing;
                return;
            case 22:
                ((EditText) this.b).removeTextChangedListener(((com.google.android.material.textfield.t) ((com.google.android.material.textfield.c) this.f23144c).b).f22527d);
                return;
            case 23:
                com.google.android.play.core.splitinstall.testing.a aVar2 = (com.google.android.play.core.splitinstall.testing.a) this.b;
                com.google.android.play.core.splitinstall.b bVar = (com.google.android.play.core.splitinstall.b) this.f23144c;
                aVar2.f22841f.B(bVar);
                aVar2.f22842g.B(bVar);
                return;
            case 24:
                com.moengage.firebase.internal.observer.c.c((com.moengage.firebase.internal.observer.c) this.b, (com.moengage.core.internal.notifier.action.a) this.f23144c);
                return;
            case 25:
                com.moengage.campaigns.core.internal.observers.j jVar = (com.moengage.campaigns.core.internal.observers.j) this.b;
                com.moengage.core.internal.model.t tVar = jVar.f23896c;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.observers.e(jVar, 0), 7);
                    Boolean boolA = ((com.moengage.core.internal.notifier.action.a) this.f23144c).b.a();
                    boolean zBooleanValue = boolA != null ? boolA.booleanValue() : false;
                    com.google.android.play.core.integrity.d dVar2 = com.moengage.pushamp.internal.g.f24635a;
                    com.moengage.pushamp.internal.g.a(tVar).b(jVar.b, zBooleanValue);
                    return;
                } catch (Throwable th4) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th4, null, new com.moengage.pushamp.internal.observers.e(jVar, 1), 4);
                    return;
                }
            case 26:
                com.swiggy.lynx.plugin.core.webnavigate.c cVar = (com.swiggy.lynx.plugin.core.webnavigate.c) this.b;
                String str6 = cVar.f27001a;
                Map map = cVar.b;
                boolean z2 = cVar.f27002c;
                ((com.swiggy.lynx.webinterface.c) this.f23144c).u0(str6, map, z2, z2, cVar.f27004e, cVar.f27005f);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                com.swiggy.lynx.view.b bVar2 = (com.swiggy.lynx.view.b) this.b;
                bVar2.evaluateJavascript("javascript: " + bVar2.f27016e + '(' + ((z) this.f23144c) + ')', null);
                return;
            case 28:
                ((HomeActivity) this.f23144c).c1();
                return;
            default:
                ((in.swiggy.android.dls.imageloading.b) ((in.swiggy.android.commonsui.utils.dls.b) this.f23144c).f32578e).u();
                return;
        }
    }

    public String toString() {
        switch (this.f23143a) {
            case 0:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(h.class.getSimpleName());
                g gVar = (g) this.f23144c;
                com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                ((com.google.net.cronet.okhttptransport.b) aVar.f73384d).b = bVar;
                aVar.f73384d = bVar;
                bVar.f23455a = gVar;
                return aVar.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(int i2) {
        this.f23143a = i2;
    }

    public /* synthetic */ h(Object obj, Object obj2, boolean z, int i2) {
        this.f23143a = i2;
        this.f23144c = obj;
        this.b = obj2;
    }
}

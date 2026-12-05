package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.client.c;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.internal.util.client.g;
import com.google.android.gms.common.d;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbui implements zzbuk {
    public static zzbuk zza;
    static zzbuk zzb;
    static zzbuk zzc;
    static Boolean zzd;
    private static final Object zze = new Object();
    private final Object zzf;
    private final Context zzg;
    private final WeakHashMap zzh;
    private final ExecutorService zzi;
    private final VersionInfoParcel zzj;
    private final PackageInfo zzk;
    private final String zzl;
    private final String zzm;
    private final AtomicBoolean zzn;
    private boolean zzo;
    private Set zzp;

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    public zzbui(Context context, VersionInfoParcel versionInfoParcel) {
        PackageInfo packageInfoC;
        String country;
        this.zzf = new Object();
        this.zzh = new WeakHashMap();
        zzfrk.zza();
        this.zzi = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.zzn = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzg = context;
        this.zzj = versionInfoParcel;
        String string = null;
        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzia)).booleanValue()) {
            zzfrl zzfrlVar = c.f20218a;
            if (context == null || context.getApplicationInfo() == null) {
                packageInfoC = null;
            } else {
                try {
                    packageInfoC = com.google.android.gms.common.wrappers.c.a(context).c(0, context.getApplicationInfo().packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfoC = null;
                }
            }
        } else {
            packageInfoC = null;
        }
        this.zzk = packageInfoC;
        zzbcm zzbcmVar = zzbcv.zzhY;
        v vVar = v.f20136d;
        if (((Boolean) vVar.f20138c.zzb(zzbcmVar)).booleanValue()) {
            zzfrl zzfrlVar2 = c.f20218a;
            country = Locale.getDefault().getCountry();
        } else {
            country = "unknown";
        }
        this.zzl = country;
        if (((Boolean) vVar.f20138c.zzb(zzbcmVar)).booleanValue()) {
            Context context2 = this.zzg;
            zzfrl zzfrlVar3 = c.f20218a;
            if (context2 != null) {
                try {
                    PackageInfo packageInfoC2 = com.google.android.gms.common.wrappers.c.a(context2).c(128, "com.android.vending");
                    if (packageInfoC2 != null) {
                        string = Integer.toString(packageInfoC2.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
        } else {
            string = "unknown";
        }
        this.zzm = string;
        if (((Integer) v.f20136d.f20138c.zzb(zzbcv.zzhU)).intValue() > 0) {
            this.zzp = new HashSet();
        }
    }

    public static zzbuk zza(Context context) {
        synchronized (zze) {
            try {
                if (zza == null) {
                    if (zzl(context)) {
                        zza = new zzbui(context, new VersionInfoParcel(12451000, 12451000));
                    } else {
                        zza = new zzbuj();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zza;
    }

    public static zzbuk zzb(Context context, VersionInfoParcel versionInfoParcel) {
        synchronized (zze) {
            try {
                if (zzc == null) {
                    boolean z = false;
                    if (((Boolean) zzben.zzc.zze()).booleanValue()) {
                        if (!((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzhS)).booleanValue() || ((Boolean) zzben.zza.zze()).booleanValue()) {
                            z = true;
                        }
                    }
                    if (zzl(context)) {
                        zzbui zzbuiVar = new zzbui(context, versionInfoParcel);
                        zzbuiVar.zzk();
                        zzbuiVar.zzj();
                        zzc = zzbuiVar;
                    } else if (!z || context == null) {
                        zzc = new zzbuj();
                    } else {
                        zzbui zzbuiVar2 = new zzbui(context, versionInfoParcel, true);
                        zzbuiVar2.zzk();
                        zzbuiVar2.zzj();
                        zzc = zzbuiVar2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzc;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:10:0x0029, B:13:0x003b, B:14:0x0042), top: B:19:0x0003 }] */
    public static zzbuk zzc(Context context) {
        synchronized (zze) {
            try {
                if (zzb == null) {
                    zzbcm zzbcmVar = zzbcv.zzhT;
                    v vVar = v.f20136d;
                    if (((Boolean) vVar.f20138c.zzb(zzbcmVar)).booleanValue()) {
                        if (((Boolean) vVar.f20138c.zzb(zzbcv.zzhS)).booleanValue()) {
                            zzb = new zzbuj();
                        } else {
                            zzb = new zzbui(context, new VersionInfoParcel(12451000, 12451000));
                        }
                    } else {
                        zzb = new zzbuj();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzb;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:10:0x0029, B:13:0x0033, B:14:0x003a), top: B:19:0x0003 }] */
    public static zzbuk zzd(Context context, VersionInfoParcel versionInfoParcel) {
        synchronized (zze) {
            try {
                if (zzb == null) {
                    zzbcm zzbcmVar = zzbcv.zzhT;
                    v vVar = v.f20136d;
                    if (((Boolean) vVar.f20138c.zzb(zzbcmVar)).booleanValue()) {
                        if (((Boolean) vVar.f20138c.zzb(zzbcv.zzhS)).booleanValue()) {
                            zzb = new zzbuj();
                        } else {
                            zzb = new zzbui(context, versionInfoParcel);
                        }
                    } else {
                        zzb = new zzbuj();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzb;
    }

    public static String zze(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String zzf(Throwable th) {
        return zzfvt.zzc(c.a(zze(th), "SHA-256"));
    }

    private final void zzj() {
        Thread.setDefaultUncaughtExceptionHandler(new zzbug(this, Thread.getDefaultUncaughtExceptionHandler()));
    }

    private final void zzk() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.zzf) {
            this.zzh.put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new zzbuh(this, thread.getUncaughtExceptionHandler()));
    }

    private static boolean zzl(Context context) {
        if (context == null) {
            return false;
        }
        synchronized (zze) {
            try {
                if (zzd == null) {
                    zzd = Boolean.valueOf(u.f20132e.f20135d.nextInt(100) < ((Integer) v.f20136d.f20138c.zzb(zzbcv.zzmW)).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzd.booleanValue()) {
            if (!((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzhS)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void zzg(Thread thread, Throwable th) {
        if (th != null) {
            boolean zI = false;
            boolean zEquals = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zI |= c.i(stackTraceElement.getClassName());
                    zEquals |= zzbui.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            int iIntValue = ((Integer) v.f20136d.f20138c.zzb(zzbcv.zzhU)).intValue();
            if (iIntValue > 0) {
                if (this.zzp.size() >= iIntValue) {
                    return;
                }
                String strZzf = zzf(th);
                if (this.zzp.contains(strZzf)) {
                    return;
                } else {
                    this.zzp.add(strZzf);
                }
            }
            if (!zI || zEquals) {
                return;
            }
            if (!this.zzo) {
                zzh(th, "");
            }
            if (this.zzn.getAndSet(true) || !((Boolean) zzben.zzc.zze()).booleanValue()) {
                return;
            }
            zzbcf.zzc(this.zzg);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuk
    public final void zzh(Throwable th, String str) {
        if (this.zzo) {
            return;
        }
        zzi(th, str, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.zzbuk
    public final void zzi(Throwable th, String str, float f2) {
        Throwable th2;
        String packageName;
        PackageInfo packageInfoC;
        ActivityManager activityManager;
        ActivityManager.MemoryInfo memoryInfo;
        if (this.zzo) {
            return;
        }
        zzfrl zzfrlVar = c.f20218a;
        boolean zD = false;
        if (((Boolean) zzbfe.zze.zze()).booleanValue()) {
            th2 = th;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                linkedList.push(cause);
            }
            th2 = null;
            while (!linkedList.isEmpty()) {
                Throwable th3 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th3.getStackTrace();
                boolean z = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzcB)).booleanValue() && stackTrace != null && stackTrace.length == 0 && c.i(th3.getClass().getName());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th3.getClass().getName(), "<filtered>", "<filtered>", 1));
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (c.i(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                            arrayList.add(stackTraceElement);
                        } else {
                            arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                        }
                    }
                }
                if (z) {
                    th2 = th2 == null ? new Throwable(th3.getMessage()) : new Throwable(th3.getMessage(), th2);
                    th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
            }
        }
        if (th2 != null) {
            String name = th.getClass().getName();
            String strZze = zze(th);
            String strZzf = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzjd)).booleanValue() ? zzf(th) : "";
            double d2 = f2;
            double dRandom = Math.random();
            int i2 = f2 > b.DEFAULT_ASPECT_RATIO ? (int) (1.0f / f2) : 1;
            if (dRandom < d2) {
                ArrayList<String> arrayList2 = new ArrayList();
                try {
                    zD = com.google.android.gms.common.wrappers.c.a(this.zzg).d();
                } catch (Throwable th4) {
                    e.d("Error fetching instant app info", th4);
                }
                try {
                    packageName = this.zzg.getPackageName();
                } catch (Throwable unused) {
                    e.e("Cannot obtain package name, proceeding.");
                    packageName = "unknown";
                }
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zD)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
                String str2 = Build.MANUFACTURER;
                String strM = Build.MODEL;
                if (!strM.startsWith(str2)) {
                    strM = w.m(str2, " ", strM);
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter(LogSubCategory.Context.DEVICE, strM);
                VersionInfoParcel versionInfoParcel = this.zzj;
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("js", versionInfoParcel.f20212a).appendQueryParameter(AppsFlyerProperties.APP_ID, packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", strZze);
                v vVar = v.f20136d;
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("eids", TextUtils.join(",", vVar.f20137a.zza())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "756340629").appendQueryParameter("rc", PaymentConstants.ENVIRONMENT.DEV).appendQueryParameter("sampling_rate", Integer.toString(i2)).appendQueryParameter("pb_tm", String.valueOf(zzbfe.zzc.zze()));
                Context context = this.zzg;
                d.b.getClass();
                Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("gmscv", String.valueOf(d.a(context))).appendQueryParameter("lite", true != versionInfoParcel.f20215e ? "0" : "1");
                if (!TextUtils.isEmpty(strZzf)) {
                    builderAppendQueryParameter5.appendQueryParameter(PayU3DS2Constants.HASH, strZzf);
                }
                if (((Boolean) vVar.f20138c.zzb(zzbcv.zzhZ)).booleanValue()) {
                    if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
                        memoryInfo = null;
                    } else {
                        memoryInfo = new ActivityManager.MemoryInfo();
                        try {
                            activityManager.getMemoryInfo(memoryInfo);
                        } catch (NullPointerException unused2) {
                            e.e("Error retrieving the memory information.");
                        }
                    }
                    if (memoryInfo != null) {
                        builderAppendQueryParameter5.appendQueryParameter("available_memory", Long.toString(memoryInfo.availMem));
                        builderAppendQueryParameter5.appendQueryParameter("total_memory", Long.toString(memoryInfo.totalMem));
                        builderAppendQueryParameter5.appendQueryParameter("is_low_memory", true != memoryInfo.lowMemory ? "0" : "1");
                    }
                }
                if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzhY)).booleanValue()) {
                    String str3 = this.zzl;
                    if (!TextUtils.isEmpty(str3)) {
                        builderAppendQueryParameter5.appendQueryParameter("countrycode", str3);
                    }
                    String str4 = this.zzm;
                    if (!TextUtils.isEmpty(str4)) {
                        builderAppendQueryParameter5.appendQueryParameter("psv", str4);
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        packageInfoC = WebView.getCurrentWebViewPackage();
                    } else if (context == null) {
                        packageInfoC = null;
                    } else {
                        try {
                            packageInfoC = com.google.android.gms.common.wrappers.c.a(context).c(128, "com.android.webview");
                        } catch (PackageManager.NameNotFoundException unused3) {
                            packageInfoC = null;
                        }
                    }
                    if (packageInfoC != null) {
                        builderAppendQueryParameter5.appendQueryParameter("wvvc", Integer.toString(packageInfoC.versionCode));
                        builderAppendQueryParameter5.appendQueryParameter("wvvn", packageInfoC.versionName);
                        builderAppendQueryParameter5.appendQueryParameter("wvpn", packageInfoC.packageName);
                    }
                }
                PackageInfo packageInfo = this.zzk;
                if (packageInfo != null) {
                    builderAppendQueryParameter5.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                    builderAppendQueryParameter5.appendQueryParameter("appvn", packageInfo.versionName);
                }
                arrayList2.add(builderAppendQueryParameter5.toString());
                for (final String str5 : arrayList2) {
                    final g gVar = new g();
                    this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbuf
                        @Override // java.lang.Runnable
                        public final void run() {
                            gVar.a(str5);
                        }
                    });
                }
            }
        }
    }

    public zzbui(Context context, VersionInfoParcel versionInfoParcel, boolean z) {
        this(context, versionInfoParcel);
        this.zzo = true;
    }
}

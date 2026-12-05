package com.google.android.gms.security;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.dynamite.e;
import com.google.android.gms.internal.common.zzh;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f21774a = d.b;
    public static final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f21775c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f21776d = false;

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x003e, B:15:0x0043, B:12:0x002a, B:17:0x0045, B:19:0x004a, B:25:0x0056, B:27:0x005a, B:30:0x0084, B:33:0x0094, B:34:0x0099, B:36:0x009b, B:37:0x00a9), top: B:40:0x0014, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009b A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x003e, B:15:0x0043, B:12:0x002a, B:17:0x0045, B:19:0x004a, B:25:0x0056, B:27:0x005a, B:30:0x0084, B:33:0x0094, B:34:0x0099, B:36:0x009b, B:37:0x00a9), top: B:40:0x0014, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        boolean z;
        Context contextCreatePackageContext;
        Context context2;
        c0.j(context, "Context must not be null");
        f21774a.getClass();
        d.d(context);
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (b) {
            Context context3 = null;
            if (f21776d) {
                z = f21776d;
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                if (contextCreatePackageContext != null) {
                    f21776d = true;
                    if (!z) {
                        zzj.zzb("com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats2", contextCreatePackageContext.getClassLoader(), zzi.zzb(Context.class, context), zzh.zza(jUptimeMillis), zzh.zza(SystemClock.uptimeMillis()));
                    }
                    context3 = contextCreatePackageContext;
                }
                if (context3 != null) {
                    b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    LogInstrumentation.e("ProviderInstaller", "Failed to get remote context");
                    throw new GooglePlayServicesNotAvailableException(8);
                }
            }
            try {
                context2 = e.c(context, e.f20926e, "com.google.android.gms.providerinstaller.dynamite").f20935a;
            } catch (DynamiteModule$LoadingException e2) {
                LogInstrumentation.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e2.getMessage())));
                context2 = null;
            }
            if (context2 != null) {
                b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            z = f21776d;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext != null) {
                f21776d = true;
                if (!z) {
                    try {
                        zzj.zzb("com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats2", contextCreatePackageContext.getClassLoader(), zzi.zzb(Context.class, context), zzh.zza(jUptimeMillis), zzh.zza(SystemClock.uptimeMillis()));
                    } catch (Exception e3) {
                        LogInstrumentation.w("ProviderInstaller", "Failed to report request stats: ".concat(e3.toString()));
                    }
                }
                context3 = contextCreatePackageContext;
            }
            if (context3 != null) {
                b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                return;
            } else {
                LogInstrumentation.e("ProviderInstaller", "Failed to get remote context");
                throw new GooglePlayServicesNotAvailableException(8);
            }
            throw th;
        }
    }

    public static void b(Context context, String str) throws GooglePlayServicesNotAvailableException {
        try {
            if (f21775c == null) {
                f21775c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f21775c.invoke(null, context);
        } catch (Exception e2) {
            Throwable cause = e2.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                LogInstrumentation.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e2.toString() : cause.toString())));
            }
            throw new GooglePlayServicesNotAvailableException(8);
        }
    }
}

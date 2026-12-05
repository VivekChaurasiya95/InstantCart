package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import androidx.collection.z0;
import com.google.common.base.Optional;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzin {

    public static class zza {
        private static volatile Optional<zzil> zza;

        private zza() {
        }

        public static Optional<zzil> zza(Context context) {
            Optional<zzil> optional;
            Optional<zzil> optionalZza;
            Optional<zzil> optional2 = zza;
            if (optional2 != null) {
                return optional2;
            }
            synchronized (zza.class) {
                try {
                    optional = zza;
                    if (optional == null) {
                        new zzin();
                        if (zzio.zza(Build.TYPE, Build.TAGS)) {
                            if (zzia.zza() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            optionalZza = zzin.zza(context);
                        } else {
                            optionalZza = Optional.a();
                        }
                        optional = optionalZza;
                        zza = optional;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return optional;
        }
    }

    private static zzil zza(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                z0 z0Var = new z0(0);
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        LogInstrumentation.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        zzig zzigVar = new zzig(z0Var);
                        bufferedReader.close();
                        return zzigVar;
                    }
                    String[] strArrSplit = line.split(" ", 3);
                    if (strArrSplit.length != 3) {
                        LogInstrumentation.e("HermeticFileOverrides", "Invalid: " + line);
                    } else {
                        String strZza = zza(strArrSplit[0]);
                        String strDecode = Uri.decode(zza(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String strZza2 = zza(strArrSplit[2]);
                            strDecode2 = Uri.decode(strZza2);
                            if (strDecode2.length() < 1024 || strDecode2 == strZza2) {
                                map.put(strZza2, strDecode2);
                            }
                        }
                        z0 z0Var2 = (z0) z0Var.get(strZza);
                        if (z0Var2 == null) {
                            z0Var2 = new z0(0);
                            z0Var.put(strZza, z0Var2);
                        }
                        z0Var2.put(strDecode, strDecode2);
                    }
                    a.n(e);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            a.n(e2);
            return null;
        }
    }

    private static Optional<File> zzb(Context context) {
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? Optional.d(file) : Optional.a();
        } catch (RuntimeException e2) {
            LogInstrumentation.e("HermeticFileOverrides", "no data dir", e2);
            return Optional.a();
        }
    }

    public static Optional<zzil> zza(Context context) {
        Optional<zzil> optionalA;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            Optional<File> optionalZzb = zzb(context);
            if (optionalZzb.c()) {
                optionalA = Optional.d(zza(context, (File) optionalZzb.b()));
            } else {
                optionalA = Optional.a();
            }
            return optionalA;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static final String zza(String str) {
        return new String(str);
    }
}

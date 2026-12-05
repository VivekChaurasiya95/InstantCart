package com.google.android.gms.net;

import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.dynamite.e;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f21771a = d.b;
    public static final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f21772c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f21773d = "0";

    public static boolean a() {
        e eVar;
        synchronized (b) {
            eVar = f21772c;
        }
        return eVar != null;
    }

    public static void b(Context context) {
        synchronized (b) {
            try {
                if (a()) {
                    return;
                }
                c0.j(context, "Context must not be null");
                ClassLoader classLoader = a.class.getClassLoader();
                c0.i(classLoader);
                try {
                    classLoader.loadClass("org.chromium.net.CronetEngine");
                    int apiLevel = ApiVersion.getApiLevel();
                    d dVar = f21771a;
                    dVar.getClass();
                    d.d(context);
                    try {
                        e eVarC = e.c(context, e.b, "com.google.android.gms.cronet_dynamite");
                        try {
                            Class<?> clsLoadClass = eVarC.f20935a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                            if (clsLoadClass.getClassLoader() == a.class.getClassLoader()) {
                                LogInstrumentation.e("a", "ImplVersion class is missing from Cronet module.");
                                throw new GooglePlayServicesNotAvailableException(8);
                            }
                            Method method = clsLoadClass.getMethod("getApiLevel", null);
                            Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                            Integer num = (Integer) method.invoke(null, null);
                            c0.i(num);
                            int iIntValue = num.intValue();
                            String str = (String) method2.invoke(null, null);
                            c0.i(str);
                            f21773d = str;
                            if (apiLevel <= iIntValue) {
                                f21772c = eVarC;
                                return;
                            }
                            if (dVar.b(context, 2, "cr") == null) {
                                LogInstrumentation.e("a", "Unable to fetch error resolution intent");
                                throw new GooglePlayServicesNotAvailableException(2);
                            }
                            String str2 = f21773d;
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 174);
                            sb.append("Google Play Services update is required. The API Level of the client is ");
                            sb.append(apiLevel);
                            sb.append(". The API Level of the implementation is ");
                            sb.append(iIntValue);
                            sb.append(". The Cronet implementation version is ");
                            sb.append(str2);
                            throw new GooglePlayServicesRepairableException(sb.toString());
                        } catch (Exception e2) {
                            LogInstrumentation.e("a", "Unable to read Cronet version from the Cronet module ", e2);
                            throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(8).initCause(e2));
                        }
                    } catch (DynamiteModule$LoadingException e3) {
                        LogInstrumentation.e("a", "Unable to load Cronet module", e3);
                        throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(8).initCause(e3));
                    }
                } catch (ClassNotFoundException e4) {
                    LogInstrumentation.e("a", "Cronet API is not available. Have you included all required dependencies?");
                    throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(10).initCause(e4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

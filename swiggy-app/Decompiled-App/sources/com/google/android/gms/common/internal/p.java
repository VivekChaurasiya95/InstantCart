package com.google.android.gms.common.internal;

import android.util.Log;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final k b = new k("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f20787c = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f20788a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    public final String a(String str) throws Throwable {
        IOException e2;
        ?? r2;
        InputStream resourceAsStream;
        k kVar = b;
        c0.g(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.f20788a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        ?? r6 = 0;
        r6 = 0;
        r6 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = p.class.getResourceAsStream(RemoteSettings.FORWARD_SLASH_STRING + str + ".properties");
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        String property = properties.getProperty(LoggingConstants.VERSION_KEY, null);
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                        sb.append(str);
                        sb.append(" version is ");
                        sb.append(property);
                        String string = sb.toString();
                        r6 = property;
                        if (Log.isLoggable(kVar.f20771a, 2)) {
                            LogInstrumentation.v("LibraryVersion", kVar.f(string));
                            r6 = property;
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 43);
                        sb2.append("Failed to get app version for libraryName: ");
                        sb2.append(str);
                        kVar.e("LibraryVersion", sb2.toString());
                    }
                } catch (IOException e3) {
                    e2 = e3;
                    ?? r8 = r6;
                    inputStream = resourceAsStream;
                    r2 = r8;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
                    sb3.append("Failed to get app version for libraryName: ");
                    sb3.append(str);
                    kVar.c("LibraryVersion", sb3.toString(), e2);
                    InputStream inputStream2 = inputStream;
                    r6 = r2;
                    resourceAsStream = inputStream2;
                } catch (Throwable th) {
                    th = th;
                    r6 = resourceAsStream;
                    if (r6 != 0) {
                        in.swiggy.android.network.interceptors.v.g(r6);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e2 = e4;
            r2 = 0;
        }
        if (resourceAsStream != null) {
            in.swiggy.android.network.interceptors.v.g(resourceAsStream);
        }
        if (r6 == 0) {
            kVar.a("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r6 = "UNKNOWN";
        }
        concurrentHashMap.put(str, r6);
        return r6;
    }
}

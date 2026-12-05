package com.payu.crashlogger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.impl.f1;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.measurement.internal.w;
import com.google.common.base.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.crashlogger.request.f;
import com.payu.crashlogger.request.g;
import com.payu.crashlogger.request.h;
import com.payu.crashlogger.request.i;
import com.payu.crashlogger.request.j;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyperutil.constants.LogLevel;
import java.lang.reflect.Field;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.u0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/payu/crashlogger/CrashProviderInitializer;", "Landroidx/startup/a;", "", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "payu-crash-reporting-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CrashProviderInitializer implements androidx.startup.a {
    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m252create(@NotNull Context context) throws JSONException {
        String str;
        String string;
        int iMin;
        context.getClass();
        HashMap map = d.f25101a;
        Context applicationContext = ((Application) context).getApplicationContext();
        applicationContext.getClass();
        d.b = applicationContext;
        try {
            ClassLoader classLoader = d.class.getClassLoader();
            Class<?> clsLoadClass = classLoader != null ? classLoader.loadClass("com.payu.custombrowser.Bank") : null;
            Field field = clsLoadClass != null ? clsLoadClass.getField("Version") : null;
            Object obj = field != null ? field.get(null) : null;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                d.f25101a.put("cb", str);
            }
            String strK = e.k("com.payu.upisdk.BuildConfig");
            if (!TextUtils.isEmpty(strK)) {
                d.f25101a.put("upisdk", strK);
            }
            String strK2 = e.k("com.payu.india.BuildConfig");
            if (!TextUtils.isEmpty(strK2)) {
                d.f25101a.put("pgsdk", strK2);
            }
            String strK3 = e.k("com.payu.gpay.BuildConfig");
            if (!TextUtils.isEmpty(strK3)) {
                d.f25101a.put("gpay", strK3);
            }
            String strK4 = e.k("com.payu.phonepe.BuildConfig");
            if (!TextUtils.isEmpty(strK4)) {
                d.f25101a.put("phonepe", strK4);
            }
            String strK5 = e.k("com.payu.olamoney.BuildConfig");
            if (!TextUtils.isEmpty(strK5)) {
                d.f25101a.put("olamoney", strK5);
            }
            String strK6 = e.k("com.payu.socketverification.BuildConfig");
            if (!TextUtils.isEmpty(strK6)) {
                d.f25101a.put("core-network", strK6);
            }
            for (String str2 : e.s(d.b)) {
                String strK7 = e.k(str2 + ".BuildConfig");
                HashMap map2 = d.f25101a;
                str2.getClass();
                map2.put(str2, strK7);
            }
            Context context2 = d.b;
            if (context2 != null) {
                JSONArray jSONArrayN = in.swiggy.android.web.intentChooser.a.f68552d.d(context2).n();
                StringBuilder sb = new StringBuilder("SharedPreference Saved!!!   Size");
                sb.append(jSONArrayN != null ? Integer.valueOf(jSONArrayN.length()) : null);
                String string2 = sb.toString();
                if (string2.length() != 0) {
                    int length = string2.length();
                    int i2 = 0;
                    while (i2 < length) {
                        int iQ = StringsKt.Q(string2, '\n', i2, 4);
                        if (iQ == -1) {
                            iQ = length;
                        }
                        while (true) {
                            iMin = Math.min(iQ, i2 + 4000);
                            if (Log.isLoggable("PAYU", 2)) {
                                LogInstrumentation.v("PAYU", string2.substring(i2, iMin));
                            }
                            if (iMin >= iQ) {
                                break;
                            } else {
                                i2 = iMin;
                            }
                        }
                        i2 = iMin + 1;
                    }
                }
                if (jSONArrayN != null && (string = JSONArrayInstrumentation.toString(jSONArrayN)) != null && string.length() > 0) {
                    int length2 = jSONArrayN.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        Object obj2 = jSONArrayN.get(i3);
                        if (obj2 == null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type org.json.JSONObject");
                            return;
                        }
                        n.w(d.f25104e, null, null, new a((JSONObject) obj2, null), 3);
                    }
                }
            }
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.payu.crashlogger.c
                /* JADX WARN: Code duplicated, block: B:125:0x02d6  */
                /* JADX WARN: Code duplicated, block: B:127:0x02d9 A[Catch: Exception -> 0x02d2, NameNotFoundException -> 0x02d4, TryCatch #4 {NameNotFoundException -> 0x02d4, blocks: (B:118:0x02c1, B:120:0x02c7, B:127:0x02d9, B:130:0x02df), top: B:443:0x02c1, outer: #10 }] */
                /* JADX WARN: Code duplicated, block: B:128:0x02dc  */
                /* JADX WARN: Code duplicated, block: B:130:0x02df A[Catch: Exception -> 0x02d2, NameNotFoundException -> 0x02d4, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x02d4, blocks: (B:118:0x02c1, B:120:0x02c7, B:127:0x02d9, B:130:0x02df), top: B:443:0x02c1, outer: #10 }] */
                /* JADX WARN: Code duplicated, block: B:135:0x0317  */
                /* JADX WARN: Code duplicated, block: B:499:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) throws JSONException {
                    ArrayList arrayList;
                    int i4;
                    int iMin2;
                    String str3;
                    int i5;
                    Thread thread2;
                    Throwable th2;
                    Unit unit;
                    ArrayList arrayList2;
                    Unit unit2;
                    int iMin3;
                    ArrayList arrayList3;
                    int i6;
                    ArrayList arrayList4;
                    int i7;
                    int i8;
                    int i9;
                    int iMin4;
                    int i10;
                    ApplicationInfo applicationInfo;
                    Bundle bundle;
                    String str4;
                    ArrayList arrayList5;
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    e.m(thread.getName());
                    th.getClass();
                    String str5 = "";
                    ArrayDeque arrayDeque = new ArrayDeque();
                    HashSet hashSet = new HashSet();
                    Throwable cause = th;
                    while (cause != null && hashSet.add(cause)) {
                        Thread threadCurrentThread = Thread.currentThread();
                        Package r11 = cause.getClass().getPackage();
                        String name = cause.getClass().getName();
                        j jVar = new j();
                        jVar.f25132a = str5;
                        jVar.f25134d = str5;
                        jVar.f25135e = str5;
                        String message = cause.getMessage();
                        if (r11 != null) {
                            name = x.t(name, r11.getName() + FilenameUtils.EXTENSION_SEPARATOR, "", false);
                        }
                        String name2 = r11 != null ? r11.getName() : null;
                        f1 f1Var = new f1();
                        f1Var.f1450a = new ArrayList();
                        StackTraceElement[] stackTrace = cause.getStackTrace();
                        if (stackTrace == null || stackTrace.length == 0) {
                            str4 = str5;
                            arrayList5 = null;
                        } else {
                            arrayList5 = new ArrayList();
                            int i11 = 0;
                            while (true) {
                                if (!(i11 < stackTrace.length)) {
                                    break;
                                }
                                int i12 = i11 + 1;
                                try {
                                    StackTraceElement stackTraceElement = stackTrace[i11];
                                    i11 = i12;
                                    if (stackTraceElement != null) {
                                        com.payu.crashlogger.request.d dVar = new com.payu.crashlogger.request.d();
                                        dVar.f25111a = str5;
                                        dVar.b = str5;
                                        dVar.f25113d = str5;
                                        dVar.f25114e = str5;
                                        String str6 = str5;
                                        dVar.f25113d = stackTraceElement.getClassName();
                                        dVar.b = stackTraceElement.getMethodName();
                                        dVar.f25111a = stackTraceElement.getClassName();
                                        if (stackTraceElement.getLineNumber() >= 0) {
                                            dVar.f25112c = Integer.valueOf(stackTraceElement.getLineNumber());
                                        }
                                        dVar.f25115f = stackTraceElement.isNativeMethod();
                                        arrayList5.add(dVar);
                                        str5 = str6;
                                    }
                                } catch (ArrayIndexOutOfBoundsException e2) {
                                    com.google.gson.internal.c.u(e2.getMessage());
                                    return;
                                }
                            }
                            str4 = str5;
                        }
                        f1Var.f1450a = arrayList5;
                        if (threadCurrentThread != null) {
                            jVar.f25133c = Long.valueOf(threadCurrentThread.getId());
                        }
                        jVar.b = f1Var;
                        jVar.f25134d = name;
                        if (name2 != null) {
                            jVar.f25132a = name2;
                        }
                        if (message != null) {
                            jVar.f25135e = message;
                        }
                        arrayDeque.add(jVar);
                        cause = cause.getCause();
                        hashSet = hashSet;
                        str5 = str4;
                    }
                    ArrayList arrayList6 = new ArrayList(arrayDeque);
                    com.payu.crashlogger.request.c cVar = new com.payu.crashlogger.request.c(arrayList6);
                    f fVar = new f();
                    fVar.b = "";
                    fVar.f25119d = "";
                    fVar.f25120e = "";
                    fVar.f25121f = "";
                    fVar.f25124i = "";
                    int size = arrayList6.size();
                    boolean z = false;
                    int i13 = 0;
                    while (true) {
                        int i14 = 4;
                        char c2 = '\n';
                        if (i13 >= size) {
                            break;
                        }
                        f1 f1Var2 = ((j) cVar.f25110a.get(i13)).b;
                        ArrayList arrayList7 = f1Var2 != null ? f1Var2.f1450a : null;
                        if (arrayList7 == null || (i9 = a0.h(arrayList7).b) < 0) {
                            i7 = size;
                            i8 = i13;
                        } else {
                            int i15 = 0;
                            while (true) {
                                String str7 = ((com.payu.crashlogger.request.d) arrayList7.get(i15)).f25113d;
                                Iterator it = e.s(d.b).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        i7 = size;
                                        i8 = i13;
                                        break;
                                    }
                                    String str8 = (String) it.next();
                                    str8.getClass();
                                    if (!StringsKt.T(StringsKt.u0(str8).toString())) {
                                        String string3 = str7 != null ? StringsKt.u0(str7).toString() : null;
                                        if (string3 != null && !StringsKt.T(string3) && str7 != null && StringsKt.K(str7, str8, false)) {
                                            com.payu.crashlogger.request.d dVar2 = (com.payu.crashlogger.request.d) arrayList7.get(i15);
                                            String str9 = "Module Name " + dVar2.f25113d;
                                            if (str9.length() != 0) {
                                                int length3 = str9.length();
                                                int i16 = 0;
                                                while (i16 < length3) {
                                                    int i17 = size;
                                                    int iQ2 = StringsKt.Q(str9, c2, i16, i14);
                                                    if (iQ2 == -1) {
                                                        iQ2 = length3;
                                                    }
                                                    while (true) {
                                                        iMin4 = Math.min(iQ2, i16 + 4000);
                                                        i10 = i13;
                                                        if (Log.isLoggable("PAYU", 2)) {
                                                            LogInstrumentation.v("PAYU", str9.substring(i16, iMin4));
                                                        }
                                                        if (iMin4 >= iQ2) {
                                                            break;
                                                        }
                                                        i16 = iMin4;
                                                        i13 = i10;
                                                    }
                                                    i16 = iMin4 + 1;
                                                    size = i17;
                                                    i13 = i10;
                                                    i14 = 4;
                                                    c2 = '\n';
                                                }
                                            }
                                            i7 = size;
                                            i8 = i13;
                                            String str10 = dVar2.f25113d;
                                            if (str10 != null) {
                                                List listSplit$default = StringsKt__StringsKt.split$default(str10, new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null);
                                                String string4 = "";
                                                if (listSplit$default != null) {
                                                    int i18 = 2;
                                                    if (listSplit$default.size() > 2) {
                                                        int i19 = 0;
                                                        while (i19 < 3) {
                                                            StringBuilder sbY = l.y(string4);
                                                            sbY.append((String) listSplit$default.get(i19));
                                                            string4 = sbY.toString();
                                                            if (i19 != i18) {
                                                                string4 = string4.concat(CLConstants.DOT_SALT_DELIMETER);
                                                            }
                                                            i19++;
                                                            i18 = 2;
                                                        }
                                                    }
                                                }
                                                dVar2.f25114e = string4;
                                            }
                                            if (fVar.f25121f.length() == 0) {
                                                fVar.f25127l = dVar2.f25114e;
                                                fVar.f25121f = dVar2.f25114e + '@' + e.k(dVar2.f25114e.concat(".BuildConfig"));
                                            }
                                            String str11 = dVar2.f25114e;
                                            HashMap map3 = d.f25101a;
                                            if (!map3.containsKey(str11)) {
                                                String strK8 = e.k(dVar2.f25114e.concat(".BuildConfig"));
                                                e.m("package " + dVar2.f25114e + strK8);
                                                if (!TextUtils.isEmpty(strK8)) {
                                                    map3.put(str11, strK8);
                                                }
                                            }
                                            if (fVar.f25128m == null) {
                                                String str12 = dVar2.f25114e;
                                                Context context3 = d.b;
                                                String string5 = "";
                                                if (context3 != null) {
                                                    try {
                                                        try {
                                                            PackageManager packageManager = context3.getPackageManager();
                                                            if (packageManager != null) {
                                                                applicationInfo = packageManager.getApplicationInfo(context3.getPackageName(), 128);
                                                            } else {
                                                                applicationInfo = null;
                                                            }
                                                            if (applicationInfo != null) {
                                                                bundle = applicationInfo.metaData;
                                                            } else {
                                                                bundle = null;
                                                            }
                                                            if (bundle != null) {
                                                                string5 = bundle.getString("io.sentry.uuid.".concat(str12), "");
                                                            } else {
                                                                string5 = null;
                                                            }
                                                        } catch (PackageManager.NameNotFoundException e3) {
                                                            e.m(String.valueOf(e3.getMessage()));
                                                        }
                                                    } catch (Exception e4) {
                                                        e.m(e.class.getCanonicalName() + "Exception " + e4.getMessage());
                                                    }
                                                } else {
                                                    applicationInfo = null;
                                                    if (applicationInfo != null) {
                                                        bundle = applicationInfo.metaData;
                                                    } else {
                                                        bundle = null;
                                                    }
                                                    if (bundle != null) {
                                                        string5 = bundle.getString("io.sentry.uuid.".concat(str12), "");
                                                    } else {
                                                        string5 = null;
                                                    }
                                                }
                                                fVar.f25128m = string5;
                                            }
                                            z = true;
                                            break;
                                        }
                                        size = size;
                                        i13 = i13;
                                        i14 = 4;
                                        c2 = '\n';
                                    }
                                }
                                if (i15 != i9) {
                                    i15++;
                                    size = i7;
                                    i13 = i8;
                                    i14 = 4;
                                    c2 = '\n';
                                }
                            }
                        }
                        i13 = i8 + 1;
                        size = i7;
                    }
                    if (z) {
                        String str13 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ").format((Date) new Timestamp(System.currentTimeMillis()));
                        str13.getClass();
                        k kVar = new k(2);
                        kVar.b = "";
                        kVar.b = e.j(d.b);
                        i iVar = new i();
                        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
                        allStackTraces.getClass();
                        Thread threadCurrentThread2 = Thread.currentThread();
                        if (allStackTraces.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList();
                            if (!allStackTraces.containsKey(threadCurrentThread2)) {
                                threadCurrentThread2.getClass();
                                StackTraceElement[] stackTrace2 = threadCurrentThread2.getStackTrace();
                                stackTrace2.getClass();
                                allStackTraces.put(threadCurrentThread2, stackTrace2);
                            }
                            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                                Thread key = entry.getKey();
                                entry.getValue();
                                threadCurrentThread2.getClass();
                                com.payu.crashlogger.request.k kVar2 = new com.payu.crashlogger.request.k();
                                kVar2.f25139e = "";
                                kVar2.f25140f = -1;
                                kVar2.f25141g = "";
                                kVar2.f25139e = key.getName();
                                kVar2.f25140f = key.getPriority();
                                kVar2.f25138d = key.getId();
                                kVar2.f25137c = key.isDaemon();
                                kVar2.f25141g = key.getState().name();
                                kVar2.f25136a = key == threadCurrentThread2;
                                kVar2.b = Looper.getMainLooper().getThread().getId() == key.getId();
                                arrayList.add(kVar2);
                            }
                        }
                        iVar.f25131a = arrayList;
                        Context context4 = d.b;
                        if (context4 != null) {
                            String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                            String property = System.getProperty("os.version");
                            if (property == null) {
                                property = "";
                            }
                            Build.FINGERPRINT.getClass();
                            com.payu.crashlogger.request.e eVar = new com.payu.crashlogger.request.e(property, strValueOf);
                            b2 b2VarL = e.l(context4);
                            String str14 = IdManager.DEFAULT_VERSION_NAME;
                            try {
                                i4 = 0;
                                try {
                                    PackageInfo packageInfo = context4.getPackageManager().getPackageInfo(context4.getPackageName(), 0);
                                    str3 = packageInfo.versionName;
                                    str3.getClass();
                                    try {
                                        i5 = packageInfo.versionCode;
                                    } catch (PackageManager.NameNotFoundException e5) {
                                        e = e5;
                                        str14 = str3;
                                        e.printStackTrace();
                                        str3 = str14;
                                        i5 = i4;
                                    }
                                } catch (PackageManager.NameNotFoundException e6) {
                                    e = e6;
                                }
                            } catch (PackageManager.NameNotFoundException e7) {
                                e = e7;
                                i4 = 0;
                            }
                            String strValueOf2 = String.valueOf(i5);
                            String packageName = context4.getPackageName();
                            packageName.getClass();
                            d.f25102c = new com.payu.crashlogger.request.b(new com.payu.crashlogger.request.a(strValueOf2, packageName, str3), b2VarL, eVar);
                        } else {
                            i4 = 0;
                        }
                        fVar.f25118c = cVar;
                        fVar.f25117a = d.f25102c;
                        h hVar = new h();
                        hVar.f25130a = d.f25101a;
                        fVar.f25126k = hVar;
                        fVar.f25123h = iVar;
                        fVar.f25124i = str13;
                        fVar.f25125j = kVar;
                        String strConcat = "Release final ".concat(fVar.f25121f);
                        if (strConcat.length() != 0) {
                            int length4 = strConcat.length();
                            int i20 = i4;
                            while (i20 < length4) {
                                int iQ3 = StringsKt.Q(strConcat, '\n', i20, 4);
                                if (iQ3 == -1) {
                                    iQ3 = length4;
                                }
                                while (true) {
                                    iMin2 = Math.min(iQ3, i20 + 4000);
                                    if (Log.isLoggable("PAYU", 2)) {
                                        LogInstrumentation.v("PAYU", strConcat.substring(i20, iMin2));
                                    }
                                    if (iMin2 >= iQ3) {
                                        break;
                                    } else {
                                        i20 = iMin2;
                                    }
                                }
                                i20 = iMin2 + 1;
                            }
                        }
                        fVar.b = new g(null).toString();
                        fVar.f25120e = "java";
                        fVar.f25119d = "fatal";
                        in.swiggy.android.web.intentChooser.b bVar = new in.swiggy.android.web.intentChooser.b(12);
                        try {
                            bVar.f68557c = "1.1.14";
                            bVar.b = "com.payu.crashlogger";
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                        fVar.f25122g = bVar;
                    } else {
                        fVar = null;
                    }
                    if (fVar != null) {
                        Context context5 = d.b;
                        if (context5 != null) {
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            JSONObject jSONObject4 = new JSONObject();
                            JSONObject jSONObject5 = new JSONObject();
                            JSONObject jSONObject6 = new JSONObject();
                            JSONObject jSONObject7 = new JSONObject();
                            JSONObject jSONObject8 = new JSONObject();
                            JSONObject jSONObject9 = new JSONObject();
                            JSONObject jSONObject10 = new JSONObject();
                            com.payu.crashlogger.request.b bVar2 = fVar.f25117a;
                            b2 b2Var = bVar2 != null ? bVar2.b : null;
                            com.payu.crashlogger.request.e eVar2 = bVar2 != null ? bVar2.f25109c : null;
                            jSONObject6.put("battery_level", (Object) null);
                            jSONObject6.put("boot_time", b2Var != null ? b2Var.f20060a : null);
                            jSONObject6.put("brand", b2Var != null ? (String) b2Var.f20061c : null);
                            jSONObject6.put("charging", b2Var != null ? Boolean.valueOf(b2Var.b) : null);
                            jSONObject6.put("connection_type", b2Var != null ? (String) b2Var.f20062d : null);
                            jSONObject6.put("free_memory", b2Var != null ? (Long) b2Var.f20063e : null);
                            jSONObject6.put("id", b2Var != null ? (String) b2Var.f20064f : null);
                            jSONObject6.put("language", b2Var != null ? (String) b2Var.f20065g : null);
                            jSONObject6.put("low_memory", b2Var != null ? (Boolean) b2Var.f20066h : null);
                            jSONObject6.put("manufacturer", b2Var != null ? (String) b2Var.f20067i : null);
                            jSONObject6.put("memory_size", b2Var != null ? (Long) b2Var.f20068j : null);
                            jSONObject6.put("model", b2Var != null ? (String) b2Var.f20069k : null);
                            jSONObject6.put("model_id", b2Var != null ? (String) b2Var.f20070l : null);
                            jSONObject6.put("name", b2Var != null ? (String) b2Var.f20071m : null);
                            com.payu.crashlogger.request.b bVar3 = fVar.f25117a;
                            jSONObject4.put("app_build", bVar3 != null ? bVar3.f25108a.f25106a : null);
                            com.payu.crashlogger.request.b bVar4 = fVar.f25117a;
                            jSONObject4.put("app_identifier", bVar4 != null ? bVar4.f25108a.b : null);
                            com.payu.crashlogger.request.b bVar5 = fVar.f25117a;
                            jSONObject4.put("app_version", bVar5 != null ? bVar5.f25108a.f25107c : null);
                            jSONObject5.put("build", eVar2 != null ? Build.FINGERPRINT : null);
                            jSONObject5.put("kernel_version", eVar2 != null ? eVar2.f25116a : null);
                            jSONObject5.put("name", eVar2 != null ? LoggingConstants.THREE_DS_ANDROID : null);
                            jSONObject5.put(LoggingConstants.VERSION_KEY, eVar2 != null ? eVar2.b : null);
                            jSONObject3.put(Constants.APP_DIR, jSONObject4);
                            jSONObject3.put(LogSubCategory.Context.DEVICE, jSONObject6);
                            jSONObject3.put("os", jSONObject5);
                            k kVar3 = fVar.f25125j;
                            jSONObject2.put("id", kVar3 != null ? kVar3.b : null);
                            jSONObject.put("event_id", fVar.b);
                            jSONObject.put("timestamp", fVar.f25124i);
                            jSONObject.put("release", fVar.f25121f);
                            jSONObject.put(FirebaseAnalytics.Param.LEVEL, fVar.f25119d);
                            jSONObject.put("platform", fVar.f25120e);
                            in.swiggy.android.web.intentChooser.b bVar6 = fVar.f25122g;
                            jSONObject9.put(LoggingConstants.VERSION_KEY, bVar6 != null ? (String) bVar6.f68557c : null);
                            in.swiggy.android.web.intentChooser.b bVar7 = fVar.f25122g;
                            jSONObject9.put("name", bVar7 != null ? (String) bVar7.b : null);
                            jSONObject.put("sdk", jSONObject9);
                            jSONObject.put(LogSubCategory.Action.USER, jSONObject2);
                            jSONObject.put("contexts", jSONObject3);
                            h hVar2 = fVar.f25126k;
                            HashMap map4 = hVar2 != null ? hVar2.f25130a : null;
                            if (map4 == null) {
                                map4 = null;
                            }
                            JSONObject jSONObject11 = map4 != null ? new JSONObject(map4) : null;
                            if (jSONObject11 != null) {
                                jSONObject11.put("source.sdk", fVar.f25127l);
                            }
                            if (jSONObject11 != null) {
                                jSONObject11.put("source.sdk.version", fVar.f25121f);
                            }
                            if (jSONObject11 != null) {
                                com.payu.crashlogger.request.b bVar8 = fVar.f25117a;
                                jSONObject11.put("merchant.package", bVar8 != null ? bVar8.f25108a.b : null);
                            }
                            if (jSONObject11 != null) {
                                com.payu.crashlogger.request.b bVar9 = fVar.f25117a;
                                jSONObject11.put("merchant.package.version", (bVar9 != null ? bVar9.f25108a.b : null) + '@' + (bVar9 != null ? bVar9.f25108a.f25107c : null));
                            }
                            jSONObject.put("tags", jSONObject11);
                            i iVar2 = fVar.f25123h;
                            if (iVar2 == null || (arrayList2 = iVar2.f25131a) == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList8 = arrayList2;
                            JSONArray jSONArray = new JSONArray();
                            int size2 = arrayList8.size();
                            for (int i21 = 0; i21 < size2; i21++) {
                                try {
                                    JSONObject jSONObject12 = new JSONObject();
                                    jSONObject12.put(HexAttribute.HEX_ATTR_THREAD_CRASHED, ((com.payu.crashlogger.request.k) arrayList8.get(i21)).f25136a);
                                    jSONObject12.put("current", ((com.payu.crashlogger.request.k) arrayList8.get(i21)).b);
                                    jSONObject12.put("daemon", ((com.payu.crashlogger.request.k) arrayList8.get(i21)).f25137c);
                                    jSONObject12.put("id", ((com.payu.crashlogger.request.k) arrayList8.get(i21)).f25138d);
                                    jSONObject12.put("name", ((com.payu.crashlogger.request.k) arrayList8.get(i21)).f25139e);
                                    jSONObject12.put(HexAttribute.HEX_ATTR_THREAD_PRI, ((com.payu.crashlogger.request.k) arrayList8.get(i21)).f25140f);
                                    jSONObject12.put("state", ((com.payu.crashlogger.request.k) arrayList8.get(i21)).f25141g);
                                    jSONArray.put(jSONObject12);
                                } catch (Exception e9) {
                                    LogInstrumentation.d("PAYU", AgentHealth.DEFAULT_KEY + e9.getMessage());
                                }
                            }
                            jSONObject7.put("values", jSONArray);
                            jSONObject.put("threads", jSONObject7);
                            com.payu.crashlogger.request.c cVar2 = fVar.f25118c;
                            ArrayList arrayList9 = cVar2 != null ? cVar2.f25110a : new ArrayList();
                            JSONArray jSONArray2 = new JSONArray();
                            int size3 = arrayList9.size();
                            int i22 = 0;
                            while (i22 < size3) {
                                try {
                                    JSONObject jSONObject13 = new JSONObject();
                                    jSONObject13.put("module", ((j) arrayList9.get(i22)).f25132a);
                                    jSONObject13.put("value", ((j) arrayList9.get(i22)).f25135e);
                                    jSONObject13.put("thread_id", ((j) arrayList9.get(i22)).f25133c);
                                    jSONObject13.put("type", ((j) arrayList9.get(i22)).f25134d);
                                    JSONObject jSONObject14 = new JSONObject();
                                    JSONArray jSONArray3 = new JSONArray();
                                    f1 f1Var3 = ((j) arrayList9.get(i22)).b;
                                    List arrayList10 = (f1Var3 == null || (arrayList4 = f1Var3.f1450a) == null) ? new ArrayList() : new u0(arrayList4);
                                    int size4 = arrayList10.size();
                                    int i23 = 0;
                                    while (i23 < size4) {
                                        JSONObject jSONObject15 = new JSONObject();
                                        arrayList3 = arrayList9;
                                        try {
                                            i6 = size3;
                                            try {
                                                jSONObject15.put("native", ((com.payu.crashlogger.request.d) arrayList10.get(i23)).f25115f);
                                                jSONObject15.put("filename", ((com.payu.crashlogger.request.d) arrayList10.get(i23)).f25111a);
                                                jSONObject15.put("function", ((com.payu.crashlogger.request.d) arrayList10.get(i23)).b);
                                                ((com.payu.crashlogger.request.d) arrayList10.get(i23)).getClass();
                                                jSONObject15.put("in_app", true);
                                                jSONObject15.put("lineno", ((com.payu.crashlogger.request.d) arrayList10.get(i23)).f25112c);
                                                jSONObject15.put("module", ((com.payu.crashlogger.request.d) arrayList10.get(i23)).f25113d);
                                                jSONArray3.put(jSONObject15);
                                                i23++;
                                                arrayList9 = arrayList3;
                                                size3 = i6;
                                            } catch (Exception e10) {
                                                e = e10;
                                                LogInstrumentation.d("PAYU", AgentHealth.DEFAULT_KEY + e.getMessage());
                                                i22++;
                                                arrayList9 = arrayList3;
                                                size3 = i6;
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            i6 = size3;
                                            LogInstrumentation.d("PAYU", AgentHealth.DEFAULT_KEY + e.getMessage());
                                            i22++;
                                            arrayList9 = arrayList3;
                                            size3 = i6;
                                        }
                                    }
                                    arrayList3 = arrayList9;
                                    i6 = size3;
                                    jSONObject14.put("frames", jSONArray3);
                                    jSONObject13.put("stacktrace", jSONObject14);
                                    jSONArray2.put(jSONObject13);
                                } catch (Exception e12) {
                                    e = e12;
                                    arrayList3 = arrayList9;
                                }
                                i22++;
                                arrayList9 = arrayList3;
                                size3 = i6;
                            }
                            jSONObject8.put("values", jSONArray2);
                            jSONObject.put(LogLevel.EXCEPTION, jSONObject8);
                            JSONArray jSONArray4 = new JSONArray();
                            JSONObject jSONObjectP = com.appsflyer.internal.k.p("type", "proguard");
                            jSONObjectP.put("uuid", fVar.f25128m);
                            jSONArray4.put(jSONObjectP);
                            jSONObject10.put("images", jSONArray4);
                            jSONObject.put("debug_meta", jSONObject10);
                            w wVar = in.swiggy.android.web.intentChooser.a.f68552d;
                            JSONArray jSONArrayN2 = wVar.d(context5).n();
                            if (jSONArrayN2 != null) {
                                jSONArrayN2.put(jSONObject);
                            }
                            StringBuilder sb2 = new StringBuilder("SharedPreference After saving JSON Array ");
                            sb2.append(jSONArrayN2 != null ? Integer.valueOf(jSONArrayN2.length()) : null);
                            String string6 = sb2.toString();
                            if (string6.length() != 0) {
                                int length5 = string6.length();
                                int i24 = 0;
                                while (i24 < length5) {
                                    int iQ4 = StringsKt.Q(string6, '\n', i24, 4);
                                    if (iQ4 == -1) {
                                        iQ4 = length5;
                                    }
                                    while (true) {
                                        iMin3 = Math.min(iQ4, i24 + 4000);
                                        if (Log.isLoggable("PAYU", 2)) {
                                            LogInstrumentation.v("PAYU", string6.substring(i24, iMin3));
                                        }
                                        if (iMin3 >= iQ4) {
                                            break;
                                        } else {
                                            i24 = iMin3;
                                        }
                                    }
                                    i24 = iMin3 + 1;
                                }
                            }
                            if (jSONArrayN2 != null) {
                                in.swiggy.android.web.intentChooser.a aVarD = wVar.d(context5);
                                synchronized (aVarD) {
                                    try {
                                        String string7 = JSONArrayInstrumentation.toString(jSONArrayN2);
                                        string7.getClass();
                                        SharedPreferences.Editor editor = (SharedPreferences.Editor) aVarD.f68555c;
                                        if (editor != null) {
                                            editor.putString("KEY_PAYU_LOGS", string7);
                                        }
                                        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) aVarD.f68555c;
                                        if (editor2 != null) {
                                            editor2.commit();
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            if (uncaughtExceptionHandler != null) {
                                thread2 = thread;
                                th2 = th;
                                uncaughtExceptionHandler = uncaughtExceptionHandler;
                                uncaughtExceptionHandler.uncaughtException(thread2, th2);
                                unit2 = Unit.f87273a;
                            } else {
                                thread2 = thread;
                                th2 = th;
                                uncaughtExceptionHandler = uncaughtExceptionHandler;
                                unit2 = null;
                            }
                            if (unit2 != null) {
                                unit = unit2;
                            }
                            if (unit != null) {
                                return;
                            }
                        } else {
                            thread2 = thread;
                            th2 = th;
                        }
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread2, th2);
                            unit = Unit.f87273a;
                        } else {
                            unit = null;
                        }
                        if (unit != null) {
                            return;
                        }
                    } else {
                        thread2 = thread;
                        th2 = th;
                    }
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread2, th2);
                    }
                }
            });
        } catch (Exception unused) {
            str = "";
        }
    }

    @Override // androidx.startup.a
    @NotNull
    public List<Class<? extends androidx.startup.a>> dependencies() {
        return EmptyList.f87280a;
    }

    @Override // androidx.startup.a
    public /* bridge */ /* synthetic */ Object create(Context context) throws JSONException {
        m252create(context);
        return Unit.f87273a;
    }
}

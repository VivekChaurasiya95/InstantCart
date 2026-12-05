package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.swiggylytics.core.impl.EventStorage;
import in.swiggy.swiggylytics.core.impl.NonConfigEventStorage;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16346a;

    public /* synthetic */ j(int i2) {
        this.f16346a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e9 A[Catch: all -> 0x00f4, NameNotFoundException -> 0x0105, TryCatch #5 {NameNotFoundException -> 0x0105, all -> 0x00f4, blocks: (B:39:0x00b8, B:41:0x00d1, B:43:0x00d9, B:45:0x00e9, B:48:0x00f6, B:50:0x00fe), top: B:77:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe A[Catch: all -> 0x00f4, NameNotFoundException -> 0x0105, TRY_LEAVE, TryCatch #5 {NameNotFoundException -> 0x0105, all -> 0x00f4, blocks: (B:39:0x00b8, B:41:0x00d1, B:43:0x00d9, B:45:0x00e9, B:48:0x00f6, B:50:0x00fe), top: B:77:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        AccessToken accessTokenJ;
        Profile profile;
        Context contextA;
        Bundle bundle;
        com.facebook.appevents.g gVar;
        Bundle bundle2;
        com.facebook.appevents.g gVar2;
        String string;
        switch (this.f16346a) {
            case 0:
                Context context = k.f16353h;
                if (context != null) {
                    return context.getCacheDir();
                }
                Intrinsics.l("applicationContext");
                throw null;
            case 1:
                k kVar = k.f16347a;
                g gVarQ = g.f16254f.q();
                SharedPreferences sharedPreferences = gVarQ.b.f16243a;
                if (sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") && (string = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        Date date = AccessToken.f15879l;
                        accessTokenJ = com.facebook.appevents.f.j(jSONObject);
                    } catch (JSONException unused) {
                        accessTokenJ = null;
                    }
                    break;
                } else {
                    accessTokenJ = null;
                }
                if (accessTokenJ != null) {
                    gVarQ.c(accessTokenJ, false);
                }
                t tVarR = t.f16400d.r();
                String string2 = ((SharedPreferences) tVarR.b.b).getString("com.facebook.ProfileManager.CachedProfile", null);
                if (string2 != null) {
                    try {
                        profile = new Profile(new JSONObject(string2));
                    } catch (JSONException unused2) {
                        profile = null;
                    }
                    break;
                } else {
                    profile = null;
                }
                if (profile != null) {
                    tVarR.a(profile, false);
                }
                Date date2 = AccessToken.f15879l;
                if (com.facebook.appevents.f.H() && k.a.w() == null) {
                    k.a.v();
                }
                Context contextA2 = k.a();
                String str = k.f16349d;
                String str2 = com.facebook.appevents.g.f16031c;
                if (!w.c()) {
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
                        try {
                            contextA = k.a();
                            ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                            applicationInfo.getClass();
                            bundle = applicationInfo.metaData;
                            if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                                gVar = new com.facebook.appevents.g(contextA, (String) null);
                                bundle2 = new Bundle();
                                if (!x.k0()) {
                                    bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                    LogInstrumentation.w("com.facebook.w", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                }
                                if (w.c()) {
                                    gVar.d("fb_auto_applink", bundle2);
                                }
                            }
                            break;
                        } catch (PackageManager.NameNotFoundException unused3) {
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, w.class);
                        }
                    }
                    Context applicationContext = k.a().getApplicationContext();
                    applicationContext.getClass();
                    gVar2 = new com.facebook.appevents.g(applicationContext, (String) null);
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar2)) {
                        try {
                            com.facebook.appevents.e.c(FlushReason.EXPLICIT);
                        } catch (Throwable th2) {
                            com.facebook.internal.instrument.crashshield.a.a(th2, gVar2);
                        }
                    }
                    break;
                } else {
                    com.facebook.appevents.g gVar3 = new com.facebook.appevents.g(contextA2, str);
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.g.b();
                    if (scheduledThreadPoolExecutorB != null) {
                        scheduledThreadPoolExecutorB.execute(new androidx.activity.d(11, contextA2, gVar3));
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
                            contextA = k.a();
                            ApplicationInfo applicationInfo2 = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                            applicationInfo2.getClass();
                            bundle = applicationInfo2.metaData;
                            if (bundle != null) {
                                gVar = new com.facebook.appevents.g(contextA, (String) null);
                                bundle2 = new Bundle();
                                if (!x.k0()) {
                                    bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                    LogInstrumentation.w("com.facebook.w", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                }
                                if (w.c()) {
                                    gVar.d("fb_auto_applink", bundle2);
                                }
                            }
                        }
                        Context applicationContext2 = k.a().getApplicationContext();
                        applicationContext2.getClass();
                        gVar2 = new com.facebook.appevents.g(applicationContext2, (String) null);
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar2)) {
                            com.facebook.appevents.e.c(FlushReason.EXPLICIT);
                        }
                    } else {
                        defpackage.e.f("Required value was null.");
                    }
                    break;
                }
                return null;
            case 2:
                EventStorage.f85499c.x().b();
                return new Object();
            default:
                NonConfigEventStorage.f85501c.x().b();
                return new Object();
        }
    }
}

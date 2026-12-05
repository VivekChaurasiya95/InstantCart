package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.play.core.appupdate.internal.q;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f22661e = new com.google.android.play.core.appupdate.internal.l("AppUpdateService", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Intent f22662f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f22663a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f22665d;

    public j(Context context, k kVar) {
        String strEncodeToString;
        this.b = context.getPackageName();
        this.f22664c = context;
        this.f22665d = kVar;
        com.google.android.play.core.appupdate.internal.l lVar = com.google.android.play.core.appupdate.internal.a.f22632a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                if (signatureArr == null || (signatureArr.length) == 0) {
                    com.google.android.play.core.appupdate.internal.l lVar2 = com.google.android.play.core.appupdate.internal.a.f22632a;
                    Object[] objArr = new Object[0];
                    lVar2.getClass();
                    if (Log.isLoggable("PlayCore", 5)) {
                        LogInstrumentation.w("PlayCore", com.google.android.play.core.appupdate.internal.l.f(lVar2.b, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
                        return;
                    }
                    return;
                }
                for (Signature signature : signatureArr) {
                    byte[] byteArray = signature.toByteArray();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.update(byteArray);
                        strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                    } catch (NoSuchAlgorithmException unused) {
                        strEncodeToString = "";
                    }
                    if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEncodeToString)) {
                        String str = Build.TAGS;
                        if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEncodeToString)) {
                        }
                    }
                    Context applicationContext = context.getApplicationContext();
                    this.f22663a = new q(applicationContext != null ? applicationContext : context, f22661e, f22662f);
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    public static Bundle a(j jVar, String str) {
        Integer numValueOf;
        Bundle bundle = new Bundle();
        bundle.putAll(b());
        bundle.putString("package.name", str);
        try {
            numValueOf = Integer.valueOf(jVar.f22664c.getPackageManager().getPackageInfo(jVar.f22664c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            Object[] objArr = new Object[0];
            com.google.android.play.core.appupdate.internal.l lVar = f22661e;
            lVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                LogInstrumentation.e("PlayCore", com.google.android.play.core.appupdate.internal.l.f(lVar.b, "The current version of the app could not be retrieved", objArr));
            }
            numValueOf = null;
        }
        if (numValueOf != null) {
            bundle.putInt("app.version.code", numValueOf.intValue());
        }
        return bundle;
    }

    public static Bundle b() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map mapA = com.google.android.play.core.appupdate.internal.i.a();
        bundle2.putInt("playcore_version_code", ((Integer) mapA.get("java")).intValue());
        if (mapA.containsKey("native")) {
            bundle2.putInt("playcore_native_version", ((Integer) mapA.get("native")).intValue());
        }
        if (mapA.containsKey("unity")) {
            bundle2.putInt("playcore_unity_version", ((Integer) mapA.get("unity")).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }
}

package com.google.android.play.core.integrity;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.t f22686a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.shape.e f22688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.e f22689e;

    public h(Context context, com.google.android.play.integrity.internal.t tVar, com.google.android.material.shape.e eVar) {
        this.b = context.getPackageName();
        this.f22686a = tVar;
        this.f22688d = eVar;
        this.f22687c = context;
        com.google.android.play.integrity.internal.t tVar2 = com.google.android.play.integrity.internal.f.f22884a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    if (com.google.android.play.integrity.internal.f.b(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                        this.f22689e = new com.google.android.play.integrity.internal.e(context, tVar, "IntegrityService", i.f22690a, new com.google.android.material.shape.e(25));
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    tVar2.c("Play Store package is not found.", new Object[0]);
                }
            } else {
                tVar2.c("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            tVar2.c("Play Store package is not found.", new Object[0]);
        }
        Object[] objArr = new Object[0];
        tVar.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            LogInstrumentation.e("PlayCore", com.google.android.play.integrity.internal.t.d(tVar.f22893a, "Phonesky is not installed.", objArr));
        }
        this.f22689e = null;
    }

    public static Bundle a(h hVar, byte[] bArr, Long l2) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", hVar.b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l2 != null) {
            bundle.putLong("cloud.prj", l2.longValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.android.play.integrity.internal.m(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.facebook.internal.x.l(arrayList)));
        return bundle;
    }
}

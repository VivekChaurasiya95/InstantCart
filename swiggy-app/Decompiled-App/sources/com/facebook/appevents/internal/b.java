package com.facebook.appevents.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.appcompat.app.v;
import androidx.compose.ui.node.w1;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.w;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16141a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16142c;

    public /* synthetic */ b(int i2, String str, long j2) {
        this.f16141a = i2;
        this.b = j2;
        this.f16142c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16141a;
        long j2 = this.b;
        String str = this.f16142c;
        switch (i2) {
            case 0:
                if (d.f16149g == null) {
                    d.f16149g = new w1(Long.valueOf(j2), (Long) null);
                }
                w1 w1Var = d.f16149g;
                if (w1Var != null) {
                    w1Var.f7905d = Long.valueOf(j2);
                }
                int i3 = 1;
                if (d.f16148f.get() <= 0) {
                    b bVar = new b(i3, str, j2);
                    synchronized (d.f16147e) {
                        ScheduledExecutorService scheduledExecutorService = d.b;
                        o oVarB = q.b(com.facebook.k.b());
                        d.f16146d = scheduledExecutorService.schedule(bVar, oVarB == null ? 60 : oVarB.b, TimeUnit.SECONDS);
                    }
                }
                long j3 = d.f16152j;
                long j4 = j3 > 0 ? (j2 - j3) / 1000 : 0L;
                v vVar = i.f16163a;
                Context contextA = com.facebook.k.a();
                o oVarK = q.k(com.facebook.k.b(), false);
                if (oVarK != null && oVarK.f16311c && j4 > 0) {
                    com.facebook.appevents.g gVar = new com.facebook.appevents.g(contextA, (String) null);
                    Bundle bundle = new Bundle(1);
                    bundle.putCharSequence("fb_aa_time_spent_view_name", str);
                    double d2 = j4;
                    if (w.c() && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar)) {
                        try {
                            com.facebook.appevents.g.f(gVar, "fb_aa_time_spent_on_view", Double.valueOf(d2), bundle, false, d.b());
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, gVar);
                        }
                    }
                    break;
                }
                w1 w1Var2 = d.f16149g;
                if (w1Var2 != null) {
                    w1Var2.G();
                    return;
                }
                return;
            default:
                if (d.f16149g == null) {
                    d.f16149g = new w1(Long.valueOf(j2), (Long) null);
                }
                if (d.f16148f.get() <= 0) {
                    l.d(str, d.f16149g, d.f16151i);
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a()).edit();
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
                    editorEdit.apply();
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a()).edit();
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                    editorEdit2.apply();
                    d.f16149g = null;
                }
                synchronized (d.f16147e) {
                    d.f16146d = null;
                }
                return;
        }
    }
}

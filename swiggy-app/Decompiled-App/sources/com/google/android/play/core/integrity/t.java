package com.google.android.play.core.integrity;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.t f22711a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.tasks.i f22712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.v f22713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.e f22714e;

    public t(Context context, com.google.android.play.integrity.internal.t tVar, com.google.android.gms.measurement.internal.v vVar) {
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        this.f22712c = iVar;
        this.b = context.getPackageName();
        this.f22711a = tVar;
        this.f22713d = vVar;
        com.google.android.play.integrity.internal.e eVar = new com.google.android.play.integrity.internal.e(context, tVar, "ExpressIntegrityService", u.f22715a, new com.google.android.gms.measurement.internal.x(16));
        this.f22714e = eVar;
        eVar.a().post(new o(this, iVar, context));
    }

    public static Bundle a(t tVar, z zVar, long j2, long j3) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", tVar.b);
        bundle.putLong("cloud.prj", j2);
        bundle.putString("nonce", zVar.f22721a);
        bundle.putLong("warm.up.sid", j3);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(zVar.b));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.android.play.integrity.internal.m(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.facebook.internal.x.l(arrayList)));
        return bundle;
    }

    public static Bundle b(t tVar, long j2) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", tVar.b);
        bundle.putLong("cloud.prj", j2);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.android.play.integrity.internal.m(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.facebook.internal.x.l(arrayList)));
        return bundle;
    }

    public static boolean c(t tVar) {
        return tVar.f22712c.f21802a.r() && ((Integer) tVar.f22712c.f21802a.n()).intValue() < 83420000;
    }

    public static boolean d(t tVar) {
        return tVar.f22712c.f21802a.r() && ((Integer) tVar.f22712c.f21802a.n()).intValue() == 0;
    }
}

package com.google.android.play.core.appupdate.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.play.core.install.zza;
import com.google.android.play.core.splitinstall.internal.r;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22639a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f22639a = i2;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f22639a) {
            case 0:
                com.google.android.play.core.appupdate.c cVar = (com.google.android.play.core.appupdate.c) ((k) this.b);
                boolean zEquals = context.getPackageName().equals(intent.getStringExtra("package.name"));
                l lVar = cVar.f22640a;
                if (!zEquals) {
                    lVar.a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
                    return;
                }
                lVar.a("List of extras in received intent:", new Object[0]);
                for (String str : intent.getExtras().keySet()) {
                    cVar.f22640a.a("Key: %s; value: %s", str, intent.getExtras().get(str));
                }
                zza zzaVarB = zza.b(intent, cVar.f22640a);
                cVar.f22640a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", zzaVarB);
                synchronized (cVar) {
                    Iterator it = new HashSet(cVar.f22642d).iterator();
                    while (it.hasNext()) {
                        ((com.google.android.play.core.listener.a) it.next()).a(zzaVarB);
                    }
                }
                return;
            default:
                com.google.android.play.core.splitinstall.p pVar = (com.google.android.play.core.splitinstall.p) ((r) this.b);
                Bundle bundleExtra = intent.getBundleExtra("session_state");
                if (bundleExtra == null) {
                    return;
                }
                com.google.android.play.core.splitinstall.b bVarD = com.google.android.play.core.splitinstall.b.d(bundleExtra);
                pVar.f22810a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", bVarD);
                com.google.android.play.core.splitinstall.j jVarZza = pVar.f22835h.zza();
                if (bVarD.b() != 3 || jVarZza == null) {
                    pVar.c(bVarD);
                    return;
                }
                List listC = bVarD.c();
                androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(pVar, bVarD, intent, context);
                com.google.android.play.core.splitinstall.internal.d dVar = (com.google.android.play.core.splitinstall.internal.d) jVarZza;
                if (com.google.android.play.core.splitcompat.a.f22752e.get() == null) {
                    defpackage.e.f("Ingestion should only be called in SplitCompat mode.");
                    return;
                } else {
                    dVar.f22800d.execute(new androidx.core.provider.j(dVar, listC, fVar, false, 14));
                    return;
                }
        }
    }
}

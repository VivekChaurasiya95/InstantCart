package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbte;

/* JADX INFO: loaded from: classes4.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            com.google.android.gms.ads.internal.client.r rVar = com.google.android.gms.ads.internal.client.u.f20132e.b;
            zzbph zzbphVar = new zzbph();
            rVar.getClass();
            ((zzbte) new com.google.android.gms.ads.internal.client.e(this, zzbphVar).d(this, false)).zze(intent);
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.c("RemoteException calling handleNotificationIntent: ".concat(e2.toString()));
        }
    }
}

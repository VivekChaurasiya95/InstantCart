package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.zzayl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g1 extends zzayl implements h1 {
    public static h1 d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        return iInterfaceQueryLocalInterface instanceof h1 ? (h1) iInterfaceQueryLocalInterface : new f1(iBinder, "com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }
}

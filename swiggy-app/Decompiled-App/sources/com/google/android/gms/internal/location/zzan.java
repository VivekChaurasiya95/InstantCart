package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.n;
import com.google.android.gms.location.c;
import in.swiggy.android.widget.list.expandable.cta.di.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzan extends zzat {
    final /* synthetic */ c zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzau zzauVar, n nVar, c cVar) {
        super(nVar);
        this.zza = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) throws RemoteException {
        ((zzda) bVar).zzC(a.u(this.zza, c.class.getSimpleName()), true, zzau.zza(this));
    }
}

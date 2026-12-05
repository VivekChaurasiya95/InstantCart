package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f22699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f22700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f22701e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, com.google.android.gms.tasks.i iVar, long j2, com.google.android.gms.tasks.i iVar2) {
        super(tVar, iVar);
        this.f22699c = j2;
        this.f22700d = iVar2;
        this.f22701e = tVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        com.google.android.gms.tasks.i iVar = this.f22700d;
        long j2 = this.f22699c;
        t tVar = this.f22701e;
        if (t.d(tVar)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        if (t.c(tVar)) {
            a(new StandardIntegrityException(-14, null));
            return;
        }
        try {
            com.google.android.play.integrity.internal.p pVar = (com.google.android.play.integrity.internal.p) tVar.f22714e.n;
            Bundle bundleB = t.b(tVar, j2);
            r rVar = new r(tVar, iVar, 1);
            com.google.android.play.integrity.internal.n nVar = (com.google.android.play.integrity.internal.n) pVar;
            nVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(nVar.b);
            int i2 = com.google.android.play.integrity.internal.l.f22889a;
            parcelObtain.writeInt(1);
            bundleB.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(rVar);
            nVar.d(2, parcelObtain);
        } catch (RemoteException e2) {
            tVar.f22711a.a(e2, "warmUpIntegrityToken(%s)", Long.valueOf(j2));
            iVar.c(new StandardIntegrityException(-100, e2));
        }
    }
}

package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f22702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f22703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f22704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f22705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f22706g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, com.google.android.gms.tasks.i iVar, z zVar, long j2, long j3, com.google.android.gms.tasks.i iVar2) {
        super(tVar, iVar);
        this.f22702c = zVar;
        this.f22703d = j2;
        this.f22704e = j3;
        this.f22705f = iVar2;
        this.f22706g = tVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        z zVar = this.f22702c;
        com.google.android.gms.tasks.i iVar = this.f22705f;
        t tVar = this.f22706g;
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
            Bundle bundleA = t.a(tVar, zVar, this.f22703d, this.f22704e);
            r rVar = new r(tVar, iVar, 0);
            com.google.android.play.integrity.internal.n nVar = (com.google.android.play.integrity.internal.n) pVar;
            nVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(nVar.b);
            int i2 = com.google.android.play.integrity.internal.l.f22889a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(rVar);
            nVar.d(3, parcelObtain);
        } catch (RemoteException e2) {
            tVar.f22711a.a(e2, "requestExpressIntegrityToken(%s, %s, %s)", zVar.f22721a, zVar.b, Long.valueOf(this.f22703d));
            iVar.c(new StandardIntegrityException(-100, e2));
        }
    }
}

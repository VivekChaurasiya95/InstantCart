package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.integrity.internal.af;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.play.integrity.internal.u {
    public final /* synthetic */ byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f22680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f22681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IntegrityTokenRequest f22682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f22683f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, com.google.android.gms.tasks.i iVar, byte[] bArr, Long l2, com.google.android.gms.tasks.i iVar2, IntegrityTokenRequest integrityTokenRequest) {
        super(iVar);
        this.b = bArr;
        this.f22680c = l2;
        this.f22681d = iVar2;
        this.f22682e = integrityTokenRequest;
        this.f22683f = hVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void a(Exception exc) {
        if (exc instanceof af) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        com.google.android.gms.tasks.i iVar = this.f22681d;
        h hVar = this.f22683f;
        try {
            com.google.android.play.integrity.internal.s sVar = (com.google.android.play.integrity.internal.s) hVar.f22689e.n;
            Bundle bundleA = h.a(hVar, this.b, this.f22680c);
            g gVar = new g(hVar, iVar);
            com.google.android.play.integrity.internal.q qVar = (com.google.android.play.integrity.internal.q) sVar;
            qVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(qVar.b);
            int i2 = com.google.android.play.integrity.internal.l.f22889a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(gVar);
            qVar.d(2, parcelObtain);
        } catch (RemoteException e2) {
            hVar.f22686a.a(e2, "requestIntegrityToken(%s)", this.f22682e);
            iVar.c(new IntegrityServiceException(-100, e2));
        }
    }
}

package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.r;
import com.google.android.gms.internal.p000authapi.zbc;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.gms.common.api.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20520a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, int i2) {
        super(com.google.android.gms.auth.api.a.f20350a, nVar);
        this.f20520a = i2;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ r createFailedResult(Status status) {
        int i2 = this.f20520a;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final void doExecute(com.google.android.gms.common.api.b bVar) throws RemoteException {
        switch (this.f20520a) {
            case 0:
                d dVar = (d) bVar;
                i iVar = (i) dVar.getService();
                e eVar = new e(this, 0);
                GoogleSignInOptions googleSignInOptions = dVar.f20518a;
                Parcel parcelZba = iVar.zba();
                zbc.zbd(parcelZba, eVar);
                zbc.zbc(parcelZba, googleSignInOptions);
                iVar.zbb(102, parcelZba);
                break;
            default:
                d dVar2 = (d) bVar;
                i iVar2 = (i) dVar2.getService();
                e eVar2 = new e(this, 1);
                GoogleSignInOptions googleSignInOptions2 = dVar2.f20518a;
                Parcel parcelZba2 = iVar2.zba();
                zbc.zbd(parcelZba2, eVar2);
                zbc.zbc(parcelZba2, googleSignInOptions2);
                iVar2.zbb(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, parcelZba2);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.d, com.google.android.gms.common.api.internal.e
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((r) obj);
    }
}

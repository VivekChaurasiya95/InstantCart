package com.google.maps.android.compose;

import android.os.Parcel;
import android.os.RemoteException;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.internal.maps.zzc;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.maps.g f23425a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.unit.d f23426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LayoutDirection f23427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f23428e;

    public s(com.google.android.gms.maps.g gVar, c cVar, n nVar, androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection) {
        gVar.getClass();
        cVar.getClass();
        nVar.getClass();
        dVar.getClass();
        layoutDirection.getClass();
        this.f23425a = gVar;
        this.b = nVar;
        this.f23426c = dVar;
        this.f23427d = layoutDirection;
        cVar.c(gVar);
        this.f23428e = cVar;
    }

    @Override // com.google.maps.android.compose.o
    public final void a() {
        r rVar = new r(this);
        com.google.android.gms.maps.g gVar = this.f23425a;
        gVar.l(rVar);
        r rVar2 = new r(this);
        com.google.android.gms.maps.internal.d dVar = gVar.f21190a;
        try {
            com.google.android.gms.maps.k kVar = new com.google.android.gms.maps.k(rVar2, (byte) 0, false);
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, kVar);
            dVar.zzc(98, parcelZza);
            gVar.n(new r(this));
            gVar.m(new r(this));
            gVar.o(new r(this));
            try {
                com.google.android.gms.maps.k kVar2 = new com.google.android.gms.maps.k(new r(this));
                Parcel parcelZza2 = dVar.zza();
                zzc.zzg(parcelZza2, kVar2);
                dVar.zzc(29, parcelZza2);
                try {
                    com.google.android.gms.maps.k kVar3 = new com.google.android.gms.maps.k(new r(this), 0);
                    Parcel parcelZza3 = dVar.zza();
                    zzc.zzg(parcelZza3, kVar3);
                    dVar.zzc(42, parcelZza3);
                    try {
                        com.google.android.gms.maps.k kVar4 = new com.google.android.gms.maps.k(new r(this), (byte) 0);
                        Parcel parcelZza4 = dVar.zza();
                        zzc.zzg(parcelZza4, kVar4);
                        dVar.zzc(37, parcelZza4);
                        try {
                            com.google.android.gms.maps.k kVar5 = new com.google.android.gms.maps.k(new r(this), (char) 0);
                            Parcel parcelZza5 = dVar.zza();
                            zzc.zzg(parcelZza5, kVar5);
                            dVar.zzc(PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, parcelZza5);
                            try {
                                com.google.android.gms.maps.k kVar6 = new com.google.android.gms.maps.k(new r(this), (short) 0);
                                Parcel parcelZza6 = dVar.zza();
                                zzc.zzg(parcelZza6, kVar6);
                                dVar.zzc(80, parcelZza6);
                                try {
                                    com.google.android.gms.maps.k kVar7 = new com.google.android.gms.maps.k(new com.google.android.material.snackbar.e(this, 6));
                                    Parcel parcelZza7 = dVar.zza();
                                    zzc.zzg(parcelZza7, kVar7);
                                    dVar.zzc(45, parcelZza7);
                                } catch (RemoteException e2) {
                                    com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                }
                            } catch (RemoteException e3) {
                                com.google.android.exoplayer2.extractor.mp3.d.i(e3);
                            }
                        } catch (RemoteException e4) {
                            com.google.android.exoplayer2.extractor.mp3.d.i(e4);
                        }
                    } catch (RemoteException e5) {
                        com.google.android.exoplayer2.extractor.mp3.d.i(e5);
                    }
                } catch (RemoteException e6) {
                    com.google.android.exoplayer2.extractor.mp3.d.i(e6);
                }
            } catch (RemoteException e7) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e7);
            }
        } catch (RemoteException e8) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e8);
        }
    }

    @Override // com.google.maps.android.compose.o
    public final void b() {
        this.f23428e.c(null);
    }

    @Override // com.google.maps.android.compose.o
    public final void c() {
        this.f23428e.c(null);
    }
}

package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.formats.c;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.nativead.f;
import com.google.android.gms.ads.nativead.g;
import com.google.android.gms.ads.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbfv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbfv> CREATOR = new zzbfw();
    public final int zza;
    public final boolean zzb;
    public final int zzc;
    public final boolean zzd;
    public final int zze;
    public final zzfw zzf;
    public final boolean zzg;
    public final int zzh;
    public final int zzi;
    public final boolean zzj;
    public final int zzk;

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public zzbfv(@NonNull c cVar) {
        boolean z = cVar.f20027a;
        int i2 = cVar.b;
        boolean z2 = cVar.f20029d;
        int i3 = cVar.f20030e;
        x xVar = cVar.f20031f;
        this(4, z, i2, z2, i3, xVar != null ? new zzfw(xVar) : null, cVar.f20032g, cVar.f20028c, 0, false, 0);
    }

    @NonNull
    public static g zza(zzbfv zzbfvVar) {
        f fVar = new f();
        fVar.f20249a = false;
        fVar.b = 0;
        fVar.f20250c = false;
        int i2 = 1;
        fVar.f20252e = 1;
        fVar.f20253f = false;
        fVar.f20254g = false;
        fVar.f20255h = 0;
        fVar.f20256i = 1;
        if (zzbfvVar == null) {
            return new g(fVar);
        }
        int i3 = zzbfvVar.zza;
        if (i3 == 2) {
            fVar.f20252e = zzbfvVar.zze;
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    fVar.f20253f = zzbfvVar.zzg;
                    fVar.b = zzbfvVar.zzh;
                    int i4 = zzbfvVar.zzi;
                    fVar.f20254g = zzbfvVar.zzj;
                    fVar.f20255h = i4;
                    int i5 = zzbfvVar.zzk;
                    if (i5 != 0) {
                        if (i5 == 2) {
                            i2 = 3;
                        } else if (i5 == 1) {
                            i2 = 2;
                        }
                    }
                    fVar.f20256i = i2;
                }
            }
            zzfw zzfwVar = zzbfvVar.zzf;
            if (zzfwVar != null) {
                fVar.f20251d = new x(zzfwVar);
            }
            fVar.f20252e = zzbfvVar.zze;
        }
        fVar.f20249a = zzbfvVar.zzb;
        fVar.f20250c = zzbfvVar.zzd;
        return new g(fVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zza;
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        boolean z = this.zzb;
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        int i4 = this.zzc;
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(i4);
        boolean z2 = this.zzd;
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i5 = this.zze;
        com.facebook.internal.x.d1(parcel, 5, 4);
        parcel.writeInt(i5);
        com.facebook.internal.x.X0(parcel, 6, this.zzf, i2, false);
        boolean z3 = this.zzg;
        com.facebook.internal.x.d1(parcel, 7, 4);
        parcel.writeInt(z3 ? 1 : 0);
        int i6 = this.zzh;
        com.facebook.internal.x.d1(parcel, 8, 4);
        parcel.writeInt(i6);
        int i7 = this.zzi;
        com.facebook.internal.x.d1(parcel, 9, 4);
        parcel.writeInt(i7);
        boolean z4 = this.zzj;
        com.facebook.internal.x.d1(parcel, 10, 4);
        parcel.writeInt(z4 ? 1 : 0);
        int i8 = this.zzk;
        com.facebook.internal.x.d1(parcel, 11, 4);
        parcel.writeInt(i8);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzbfv(int i2, boolean z, int i3, boolean z2, int i4, zzfw zzfwVar, boolean z3, int i5, int i6, boolean z4, int i7) {
        this.zza = i2;
        this.zzb = z;
        this.zzc = i3;
        this.zzd = z2;
        this.zze = i4;
        this.zzf = zzfwVar;
        this.zzg = z3;
        this.zzh = i5;
        this.zzj = z4;
        this.zzi = i6;
        this.zzk = i7;
    }
}

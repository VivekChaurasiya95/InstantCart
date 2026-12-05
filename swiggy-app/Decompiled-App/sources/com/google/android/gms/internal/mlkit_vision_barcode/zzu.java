package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();
    public int zza;
    public String zzb;
    public String zzc;
    public int zzd;
    public Point[] zze;
    public zzn zzf;
    public zzq zzg;
    public zzr zzh;
    public zzt zzi;
    public zzs zzj;
    public zzo zzk;
    public zzk zzl;
    public zzl zzm;
    public zzm zzn;
    public byte[] zzo;
    public boolean zzp;
    public double zzq;

    public zzu(int i2, String str, String str2, int i3, Point[] pointArr, zzn zznVar, zzq zzqVar, zzr zzrVar, zzt zztVar, zzs zzsVar, zzo zzoVar, zzk zzkVar, zzl zzlVar, zzm zzmVar, byte[] bArr, boolean z, double d2) {
        this.zza = i2;
        this.zzb = str;
        this.zzo = bArr;
        this.zzc = str2;
        this.zzd = i3;
        this.zze = pointArr;
        this.zzp = z;
        this.zzq = d2;
        this.zzf = zznVar;
        this.zzg = zzqVar;
        this.zzh = zzrVar;
        this.zzi = zztVar;
        this.zzj = zzsVar;
        this.zzk = zzoVar;
        this.zzl = zzkVar;
        this.zzm = zzlVar;
        this.zzn = zzmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 3, this.zzb, false);
        x.Y0(parcel, 4, this.zzc, false);
        int i4 = this.zzd;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i4);
        x.b1(parcel, 6, this.zze, i2);
        x.X0(parcel, 7, this.zzf, i2, false);
        x.X0(parcel, 8, this.zzg, i2, false);
        x.X0(parcel, 9, this.zzh, i2, false);
        x.X0(parcel, 10, this.zzi, i2, false);
        x.X0(parcel, 11, this.zzj, i2, false);
        x.X0(parcel, 12, this.zzk, i2, false);
        x.X0(parcel, 13, this.zzl, i2, false);
        x.X0(parcel, 14, this.zzm, i2, false);
        x.X0(parcel, 15, this.zzn, i2, false);
        x.P0(parcel, 16, this.zzo, false);
        boolean z = this.zzp;
        x.d1(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        double d2 = this.zzq;
        x.d1(parcel, 18, 8);
        parcel.writeDouble(d2);
        x.f1(iE1, parcel);
    }

    public zzu() {
    }
}

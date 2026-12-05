package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.i;
import com.google.android.gms.location.j;
import com.google.android.gms.location.l;
import com.google.android.gms.location.m;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdf> CREATOR = new zzdg();
    private final int zza;
    private final zzdd zzb;
    private final m zzc;
    private final j zzd;
    private final PendingIntent zze;
    private final zzk zzf;
    private final String zzg;

    public zzdf(int i2, zzdd zzddVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.zza = i2;
        this.zzb = zzddVar;
        zzk zziVar = null;
        this.zzc = iBinder != null ? l.zzb(iBinder) : null;
        this.zze = pendingIntent;
        this.zzd = iBinder2 != null ? i.zzb(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            zziVar = iInterfaceQueryLocalInterface instanceof zzk ? (zzk) iInterfaceQueryLocalInterface : new zzi(iBinder3);
        }
        this.zzf = zziVar;
        this.zzg = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        x.X0(parcel, 2, this.zzb, i2, false);
        m mVar = this.zzc;
        x.T0(parcel, 3, mVar == null ? null : mVar.asBinder());
        x.X0(parcel, 4, this.zze, i2, false);
        j jVar = this.zzd;
        x.T0(parcel, 5, jVar == null ? null : jVar.asBinder());
        zzk zzkVar = this.zzf;
        x.T0(parcel, 6, zzkVar != null ? zzkVar.asBinder() : null);
        x.Y0(parcel, 8, this.zzg, false);
        x.f1(iE1, parcel);
    }
}

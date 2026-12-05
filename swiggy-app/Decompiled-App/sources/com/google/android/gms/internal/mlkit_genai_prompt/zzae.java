package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzae extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzaf();
    private final zzki zza;
    private final float zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final zzay zzf;
    private final zzki zzg;
    private final int zzh;
    private final int zzi;
    private final String zzj;
    private final String zzk;
    private final String zzl;
    private final String zzm;
    private final int zzn;
    private final int zzo;
    private final int zzp;
    private final zzaz zzq;

    public zzae(List list, float f2, int i2, int i3, IBinder iBinder, int i4, IBinder iBinder2, List list2, int i5, int i6, String str, String str2, String str3, String str4, int i7, int i8, int i9) {
        zzaz zzazVar;
        this.zza = zzki.zzk(list);
        this.zzb = f2;
        this.zzc = i2;
        this.zzd = i3;
        zzay zzawVar = null;
        if (iBinder == null) {
            zzazVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.ICortanaStreamingCallback");
            zzazVar = iInterfaceQueryLocalInterface instanceof zzaz ? (zzaz) iInterfaceQueryLocalInterface : new zzaz(iBinder);
        }
        this.zzq = zzazVar;
        this.zze = i4;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.apps.aicore.aidl.ICortanaStateCallback");
            zzawVar = iInterfaceQueryLocalInterface2 instanceof zzay ? (zzay) iInterfaceQueryLocalInterface2 : new zzaw(iBinder2);
        }
        this.zzf = zzawVar;
        this.zzg = zzki.zzk(list2);
        this.zzh = i5;
        this.zzi = i6;
        this.zzj = str;
        this.zzk = str2;
        this.zzl = str3;
        this.zzm = str4;
        this.zzn = i7;
        this.zzo = i8;
        this.zzp = i9;
    }

    public static zzad zza() {
        zzt zztVar = new zzt();
        zztVar.zzd(zzki.zzl());
        zztVar.zzl(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        zztVar.zzn(1);
        zztVar.zzk(500);
        zztVar.zzh(0);
        zztVar.zzg(0);
        zztVar.zzf(0);
        zztVar.zzb(zzki.zzl());
        zztVar.zze(1);
        zztVar.zzm(-1);
        zztVar.zzi(1);
        zztVar.zzc("cortana_type_unspecified");
        return zztVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzki zzkiVar = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, zzkiVar, false);
        float f2 = this.zzb;
        x.d1(parcel, 2, 4);
        parcel.writeFloat(f2);
        int i3 = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.zzd;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i4);
        zzaz zzazVar = this.zzq;
        x.T0(parcel, 5, zzazVar == null ? null : zzazVar.asBinder());
        int i5 = this.zze;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i5);
        zzay zzayVar = this.zzf;
        x.T0(parcel, 7, zzayVar != null ? zzayVar.asBinder() : null);
        x.c1(parcel, 8, this.zzg, false);
        int i6 = this.zzh;
        x.d1(parcel, 9, 4);
        parcel.writeInt(i6);
        int i7 = this.zzi;
        x.d1(parcel, 10, 4);
        parcel.writeInt(i7);
        x.Y0(parcel, 11, this.zzj, false);
        x.Y0(parcel, 12, this.zzk, false);
        x.Y0(parcel, 13, this.zzl, false);
        x.Y0(parcel, 14, this.zzm, false);
        int i8 = this.zzn;
        x.d1(parcel, 15, 4);
        parcel.writeInt(i8);
        int i9 = this.zzo;
        x.d1(parcel, 16, 4);
        parcel.writeInt(i9);
        int i10 = this.zzp;
        x.d1(parcel, 17, 4);
        parcel.writeInt(i10);
        x.f1(iE1, parcel);
    }

    public final void zzb() throws IOException {
        zzki zzkiVar = this.zza;
        if (zzkiVar.isEmpty()) {
            return;
        }
        int size = zzkiVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzz zzzVar = (zzz) zzkiVar.get(i2);
            ParcelFileDescriptor parcelFileDescriptorZzb = zzzVar.zzb();
            if (parcelFileDescriptorZzb != null) {
                parcelFileDescriptorZzb.close();
            }
            ParcelFileDescriptor parcelFileDescriptorZza = zzzVar.zza();
            if (parcelFileDescriptorZza != null) {
                parcelFileDescriptorZza.close();
            }
        }
    }

    public zzae(zzki zzkiVar, float f2, int i2, int i3, zzaz zzazVar, int i4, zzay zzayVar, zzki zzkiVar2, int i5, int i6, String str, String str2, String str3, String str4, int i7, int i8, int i9) {
        this.zza = zzkiVar;
        this.zzb = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.zzc = i2;
        this.zzd = i3;
        this.zzq = null;
        this.zze = i4;
        this.zzf = zzayVar;
        this.zzg = zzkiVar2;
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = null;
        this.zzk = str2;
        this.zzl = str3;
        this.zzm = null;
        this.zzn = i7;
        this.zzo = 0;
        this.zzp = i9;
    }
}

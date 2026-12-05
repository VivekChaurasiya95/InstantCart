package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcd extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<zzcd> CREATOR = new zzce();
    public static final zzki zza = zzki.zzn("auxiliary_lora_file", "auxiliary_drafter_lora_file", "auxiliary_session_state_file");
    private final zzki zzb;
    private final float zzc;
    private final int zzd;
    private final zzki zze;
    private final int zzf;
    private final int zzg;
    private final zzbk zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final String zzn;
    private final Bundle zzo;
    private final int zzp;
    private final zzco zzq;
    private final int zzr;
    private final zzby zzs;
    private final zzbe zzt;

    public zzcd(List list, float f2, int i2, List list2, int i3, int i4, IBinder iBinder, boolean z, int i5, IBinder iBinder2, int i6, int i7, String str, Bundle bundle, int i8, zzco zzcoVar, int i9, zzby zzbyVar, int i10) {
        zzbk zzbiVar;
        this.zzb = zzki.zzk(list);
        this.zzc = f2;
        this.zzd = i2;
        this.zze = zzki.zzk(list2);
        this.zzf = i3;
        this.zzg = i4;
        zzbe zzbeVar = null;
        if (iBinder == null) {
            zzbiVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.ILLMStreamingCallback");
            zzbiVar = iInterfaceQueryLocalInterface instanceof zzbk ? (zzbk) iInterfaceQueryLocalInterface : new zzbi(iBinder);
        }
        this.zzh = zzbiVar;
        this.zzi = z;
        this.zzj = i5;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.apps.aicore.aidl.IImageEmbeddingCallback");
            zzbeVar = iInterfaceQueryLocalInterface2 instanceof zzbe ? (zzbe) iInterfaceQueryLocalInterface2 : new zzbe(iBinder2);
        }
        this.zzt = zzbeVar;
        this.zzk = i6;
        this.zzl = i7;
        this.zzn = str;
        this.zzo = bundle;
        this.zzp = i8;
        this.zzq = zzcoVar == null ? zzco.zza : zzcoVar;
        this.zzr = i9;
        this.zzs = zzbyVar;
        this.zzm = i10;
    }

    public static zzcc zza() {
        zzu zzuVar = new zzu();
        zzuVar.zzi(0);
        zzuVar.zzh(0);
        zzuVar.zzf(0);
        zzuVar.zzk(zzki.zzl());
        zzuVar.zzj(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        zzuVar.zzq(zzco.zza);
        zzuVar.zzg(0);
        return zzuVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzki zzkiVar = this.zzb;
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, zzkiVar, false);
        float f2 = this.zzc;
        x.d1(parcel, 2, 4);
        parcel.writeFloat(f2);
        int i3 = this.zzd;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        x.a1(parcel, 4, this.zze);
        int i4 = this.zzf;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i4);
        int i5 = this.zzg;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i5);
        zzbk zzbkVar = this.zzh;
        x.T0(parcel, 7, zzbkVar == null ? null : zzbkVar.asBinder());
        boolean z = this.zzi;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        int i6 = this.zzj;
        x.d1(parcel, 9, 4);
        parcel.writeInt(i6);
        zzbe zzbeVar = this.zzt;
        x.T0(parcel, 10, zzbeVar != null ? zzbeVar.asBinder() : null);
        int i7 = this.zzk;
        x.d1(parcel, 11, 4);
        parcel.writeInt(i7);
        int i8 = this.zzl;
        x.d1(parcel, 12, 4);
        parcel.writeInt(i8);
        x.Y0(parcel, 13, this.zzn, false);
        x.O0(parcel, 14, this.zzo, false);
        int i9 = this.zzp;
        x.d1(parcel, 15, 4);
        parcel.writeInt(i9);
        x.X0(parcel, 16, this.zzq, i2, false);
        int i10 = this.zzr;
        x.d1(parcel, 17, 4);
        parcel.writeInt(i10);
        x.X0(parcel, 18, this.zzs, i2, false);
        int i11 = this.zzm;
        x.d1(parcel, 19, 4);
        parcel.writeInt(i11);
        x.f1(iE1, parcel);
    }

    public final void zzb() throws IOException {
        ParcelFileDescriptor parcelFileDescriptorZza;
        zzki zzkiVar = this.zzb;
        int size = zzkiVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzbw zzbwVar = (zzbw) zzkiVar.get(i2);
            ParcelFileDescriptor parcelFileDescriptorZza2 = zzbwVar.zza();
            if (parcelFileDescriptorZza2 != null) {
                parcelFileDescriptorZza2.close();
            }
            zzbu zzbuVarZzb = zzbwVar.zzb();
            if (zzbuVarZzb != null && zzbuVarZzb.zza() != null) {
                ParcelFileDescriptor parcelFileDescriptorZza3 = zzbuVarZzb.zza();
                parcelFileDescriptorZza3.getClass();
                parcelFileDescriptorZza3.close();
            }
        }
        Bundle bundle = this.zzo;
        if (bundle != null) {
            zzki zzkiVar2 = zza;
            int size2 = zzkiVar2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable((String) zzkiVar2.get(i3), ParcelFileDescriptor.class);
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
            }
        }
        zzby zzbyVar = this.zzs;
        if (zzbyVar == null || (parcelFileDescriptorZza = zzbyVar.zza()) == null) {
            return;
        }
        parcelFileDescriptorZza.close();
    }

    public zzcd(zzki zzkiVar, float f2, int i2, zzki zzkiVar2, int i3, int i4, zzbk zzbkVar, boolean z, int i5, zzbe zzbeVar, int i6, int i7, String str, Bundle bundle, int i8, zzco zzcoVar, int i9, zzby zzbyVar, int i10) {
        this.zzb = zzkiVar;
        this.zzc = f2;
        this.zzd = i2;
        this.zze = zzkiVar2;
        this.zzf = i3;
        this.zzg = i4;
        this.zzh = zzbkVar;
        this.zzi = z;
        this.zzj = i5;
        this.zzt = null;
        this.zzk = i6;
        this.zzl = i7;
        this.zzn = null;
        this.zzo = bundle;
        this.zzp = i8;
        this.zzq = zzcoVar == null ? zzco.zza : zzcoVar;
        this.zzr = 0;
        this.zzs = zzbyVar;
        this.zzm = 0;
    }
}

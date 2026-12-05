package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzhr {
    public static zzhq zzu() {
        zzhb zzhbVar = new zzhb();
        zzhbVar.zzm(0.1f);
        zzhbVar.zzn(3);
        zzhbVar.zzj(zzki.zzl());
        zzhbVar.zzl(0);
        zzhbVar.zzk(0);
        zzhbVar.zzg(0);
        zzhbVar.zzf(0);
        zzhbVar.zzd(0);
        zzhbVar.zzi(true);
        zzhbVar.zzc(1);
        zzhbVar.zzh(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        zzhbVar.zzo(zzdm.zza);
        zzhbVar.zze(0);
        return zzhbVar;
    }

    public abstract float zza();

    public abstract int zzb();

    public abstract int zzc();

    public abstract int zzd();

    public abstract int zze();

    public abstract int zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract int zzi();

    public abstract int zzj();

    public abstract zzdm zzk();

    public abstract zzhn zzl();

    public abstract zzki zzm();

    public abstract zzki zzn();

    public abstract File zzo();

    public abstract File zzp();

    public abstract File zzq();

    public abstract boolean zzr();

    public abstract zzqb zzs();

    public final zzcd zzt(Context context, Executor executor) {
        zzcc zzccVarZza = zzcd.zza();
        zzhn zzhnVarZzl = zzl();
        if (zzhnVarZzl != null) {
            ParcelFileDescriptor parcelFileDescriptorZza = zzhnVarZzl.zza();
            zziw.zzc(parcelFileDescriptorZza, "Cache file should not be null");
            long statSize = parcelFileDescriptorZza.getStatSize();
            long statSize2 = parcelFileDescriptorZza.getStatSize();
            if (statSize > 209715200) {
                c.t(zzix.zzb("Cache file should be less than %s bytes: %s", 209715200, Long.valueOf(statSize2)));
                return null;
            }
            zzki zzkiVarZzb = zzhnVarZzl.zzb();
            zziw.zze(zzkiVarZzb.size() <= 1, "Only single message is supported for now.");
            ArrayList arrayList = new ArrayList();
            int size = zzkiVarZzb.size();
            for (int i2 = 0; i2 < size; i2++) {
                zzhl zzhlVar = (zzhl) zzkiVarZzb.get(i2);
                if (zzhlVar.zzb() != 0) {
                    c.t(l.i(zzhlVar.zzb(), "Only TEXT type is supported for now. Received type: "));
                    return null;
                }
                zzhlVar.zza();
                String strZzg = zzhlVar.zzg();
                strZzg.getClass();
                arrayList.add(zzbw.zzc(0, strZzg));
            }
            zzccVarZza.zzc(zzby.zzb(arrayList, parcelFileDescriptorZza));
        }
        zzqb zzqbVarZzs = zzs();
        if (zzqbVarZzs != null) {
            zzccVarZza.zzl(new zzhp(this, zzqbVarZzs));
        }
        Bundle bundle = new Bundle();
        int i3 = zzki.zzd;
        zzke zzkeVar = new zzke();
        new ArrayList();
        zzki zzkiVarZzm = zzm();
        int size2 = zzkiVarZzm.size();
        for (int i4 = 0; i4 < size2; i4++) {
            zzhl zzhlVar2 = (zzhl) zzkiVarZzm.get(i4);
            if (zzhlVar2.zzb() != 0) {
                zzhlVar2.zze();
                zzhlVar2.zza();
                Bitmap bitmapZzc = zzhlVar2.zzc();
                Bitmap bitmapAsShared = bitmapZzc == null ? null : bitmapZzc.asShared();
                bitmapAsShared.getClass();
                zzkeVar.zzd(zzbw.zzd(0, bitmapAsShared, false));
            } else {
                zzhlVar2.zza();
                String strZzg2 = zzhlVar2.zzg();
                strZzg2.getClass();
                zzkeVar.zzd(zzbw.zzc(0, strZzg2));
            }
        }
        if (bundle.hasFileDescriptors()) {
            zzccVarZza.zzb(bundle);
        }
        zzccVarZza.zzd(zzkeVar.zze());
        zzccVarZza.zzo(zza());
        zzccVarZza.zzp(zzj());
        zzccVarZza.zzk(zzn());
        zzccVarZza.zzn(zzi());
        zzccVarZza.zzm(zzh());
        zzccVarZza.zza(zzr());
        zzccVarZza.zze(zzb());
        zzccVarZza.zzi(zzf());
        zzccVarZza.zzh(zze());
        zzccVarZza.zzf(0);
        zzccVarZza.zzj(zzg());
        zzccVarZza.zzq(zzcn.zza());
        zzccVarZza.zzg(0);
        return zzccVarZza.zzr();
    }
}

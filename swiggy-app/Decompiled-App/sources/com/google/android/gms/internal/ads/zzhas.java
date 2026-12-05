package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class zzhas {
    private final ArrayDeque zza = new ArrayDeque();

    private zzhas() {
    }

    public static /* bridge */ /* synthetic */ zzgxk zza(zzhas zzhasVar, zzgxk zzgxkVar, zzgxk zzgxkVar2) {
        zzhasVar.zzb(zzgxkVar);
        zzhasVar.zzb(zzgxkVar2);
        ArrayDeque arrayDeque = zzhasVar.zza;
        zzgxk zzhavVar = (zzgxk) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zzhavVar = new zzhav((zzgxk) arrayDeque.pop(), zzhavVar);
        }
        return zzhavVar;
    }

    private final void zzb(zzgxk zzgxkVar) {
        zzhau zzhauVar;
        if (!zzgxkVar.zzh()) {
            if (!(zzgxkVar instanceof zzhav)) {
                c.t("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzgxkVar.getClass())));
                return;
            }
            zzhav zzhavVar = (zzhav) zzgxkVar;
            zzb(zzhavVar.zzd);
            zzb(zzhavVar.zze);
            return;
        }
        int iZzc = zzc(zzgxkVar.zzd());
        ArrayDeque arrayDeque = this.zza;
        int iZzc2 = zzhav.zzc(iZzc + 1);
        if (arrayDeque.isEmpty() || ((zzgxk) arrayDeque.peek()).zzd() >= iZzc2) {
            arrayDeque.push(zzgxkVar);
            return;
        }
        int iZzc3 = zzhav.zzc(iZzc);
        zzgxk zzhavVar2 = (zzgxk) arrayDeque.pop();
        while (true) {
            zzhauVar = null;
            if (arrayDeque.isEmpty() || ((zzgxk) arrayDeque.peek()).zzd() >= iZzc3) {
                break;
            } else {
                zzhavVar2 = new zzhav((zzgxk) arrayDeque.pop(), zzhavVar2);
            }
        }
        zzhav zzhavVar3 = new zzhav(zzhavVar2, zzgxkVar);
        while (!arrayDeque.isEmpty()) {
            if (((zzgxk) arrayDeque.peek()).zzd() >= zzhav.zzc(zzc(zzhavVar3.zzd()) + 1)) {
                break;
            } else {
                zzhavVar3 = new zzhav((zzgxk) arrayDeque.pop(), zzhavVar3);
            }
        }
        arrayDeque.push(zzhavVar3);
    }

    private static final int zzc(int i2) {
        int iBinarySearch = Arrays.binarySearch(zzhav.zza, i2);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public /* synthetic */ zzhas(zzhau zzhauVar) {
    }
}

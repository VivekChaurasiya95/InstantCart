package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzkm {
    private final List zza = new ArrayList();

    public final zzkm zza(zzlb zzlbVar) {
        if (zzlbVar.zzd()) {
            c.t(zzix.zzb("range must not be empty, but was %s", zzlbVar));
            return null;
        }
        this.zza.add(zzlbVar);
        return this;
    }

    public final zzkm zzb(zzkm zzkmVar) {
        Iterator it = zzkmVar.zza.iterator();
        while (it.hasNext()) {
            zza((zzlb) it.next());
        }
        return this;
    }

    public final zzkn zzc() {
        List list = this.zza;
        zzke zzkeVar = new zzke(list.size());
        int i2 = zzlb.zzc;
        Collections.sort(list, zzla.zza);
        Iterator it = list.iterator();
        zzks zzksVar = it instanceof zzks ? (zzks) it : new zzks(it);
        while (zzksVar.hasNext()) {
            zzlb zzlbVarZzc = (zzlb) zzksVar.next();
            while (zzksVar.hasNext()) {
                zzlb zzlbVar = (zzlb) zzksVar.zza();
                if (zzlbVarZzc.zza.compareTo(zzlbVar.zzb) > 0 || zzlbVar.zza.compareTo(zzlbVarZzc.zzb) > 0) {
                    break;
                }
                zziw.zzf(zzlbVarZzc.zzb(zzlbVar).zzd(), "Overlapping ranges not permitted but found %s overlapping %s", zzlbVarZzc, zzlbVar);
                zzlbVarZzc = zzlbVarZzc.zzc((zzlb) zzksVar.next());
            }
            zzkeVar.zzd(zzlbVarZzc);
        }
        zzki zzkiVarZze = zzkeVar.zze();
        if (zzkiVarZze.isEmpty()) {
            return zzkn.zzb();
        }
        if (zzkiVarZze.size() == 1) {
            zzlq zzlqVarListIterator = zzkiVarZze.listIterator(0);
            Object next = zzlqVarListIterator.next();
            if (zzlqVarListIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                for (int i3 = 0; i3 < 4 && zzlqVarListIterator.hasNext(); i3++) {
                    sb.append(", ");
                    sb.append(zzlqVarListIterator.next());
                }
                if (zzlqVarListIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            if (((zzlb) next).equals(zzlb.zza())) {
                return zzkn.zza();
            }
        }
        return new zzkn(zzkiVarZze);
    }
}

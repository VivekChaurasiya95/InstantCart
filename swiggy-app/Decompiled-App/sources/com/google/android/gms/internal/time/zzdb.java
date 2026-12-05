package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzdb extends zzdq {
    public zzdb(String str, Class cls, boolean z) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.gms.internal.time.zzdq
    public final void zza(Iterator it, zzdp zzdpVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                zzdpVar.zza(zzf(), next);
                return;
            }
            StringBuilder sb = new StringBuilder("[");
            sb.append(next);
            do {
                sb.append(',');
                sb.append(it.next());
            } while (it.hasNext());
            String strZzf = zzf();
            sb.append(']');
            zzdpVar.zza(strZzf, sb.toString());
        }
    }
}

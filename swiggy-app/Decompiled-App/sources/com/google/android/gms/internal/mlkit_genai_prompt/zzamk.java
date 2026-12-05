package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzamk implements zzamh {
    final List zza;

    public zzamk(Context context, zzamj zzamjVar) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zzamjVar.zzc()) {
            arrayList.add(new zzamu(context, zzamjVar));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamh
    public final void zza(zzamg zzamgVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzamh) it.next()).zza(zzamgVar);
        }
    }
}

package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.google.android.datatransport.c;
import com.google.android.datatransport.d;
import com.google.android.datatransport.e;
import com.google.android.datatransport.f;
import com.google.android.datatransport.runtime.p;
import com.google.android.datatransport.runtime.q;
import com.google.android.datatransport.runtime.r;

/* JADX INFO: loaded from: classes.dex */
public final class zzamu implements zzamh {
    private zznz zza;
    private final zznz zzb;
    private final zzamj zzc;

    public zzamu(Context context, zzamj zzamjVar) {
        this.zzc = zzamjVar;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f16613e;
        r.b(context);
        final p pVarC = r.a().c(aVar);
        if (com.google.android.datatransport.cct.a.f16612d.contains(new c("json"))) {
            this.zza = new zznm(new zznz() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzamr
                @Override // com.google.android.gms.internal.mlkit_genai_prompt.zznz
                public final Object zza() {
                    return ((p) pVarC).a("FIREBASE_ML_SDK", new c("json"), new e() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzamq
                        @Override // com.google.android.datatransport.e, io.reactivex.functions.c
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new zznm(new zznz() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzams
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zznz
            public final Object zza() {
                return ((p) pVarC).a("FIREBASE_ML_SDK", new c("proto"), new e() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzamt
                    @Override // com.google.android.datatransport.e, io.reactivex.functions.c
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static d zzb(zzamj zzamjVar, zzamg zzamgVar) {
        return d.a(zzamgVar.zzd(zzamjVar.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamh
    public final void zza(zzamg zzamgVar) {
        zzamj zzamjVar = this.zzc;
        if (zzamjVar.zza() != 0) {
            ((q) ((f) this.zzb.zza())).b(zzb(zzamjVar, zzamgVar));
        } else {
            zznz zznzVar = this.zza;
            if (zznzVar != null) {
                ((q) ((f) zznzVar.zza())).b(zzb(zzamjVar, zzamgVar));
            }
        }
    }
}

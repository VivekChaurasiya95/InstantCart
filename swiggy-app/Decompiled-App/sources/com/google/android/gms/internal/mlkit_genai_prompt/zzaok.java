package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.android.gms.internal.mlkit_genai_prompt.zzaok;
import com.google.android.gms.internal.mlkit_genai_prompt.zzaoo;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public class zzaok<MessageType extends zzaoo<MessageType, BuilderType>, BuilderType extends zzaok<MessageType, BuilderType>> extends zzana<MessageType, BuilderType> {
    protected zzaoo zza;
    private final zzaoo zzb;

    public zzaok(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzw()) {
            c.t("Default instance must be immutable.");
            throw null;
        }
        this.zza = messagetype.zzl();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapo
    public final /* bridge */ /* synthetic */ zzapn zzJ() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapo
    public final boolean zzK() {
        return zzaoo.zzc(this.zza, false);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzana
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzaok clone() {
        zzaok zzaokVar = (zzaok) this.zzb.zzb(5, null, null);
        zzaokVar.zza = zzd();
        return zzaokVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapm
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public MessageType zzd() {
        boolean zZzw = this.zza.zzw();
        MessageType messagetype = (MessageType) this.zza;
        if (!zZzw) {
            return messagetype;
        }
        messagetype.zzr();
        return (MessageType) this.zza;
    }
}

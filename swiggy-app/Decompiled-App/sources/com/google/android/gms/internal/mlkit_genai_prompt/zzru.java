package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzru extends zzamc implements AutoCloseable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzru(int i2, ExecutorService executorService, @NotNull zzalv zzalvVar) {
        super(executorService, i2, -1, zzalvVar);
        zzalvVar.getClass();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    @NotNull
    public final zzcy zza(@NotNull zzcr zzcrVar, @NotNull zzcz zzczVar) {
        zzcrVar.getClass();
        zzczVar.getClass();
        zzhy zzhyVarZzd = zzhz.zzd(zzcrVar);
        zzhyVarZzd.zzc(zzczVar);
        zzhw zzhwVarZzf = zzhw.zzf(zzhyVarZzd.zzd());
        zzhwVarZzf.getClass();
        return zzhwVarZzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    public final /* bridge */ /* synthetic */ Object zzd(Object obj, StreamingCallback streamingCallback) {
        GenerateContentRequest generateContentRequest = (GenerateContentRequest) obj;
        generateContentRequest.getClass();
        return zzqj.zzb(generateContentRequest, streamingCallback, null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    public final /* bridge */ /* synthetic */ Object zzf(Object obj) {
        zzhs zzhsVar = (zzhs) obj;
        zzhsVar.getClass();
        return zzqj.zzc(zzhsVar);
    }
}

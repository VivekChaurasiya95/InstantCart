package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import com.google.mlkit.genai.prompt.PromptPrefix;
import j$.time.Duration;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzoa implements zzalv {

    @NotNull
    private final zzaiz zza;

    @NotNull
    private final zzamo zzb;

    public zzoa() {
        zzaiw zzaiwVar = new zzaiw();
        zzaiwVar.zza(zzaix.GENERATION_MODE_REGENERATIVE);
        zzaiz zzaizVarZzc = zzaiwVar.zzc();
        zzaizVarZzc.getClass();
        this.zza = zzaizVarZzc;
        zzamo zzamoVarZzb = zzamx.zzb("genai-prompt");
        zzamoVarZzb.getClass();
        this.zzb = zzamoVarZzb;
    }

    private static final int zzg(CreateCachedContextRequest createCachedContextRequest) {
        String textString;
        PromptPrefix zzb = createCachedContextRequest.getZzb();
        if (zzb == null || (textString = zzb.getTextString()) == null) {
            return 0;
        }
        return textString.length();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zza() throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzaih zzaihVar = new zzaih();
        zzaihVar.zza(this.zza);
        zzaeyVar.zzc(zzaihVar.zzb());
        this.zzb.zzc(zzamp.zze(zzaeyVar), zzaex.SAPI_PROMPT_CACHE_CREATION_CLOSE);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final /* synthetic */ void zzb(int i2, int i3) {
        throw new UnsupportedOperationException("Count tokens not supported for this logger");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final /* synthetic */ void zzc(zzajd zzajdVar, Object obj, int i2, Duration duration) {
        throw new UnsupportedOperationException("Count tokens not supported for this logger");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zzd() throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzain zzainVar = new zzain();
        zzainVar.zza(this.zza);
        zzaeyVar.zze(zzainVar.zzb());
        this.zzb.zzc(zzamp.zze(zzaeyVar), zzaex.SAPI_PROMPT_CACHE_CREATION_CREATE);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zze(int i2, @GenAiException.ErrorCode int i3) throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzaiq zzaiqVar = new zzaiq();
        zzaiqVar.zza(this.zza);
        zzajd zzajdVar = new zzajd();
        zzajdVar.zzc(Integer.valueOf(i2));
        zzajdVar.zzb(zzalu.zza(i3));
        zzaiqVar.zzc(zzajdVar.zzi());
        zzaeyVar.zzf(zzaiqVar.zzd());
        this.zzb.zzc(zzamp.zze(zzaeyVar), zzaex.SAPI_PROMPT_CACHE_CREATION_INFERENCE);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final /* bridge */ /* synthetic */ void zzf(zzajd zzajdVar, Object obj, Object obj2) throws Throwable {
        String textString;
        CreateCachedContextRequest createCachedContextRequest = (CreateCachedContextRequest) obj;
        ((Boolean) obj2).getClass();
        zzajdVar.getClass();
        createCachedContextRequest.getClass();
        ArrayList arrayList = new ArrayList();
        zzaid zzaidVar = new zzaid();
        zzaidVar.zza(zzaie.MODALITY_TYPE_TEXT);
        zzaidVar.zzb(Long.valueOf(zzg(createCachedContextRequest)));
        PromptPrefix zzb = createCachedContextRequest.getZzb();
        int length = (zzb == null || (textString = zzb.getTextString()) == null) ? 0 : textString.length();
        zzajs zzajsVar = new zzajs();
        Integer numValueOf = Integer.valueOf(length);
        zzajsVar.zzb(numValueOf);
        zzajsVar.zza(numValueOf);
        zzaju zzajuVarZzc = zzajsVar.zzc();
        zzajuVarZzc.getClass();
        zzaidVar.zzc(zzajuVarZzc);
        zzaig zzaigVarZze = zzaidVar.zze();
        zzaigVarZze.getClass();
        arrayList.add(zzaigVarZze);
        zzamo zzamoVar = this.zzb;
        zzaey zzaeyVar = new zzaey();
        zzaiq zzaiqVar = new zzaiq();
        zzaiqVar.zza(this.zza);
        zzait zzaitVar = new zzait();
        zzaitVar.zzc(zzki.zzk(arrayList));
        zzaiqVar.zzb(zzaitVar.zzh());
        zzajdVar.zze(Integer.valueOf(zzg(createCachedContextRequest)));
        zzajdVar.zzh(0);
        zzaiqVar.zzc(zzajdVar.zzi());
        zzaeyVar.zzf(zzaiqVar.zzd());
        zzamoVar.zzc(zzamp.zze(zzaeyVar), zzaex.SAPI_PROMPT_CACHE_CREATION_INFERENCE);
    }
}

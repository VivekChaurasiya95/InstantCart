package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.work.impl.model.p;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.prompt.Candidate;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerateContentResponse;
import com.google.mlkit.genai.prompt.GenerationConfig;
import com.google.mlkit.genai.prompt.PromptPrefix;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzqa implements zzalv {

    @NotNull
    private final zzrz zza;

    @NotNull
    private final zzaiz zzb;

    @NotNull
    private final zzamo zzc;

    public zzqa(@NotNull GenerationConfig generationConfig, @NotNull zzrz zzrzVar) {
        generationConfig.getClass();
        zzrzVar.getClass();
        this.zza = zzrzVar;
        zzaiw zzaiwVar = new zzaiw();
        zzaiwVar.zza(zzaix.GENERATION_MODE_REGENERATIVE);
        zzaiz zzaizVarZzc = zzaiwVar.zzc();
        zzaizVarZzc.getClass();
        this.zzb = zzaizVarZzc;
        zzamo zzamoVarZzb = zzamx.zzb("genai-prompt");
        zzamoVarZzb.getClass();
        this.zzc = zzamoVarZzb;
    }

    private final int zzg(GenerateContentRequest generateContentRequest) {
        String textString;
        PromptPrefix zzg = generateContentRequest.getZzg();
        int length = (zzg == null || (textString = zzg.getTextString()) == null) ? 0 : textString.length();
        int length2 = generateContentRequest.getZzi().getTextString().length();
        zzrz zzrzVar = this.zza;
        zzrz zzrzVar2 = zzrz.INFERENCE_WITHOUT_CACHE;
        zzpz zzpzVar = zzpz.CREATE;
        int iOrdinal = zzrzVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return length + length2;
        }
        p.j();
        return 0;
    }

    private static final zzaex zzh(zzrz zzrzVar, zzpz zzpzVar) {
        zzrz zzrzVar2 = zzrz.INFERENCE_WITHOUT_CACHE;
        zzpz zzpzVar2 = zzpz.CREATE;
        int iOrdinal = zzrzVar.ordinal();
        if (iOrdinal == 0) {
            int iOrdinal2 = zzpzVar.ordinal();
            if (iOrdinal2 == 0) {
                return zzaex.SAPI_PROMPT_CREATE;
            }
            if (iOrdinal2 == 1) {
                return zzaex.SAPI_PROMPT_INFERENCE;
            }
            if (iOrdinal2 == 2) {
                return zzaex.SAPI_PROMPT_COUNT_TOKENS;
            }
            if (iOrdinal2 == 3) {
                return zzaex.SAPI_PROMPT_CLOSE;
            }
            p.j();
            return null;
        }
        if (iOrdinal != 1) {
            p.j();
            return null;
        }
        int iOrdinal3 = zzpzVar.ordinal();
        if (iOrdinal3 == 0) {
            return zzaex.SAPI_PROMPT_INFERENCE_WITH_CACHE_CREATE;
        }
        if (iOrdinal3 == 1) {
            return zzaex.SAPI_PROMPT_INFERENCE_WITH_CACHE_INFERENCE;
        }
        if (iOrdinal3 == 2) {
            return zzaex.SAPI_PROMPT_COUNT_TOKENS;
        }
        if (iOrdinal3 == 3) {
            return zzaex.SAPI_PROMPT_INFERENCE_WITH_CACHE_CLOSE;
        }
        p.j();
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zza() throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzaih zzaihVar = new zzaih();
        zzaihVar.zza(this.zzb);
        zzaeyVar.zzc(zzaihVar.zzb());
        this.zzc.zzc(zzamp.zze(zzaeyVar), zzh(this.zza, zzpz.CLOSE));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zzb(int i2, @GenAiException.ErrorCode int i3) throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzaik zzaikVar = new zzaik();
        zzaikVar.zza(this.zzb);
        zzajd zzajdVar = new zzajd();
        zzajdVar.zzc(Integer.valueOf(i2));
        zzajdVar.zzb(zzalu.zza(i3));
        zzaikVar.zzb(zzajdVar.zzi());
        zzaeyVar.zzd(zzaikVar.zzd());
        this.zzc.zzc(zzamp.zze(zzaeyVar), zzh(this.zza, zzpz.COUNT_TOKENS));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final /* bridge */ /* synthetic */ void zzc(zzajd zzajdVar, Object obj, int i2, Duration duration) throws Throwable {
        GenerateContentRequest generateContentRequest = (GenerateContentRequest) obj;
        zzajdVar.getClass();
        generateContentRequest.getClass();
        if (duration != null) {
            zzajdVar.zzg(Long.valueOf(duration.toMillis()));
        }
        zzamo zzamoVar = this.zzc;
        zzaey zzaeyVar = new zzaey();
        zzaik zzaikVar = new zzaik();
        zzaikVar.zza(this.zzb);
        zzaikVar.zzc(Integer.valueOf(i2));
        zzajdVar.zze(Integer.valueOf(zzg(generateContentRequest)));
        zzaikVar.zzb(zzajdVar.zzi());
        zzaeyVar.zzd(zzaikVar.zzd());
        zzamoVar.zzc(zzamp.zze(zzaeyVar), zzh(this.zza, zzpz.COUNT_TOKENS));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zzd() throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzain zzainVar = new zzain();
        zzainVar.zza(this.zzb);
        zzaeyVar.zze(zzainVar.zzb());
        this.zzc.zzc(zzamp.zze(zzaeyVar), zzh(this.zza, zzpz.CREATE));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zze(int i2, @GenAiException.ErrorCode int i3) throws Throwable {
        zzaey zzaeyVar = new zzaey();
        zzaiq zzaiqVar = new zzaiq();
        zzaiqVar.zza(this.zzb);
        zzajd zzajdVar = new zzajd();
        zzajdVar.zzc(Integer.valueOf(i2));
        zzajdVar.zzb(zzalu.zza(i3));
        zzaiqVar.zzc(zzajdVar.zzi());
        zzaeyVar.zzf(zzaiqVar.zzd());
        this.zzc.zzc(zzamp.zze(zzaeyVar), zzh(this.zza, zzpz.INFERENCE));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalv
    public final void zzf(zzajd zzajdVar, Object obj, Object obj2) throws Throwable {
        Integer num;
        String textString;
        GenerateContentRequest generateContentRequest = (GenerateContentRequest) obj;
        GenerateContentResponse generateContentResponse = (GenerateContentResponse) obj2;
        zzajdVar.getClass();
        generateContentRequest.getClass();
        generateContentResponse.getClass();
        ArrayList arrayList = new ArrayList();
        if (generateContentRequest.getZzf() != null) {
            int zzd = generateContentRequest.getZzf().getZzd();
            int zzc = generateContentRequest.getZzf().getZzc();
            zzaid zzaidVar = new zzaid();
            zzaidVar.zza(zzaie.MODALITY_TYPE_IMAGE);
            zzaidVar.zzb(Long.valueOf(zzd * zzc));
            zzaig zzaigVarZze = zzaidVar.zze();
            zzaigVarZze.getClass();
            arrayList.add(zzaigVarZze);
        }
        zzaid zzaidVar2 = new zzaid();
        zzaidVar2.zza(zzaie.MODALITY_TYPE_TEXT);
        zzaidVar2.zzb(Long.valueOf(zzg(generateContentRequest)));
        PromptPrefix zzg = generateContentRequest.getZzg();
        int length = (zzg == null || (textString = zzg.getTextString()) == null) ? 0 : textString.length();
        int length2 = generateContentRequest.getZzi().getTextString().length();
        zzajs zzajsVar = new zzajs();
        zzrz zzrzVar = this.zza;
        zzrz zzrzVar2 = zzrz.INFERENCE_WITHOUT_CACHE;
        zzpz zzpzVar = zzpz.CREATE;
        int iOrdinal = zzrzVar.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            p.j();
            return;
        }
        zzajsVar.zzb(Integer.valueOf(length2 + length));
        zzajsVar.zza(Integer.valueOf(length));
        zzaju zzajuVarZzc = zzajsVar.zzc();
        zzajuVarZzc.getClass();
        zzaidVar2.zzc(zzajuVarZzc);
        zzaig zzaigVarZze2 = zzaidVar2.zze();
        zzaigVarZze2.getClass();
        arrayList.add(zzaigVarZze2);
        zzamo zzamoVar = this.zzc;
        zzaey zzaeyVar = new zzaey();
        zzaiq zzaiqVar = new zzaiq();
        zzaiqVar.zza(this.zzb);
        zzait zzaitVar = new zzait();
        zzaitVar.zzf(Float.valueOf(generateContentRequest.getZza()));
        zzaitVar.zze(Integer.valueOf(generateContentRequest.getZzb()));
        zzaitVar.zzg(Integer.valueOf(generateContentRequest.getZzc()));
        zzaitVar.zzb(Integer.valueOf(generateContentRequest.getZzd()));
        zzaitVar.zzd(Integer.valueOf(generateContentRequest.getZze()));
        zzaitVar.zzc(zzki.zzk(arrayList));
        zzaiqVar.zzb(zzaitVar.zzh());
        zzajdVar.zze(Integer.valueOf(zzg(generateContentRequest)));
        Iterator<T> it = generateContentResponse.getCandidates().iterator();
        if (it.hasNext()) {
            String zza = ((Candidate) it.next()).getZza();
            Integer numValueOf = Integer.valueOf(zza != null ? zza.length() : 0);
            while (it.hasNext()) {
                String zza2 = ((Candidate) it.next()).getZza();
                Integer numValueOf2 = Integer.valueOf(zza2 != null ? zza2.length() : 0);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        zzajdVar.zzh(Integer.valueOf(num != null ? num.intValue() : 0));
        zzaiqVar.zzc(zzajdVar.zzi());
        zzaeyVar.zzf(zzaiqVar.zzd());
        zzamoVar.zzc(zzamp.zze(zzaeyVar), zzh(zzrzVar, zzpz.INFERENCE));
    }
}

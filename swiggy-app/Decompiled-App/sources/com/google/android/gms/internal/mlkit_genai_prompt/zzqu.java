package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import androidx.work.impl.model.p;
import com.google.mlkit.genai.prompt.GenerationConfig;
import com.google.mlkit.genai.prompt.ModelConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzqu {
    public /* synthetic */ zzqu(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static final /* synthetic */ Context zza(zzqu zzquVar) {
        Object f87262a = zzrm.zzb.getF87262a();
        f87262a.getClass();
        return (Context) f87262a;
    }

    public static final int zzb(@NotNull GenerationConfig generationConfig, @NotNull zzpy zzpyVar) {
        generationConfig.getClass();
        zzpyVar.getClass();
        ModelConfig zzb = generationConfig.getZzb();
        int zzb2 = zzb.getZzb();
        if (zzb2 != 0) {
            if (zzb2 != 1) {
                return -1;
            }
            zzpy zzpyVar2 = zzpy.INFERENCE_WITHOUT_CACHE;
            if (zzpyVar.ordinal() != 0) {
                return -1;
            }
            int zzc = zzb.getZzc();
            if (zzc != 1) {
                return zzc != 2 ? -1 : 647;
            }
            return 646;
        }
        int zzc2 = zzb.getZzc();
        if (zzc2 == 1) {
            zzpy zzpyVar3 = zzpy.INFERENCE_WITHOUT_CACHE;
            return zzpyVar.ordinal() != 0 ? -1 : 645;
        }
        if (zzc2 != 2) {
            return -1;
        }
        zzpy zzpyVar4 = zzpy.INFERENCE_WITHOUT_CACHE;
        int iOrdinal = zzpyVar.ordinal();
        if (iOrdinal == 0) {
            return 636;
        }
        if (iOrdinal == 1) {
            return 643;
        }
        if (iOrdinal == 2) {
            return 644;
        }
        p.j();
        return 0;
    }

    private zzqu() {
        throw null;
    }
}

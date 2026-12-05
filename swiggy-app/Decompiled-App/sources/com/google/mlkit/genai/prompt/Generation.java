package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_genai_prompt.zzoa;
import com.google.android.gms.internal.mlkit_genai_prompt.zzog;
import com.google.android.gms.internal.mlkit_genai_prompt.zzpy;
import com.google.android.gms.internal.mlkit_genai_prompt.zzqa;
import com.google.android.gms.internal.mlkit_genai_prompt.zzqu;
import com.google.android.gms.internal.mlkit_genai_prompt.zzrm;
import com.google.android.gms.internal.mlkit_genai_prompt.zzru;
import com.google.android.gms.internal.mlkit_genai_prompt.zzrx;
import com.google.android.gms.internal.mlkit_genai_prompt.zzrz;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/google/mlkit/genai/prompt/Generation;", "", "<init>", "()V", "getClient", "Lcom/google/mlkit/genai/prompt/GenerativeModel;", "options", "Lcom/google/mlkit/genai/prompt/GenerationConfig;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Generation {

    @NotNull
    public static final Generation INSTANCE = new Generation();

    private Generation() {
    }

    @NotNull
    public final GenerativeModel getClient(@NonNull GenerationConfig options) {
        options.getClass();
        options.getClass();
        return new zzrm(options, new zzru(zzqu.zzb(options, zzpy.INFERENCE_WITHOUT_CACHE), options.getZza(), new zzqa(options, zzrz.INFERENCE_WITHOUT_CACHE)), new zzog(zzqu.zzb(options, zzpy.CACHE_CREATION), options.getZza(), new zzoa()), new zzrx(zzqu.zzb(options, zzpy.INFERENCE_WITH_CACHE), options.getZza(), new zzqa(options, zzrz.INFERENCE_WITH_CACHE)));
    }

    @NotNull
    public final GenerativeModel getClient() {
        return getClient(GenerationConfigKt.generationConfig(new Function1() { // from class: com.google.mlkit.genai.prompt.zza
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((GenerationConfig.Builder) obj).getClass();
                return Unit.f87273a;
            }
        }));
    }
}

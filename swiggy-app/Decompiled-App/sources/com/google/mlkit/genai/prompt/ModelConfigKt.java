package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Lcom/google/mlkit/genai/prompt/ModelConfig$Builder;", "", "init", "Lcom/google/mlkit/genai/prompt/ModelConfig;", "modelConfig", "(Lkotlin/jvm/functions/Function1;)Lcom/google/mlkit/genai/prompt/ModelConfig;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ModelConfigKt {
    @NotNull
    public static final ModelConfig modelConfig(@NonNull Function1<? super ModelConfig.Builder, Unit> function1) {
        function1.getClass();
        ModelConfig.Builder builder = ModelConfig.INSTANCE.builder();
        function1.invoke(builder);
        return builder.build();
    }
}

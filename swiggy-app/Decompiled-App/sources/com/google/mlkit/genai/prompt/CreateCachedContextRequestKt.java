package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"createCachedContextRequest", "Lcom/google/mlkit/genai/prompt/CreateCachedContextRequest;", "name", "", "promptPrefix", "Lcom/google/mlkit/genai/prompt/PromptPrefix;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreateCachedContextRequestKt {
    @NotNull
    public static final CreateCachedContextRequest createCachedContextRequest(@NonNull String str, @NonNull PromptPrefix promptPrefix) {
        str.getClass();
        promptPrefix.getClass();
        return new CreateCachedContextRequest.Builder(str, promptPrefix).build();
    }
}

package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/google/mlkit/genai/prompt/CreateCachedContextRequest;", "", "name", "", "promptPrefix", "Lcom/google/mlkit/genai/prompt/PromptPrefix;", "<init>", "(Ljava/lang/String;Lcom/google/mlkit/genai/prompt/PromptPrefix;)V", "getName", "()Ljava/lang/String;", "getPromptPrefix", "()Lcom/google/mlkit/genai/prompt/PromptPrefix;", "Builder", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreateCachedContextRequest {

    @NotNull
    private final String zza;

    @NotNull
    private final PromptPrefix zzb;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/google/mlkit/genai/prompt/CreateCachedContextRequest$Builder;", "", "name", "", "promptPrefix", "Lcom/google/mlkit/genai/prompt/PromptPrefix;", "<init>", "(Ljava/lang/String;Lcom/google/mlkit/genai/prompt/PromptPrefix;)V", "build", "Lcom/google/mlkit/genai/prompt/CreateCachedContextRequest;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Builder {

        @NotNull
        private final String zza;

        @NotNull
        private final PromptPrefix zzb;

        public Builder(@NonNull String str, @NonNull PromptPrefix promptPrefix) {
            str.getClass();
            promptPrefix.getClass();
            this.zza = str;
            this.zzb = promptPrefix;
        }

        @NotNull
        public final CreateCachedContextRequest build() {
            return new CreateCachedContextRequest(this.zza, this.zzb, null);
        }
    }

    public /* synthetic */ CreateCachedContextRequest(@NonNull String str, @NonNull PromptPrefix promptPrefix, @NonNull DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = str;
        this.zzb = promptPrefix;
    }

    @NotNull
    /* JADX INFO: renamed from: getName, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    @NotNull
    /* JADX INFO: renamed from: getPromptPrefix, reason: from getter */
    public final PromptPrefix getZzb() {
        return this.zzb;
    }
}

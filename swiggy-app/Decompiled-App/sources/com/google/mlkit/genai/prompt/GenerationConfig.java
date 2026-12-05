package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0002\f\rB\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerationConfig;", "", "workerExecutor", "Ljava/util/concurrent/ExecutorService;", "modelConfig", "Lcom/google/mlkit/genai/prompt/ModelConfig;", "<init>", "(Ljava/util/concurrent/ExecutorService;Lcom/google/mlkit/genai/prompt/ModelConfig;)V", "getWorkerExecutor", "()Ljava/util/concurrent/ExecutorService;", "getModelConfig", "()Lcom/google/mlkit/genai/prompt/ModelConfig;", "Builder", "Companion", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerationConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final ExecutorService zza;

    @NotNull
    private final ModelConfig zzb;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerationConfig$Builder;", "", "<init>", "()V", "workerExecutor", "Ljava/util/concurrent/ExecutorService;", "getWorkerExecutor", "()Ljava/util/concurrent/ExecutorService;", "setWorkerExecutor", "(Ljava/util/concurrent/ExecutorService;)V", "modelConfig", "Lcom/google/mlkit/genai/prompt/ModelConfig;", "getModelConfig", "()Lcom/google/mlkit/genai/prompt/ModelConfig;", "setModelConfig", "(Lcom/google/mlkit/genai/prompt/ModelConfig;)V", "build", "Lcom/google/mlkit/genai/prompt/GenerationConfig;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Builder {
        private ExecutorService zza;

        @NotNull
        private ModelConfig zzb = ModelConfig.INSTANCE.getDEFAULT();

        @NotNull
        public final GenerationConfig build() {
            return new GenerationConfig(this.zza, this.zzb, null);
        }

        @NotNull
        /* JADX INFO: renamed from: getModelConfig, reason: from getter */
        public final ModelConfig getZzb() {
            return this.zzb;
        }

        /* JADX INFO: renamed from: getWorkerExecutor, reason: from getter */
        public final ExecutorService getZza() {
            return this.zza;
        }

        public final void setModelConfig(@NonNull ModelConfig modelConfig) {
            modelConfig.getClass();
            this.zzb = modelConfig;
        }

        public final void setWorkerExecutor(ExecutorService executorService) {
            this.zza = executorService;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerationConfig$Companion;", "", "<init>", "()V", "builder", "Lcom/google/mlkit/genai/prompt/GenerationConfig$Builder;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
            throw null;
        }
    }

    public /* synthetic */ GenerationConfig(@NonNull ExecutorService executorService, @NonNull ModelConfig modelConfig, @NonNull DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = executorService;
        this.zzb = modelConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: getModelConfig, reason: from getter */
    public final ModelConfig getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getWorkerExecutor, reason: from getter */
    public final ExecutorService getZza() {
        return this.zza;
    }
}

package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000e\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/google/mlkit/genai/prompt/ModelConfig;", "", "releaseStage", "", "preference", "<init>", "(II)V", "getReleaseStage", "()I", "getPreference", "equals", "", "other", "hashCode", "Builder", "Companion", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ModelConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ModelConfig zza = new ModelConfig(0, 2);
    private final int zzb;
    private final int zzc;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013R \u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR*\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u0012\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/google/mlkit/genai/prompt/ModelConfig$Builder;", "", "<init>", "()V", "releaseStage", "", "getReleaseStage$annotations", "getReleaseStage", "()I", "setReleaseStage", "(I)V", "explicitPreference", "Ljava/lang/Integer;", "value", "preference", "getPreference$annotations", "getPreference", "setPreference", "build", "Lcom/google/mlkit/genai/prompt/ModelConfig;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Builder {
        private int zza;
        private Integer zzb;

        @NotNull
        public final ModelConfig build() {
            return new ModelConfig(this.zza, getPreference(), null);
        }

        public final int getPreference() {
            Integer num = this.zzb;
            if (num != null) {
                return num.intValue();
            }
            return this.zza != 0 ? 1 : 2;
        }

        /* JADX INFO: renamed from: getReleaseStage, reason: from getter */
        public final int getZza() {
            return this.zza;
        }

        public final void setPreference(int i2) {
            this.zzb = Integer.valueOf(i2);
        }

        public final void setReleaseStage(int i2) {
            this.zza = i2;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/google/mlkit/genai/prompt/ModelConfig$Companion;", "", "<init>", "()V", "builder", "Lcom/google/mlkit/genai/prompt/ModelConfig$Builder;", "DEFAULT", "Lcom/google/mlkit/genai/prompt/ModelConfig;", "getDEFAULT$annotations", "getDEFAULT", "()Lcom/google/mlkit/genai/prompt/ModelConfig;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        @NotNull
        public final ModelConfig getDEFAULT() {
            return ModelConfig.zza;
        }

        private Companion() {
            throw null;
        }
    }

    private ModelConfig(int i2, int i3) {
        this.zzb = i2;
        this.zzc = i3;
    }

    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    @NotNull
    public static final ModelConfig getDEFAULT() {
        return INSTANCE.getDEFAULT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelConfig)) {
            return false;
        }
        ModelConfig modelConfig = (ModelConfig) other;
        return this.zzb == modelConfig.zzb && this.zzc == modelConfig.zzc;
    }

    /* JADX INFO: renamed from: getPreference, reason: from getter */
    public final int getZzc() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: getReleaseStage, reason: from getter */
    public final int getZzb() {
        return this.zzb;
    }

    public int hashCode() {
        return (this.zzb * 31) + this.zzc;
    }

    public /* synthetic */ ModelConfig(int i2, int i3, @NonNull DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3);
    }
}

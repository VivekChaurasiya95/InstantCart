package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 #2\u00020\u0001:\u0002\"#BW\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "", "temperature", "", "seed", "", "topK", "candidateCount", "maxOutputTokens", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/google/mlkit/genai/prompt/ImagePart;", "promptPrefix", "Lcom/google/mlkit/genai/prompt/PromptPrefix;", "cachedContextName", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/google/mlkit/genai/prompt/TextPart;", "<init>", "(FIIIILcom/google/mlkit/genai/prompt/ImagePart;Lcom/google/mlkit/genai/prompt/PromptPrefix;Ljava/lang/String;Lcom/google/mlkit/genai/prompt/TextPart;)V", "getTemperature", "()F", "getSeed", "()I", "getTopK", "getCandidateCount", "getMaxOutputTokens", "getImage", "()Lcom/google/mlkit/genai/prompt/ImagePart;", "getPromptPrefix", "()Lcom/google/mlkit/genai/prompt/PromptPrefix;", "getCachedContextName", "()Ljava/lang/String;", "getText", "()Lcom/google/mlkit/genai/prompt/TextPart;", "Builder", "Companion", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateContentRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final float zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final ImagePart zzf;
    private final PromptPrefix zzg;
    private final String zzh;

    @NotNull
    private final TextPart zzi;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010,\u001a\u00020-R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerateContentRequest$Builder;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/google/mlkit/genai/prompt/TextPart;", "<init>", "(Lcom/google/mlkit/genai/prompt/TextPart;)V", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/google/mlkit/genai/prompt/ImagePart;", "(Lcom/google/mlkit/genai/prompt/ImagePart;Lcom/google/mlkit/genai/prompt/TextPart;)V", "temperature", "", "getTemperature", "()Ljava/lang/Float;", "setTemperature", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "seed", "", "getSeed", "()Ljava/lang/Integer;", "setSeed", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "topK", "getTopK", "setTopK", "candidateCount", "getCandidateCount", "setCandidateCount", "maxOutputTokens", "getMaxOutputTokens", "setMaxOutputTokens", "promptPrefix", "Lcom/google/mlkit/genai/prompt/PromptPrefix;", "getPromptPrefix", "()Lcom/google/mlkit/genai/prompt/PromptPrefix;", "setPromptPrefix", "(Lcom/google/mlkit/genai/prompt/PromptPrefix;)V", "cachedContextName", "", "getCachedContextName", "()Ljava/lang/String;", "setCachedContextName", "(Ljava/lang/String;)V", "build", "Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Builder {
        private ImagePart zza;

        @NotNull
        private final TextPart zzb;
        private Float zzc;
        private Integer zzd;
        private Integer zze;
        private Integer zzf;
        private Integer zzg;
        private PromptPrefix zzh;
        private String zzi;

        public Builder(@NonNull ImagePart imagePart, @NonNull TextPart textPart) {
            imagePart.getClass();
            textPart.getClass();
            this.zza = imagePart;
            this.zzb = textPart;
        }

        @NotNull
        public final GenerateContentRequest build() {
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            Float f2 = this.zzc;
            float fFloatValue = b.DEFAULT_ASPECT_RATIO;
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                if (fFloatValue2 < b.DEFAULT_ASPECT_RATIO || fFloatValue2 > 1.0f) {
                    c.t("temperature must be between 0 and 1");
                    return null;
                }
                fFloatValue = f2.floatValue();
            }
            float f3 = fFloatValue;
            Integer num = this.zzd;
            if (num == null) {
                iIntValue = 0;
            } else {
                if (num.intValue() < 0) {
                    c.t("seed must be non-negative");
                    return null;
                }
                iIntValue = num.intValue();
            }
            int i2 = iIntValue;
            Integer num2 = this.zze;
            if (num2 == null) {
                iIntValue2 = 3;
            } else {
                if (num2.intValue() <= 0) {
                    c.t("topK must be positive");
                    return null;
                }
                iIntValue2 = num2.intValue();
            }
            int i3 = iIntValue2;
            Integer num3 = this.zzf;
            if (num3 != null) {
                int iIntValue4 = num3.intValue();
                if (iIntValue4 <= 0 || iIntValue4 > 8) {
                    c.t("candidateCount must be between 1 and 8");
                    return null;
                }
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 1;
            }
            int i4 = iIntValue3;
            Integer num4 = this.zzg;
            int iIntValue5 = 256;
            if (num4 != null) {
                int iIntValue6 = num4.intValue();
                if (iIntValue6 <= 0 || iIntValue6 > 256) {
                    c.t("maxOutputTokens must be between 1 and 256");
                    return null;
                }
                iIntValue5 = num4.intValue();
            }
            int i5 = iIntValue5;
            PromptPrefix promptPrefix = this.zzh;
            if (promptPrefix != null && this.zza != null) {
                c.t("promptPrefix is not supported for image input");
                return null;
            }
            if (promptPrefix != null && this.zzi != null) {
                c.t("promptPrefix and cacheContextName cannot be set at the same time");
                return null;
            }
            String str = this.zzi;
            if (str == null || this.zza == null) {
                return new GenerateContentRequest(f3, i2, i3, i4, i5, this.zza, promptPrefix, str, this.zzb, null);
            }
            c.t("cacheContextName is not supported for image input");
            return null;
        }

        /* JADX INFO: renamed from: getCachedContextName, reason: from getter */
        public final String getZzi() {
            return this.zzi;
        }

        /* JADX INFO: renamed from: getCandidateCount, reason: from getter */
        public final Integer getZzf() {
            return this.zzf;
        }

        /* JADX INFO: renamed from: getMaxOutputTokens, reason: from getter */
        public final Integer getZzg() {
            return this.zzg;
        }

        /* JADX INFO: renamed from: getPromptPrefix, reason: from getter */
        public final PromptPrefix getZzh() {
            return this.zzh;
        }

        /* JADX INFO: renamed from: getSeed, reason: from getter */
        public final Integer getZzd() {
            return this.zzd;
        }

        /* JADX INFO: renamed from: getTemperature, reason: from getter */
        public final Float getZzc() {
            return this.zzc;
        }

        /* JADX INFO: renamed from: getTopK, reason: from getter */
        public final Integer getZze() {
            return this.zze;
        }

        public final void setCachedContextName(String str) {
            this.zzi = str;
        }

        public final void setCandidateCount(Integer num) {
            this.zzf = num;
        }

        public final void setMaxOutputTokens(Integer num) {
            this.zzg = num;
        }

        public final void setPromptPrefix(PromptPrefix promptPrefix) {
            this.zzh = promptPrefix;
        }

        public final void setSeed(Integer num) {
            this.zzd = num;
        }

        public final void setTemperature(Float f2) {
            this.zzc = f2;
        }

        public final void setTopK(Integer num) {
            this.zze = num;
        }

        public Builder(@NonNull TextPart textPart) {
            textPart.getClass();
            this.zzb = textPart;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerateContentRequest$Companion;", "", "<init>", "()V", "builder", "Lcom/google/mlkit/genai/prompt/GenerateContentRequest$Builder;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/google/mlkit/genai/prompt/ImagePart;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/google/mlkit/genai/prompt/TextPart;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final Builder builder(@NonNull ImagePart image, @NonNull TextPart text) {
            image.getClass();
            text.getClass();
            return new Builder(image, text);
        }

        private Companion() {
            throw null;
        }

        @NotNull
        public final Builder builder(@NonNull TextPart text) {
            text.getClass();
            return new Builder(text);
        }
    }

    public /* synthetic */ GenerateContentRequest(float f2, int i2, int i3, int i4, int i5, @NonNull ImagePart imagePart, @NonNull PromptPrefix promptPrefix, @NonNull String str, @NonNull TextPart textPart, @NonNull DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = f2;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = imagePart;
        this.zzg = promptPrefix;
        this.zzh = str;
        this.zzi = textPart;
    }

    /* JADX INFO: renamed from: getCachedContextName, reason: from getter */
    public final String getZzh() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: getCandidateCount, reason: from getter */
    public final int getZzd() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: getImage, reason: from getter */
    public final ImagePart getZzf() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: getMaxOutputTokens, reason: from getter */
    public final int getZze() {
        return this.zze;
    }

    /* JADX INFO: renamed from: getPromptPrefix, reason: from getter */
    public final PromptPrefix getZzg() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: getSeed, reason: from getter */
    public final int getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getTemperature, reason: from getter */
    public final float getZza() {
        return this.zza;
    }

    @NotNull
    /* JADX INFO: renamed from: getText, reason: from getter */
    public final TextPart getZzi() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: getTopK, reason: from getter */
    public final int getZzc() {
        return this.zzc;
    }
}

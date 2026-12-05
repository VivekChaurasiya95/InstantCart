package com.google.mlkit.genai.prompt;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/mlkit/genai/prompt/CountTokensResponse;", "", "totalTokens", "", "<init>", "(I)V", "getTotalTokens", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CountTokensResponse {
    private final int zza;

    public CountTokensResponse(int i2) {
        this.zza = i2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getZza() {
        return this.zza;
    }

    @NotNull
    public final CountTokensResponse copy(int totalTokens) {
        return new CountTokensResponse(totalTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CountTokensResponse) && this.zza == ((CountTokensResponse) other).zza;
    }

    public final int getTotalTokens() {
        return this.zza;
    }

    public int hashCode() {
        return this.zza;
    }

    @NotNull
    public String toString() {
        return l.r(new StringBuilder("CountTokensResponse(totalTokens="), this.zza, ")");
    }
}

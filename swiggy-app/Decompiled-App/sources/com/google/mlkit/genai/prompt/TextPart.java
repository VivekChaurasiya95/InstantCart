package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/mlkit/genai/prompt/TextPart;", "Lcom/google/mlkit/genai/prompt/Part;", "textString", "", "<init>", "(Ljava/lang/String;)V", "getTextString", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextPart extends Part {

    @NotNull
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextPart(@NonNull String str) {
        super(null);
        str.getClass();
        this.zza = str;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    @NotNull
    public final TextPart copy(@NonNull String textString) {
        textString.getClass();
        return new TextPart(textString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TextPart) && Intrinsics.e(this.zza, ((TextPart) other).zza);
    }

    @NotNull
    public final String getTextString() {
        return this.zza;
    }

    public int hashCode() {
        return this.zza.hashCode();
    }

    @NotNull
    public String toString() {
        return l.v(new StringBuilder("TextPart(textString="), this.zza, ")");
    }
}

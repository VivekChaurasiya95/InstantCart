package com.google.mlkit.genai.prompt.java;

import androidx.annotation.NonNull;
import com.google.common.util.concurrent.j;
import com.google.firebase.messaging.Constants;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerativeModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \"2\u00020\u0001:\u0001\"B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0015\u0010\u000fJ\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0015\u0010\u0018J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0019H&¢\u0006\u0004\b\u0015\u0010\u001aJ%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0019H&¢\u0006\u0004\b\u0015\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H&¢\u0006\u0004\b\u001c\u0010\bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u001d\u0010\bJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H&¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/google/mlkit/genai/prompt/java/GenerativeModelFutures;", "", "<init>", "()V", "Lcom/google/common/util/concurrent/j;", "", "Lcom/google/mlkit/genai/common/FeatureStatus;", "checkStatus", "()Lcom/google/common/util/concurrent/j;", "Ljava/lang/Void;", "clearImplicitCaches", "Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "request", "Lcom/google/mlkit/genai/prompt/CountTokensResponse;", "countTokens", "(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;)Lcom/google/common/util/concurrent/j;", "Lcom/google/mlkit/genai/common/DownloadCallback;", "callback", "download", "(Lcom/google/mlkit/genai/common/DownloadCallback;)Lcom/google/common/util/concurrent/j;", "Lcom/google/mlkit/genai/prompt/GenerateContentResponse;", "generateContent", "", "prompt", "(Ljava/lang/String;)Lcom/google/common/util/concurrent/j;", "Lcom/google/mlkit/genai/common/StreamingCallback;", "(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;Lcom/google/mlkit/genai/common/StreamingCallback;)Lcom/google/common/util/concurrent/j;", "(Ljava/lang/String;Lcom/google/mlkit/genai/common/StreamingCallback;)Lcom/google/common/util/concurrent/j;", "getBaseModelName", "getTokenLimit", "warmup", "Lcom/google/mlkit/genai/prompt/GenerativeModel;", "getGenerativeModel", "()Lcom/google/mlkit/genai/prompt/GenerativeModel;", "Companion", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GenerativeModelFutures {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/mlkit/genai/prompt/java/GenerativeModelFutures$Companion;", "", "<init>", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/google/mlkit/genai/prompt/java/GenerativeModelFutures;", "generativeModel", "Lcom/google/mlkit/genai/prompt/GenerativeModel;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final GenerativeModelFutures from(@NonNull GenerativeModel generativeModel) {
            generativeModel.getClass();
            return new zzaf(generativeModel);
        }

        private Companion() {
            throw null;
        }
    }

    @NotNull
    public static final GenerativeModelFutures from(@NonNull GenerativeModel generativeModel) {
        return INSTANCE.from(generativeModel);
    }

    @NotNull
    public abstract j checkStatus();

    @NotNull
    public abstract j clearImplicitCaches();

    @NotNull
    public abstract j countTokens(@NonNull GenerateContentRequest request);

    @NotNull
    public abstract j download(@NonNull DownloadCallback callback);

    @NotNull
    public abstract j generateContent(@NonNull GenerateContentRequest request);

    @NotNull
    public abstract j generateContent(@NonNull GenerateContentRequest request, @NonNull StreamingCallback callback);

    @NotNull
    public abstract j generateContent(@NonNull String prompt);

    @NotNull
    public abstract j generateContent(@NonNull String prompt, @NonNull StreamingCallback callback);

    @NotNull
    public abstract j getBaseModelName();

    @NotNull
    public abstract GenerativeModel getGenerativeModel();

    @NotNull
    public abstract j getTokenLimit();

    @NotNull
    public abstract j warmup();
}

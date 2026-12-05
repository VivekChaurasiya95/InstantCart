package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import com.google.common.util.concurrent.j;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.DownloadStatus;
import com.google.mlkit.genai.common.StreamingCallback;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\u00070\u0002¢\u0006\u0002\b\u0003H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u000e\u0010\u0011J \u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u000e\u0010\u0014J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u000e\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0016\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0017\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u0018H¦@¢\u0006\u0004\b\u0019\u0010\u0005J\u0010\u0010\u001a\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u001a\u0010\u0005J\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010!J\u000f\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010%\u001a\u00020$H'¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&H'¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0&2\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020&H'¢\u0006\u0004\b.\u0010+J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020'0&H'¢\u0006\u0004\b/\u0010+J\u000f\u00101\u001a\u000200H'¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00067À\u0006\u0001"}, d2 = {"Lcom/google/mlkit/genai/prompt/GenerativeModel;", "", "", "Lcom/google/mlkit/genai/common/FeatureStatus;", "checkStatus", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "clearImplicitCaches", "Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "request", "Lcom/google/mlkit/genai/prompt/CountTokensResponse;", "countTokens", "(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/google/mlkit/genai/prompt/GenerateContentResponse;", "generateContent", "", "prompt", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/google/mlkit/genai/common/StreamingCallback;", "streamingCallback", "(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;Lcom/google/mlkit/genai/common/StreamingCallback;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/google/mlkit/genai/common/StreamingCallback;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getBaseModelName", "getTokenLimit", "", "isCachingFeatureAvailable", "warmup", "Lkotlinx/coroutines/flow/g;", "Lcom/google/mlkit/genai/common/DownloadStatus;", "download", "()Lkotlinx/coroutines/flow/g;", "generateContentStream", "(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;)Lkotlinx/coroutines/flow/g;", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "close", "()V", "Lcom/google/mlkit/genai/common/DownloadCallback;", "callback", "Lcom/google/common/util/concurrent/j;", "Ljava/lang/Void;", "downloadForFutures", "(Lcom/google/mlkit/genai/common/DownloadCallback;)Lcom/google/common/util/concurrent/j;", "warmupForFutures", "()Lcom/google/common/util/concurrent/j;", "countTokensForFutures", "(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;)Lcom/google/common/util/concurrent/j;", "getTokenLimitForFutures", "clearImplicitCachesForFutures", "Ljava/util/concurrent/ExecutorService;", "getWorkerExecutor", "()Ljava/util/concurrent/ExecutorService;", "Lcom/google/mlkit/genai/prompt/Caches;", "getCaches", "()Lcom/google/mlkit/genai/prompt/Caches;", "caches", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface GenerativeModel {
    Object checkStatus(@NonNull d<? super Integer> dVar);

    Object clearImplicitCaches(@NonNull d<? super Unit> dVar);

    void close();

    Object countTokens(@NonNull GenerateContentRequest generateContentRequest, @NonNull d<? super CountTokensResponse> dVar);

    @NotNull
    g<DownloadStatus> download();

    Object generateContent(@NonNull GenerateContentRequest generateContentRequest, @NonNull StreamingCallback streamingCallback, @NonNull d<? super GenerateContentResponse> dVar);

    Object generateContent(@NonNull GenerateContentRequest generateContentRequest, @NonNull d<? super GenerateContentResponse> dVar);

    Object generateContent(@NonNull String str, @NonNull StreamingCallback streamingCallback, @NonNull d<? super GenerateContentResponse> dVar);

    Object generateContent(@NonNull String str, @NonNull d<? super GenerateContentResponse> dVar);

    @NotNull
    g<GenerateContentResponse> generateContentStream(@NonNull GenerateContentRequest request);

    @NotNull
    g<GenerateContentResponse> generateContentStream(@NonNull String prompt);

    Object getBaseModelName(@NonNull d<? super String> dVar);

    @NotNull
    Caches getCaches();

    Object getTokenLimit(@NonNull d<? super Integer> dVar);

    Object isCachingFeatureAvailable(@NonNull d<? super Boolean> dVar);

    Object warmup(@NonNull d<? super Unit> dVar);

    @NotNull
    j zza();

    @NotNull
    j zzb(@NonNull GenerateContentRequest generateContentRequest);

    @NotNull
    j zzc(@NonNull DownloadCallback downloadCallback);

    @NotNull
    j zzd();

    @NotNull
    j zze();

    @NotNull
    ExecutorService zzf();
}

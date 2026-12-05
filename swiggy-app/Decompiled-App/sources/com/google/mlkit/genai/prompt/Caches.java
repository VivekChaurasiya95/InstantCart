package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH¦@¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/mlkit/genai/prompt/Caches;", "", "Lcom/google/mlkit/genai/prompt/CreateCachedContextRequest;", "request", "Lcom/google/mlkit/genai/prompt/CachedContext;", CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "(Lcom/google/mlkit/genai/prompt/CreateCachedContextRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "name", "", "delete", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "get", "", "list", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface Caches {
    Object create(@NonNull CreateCachedContextRequest createCachedContextRequest, @NonNull d<? super CachedContext> dVar);

    Object delete(@NonNull String str, @NonNull d<? super Boolean> dVar);

    Object get(@NonNull String str, @NonNull d<? super CachedContext> dVar);

    Object list(@NonNull d<? super List<CachedContext>> dVar);
}

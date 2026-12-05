package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import kotlin.coroutines.d;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzre extends FunctionReferenceImpl implements c {
    public zzre(Object obj) {
        super(3, obj, zzrm.class, "generateContentInternal", "generateContentInternal(Lcom/google/mlkit/genai/prompt/GenerateContentRequest;Lcom/google/mlkit/genai/common/StreamingCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return ((zzrm) this.receiver).zzt((GenerateContentRequest) obj, (StreamingCallback) obj2, (d) obj3);
    }
}
